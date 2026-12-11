package mctmods.resourcedatapackloader.common.pack.io.bedrock;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;

public final class Molang {
    public interface Expr { double eval(Context context); }

    public interface Context {
        double animTime();
        double lifeTime();
        double groundSpeed();
        double headX();
        double headY();
    }

    public static final class Unsupported extends Exception {
        @Serial private static final long serialVersionUID = 1L;
        public Unsupported(String reason) { super(reason); }
    }

    private final String text;
    private int at;

    private Molang(String text) { this.text = text.trim().toLowerCase(Locale.ROOT); }

    public static Expr parse(String source) throws Unsupported {
        Molang parser = new Molang(source);
        if (parser.text.isEmpty()) { throw new Unsupported("empty expression"); }
        Expr expr = parser.sum();
        parser.skip();
        if (parser.at < parser.text.length()) { throw parser.unexpected(); }
        return expr;
    }

    private Expr sum() throws Unsupported {
        Expr left = product();
        while (true) {
            skip();
            if (accept('+')) {
                Expr a = left;
                Expr b = product();
                left = c -> a.eval(c) + b.eval(c);
            }
            else if (accept('-')) {
                Expr a = left;
                Expr b = product();
                left = c -> a.eval(c) - b.eval(c);
            }
            else { return left; }
        }
    }

    private Expr product() throws Unsupported {
        Expr left = unary();
        while (true) {
            skip();
            if (accept('*')) {
                Expr a = left;
                Expr b = unary();
                left = c -> a.eval(c) * b.eval(c);
            }
            else if (accept('/')) {
                Expr a = left;
                Expr b = unary();
                left = c -> {
                    double divisor = b.eval(c);
                    return divisor == 0.0 ? 0.0 : a.eval(c) / divisor;
                };
            }
            else { return left; }
        }
    }

    private Expr unary() throws Unsupported {
        skip();
        if (accept('-')) {
            Expr inner = unary();
            return c -> -inner.eval(c);
        }
        return primary();
    }

    private Expr primary() throws Unsupported {
        skip();
        if (at >= text.length()) { throw new Unsupported("expression ends where a value is expected"); }
        char first = text.charAt(at);
        if (accept('(')) {
            Expr inner = sum();
            skip();
            if (!accept(')')) { throw new Unsupported("unbalanced parentheses"); }
            return inner;
        }
        if (Character.isDigit(first) || first == '.') { return number(); }
        if (Character.isLetter(first) || first == '_') { return name(); }
        throw unexpected();
    }

    private Expr number() throws Unsupported {
        int from = at;
        while (at < text.length() && (Character.isDigit(text.charAt(at)) || text.charAt(at) == '.')) { at++; }
        double value;
        try { value = Double.parseDouble(text.substring(from, at)); }
        catch (NumberFormatException bad) { throw new Unsupported("'" + text.substring(from, at) + "' is not a number"); }
        if (at < text.length() && text.charAt(at) == 'f') { at++; }
        return c -> value;
    }

    private Expr name() throws Unsupported {
        int from = at;
        while (at < text.length() && (Character.isLetterOrDigit(text.charAt(at)) || text.charAt(at) == '_' || text.charAt(at) == '.')) { at++; }
        String name = canonical(text.substring(from, at));
        skip();
        if (!accept('(')) { return constant(name); }
        List<Expr> args = new ArrayList<>();
        skip();
        if (!accept(')')) {
            do {
                args.add(sum());
                skip();
            }
            while (accept(','));
            if (!accept(')')) { throw new Unsupported("unbalanced parentheses"); }
        }
        return call(name, args);
    }

    private static String canonical(String name) {
        if (name.startsWith("q.")) { return "query." + name.substring(2); }
        if (name.startsWith("m.")) { return "math." + name.substring(2); }
        return name;
    }

