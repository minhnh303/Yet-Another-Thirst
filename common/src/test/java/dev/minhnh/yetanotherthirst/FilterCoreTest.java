package dev.minhnh.yetanotherthirst;

import dev.minhnh.yetanotherthirst.core.block.AbstractFilterFrameBlockEntity;
import dev.minhnh.yetanotherthirst.core.block.FilterCoreType;
import dev.minhnh.yetanotherthirst.core.item.FilterCoreItem;
import dev.minhnh.yetanotherthirst.core.item.ModItems;
import dev.minhnh.yetanotherthirst.core.thirst.ThirstConfig;
import net.minecraft.SharedConstants;
import net.minecraft.core.component.DataComponentInitializers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FilterCoreTest {

    @BeforeAll
    static void initMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
        if (!Items.POTION.builtInRegistryHolder().areComponentsBound()) {
            BuiltInRegistries.DATA_COMPONENT_INITIALIZERS
                    .build(VanillaRegistries.createLookup())
                    .forEach(DataComponentInitializers.PendingComponents::apply);
        }

        ModItems.FABRIC_FILTER_CORE = () -> Items.PAPER;
        ModItems.SAND_FILTER_CORE = () -> Items.SAND;
        ModItems.CARBON_FILTER_CORE = () -> Items.COAL;
        ModItems.CLOGGED_FABRIC_FILTER = () -> Items.DEAD_BUSH;
        ModItems.CLOGGED_SAND_FILTER = () -> Items.GRAVEL;
        ModItems.CLOGGED_CARBON_FILTER = () -> Items.CHARCOAL;
    }

    @Test
    @DisplayName("Filter core identification and clogged checks")
    void testFilterCoreIdentification() {
        ItemStack fabricCore = new ItemStack(ModItems.FABRIC_FILTER_CORE.get());
        ItemStack sandCore = new ItemStack(ModItems.SAND_FILTER_CORE.get());
        ItemStack carbonCore = new ItemStack(ModItems.CARBON_FILTER_CORE.get());
        ItemStack cloggedFabric = new ItemStack(ModItems.CLOGGED_FABRIC_FILTER.get());
        ItemStack ironIngot = new ItemStack(Items.IRON_INGOT);

        assertTrue(AbstractFilterFrameBlockEntity.isFilterCore(fabricCore));
        assertTrue(AbstractFilterFrameBlockEntity.isFilterCore(sandCore));
        assertTrue(AbstractFilterFrameBlockEntity.isFilterCore(carbonCore));
        assertTrue(AbstractFilterFrameBlockEntity.isFilterCore(cloggedFabric));
        assertFalse(AbstractFilterFrameBlockEntity.isFilterCore(ironIngot));

        assertFalse(AbstractFilterFrameBlockEntity.isClogged(fabricCore));
        assertTrue(AbstractFilterFrameBlockEntity.isClogged(cloggedFabric));
    }

    @Test
    @DisplayName("Core types map correctly from ItemStack")
    void testCoreTypes() {
        assertEquals(FilterCoreType.EMPTY, AbstractFilterFrameBlockEntity.getCoreTypeFromStack(ItemStack.EMPTY));
        assertEquals(FilterCoreType.FABRIC, AbstractFilterFrameBlockEntity.getCoreTypeFromStack(new ItemStack(ModItems.FABRIC_FILTER_CORE.get())));
        assertEquals(FilterCoreType.SAND, AbstractFilterFrameBlockEntity.getCoreTypeFromStack(new ItemStack(ModItems.SAND_FILTER_CORE.get())));
        assertEquals(FilterCoreType.CARBON, AbstractFilterFrameBlockEntity.getCoreTypeFromStack(new ItemStack(ModItems.CARBON_FILTER_CORE.get())));
        assertEquals(FilterCoreType.CLOGGED_FABRIC, AbstractFilterFrameBlockEntity.getCoreTypeFromStack(new ItemStack(ModItems.CLOGGED_FABRIC_FILTER.get())));
    }

    @Test
    @DisplayName("Max lifespan and max purity configuration per core type")
    void testLifespanAndMaxPurity() {
        ItemStack fabricCore = new ItemStack(ModItems.FABRIC_FILTER_CORE.get());
        assertEquals(ThirstConfig.FABRIC_FILTER_DURABILITY, FilterCoreItem.getMaxLifespan(fabricCore));
        assertEquals(ThirstConfig.FABRIC_FILTER_MAX_PURITY, FilterCoreItem.getMaxPurity(fabricCore));

        ItemStack sandCore = new ItemStack(ModItems.SAND_FILTER_CORE.get());
        assertEquals(ThirstConfig.SAND_FILTER_DURABILITY, FilterCoreItem.getMaxLifespan(sandCore));
        assertEquals(ThirstConfig.SAND_FILTER_MAX_PURITY, FilterCoreItem.getMaxPurity(sandCore));

        ItemStack carbonCore = new ItemStack(ModItems.CARBON_FILTER_CORE.get());
        assertEquals(ThirstConfig.CARBON_FILTER_DURABILITY, FilterCoreItem.getMaxLifespan(carbonCore));
        assertEquals(ThirstConfig.CARBON_FILTER_MAX_PURITY, FilterCoreItem.getMaxPurity(carbonCore));

        ItemStack unknownItem = new ItemStack(Items.STICK);
        assertEquals(0, FilterCoreItem.getMaxLifespan(unknownItem));
        assertEquals(0, FilterCoreItem.getMaxPurity(unknownItem));
    }

    @Test
    @DisplayName("Lifespan reading from NBT")
    void testLifespanNbt() {
        ItemStack fabricCore = new ItemStack(ModItems.FABRIC_FILTER_CORE.get());
        double maxL = FilterCoreItem.getMaxLifespan(fabricCore);

        // Pristine item without tag has full lifespan
        assertEquals(maxL, FilterCoreItem.readLifespan(fabricCore, maxL));

        // Damaged item with Lifespan tag
        CustomData.update(DataComponents.CUSTOM_DATA, fabricCore, tag -> tag.putDouble("Lifespan", 123.45));
        assertEquals(123.45, FilterCoreItem.readLifespan(fabricCore, maxL));
    }

    @Test
    @DisplayName("Unregistered optional filter items defaulting to AIR never match empty stacks")
    void testUnregisteredOptionalItemsDoNotMatchAir() {
        var prevFabric = ModItems.FABRIC_FILTER_CORE;
        var prevSand = ModItems.SAND_FILTER_CORE;
        var prevCarbon = ModItems.CARBON_FILTER_CORE;
        var prevCloggedFabric = ModItems.CLOGGED_FABRIC_FILTER;
        var prevCloggedSand = ModItems.CLOGGED_SAND_FILTER;
        var prevCloggedCarbon = ModItems.CLOGGED_CARBON_FILTER;
        try {
            ModItems.FABRIC_FILTER_CORE = () -> Items.AIR;
            ModItems.SAND_FILTER_CORE = () -> Items.AIR;
            ModItems.CARBON_FILTER_CORE = () -> Items.AIR;
            ModItems.CLOGGED_FABRIC_FILTER = () -> Items.AIR;
            ModItems.CLOGGED_SAND_FILTER = () -> Items.AIR;
            ModItems.CLOGGED_CARBON_FILTER = () -> Items.AIR;

            assertFalse(AbstractFilterFrameBlockEntity.isFilterCore(ItemStack.EMPTY));
            assertFalse(AbstractFilterFrameBlockEntity.isClogged(ItemStack.EMPTY));
            assertEquals(FilterCoreType.EMPTY, AbstractFilterFrameBlockEntity.getCoreTypeFromStack(ItemStack.EMPTY));
            assertEquals(0, FilterCoreItem.getMaxLifespan(ItemStack.EMPTY));
            assertEquals(0, FilterCoreItem.getMaxPurity(ItemStack.EMPTY));
            assertEquals("", FilterCoreItem.getFilterMaterialName(Items.AIR).getString());
            assertEquals("", FilterCoreItem.getFilterMaterialName(null).getString());
        } finally {
            ModItems.FABRIC_FILTER_CORE = prevFabric;
            ModItems.SAND_FILTER_CORE = prevSand;
            ModItems.CARBON_FILTER_CORE = prevCarbon;
            ModItems.CLOGGED_FABRIC_FILTER = prevCloggedFabric;
            ModItems.CLOGGED_SAND_FILTER = prevCloggedSand;
            ModItems.CLOGGED_CARBON_FILTER = prevCloggedCarbon;
        }
    }
}
