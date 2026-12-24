# Component «Blocks Attacks»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#blocks_attacks)

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder |
|-|
| `%itemcomponent_<slot>:blocks_attacks:block_delay_seconds%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:block_delay_seconds%`
| |
| `%itemcomponent_<slot>:blocks_attacks:block_sound%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:block_sound%`
| |
| `%itemcomponent_<slot>:blocks_attacks:bypassed_by%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:bypassed_by%`
| |
| `%itemcomponent_<slot>:blocks_attacks:disable_cooldown_scale%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:disable_cooldown_scale%`
| |
| `%itemcomponent_<slot>:blocks_attacks:disable_sound%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:disable_sound%`



## item_damage
| Placeholder |
|-|
| `%itemcomponent_<slot>:blocks_attacks:item_damage.base%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:item_damage.base%`
|ㅤ|
| `%itemcomponent_<slot>:blocks_attacks:item_damage.factor%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:item_damage.factor%`
| |
| `%itemcomponent_<slot>:blocks_attacks:item_damage.threshold%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:item_damage.threshold%`



## damage_reductions
| Placeholder |
|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.count%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.count%`



### damage_reductions/base
| Placeholder | Placeholder |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.base%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.base%` | `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.base%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.base%`



### damage_reductions/factor
| Placeholder | Placeholder |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.factor%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.factor%` | `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.factor%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.factor%`



### damage_reductions/horizontal_blocking_angle
| Placeholder | Placeholder |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.horizontal_blocking_angle%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.horizontal_blocking_angle%` | `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.horizontal_blocking_angle%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.horizontal_blocking_angle%`



### damage_reductions/type
| Placeholder | Placeholder |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.type%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.type%` | `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.type%` <br><br> Example: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.type%`