    private static Expr constant(String name) throws Unsupported {
        return switch (name) {
            case "math.pi" -> c -> Math.PI;
            case "query.anim_time" -> Context::animTime;
            case "query.life_time" -> Context::lifeTime;
            case "query.ground_speed" -> Context::groundSpeed;
            case "query.head_x_rotation" -> Context::headX;
            case "query.head_y_rotation" -> Context::headY;
            default -> throw new Unsupported(refusal(name));
        };
    }

    private static String refusal(String name) {
        if (name.startsWith("variable.") || name.startsWith("v.")) { return "variables are not supported"; }
        if (name.startsWith("temp.") || name.startsWith("t.")) { return "temp variables are not supported"; }
        if (name.startsWith("context.")) { return "context values are not supported"; }
        if (name.equals("return")) { return "return is not supported"; }
        return "unknown name '" + name + "'";
    }

    private static Expr call(String name, List<Expr> args) throws Unsupported {
        return switch (name) {
            case "math.sin" -> one(name, args, v -> Math.sin(Math.toRadians(v)));
            case "math.cos" -> one(name, args, v -> Math.cos(Math.toRadians(v)));
            case "math.abs" -> one(name, args, Math::abs);
            case "math.floor" -> one(name, args, Math::floor);
            case "math.min" -> two(name, args, Math::min);
            case "math.max" -> two(name, args, Math::max);
            case "math.mod" -> two(name, args, (a, b) -> b == 0.0 ? 0.0 : a % b);
            case "math.clamp" -> three(name, args, (v, lo, hi) -> lo <= hi ? Math.max(lo, Math.min(v, hi)) : lo);
            case "math.lerp" -> three(name, args, (a, b, t) -> a + (b - a) * t);
            default -> throw new Unsupported("unknown function '" + name + "'");
        };
    }

    private static Expr one(String name, List<Expr> args, DoubleUnaryOperator op) throws Unsupported {
        arity(name, args, 1);
        Expr a = args.get(0);
        return c -> op.applyAsDouble(a.eval(c));
    }

    private static Expr two(String name, List<Expr> args, DoubleBinaryOperator op) throws Unsupported {
        arity(name, args, 2);
        Expr a = args.get(0);
        Expr b = args.get(1);
        return c -> op.applyAsDouble(a.eval(c), b.eval(c));
    }

    private static Expr three(String name, List<Expr> args, Triple op) throws Unsupported {
        arity(name, args, 3);
        Expr a = args.get(0);
        Expr b = args.get(1);
        Expr d = args.get(2);
        return c -> op.apply(a.eval(c), b.eval(c), d.eval(c));
    }

    private static void arity(String name, List<Expr> args, int wanted) throws Unsupported {
        if (args.size() != wanted) { throw new Unsupported(name + " takes " + wanted + " arguments, not " + args.size()); }
    }

    private interface Triple { double apply(double a, double b, double c); }

    private Unsupported unexpected() {
        char found = text.charAt(at);
        char next = at + 1 < text.length() ? text.charAt(at + 1) : ' ';
        return switch (found) {
            case '?', ':' -> new Unsupported("conditional expressions are not supported");
            case '=' -> new Unsupported(next == '=' ? "comparison is not supported" : "assignment is not supported");
            case '<', '>' -> new Unsupported("comparison is not supported");
            case '!' -> new Unsupported(next == '=' ? "comparison is not supported" : "negation is not supported");
            case '&', '|' -> new Unsupported("logical operators are not supported");
            case ';' -> new Unsupported("statements are not supported");
            case '\'' -> new Unsupported("strings are not supported");
            case '[', ']' -> new Unsupported("arrays are not supported");
            case ')' -> new Unsupported("unbalanced parentheses");
            default -> new Unsupported("unexpected '" + found + "'");
        };
    }

    private void skip() {
        while (at < text.length() && Character.isWhitespace(text.charAt(at))) { at++; }
    }

    private boolean accept(char wanted) {
        if (at < text.length() && text.charAt(at) == wanted) {
            at++;
            return true;
        }
        return false;
    }
}
