package net.dialingspoon.speedcap.fabric.trinkets;

import com.mojang.blaze3d.vertex.PoseStack;
import eu.pb4.trinkets.api.TrinketSlotAccess;
import eu.pb4.trinkets.api.client.TrinketRendererRegistry;
import net.dialingspoon.speedcap.fabric.Model;
import net.dialingspoon.speedcap.fabric.registry.ModItems;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.item.ItemStack;

public class TrinketRenderer implements eu.pb4.trinkets.api.client.TrinketRenderer {

    public static void register() {
        TrinketRendererRegistry.registerRenderer(ModItems.SPEEDCAP, new TrinketRenderer());
    }

    @Override
    public void submit(ItemStack itemStack, TrinketSlotAccess slotReference, EntityModel<? extends LivingEntityRenderState> contextModel, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int light, LivingEntityRenderState livingEntityRenderState , float limbAngle, float limbDistance) {
        if (livingEntityRenderState instanceof HumanoidRenderState humanoidRenderState) {
            Model.capModel.render(poseStack, submitNodeCollector, itemStack, humanoidRenderState, light);
        }
    }
}
