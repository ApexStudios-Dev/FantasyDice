package dev.apexstudios.fantasydice.client;

import dev.apexstudios.fantasydice.client.renderer.DiceEntityRenderer;
import dev.apexstudios.fantasydice.common.FantasyDice;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = FantasyDice.ID, dist = Dist.CLIENT)
public final class FantasyDiceClientEntryPoint {
    static {
        FantasyDice.REGISTREE.register(
                ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE,
                "die",
                () -> DieSelectModelProperty.TYPE
        );
    }

    public FantasyDiceClientEntryPoint(IEventBus modBus) {
        var entityRenderers = DependentDeferredRegister.createEntityRenderers(FantasyDice.ID);
        entityRenderers.registerRenderer(FantasyDice.DICE_ENTITY, DiceEntityRenderer::new);
        entityRenderers.register(modBus);
    }
}
