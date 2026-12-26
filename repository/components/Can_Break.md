# Component «Can Break»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#can_break)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:can_break:count%` | `%itemcomponent_mainhand:can_break:count%`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:can_break:all.blocks%` | `%itemcomponent_mainhand:can_break:all.blocks%`
| `%itemcomponent_<slot>:can_break:<index>.blocks%` | `%itemcomponent_mainhand:can_break:0.blocks%`
