package mctmods.resourcedatapackloader.common.pack.io.bedrock;

import java.io.Serial;

final class BedrockRefusal extends RuntimeException {
    @Serial private static final long serialVersionUID = 1L;
    BedrockRefusal(String message) { super(message); }

    static String reason(Exception thrown) { return thrown instanceof BedrockRefusal || thrown instanceof IllegalArgumentException ? String.valueOf(thrown.getMessage()) : thrown.toString(); }
}
