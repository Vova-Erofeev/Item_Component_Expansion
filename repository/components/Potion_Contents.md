# Component «Potion Contents»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#potion_contents)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_name%` | `%itemcomponent_mainhand:potion_contents:custom_name%`
| `%itemcomponent_<slot>:potion_contents:potion%` | `%itemcomponent_mainhand:potion_contents:potion%`



## custom_color
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_color.hex%` | `%itemcomponent_mainhand:potion_contents:custom_color.hex%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_color%` <br> `%itemcomponent_<slot>:potion_contents:custom_color.rgb%` | `%itemcomponent_mainhand:potion_contents:custom_color%` <br> `%itemcomponent_mainhand:potion_contents:custom_color.rgb%`



## custom_effects
> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.count%` | `%itemcomponent_mainhand:potion_contents:custom_effects.count%`



### custom_effects/ambient
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.ambient%` | `%itemcomponent_mainhand:potion_contents:custom_effects.all.ambient%`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.ambient%` | `%itemcomponent_mainhand:potion_contents:custom_effects.0.ambient%`



### custom_effects/amplifier
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.amplifier%` | `%itemcomponent_mainhand:potion_contents:custom_effects.all.amplifier%`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.amplifier%` | `%itemcomponent_mainhand:potion_contents:custom_effects.0.amplifier%`



### custom_effects/duration
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.duration%` | `%itemcomponent_mainhand:potion_contents:custom_effects.all.duration%`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.duration%` | `%itemcomponent_mainhand:potion_contents:custom_effects.0.duration%`



### custom_effects/id
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.id%` | `%itemcomponent_mainhand:potion_contents:custom_effects.all.id%`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.id%` | `%itemcomponent_mainhand:potion_contents:custom_effects.0.id%`



### custom_effects/show_icon
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.show_icon%` | `%itemcomponent_mainhand:potion_contents:custom_effects.all.show_icon%`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.show_icon%` | `%itemcomponent_mainhand:potion_contents:custom_effects.0.show_icon%`



### custom_effects/show_particles
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.show_particles%` | `%itemcomponent_mainhand:potion_contents:custom_effects.all.show_particles%`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.show_particles%` | `%itemcomponent_mainhand:potion_contents:custom_effects.0.show_particles%`
