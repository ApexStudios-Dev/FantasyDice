package dev.apexstudios.fantasydice.data;

import dev.apexstudios.fantasydice.common.FantasyDice;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.common.Tags;

final class FDEntityTypeTagsProvider extends TagsProvider<EntityType<?>> {
    FDEntityTypeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.ENTITY_TYPE, lookupProvider, FantasyDice.ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(Tags.EntityTypes.CAPTURING_NOT_SUPPORTED).add(FantasyDice.DICE_ENTITY.key());
    }
}
