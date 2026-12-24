# Component «Enchantments»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#enchantments)

> [!NOTE]
> Enchantments can be entered in two ways:
> - with a prefix. Example, `minecraft:power`
> - with a prefix. Example, `power`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:enchantments:count%` | `%itemcomponent_mainhand:enchantments:count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments:all.id%` | `%itemcomponent_mainhand:enchantments:all.id%`
| `%itemcomponent_<slot>:enchantments:<index>.id%` | `%itemcomponent_mainhand:enchantments:0.id%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments%` <br> `%itemcomponent_<slot>:enchantments:all.id_and_level%` | `%itemcomponent_mainhand:enchantments%` <br> `%itemcomponent_mainhand:enchantments:all.id_and_level%`
| `%itemcomponent_<slot>:enchantments:<index>.id_and_level%` | `%itemcomponent_mainhand:enchantments:0.id_and_level%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments:all.level%` | `%itemcomponent_mainhand:enchantments:all.level%`
| `%itemcomponent_<slot>:enchantments:<index>.level%` | `%itemcomponent_mainhand:enchantments:0.level%`



## Other
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:enchantments:has.<enchantment>%` | `%itemcomponent_mainhand:enchantments:has.power%`
| `%itemcomponent_<slot>:enchantments:level.<enchantment>%` | `%itemcomponent_mainhand:enchantments:level.sharpness%`
