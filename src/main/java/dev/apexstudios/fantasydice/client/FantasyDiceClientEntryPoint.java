package dev.apexstudios.fantasydice.client;

import dev.apexstudios.fantasydice.client.renderer.DiceEntityRenderer;
import dev.apexstudios.fantasydice.common.DiceEntity;
import dev.apexstudios.fantasydice.common.FantasyDice;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = FantasyDice.ID, dist = Dist.CLIENT)
public final class FantasyDiceClientEntryPoint {
    public FantasyDiceClientEntryPoint(IEventBus modBus) {
        var itemModelProperties = DeferredRegister.create(ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, FantasyDice.ID);
        itemModelProperties.register("die", () -> DieSelectModelProperty.TYPE);
        itemModelProperties.register(modBus);

        var entityRenderers = DeferredRegister.create(ClientRegistries.ENTITY_RENDERER, FantasyDice.ID);
        entityRenderers.<EntityRendererProvider<DiceEntity>>register(FantasyDice.DICE_ENTITY.getId().getPath(), () -> DiceEntityRenderer::new);
        entityRenderers.register(modBus);
    }
}
