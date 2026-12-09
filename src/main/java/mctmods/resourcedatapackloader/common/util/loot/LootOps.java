package mctmods.resourcedatapackloader.common.util.loot;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import javax.annotation.Nonnull;
import java.util.Optional;
import java.util.stream.Stream;

public final class LootOps {
    private LootOps() {}

    public static HolderLookup.Provider direct(HolderLookup.Provider provider) {
        return new HolderLookup.Provider() {
            @Override @Nonnull
            public Stream<ResourceKey<? extends Registry<?>>> listRegistries() {
                return provider.listRegistries();
            }

            @Override @Nonnull
            public <T> Optional<HolderLookup.RegistryLookup<T>> lookup(@Nonnull ResourceKey<? extends Registry<? extends T>> key) {
                return provider.<T>lookup(key).map(LootOps::unwrap);
            }
        };
    }

    private static <T> HolderLookup.RegistryLookup<T> unwrap(HolderLookup.RegistryLookup<T> lookup) {
        HolderLookup.RegistryLookup<T> found = lookup;
        while (found instanceof HolderLookup.RegistryLookup.Delegate<T> delegate) {
            found = delegate.parent();
        }
        return found;
    }
}
