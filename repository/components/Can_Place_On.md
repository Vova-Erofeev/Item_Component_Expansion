# Component «Can Place On»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#can_place_on)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:can_place_on:count%` | `%itemcomponent_mainhand:can_place_on:count%`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:can_place_on:all.blocks%` | `%itemcomponent_mainhand:can_place_on:all.blocks%`
| `%itemcomponent_<slot>:can_place_on:<index>.blocks%` | `%itemcomponent_mainhand:can_place_on:0.blocks%`
