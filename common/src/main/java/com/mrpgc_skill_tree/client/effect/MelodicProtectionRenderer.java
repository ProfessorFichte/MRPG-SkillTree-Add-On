package com.mrpgc_skill_tree.client.effect;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;
import net.spell_engine.api.render.CustomLayers;
import net.spell_engine.api.render.LightEmission;
import net.spell_engine.api.render.OrbitingEffectRenderer;

import java.util.List;

import static com.mrpgc_skill_tree.MRPGCSkillTreeAddOn.MOD_ID;

public class MelodicProtectionRenderer extends OrbitingEffectRenderer {
    public static final Identifier modelId_base = Identifier.of(MOD_ID, "spell_effect/melodic_shield");
    public static final Identifier modelId_overlay = Identifier.of(MOD_ID, "spell_effect/melodic_shield_glow");

    private static final RenderLayer BASE_RENDER_LAYER =
            RenderLayer.getEntityTranslucent(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
    private static final RenderLayer GLOWING_RENDER_LAYER =
            CustomLayers.spellEffect(LightEmission.RADIATE, false);

    public MelodicProtectionRenderer() {
        super(List.of(
                new Model(GLOWING_RENDER_LAYER, modelId_overlay),
                new Model(BASE_RENDER_LAYER, modelId_base)),
                1F,
                0.75F);
    }
}
