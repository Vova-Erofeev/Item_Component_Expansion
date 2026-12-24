# Component «Lore»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#lore)

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:lore:count%` | `%itemcomponent_mainhand:lore:count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:lore%` <br> `%itemcomponent_<slot>:lore:plain%` | `%itemcomponent_mainhand:lore%` <br> `%itemcomponent_mainhand:lore:plain%`
| `%itemcomponent_<slot>:lore:<index>%` <br> `%itemcomponent_<slot>:lore:plain.<index>%` | `%itemcomponent_mainhand:lore:0%` <br> `%itemcomponent_mainhand:lore:plain.0%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:lore:minimessage%` | `%itemcomponent_mainhand:lore:minimessage%`
| `%itemcomponent_<slot>:lore:minimessage.<index>%` | `%itemcomponent_mainhand:lore:minimessage.0%`
