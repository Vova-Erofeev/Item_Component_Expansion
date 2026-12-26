# Component «Damage Resistant»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#damage_resistant)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:damage_resistant:types.count%` | `%itemcomponent_mainhand:damage_resistant:types.count%`


## types
> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:damage_resistant%` <br> `%itemcomponent_<slot>:damage_resistant:types%` <br> `%itemcomponent_<slot>:damage_resistant:types.all%` | `%itemcomponent_mainhand:damage_resistant%` <br> `%itemcomponent_mainhand:damage_resistant:types%` <br> `%itemcomponent_mainhand:damage_resistant:types.all%`
| `%itemcomponent_<slot>:damage_resistant:types.<index>%` | `%itemcomponent_mainhand:damage_resistant:types.0%`
