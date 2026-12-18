package dev.minhnh.yetanotherthirst;

import dev.minhnh.yetanotherthirst.compat.ThirstCompat;
import dev.minhnh.yetanotherthirst.compat.gui.AppleSkinCompat;
import dev.minhnh.yetanotherthirst.compat.status.SupernaturalCompat;
import dev.minhnh.yetanotherthirst.compat.status.VampirismCompat;
import dev.minhnh.yetanotherthirst.compat.temperature.ColdSweatCompat;
import dev.minhnh.yetanotherthirst.compat.temperature.EnvironmentzCompat;
import dev.minhnh.yetanotherthirst.core.thirst.ThirstConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ThirstCompatTest {

    @AfterEach
    void resetCompatFlags() {
        ThirstConfig.COMPAT_APPLESKIN = false;
        ThirstConfig.COMPAT_COLD_SWEAT = false;
        ThirstConfig.COMPAT_ENVIRONMENTZ = false;
        ThirstConfig.COMPAT_VAMPIRISM = false;
        ThirstConfig.COMPAT_SUPERNATURAL = false;
        ThirstConfig.COMPAT_TOUGH_AS_NAILS = false;
        ThirstConfig.APPLESKIN_THIRST_TOOLTIP = true;
        ThirstConfig.APPLESKIN_THIRST_HUD_PREVIEW = true;
    }

    @Test
    @DisplayName("AppleSkin compat delegates cleanly to provider")
    void testAppleSkinCompat() {
        ThirstConfig.COMPAT_APPLESKIN = true;
        ThirstConfig.APPLESKIN_THIRST_TOOLTIP = true;
        ThirstConfig.APPLESKIN_THIRST_HUD_PREVIEW = false;

        assertTrue(AppleSkinCompat.showsThirstTooltip());
        assertTrue(ThirstCompat.showsAppleSkinThirstTooltip());
        assertFalse(AppleSkinCompat.showsHudPreview());
        assertFalse(ThirstCompat.showsAppleSkinHudPreview());

        ThirstConfig.COMPAT_APPLESKIN = false;
        assertFalse(ThirstCompat.showsAppleSkinThirstTooltip());
        assertFalse(ThirstCompat.showsAppleSkinHudPreview());
    }

    @Test
    @DisplayName("Temperature modifier falls back gracefully when mods are absent")
    void testTemperatureFallbacks() {
        assertFalse(ColdSweatCompat.replacesEnvironmentModifiers());
        assertFalse(EnvironmentzCompat.replacesEnvironmentModifiers());
        assertFalse(ThirstCompat.replacesEnvironmentModifiers());

        assertEquals(140, EnvironmentzCompat.getThermometerIconX());
        assertEquals(32, EnvironmentzCompat.getThermometerIconY());
        assertEquals(140, ThirstCompat.getEnvironmentzThermometerIconX());
        assertEquals(32, ThirstCompat.getEnvironmentzThermometerIconY());
        assertTrue(ThirstCompat.isEnvironmentzThermometerVisible());
        assertEquals(1.0F, ThirstCompat.externalTemperatureDehydrationModifier(null));
    }

    @Test
    @DisplayName("Temperature compat returns safe defaults even when flags are enabled without mods on classpath")
    void testTemperatureEnabledWithoutModsOnClasspath() {
        ThirstConfig.COMPAT_COLD_SWEAT = true;
        ThirstConfig.COMPAT_ENVIRONMENTZ = true;

        assertFalse(ColdSweatCompat.replacesEnvironmentModifiers());
        assertFalse(EnvironmentzCompat.replacesEnvironmentModifiers());
        assertFalse(ThirstCompat.replacesEnvironmentModifiers());
        assertEquals(1.0F, ColdSweatCompat.getDehydrationModifier(null));
        assertEquals(1.0F, EnvironmentzCompat.getDehydrationModifier(null));
        assertEquals(1.0F, ThirstCompat.externalTemperatureDehydrationModifier(null));
        assertEquals(0, EnvironmentzCompat.getPlayerTemperature(null));
        assertEquals(0, EnvironmentzCompat.getThermometerTemperature(null));
        assertEquals(140, EnvironmentzCompat.getThermometerIconX());
        assertEquals(32, EnvironmentzCompat.getThermometerIconY());
        assertTrue(EnvironmentzCompat.isThermometerVisible());
    }

    @Test
    @DisplayName("Vampire and null-entity checks return false when optional mods are absent")
    void testVampireFallbacks() {
        ThirstConfig.COMPAT_VAMPIRISM = false;
        assertFalse(VampirismCompat.isVampire(null));
        assertFalse(ThirstCompat.isVampire(null));

        ThirstConfig.COMPAT_SUPERNATURAL = false;
        assertFalse(SupernaturalCompat.isVampire(null));
        assertFalse(ThirstCompat.isSupernaturalVampire(null));

        ThirstConfig.COMPAT_VAMPIRISM = true;
        ThirstConfig.COMPAT_SUPERNATURAL = true;
        assertFalse(VampirismCompat.isVampire(null));
        assertFalse(SupernaturalCompat.isVampire(null));
        assertFalse(ThirstCompat.suspendsThirst(null));
        assertFalse(ThirstCompat.pausesDepletion(null));
        assertFalse(ThirstCompat.hidesThirstHud(null));
    }
}

