# Component «Fireworks»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#fireworks)

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>`, `<index_1>` or `<index_2>` can use `all`



## flight_duration
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:flight_duration%` | `%itemcomponent_mainhand:fireworks:flight_duration%`



## explosions
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.count%` | `%itemcomponent_mainhand:fireworks:explosions.count%`



### explosions/colors
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.all.colors.count%` | `%itemcomponent_mainhand:fireworks:explosions.all.colors.count%`
| `%itemcomponent_<slot>:fireworks:explosions.<index>.colors.count%` | `%itemcomponent_mainhand:fireworks:explosions.0.colors.count%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.all.colors.all%` | `%itemcomponent_mainhand:fireworks:explosions.all.colors.all%`
| `%itemcomponent_<slot>:fireworks:explosions.all.colors.<index_2>%` | `%itemcomponent_mainhand:fireworks:explosions.all.colors.0%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:fireworks:explosions.<index_1>.colors.all%` | `%itemcomponent_mainhand:fireworks:explosions.0.colors.all%`
| `%itemcomponent_<slot>:fireworks:explosions.<index_1>.colors.<index_2>%` | `%itemcomponent_mainhand:fireworks:explosions.0.colors.0%`



### explosions/fade_colors
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.all.fade_colors.count%` | `%itemcomponent_mainhand:fireworks:explosions.all.fade_colors.count%`
| `%itemcomponent_<slot>:fireworks:explosions.<index>.fade_colors.count%` | `%itemcomponent_mainhand:fireworks:explosions.0.fade_colors.count%` 

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.all.fade_colors.all%` | `%itemcomponent_mainhand:fireworks:explosions.all.fade_colors.all%`
| `%itemcomponent_<slot>:fireworks:explosions.all.fade_colors.<index_2>%` | `%itemcomponent_mainhand:fireworks:explosions.all.fade_colors.0%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:fireworks:explosions.<index_1>.fade_colors.all%` | `%itemcomponent_mainhand:fireworks:explosions.0.fade_colors.all%`
| `%itemcomponent_<slot>:fireworks:explosions.<index_1>.fade_colors.<index_2>%` | `%itemcomponent_mainhand:fireworks:explosions.0.fade_colors.0%`



### explosions/has_trail
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.all.has_trail%` | `%itemcomponent_mainhand:fireworks:explosions.all.has_trail%`
| `%itemcomponent_<slot>:fireworks:explosions.<index>.has_trail%` | `%itemcomponent_mainhand:fireworks:explosions.0.has_trail%`



### explosions/has_twinkle
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.all.has_twinkle%` | `%itemcomponent_mainhand:fireworks:explosions.all.has_twinkle%`
| `%itemcomponent_<slot>:fireworks:explosions.<index>.has_twinkle%` | `%itemcomponent_mainhand:fireworks:explosions.0.has_twinkle%`



### explosions/shape
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:fireworks:explosions.all.shape%` | `%itemcomponent_mainhand:fireworks:explosions.all.shape%`
| `%itemcomponent_<slot>:fireworks:explosions.<index>.shape%` | `%itemcomponent_mainhand:fireworks:explosions.0.shape%`
