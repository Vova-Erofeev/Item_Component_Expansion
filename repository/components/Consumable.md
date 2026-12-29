# Component «Consumable»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#consumable)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:animation%` | `%itemcomponent_mainhand:consumable:animation%`
| `%itemcomponent_<slot>:consumable:consume_seconds%` | `%itemcomponent_mainhand:consumable:consume_seconds%`
| `%itemcomponent_<slot>:consumable:has_consume_particles%` | `%itemcomponent_mainhand:consumable:has_consume_particles%`
| `%itemcomponent_<slot>:consumable:sound%` | `%itemcomponent_mainhand:consumable:sound%`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>`, `<index_1>` or `<index_2>` can use `all`



## on_consume_effects
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.count%` | `%itemcomponent_mainhand:consumable:on_consume_effects.count%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.type%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.type%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index>.type%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.type%`



### on_consume_effects/type/play_sound
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.sound%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.sound%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index>.sound%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.sound%`



### on_consume_effects/type/remove_effects
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.remove_effects%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.remove_effects%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index>.remove_effects%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.remove_effects%`



### on_consume_effects/type/teleport_randomly
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.diameter%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.diameter%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index>.diameter%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.diameter%`



### on_consume_effects/type/apply_effects
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.count%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.count%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index>.effects.count%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.count%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.probability%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.probability%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index>.probability%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.probability%`



**on_consume_effects/type/apply_effects/ambient**
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.ambient%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.ambient%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.ambient%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.ambient%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.ambient%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.ambient%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.ambient%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.ambient%`



**on_consume_effects/type/apply_effects/amplifier**
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.amplifier%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.amplifier%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.amplifier%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.amplifier%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.amplifier%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.amplifier%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.amplifier%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.amplifier%`



**on_consume_effects/type/apply_effects/duration**
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.duration%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.duration%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.duration%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.duration%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.duration%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.duration%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.duration%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.duration%`



**on_consume_effects/type/apply_effects/id**
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.id%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.id%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.id%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.id%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.id%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.id%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.id%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.id%`



**on_consume_effects/type/apply_effects/show_icon**
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.show_icon%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.show_icon%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.show_icon%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.show_icon%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.show_icon%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.show_icon%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.show_icon%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.show_icon%`



**on_consume_effects/type/apply_effects/show_particles**
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.show_particles%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.show_particles%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.show_particles%` | `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.show_particles%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.show_particles%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.show_particles%`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.show_particles%` | `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.show_particles%`
