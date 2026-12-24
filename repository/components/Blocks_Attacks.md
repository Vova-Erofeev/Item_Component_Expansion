# Component «Blocks Attacks»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#blocks_attacks)

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:block_delay_seconds%` | `%itemcomponent_mainhand:blocks_attacks:block_delay_seconds%`
| `%itemcomponent_<slot>:blocks_attacks:block_sound%` | `%itemcomponent_mainhand:blocks_attacks:block_sound%`
| `%itemcomponent_<slot>:blocks_attacks:bypassed_by%` | `%itemcomponent_mainhand:blocks_attacks:bypassed_by%`
| `%itemcomponent_<slot>:blocks_attacks:disable_cooldown_scale%` | `%itemcomponent_mainhand:blocks_attacks:disable_cooldown_scale%`
| `%itemcomponent_<slot>:blocks_attacks:disable_sound%` | `%itemcomponent_mainhand:blocks_attacks:disable_sound%`



## item_damage
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:item_damage.base%` | `%itemcomponent_mainhand:blocks_attacks:item_damage.base%`
| `%itemcomponent_<slot>:blocks_attacks:item_damage.factor%` | `%itemcomponent_mainhand:blocks_attacks:item_damage.factor%`
| `%itemcomponent_<slot>:blocks_attacks:item_damage.threshold%` | `%itemcomponent_mainhand:blocks_attacks:item_damage.threshold%`



## damage_reductions
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.count%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions.count%`



### damage_reductions/base
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.base%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.base%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.base%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.base%`



### damage_reductions/factor
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.factor%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.factor%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.factor%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.factor%`



### damage_reductions/horizontal_blocking_angle
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.horizontal_blocking_angle%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.horizontal_blocking_angle%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.horizontal_blocking_angle%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.horizontal_blocking_angle%`



### damage_reductions/type
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.type%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.type%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.type%` | `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.type%`
