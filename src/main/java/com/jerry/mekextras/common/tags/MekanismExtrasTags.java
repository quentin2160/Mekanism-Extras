package com.jerry.mekextras.common.tags;

import com.jerry.mekextras.MekanismExtras;
import com.jerry.mekextras.common.resource.BlockExtraResourceInfo;
import com.jerry.mekextras.common.resource.ExtrasResource;

import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import mekanism.common.Mekanism;
import mekanism.common.content.blocktype.FactoryType;
import mekanism.common.resource.ResourceType;
import mekanism.common.resource.ore.OreType;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class MekanismExtrasTags {

    private MekanismExtrasTags() {}

    public static class BlockItems {

        private BlockItems() {}

        public static final Map<OreType, BlockItemTag> ORES = new HashMap<>();
        public static final Map<BlockExtraResourceInfo, BlockItemTag> PROCESSED_RESOURCE_BLOCKS = new EnumMap<>(BlockExtraResourceInfo.class);
        public static final Map<FactoryType, BlockItemTag> TIERED_FACTORIES = new EnumMap<>(FactoryType.class);

        static {
            for (OreType ore : OreType.values()) {
                if (ore.getResource() instanceof ExtrasResource) {
                    ORES.put(ore, commonTag("ores/" + ore.getResource().getRegistrySuffix()));
                }
            }
            for (BlockExtraResourceInfo resource : BlockExtraResourceInfo.values()) {
                PROCESSED_RESOURCE_BLOCKS.put(resource, commonTag("storage_blocks/" + resource.getRegistrySuffix()));
            }
            for (FactoryType factoryType : FactoryType.values()) {
                TIERED_FACTORIES.put(factoryType, tag("factories/" + factoryType.getRegistryNameComponent()));
            }
        }

        public static final BlockItemTag ORES_IN_GROUND_BEDROCK = commonTag("ores_in_ground/bedrock");
        public static final BlockItemTag ORES_IN_GROUND_END_STONE = commonTag("ores_in_ground/end_stone");

        public static final BlockItemTag FACTORIES = tag("factories");

        public static final BlockItemTag BINS = tag("bins");
        public static final BlockItemTag CHEMICAL_TANKS = tag("chemical_tanks");
        public static final BlockItemTag FLUID_TANKS = tag("fluid_tanks");
        public static final BlockItemTag ENERGY_CUBES = tag("energy_cubes");
        public static final BlockItemTag INDUCTION_CELLS = tag("induction_cells");
        public static final BlockItemTag INDUCTION_PROVIDERS = tag("induction_providers");
        public static final BlockItemTag RADIOACTIVE_WASTE_BARRELS = tag("radioactive_waste_barrels");

        public static final BlockItemTag TRANSMITTERS = tag("transmitters");
        public static final BlockItemTag HEAT_TRANSMITTERS = tag("transmitters/heat");
        public static final BlockItemTag ITEM_TRANSMITTERS = tag("transmitters/items");
        public static final BlockItemTag TIERED_ITEM_TRANSMITTERS = tag("transmitters/items/tiered");
        public static final BlockItemTag BUFFERED_TRANSMITTERS = tag("transmitters/buffered");
        public static final BlockItemTag ENERGY_TRANSMITTERS = tag("transmitters/energy");
        public static final BlockItemTag CHEMICAL_TRANSMITTERS = tag("transmitters/chemical");
        public static final BlockItemTag FLUID_TRANSMITTERS = tag("transmitters/fluid");

        public static final BlockItemTag STRUCTURES = tag("structures");
        public static final BlockItemTag STRUCTURES_MATRIX = tag("structures/matrix");

        private static BlockItemTag commonTag(String name) {
            return tag(Identifier.fromNamespaceAndPath("c", name));
        }

        private static BlockItemTag tag(String name) {
            return tag(MekanismExtras.rl(name));
        }

        private static BlockItemTag tag(Identifier tag) {
            return BlockItemTag.create(tag);
        }
    }

    public static class Items {

        private Items() {}

        public static final Table<ResourceType, ExtrasResource, TagKey<Item>> PROCESSED_RESOURCES = HashBasedTable.create();

        static {
            for (ExtrasResource resource : ExtrasResource.VALUES) {
                for (ResourceType type : ResourceType.values()) {
                    if (resource.has(type)) {
                        String name = type.getBaseTagPath() + "/" + resource.getRegistrySuffix();
                        TagKey<Item> tagKey = type.isVanilla() || type == ResourceType.DUST ? commonTag(name) : ItemTags.create(Mekanism.rl(name));
                        PROCESSED_RESOURCES.put(type, resource, tagKey);
                    }
                }
            }
        }

        public static TagKey<Item> getProcessedResource(ResourceType resourceType, ExtrasResource resource) {
            return Objects.requireNonNull(PROCESSED_RESOURCES.get(resourceType, resource));
        }

        public static final TagKey<Item> DUSTS_RADIANCE = commonTag("dusts/radiance");

        public static final TagKey<Item> BUCKETS_NAQUADAH_HEXAFLUORIDE = commonTag("buckets/naquadah_hexafluoride");
        public static final TagKey<Item> BUCKETS_FLUORINATED_NAQUADAH_URANIUM_FUEL = commonTag("buckets/fluorinated_naquadah_uranium_fuel");
        public static final TagKey<Item> BUCKETS_RICH_NAQUADAH_FUEL = commonTag("buckets/rich_naquadah_fuel");
        public static final TagKey<Item> BUCKETS_RICH_URANIUM_FUEL = commonTag("buckets/rich_uranium_fuel");

        public static final TagKey<Item> CIRCUITS = commonTag("circuits");
        public static final TagKey<Item> CIRCUITS_ABSOLUTE = commonTag("circuits/absolute");
        public static final TagKey<Item> CIRCUITS_SUPREME = commonTag("circuits/supreme");
        public static final TagKey<Item> CIRCUITS_COSMIC = commonTag("circuits/cosmic");
        public static final TagKey<Item> CIRCUITS_INFINITE = commonTag("circuits/infinite");

        public static final TagKey<Item> ALLOYS = tag("alloys");
        public static final TagKey<Item> ALLOYS_RADIANCE = tag("alloys/radiance");
        public static final TagKey<Item> ALLOYS_THERMONUCLEAR = tag("alloys/thermonuclear");
        public static final TagKey<Item> ALLOYS_SHINING = tag("alloys/shining");
        public static final TagKey<Item> ALLOYS_SPECTRUM = tag("alloys/spectrum");
        // NeoForge alloy tags
        public static final TagKey<Item> COMMON_ALLOYS = commonTag("alloys");
        public static final TagKey<Item> ALLOYS_ABSOLUTE = commonTag("alloys/absolute");
        public static final TagKey<Item> ALLOYS_SUPREME = commonTag("alloys/supreme");
        public static final TagKey<Item> ALLOYS_COSMIC = commonTag("alloys/cosmic");
        public static final TagKey<Item> ALLOYS_INFINITE = commonTag("alloys/infinite");

        public static final TagKey<Item> ENRICHED = tag("enriched");
        public static final TagKey<Item> ENRICHED_OSMIUM = tag("enriched/osmium");
        public static final TagKey<Item> ENRICHED_LEAD = tag("enriched/lead");
        public static final TagKey<Item> ENRICHED_RADIANCE = tag("enriched/radiance");
        public static final TagKey<Item> ENRICHED_THERMONUCLEAR = tag("enriched/thermonuclear");
        public static final TagKey<Item> ENRICHED_SHINING = tag("enriched/shining");
        public static final TagKey<Item> ENRICHED_SPECTRUM = tag("enriched/spectrum");

        private static TagKey<Item> commonTag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath("c", name));
        }

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(MekanismExtras.rl(name));
        }
    }

    public static class Fluids {

        private Fluids() {}

        public static final TagKey<Fluid> NAQUADAH_HEXAFLUORIDE = commonTag("naquadah_hexafluoride");
        public static final TagKey<Fluid> FLUORINATED_NAQUADAH_URANIUM_FUEL = commonTag("fluorinated_naquadah_uranium_fuel");
        public static final TagKey<Fluid> RICH_NAQUADAH_FUEL = commonTag("rich_naquadah_fuel");
        public static final TagKey<Fluid> RICH_URANIUM_FUEL = commonTag("rich_uranium_fuel");

        private static TagKey<Fluid> commonTag(String name) {
            return FluidTags.create(Identifier.fromNamespaceAndPath("c", name));
        }
    }

    public static class Chemicals {

        private Chemicals() {}

        public static final TagKey<Chemical> NAQUADAH_HEXAFLUORIDE = tag("naquadah_hexafluoride");
        public static final TagKey<Chemical> FLUORINATED_NAQUADAH_URANIUM_FUEL = tag("fluorinated_naquadah_uranium_fuel");
        public static final TagKey<Chemical> LEAD = tag("lead");
        public static final TagKey<Chemical> RADIANCE = tag("radiance");
        public static final TagKey<Chemical> THERMONUCLEAR = tag("thermonuclear");
        public static final TagKey<Chemical> SHINING = tag("shining");
        public static final TagKey<Chemical> SPECTRUM = tag("spectrum");

        private static TagKey<Chemical> tag(String name) {
            return TagKey.create(MekanismAPI.CHEMICAL_REGISTRY_NAME, MekanismExtras.rl(name));
        }
    }
}
