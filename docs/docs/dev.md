In order to register a custom arrow modifier, a couple components are needed. In this example we will examine how the Blaze Shaft Modifier is registered.

## BlazeShaftModifier.java
In order for a modifier to use the functions provided by the API, it must implement `IArrowModifier`, like so:
```java
public class BlazeShaftModifier implements IArrowModifier {
    @Override
    public boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit) {
        BlockPos.betweenClosed((int)arrow.getX()-1, (int)arrow.getY()-1, (int)arrow.getZ()-1,
                (int)arrow.getX()+1, (int)arrow.getY()+1, (int)arrow.getZ()+1).forEach((pos) -> {
            if (arrow.level().getBlockState(pos).is(Blocks.AIR) &&
                    !(arrow.level().getBlockState(pos.below()).is(Blocks.AIR) || arrow.level().getBlockState(pos.below()).is(Blocks.FIRE))) {
                arrow.level().setBlockAndUpdate(pos, Blocks.FIRE.defaultBlockState());
            }
        });
        return false;
    }

    @Override
    public boolean tickDespawn(DynamicArrowEntity arrow) {
        arrow.discard();
        return true;
    }
}
```
In this example, the blaze modifier uses the `onHitBlock` and `tickDespawn` functions.

## en_us.json
In order for the modifier to show up when the user holds shift on the arrow, it must be registered in the `en_us.json` file, like so:  
```json
{
    "apollosarrows:blaze": "§6Blaze Shaft"
}
```
The generic format is modid:modifierid.

## blaze.png (item)
In order to add a texture for the modifier, you simply need to add it to `assets/{MODID}/item/{Modifier Type}/{Modifier Name}.png`, with a 16x16 texture that contains only the part of the arrow that should be modified, like this:

<img src="blaze_item.png" alt="blaze shaft item texture" style="width:200px;image-rendering: pixelated;"/>

Notice how the texture contains space for the entire arrow but actually contains only the shaft, this is how all textures should be.

## blaze.png (entity)
In order to add a texture for the arrow entity, you simply need to add it to `assets/{MODID}/entity/{Modifier Type}/{Modifier Name}.png`, with a 32x32 texture that contains only the part of the arrow that should be modified, like this:

<img src="blaze_entity.png" alt="blaze shaft entity texture" style="width:200px;image-rendering: pixelated;"/>

Notice how the texture contains space for the entire arrow but actually contains only the shaft (yes that one dot is also part of the shaft, Minecraft rendering code is weird), this is how your textures should be.

## Patchouli data
Apollo's arrows uses Patchouli for in-game documentation, and when you register a new arrow modifier you should also add your modifier to the book. In order to do so, simply create a new entry for your modifier at `assets/apollosarrows/patchouli_books/vox_sagittarum/en_us/entries/arrow_modifiers/{YOUR ENTRY}.json`. VERY IMPORTANTLY, use the **exact** path provided here, replacing only the part in curly braces. You should not switch out `apollosarrows` for your own mod id, as you are registering to my pre-created book, not your own. In terms of content, the standard for my modifiers is one page describing what the modifier does and another page showcasing the ingredient item, like so:
```json
{
  "name": "Blaze Shaft",
  "icon": "minecraft:blaze_rod",
  "category": "apollosarrows:shafts",
  "pages": [
    {
      "type": "patchouli:text",
      "text": "This shaft, when it impacts the ground or a mob, lights the surrounding area on fire!"
    },
    {
      "type": "patchouli:spotlight",
      "item": "minecraft:blaze_rod"
    }
  ]
}
```
Again, this is the example for the blaze shaft, so I am using the blaze rod as both the entry icon and the spotlight item.

## registerArrowModifiers
To tie together all the other files mentioned above, you simply need to register your modifier in the `FMLCommonSetupEvent`, like so:
```java
@Mod.EventBusSubscriber(modid = ApollosArrows.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class RegisterArrowModifiers {
    @SubscribeEvent
    public static void registerArrowModifiers(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ArrowModifierRegistry.register(BlazeShaftModifier::new, ApollosArrows.MODID, "blaze", () -> Items.BLAZE_ROD,
                    ModifierTypes.SHAFT);
        });
    }
}
```

## All Done
With all of these files, your modifier should now be registered and should be registered as a recipe in the fletching table.