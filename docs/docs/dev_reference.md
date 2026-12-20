This page lists the available methods both from `DynamicArrowEntity` and `IArrowModifier`

## `DynamicArrowEntity`
`boolean getInGround()`  
returns whether the arrow is currently stuck in the ground  
`int getInGroundTime()`  
returns the amount of time, in ticks, that the arrow has been stuck in the ground  
`String getFletching()`  
returns the arrow's fletching string, in the form "MODID:MODIFIER"  
`String getShaft()`  
returns the arrow's shaft string, in the form "MODID:MODIFIER"  
`String getPoint()`  
returns the arrow's point string, in the form "MODID:MODIFIER"  
`String getEffect()`  
returns the arrow's effect string, in the form "MODID:MODIFIER"  
`IArrowModifer getFletchingMod()`  
returns the arrow's fletching `IArrowModifier`  
`IArrowModifer getShaftMod()`  
returns the arrow's shaft `IArrowModifier`  
`IArrowModifer getPointMod()`  
returns the arrow's point `IArrowModifier`  
`IArrowModifer getEffectMod()`  
returns the arrow's effect `IArrowModifier`  

## `IArrowModifier`
`void modify(ArrowState state, DynamicArrowEntity arrow)`  
modifies the arrow's state, which contains the following:
```java  
Vec3 deltaMovement;
double baseDamage;
int knockback;
boolean noGravity;
boolean ignoreWater;
```
  
`void tick(DynamicArrowEntity arrow)`  
runs once per tick on the server side while the arrow exists  
`void clientTick(DynamicArrowEntity arrow)`  
runs once per tick on the client side while the arrow exists  
`boolean tickDespawn(DynamicArrowEntity arrow)`  
runs once per tick on the server side while the arrow is embedded in the ground, return `true` to cancel the `super.tickDespawn` call  
`boolean onHitBlock(DynamicArrowEntity arrow, BlockHitResult hit)`  
runs on the client and server when the arrow hits a block, return `true` to cancel the `super.onHitBlock` call  
`boolean onHitEntity(DynamicArrowEntity arrow, EntityHitResult hit)`  
runs on the client and server when the arrow hits an entity, return `true` to cancel the `super.onHitEntity` call  
`boolean onHit(DynamicArrowEntity arrow, HitResult hit)`  
runs on the client and server when the arrow hits either a block or an entity, return `true` to cancel the `super.onHit` call  
`CompoundTag serialize()`  
serializes any instance-specific variables, such as the slime effect's bounce counter. When the server reloads or the client is passed the arrow data, this function will be called  
`void deserialize(CompoundTag tag)`  
deserializes any instance-specific variables, such as the slime effect's bounce counter. When the server reloads or the client is passed the arrow data, this function will be called after the serialization