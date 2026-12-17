package dev.evestavern.cccompanion;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static dev.evestavern.cccompanion.CompanionMod.MODID;

@EventBusSubscriber
public class Registry {
    // Create a Deferred Register to hold Blocks which will all be registered under the "cccompanion" namespac

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    // Create a Deferred Register to hold Items which will all be registered under the "cccompanion" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    // Create a Deferred Register to hold CreativeModeTabs which will all be registered under the "cccompanion" namespace
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    // Creates a new Block with the id "cccompanion:example_block", combining the namespace and path
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock("example_block", BlockBehaviour.Properties.of().mapColor(MapColor.STONE));
    // Creates a new BlockItem with the id "cccompanion:example_block", combining the namespace and path
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", EXAMPLE_BLOCK);

    // Creates a new food item with the id "cccompanion:example_food_item"
    public static final DeferredItem<Item> EXAMPLE_FOOD_ITEM = ITEMS.registerSimpleItem("example_food_item", new Item.Properties().food(new FoodProperties.Builder().alwaysEdible().nutrition(10).saturationModifier(20f).build()));

    // Creates a creative tab with the id "cccompanion:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder().title(Component.translatable("itemGroup.cccompanion")).withTabsBefore(CreativeModeTabs.COMBAT).icon(() -> EXAMPLE_FOOD_ITEM.get().getDefaultInstance()).displayItems((parameters, output) -> {
        output.accept(EXAMPLE_FOOD_ITEM.get()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
        output.accept(EXAMPLE_BLOCK_ITEM.get());
    }).build());

    public static void Register(IEventBus bus)
    {
        Registry.BLOCKS.register(bus);
        Registry.ITEMS.register(bus);
        Registry.CREATIVE_MODE_TABS.register(bus);
    }

    // Add the example block item to the building blocks tab
    @SubscribeEvent
    public static void addToCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS)
            event.accept(Registry.EXAMPLE_BLOCK_ITEM);
    }
}
