package dev.apexstudios.fantasydice.client;

import dev.apexstudios.fantasydice.client.renderer.DiceEntityRenderer;
import dev.apexstudios.fantasydice.common.FantasyDice;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;

@Mod(value = FantasyDice.ID, dist = Dist.CLIENT)
public final class FantasyDiceClientEntryPoint {
    public FantasyDiceClientEntryPoint(IEventBus modBus) {
        var itemModelProperties = new DeferredClientRegister<>(ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, FantasyDice.ID);
        itemModelProperties.register("die", () -> DieSelectModelProperty.TYPE);
        itemModelProperties.register(modBus);

        var entityRenderers = new DeferredClientRegister.EntityRenderers(FantasyDice.ID);
        entityRenderers.registerRenderer(FantasyDice.DICE_ENTITY, DiceEntityRenderer::new);
        entityRenderers.register(modBus);
    }
}
