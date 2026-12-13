package com.tiago.efbridge;

import net.minecraftforge.common.ForgeConfigSpec;
import java.util.List;

public final class BridgeConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.ConfigValue<String> DEFAULT_MODE;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> RULES;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> IGNORED;
    public static final ForgeConfigSpec.BooleanValue LOG_LAYERS;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        DEFAULT_MODE = b.comment(
                "Modo para capas desconocidas que no coinciden con ninguna regla.",
                "overlay = captura RenderType y lo dibuja con el mesh de armadura de Epic Fight",
                "overlay-skin = igual pero con el mesh de piel del jugador",
                "joint = pegada a un hueso (necesita regla con hueso)",
                "direct = llama a la capa vanilla con la transformacion normal",
                "hide = no dibujar")
                .define("defaultMode", "overlay");

        RULES = b.comment(
                "Reglas: Texto=modo o Texto=joint;Hueso;tx;ty;tz;rx;ry;rz.",
                "Texto se busca dentro del nombre completo de la clase de la capa. Gana la primera coincidencia.")
                .defineList("rules", List.of(
                        "io.redspace.ironsspellbooks.render.EnergySwirlLayer=overlay",
                        "io.redspace.ironsspellbooks.render.EchoingStrikesHologramLayer=overlay-skin",
                        "io.redspace.ironsspellbooks.render.SpellTargetingLayer=direct",
                        "io.redspace.ironsspellbooks.render.ChargeSpellLayer=direct",
                        "com.tiago.antimagic.client.renderer.DemonicSkinLayer=overlay-skin",
                        "com.tiago.antimagic.client.renderer.HornLayer=joint;Head;0;0;0;0;0;0",
                        "com.tiago.antimagic.client.renderer.DemonicAssimilationLayer=joint;Chest;0;0;0;0;0;0"
                ), o -> o instanceof String);

        IGNORED = b.comment("Paquetes/clases que nunca se tocan.")
                .defineList("ignoredPrefixes", List.of(
                        "net.minecraft.", "net.minecraftforge.", "com.tiago.efbridge.",
                        "yesman.epicfight.", "top.theillusivec4.curios.", "dev.tr7zw.waveycapes."
                ), o -> o instanceof String);

        LOG_LAYERS = b.comment("Escribe en el log el modo elegido para cada capa la primera vez que se ve.")
                .define("logLayers", true);
        SPEC = b.build();
    }
    private BridgeConfig() {}
}