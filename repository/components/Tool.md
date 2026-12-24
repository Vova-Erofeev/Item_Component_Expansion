# Component «Tool»
For more details, see на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#tool)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:tool:can_destroy_blocks_in_creative%` | `%itemcomponent_mainhand:tool:can_destroy_blocks_in_creative%`
| `%itemcomponent_<slot>:tool:damage_per_block%` | `%itemcomponent_mainhand:tool:damage_per_block%`
| `%itemcomponent_<slot>:tool:default_mining_speed%` | `%itemcomponent_mainhand:tool:default_mining_speed%`



## rules
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:tool:rules.count%` | `%itemcomponent_mainhand:tool:rules.count%`



### rules/blocks
> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:tool:rules.all.blocks%` | `%itemcomponent_mainhand:tool:rules.all.blocks%`
| `%itemcomponent_<slot>:tool:rules.<index>.blocks%` | `%itemcomponent_mainhand:tool:rules.0.blocks%`



### rules/correct_for_drops
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:tool:rules.all.correct_for_drops%` | `%itemcomponent_mainhand:tool:rules.all.correct_for_drops%`
| `%itemcomponent_<slot>:tool:rules.<index>.correct_for_drops%` | `%itemcomponent_mainhand:tool:rules.0.correct_for_drops%`



### rules/speed
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:tool:rules.all.speed%` | `%itemcomponent_mainhand:tool:rules.all.speed%`
| `%itemcomponent_<slot>:tool:rules.<index>.speed%` | `%itemcomponent_mainhand:tool:rules.0.speed%`
