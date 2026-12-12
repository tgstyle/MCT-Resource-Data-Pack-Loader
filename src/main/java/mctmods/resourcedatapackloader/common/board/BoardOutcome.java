package mctmods.resourcedatapackloader.common.board;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.loot.Rewards;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

final class BoardOutcome {
    private static final String DRAW_NAME = "draw";

    private BoardOutcome() {}

    private static List<ServerPlayer> seated(MinecraftServer server, BoardGame game, int side) {
        List<ServerPlayer> found = new ArrayList<>();
        if (game.owners[side].isEmpty()) { return found; }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (ContentBoardPlay.me(player).equals(game.owners[side])) { found.add(player); }
        }
        return found;
    }

    static void moved(MinecraftServer server, BoardGame game, BoardRules rules, int side, int from, int to, String piece) {
        List<ServerPlayer> movers = seated(server, game, side);
        for (ServerPlayer mover : movers) { CardEvents.board(CardRule.BOARD_MOVE, mover, game.game); }
        ServerLevel level = ContentBoards.world(server, game);
        if (level != null) { ScriptEventHandlers.boardMove(level, new BlockPos(game.x, game.y, game.z), game.name, game.game, rules.sides[side], rules.square(from), rules.square(to), piece, movers.isEmpty() ? null : movers.getFirst()); }
    }

    static void ended(MinecraftServer server, BoardGame game, BoardRules rules, int winner) {
        boolean both = game.owners[0].equals(game.owners[1]);
        boolean drawn = winner == BoardGame.DRAW;
        String asking = "Board game " + rules.name;
        for (int side = 0; side < 2; side++) {
            boolean won = winner == side;
            String trigger = drawn ? CardRule.BOARD_DRAWN : won ? CardRule.BOARD_WON : CardRule.BOARD_LOST;
            RunSpec function = drawn ? rules.draws : won ? rules.wins : rules.loses;
            for (ServerPlayer player : seated(server, game, side)) {
                CardEvents.board(trigger, player, game.game);
                if (both && !rules.paysSelf) { continue; }
                Map<String, Object> bindings = new HashMap<>();
                bindings.put("player", player);
                bindings.put("game", game.game);
                function.runAs(player, asking, bindings);
                if (won) { Rewards.loot(player.serverLevel(), player, rules.loot, asking); }
            }
        }
        ServerLevel level = ContentBoards.world(server, game);
        if (level != null) { ScriptEventHandlers.boardEnd(level, new BlockPos(game.x, game.y, game.z), game.name, game.game, drawn ? DRAW_NAME : rules.sides[winner], game.reason); }
    }
}
