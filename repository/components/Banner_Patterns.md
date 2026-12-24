# Component «Banner Patterns»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#banner_patterns)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:banner_patterns:count%` | `%itemcomponent_mainhand:banner_patterns:count%`



## color
> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:banner_patterns:all.color%` | `%itemcomponent_mainhand:banner_patterns:all.color%`
| `%itemcomponent_<slot>:banner_patterns:<index>.color%` | `%itemcomponent_mainhand:banner_patterns:0.color%`



## pattern
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:banner_patterns:all.pattern%` | `%itemcomponent_mainhand:banner_patterns:all.pattern%`
| `%itemcomponent_<slot>:banner_patterns:<index>.pattern%` | `%itemcomponent_mainhand:banner_patterns:0.pattern%`
