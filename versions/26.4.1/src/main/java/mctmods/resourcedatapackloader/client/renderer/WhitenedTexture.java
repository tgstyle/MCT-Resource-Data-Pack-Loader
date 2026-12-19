package mctmods.resourcedatapackloader.client.renderer;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureProvider;
import net.minecraft.client.renderer.texture.TextureProvider2d;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import javax.annotation.Nonnull;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public final class WhitenedTexture implements TextureProvider<TextureContents, TextureResources> {
    private static final Set<Identifier> REGISTERED = new HashSet<>();
    private final Identifier source;

    private WhitenedTexture(Identifier source) { this.source = source; }

    @Override @Nonnull public TextureContents prepareState(@Nonnull ResourceManager manager, @Nonnull Identifier id) throws IOException {
        TextureContents contents = TextureContents.load(manager, source);
        NativeImage image = contents.image();
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) { image.setPixel(x, y, image.getPixel(x, y) | 0xFFFFFF); }
        }
        return contents;
    }

    @Override @Nonnull public TextureContents missingState() { return TextureProvider2d.INSTANCE.missingState(); }

    @Override @Nonnull public TextureResources createTexture(@Nonnull TextureContents state, @Nonnull Identifier id) { return TextureProvider2d.INSTANCE.createTexture(state, id); }

    @Override public void dumpContents(@Nonnull Identifier id, @Nonnull Path directory, @Nonnull TextureResources texture) { TextureProvider2d.INSTANCE.dumpContents(id, directory, texture); }

    @Override public void releaseTexture(@Nonnull TextureResources texture) { TextureProvider2d.INSTANCE.releaseTexture(texture); }

    public static Identifier bound(TextureManager manager, Identifier source) {
        Identifier id = Identifier.fromNamespaceAndPath(ResourceDataPackLoader.MOD_ID, "whitened/" + source.getPath());
        if (REGISTERED.add(id)) { manager.registerProvider(id, new WhitenedTexture(source)); }
        return id;
    }
}
