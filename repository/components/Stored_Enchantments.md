# Component «Stored Enchantments»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#stored_enchantments)

> [!TIP]
> Enchantments can be entered in two ways:
> - with a prefix. Example, `minecraft:power`
> - with a prefix. Example, `power`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:stored_enchantments:count%` | `%itemcomponent_mainhand:stored_enchantments:count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:stored_enchantments:all.id%` | `%itemcomponent_mainhand:stored_enchantments:all.id%`
| `%itemcomponent_<slot>:stored_enchantments:<index>.id%` | `%itemcomponent_mainhand:stored_enchantments:0.id%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:stored_enchantments%` <br> `%itemcomponent_<slot>:stored_enchantments:all.id_and_level%` | `%itemcomponent_mainhand:stored_enchantments%` <br> `%itemcomponent_mainhand:stored_enchantments:all.id_and_level%`
| `%itemcomponent_<slot>:stored_enchantments:<index>.id_and_level%` | `%itemcomponent_mainhand:stored_enchantments:0.id_and_level%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:stored_enchantments:all.level%` | `%itemcomponent_mainhand:stored_enchantments:all.level%`
| `%itemcomponent_<slot>:stored_enchantments:<index>.level%` | `%itemcomponent_mainhand:stored_enchantments:0.level%`



## Other
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:stored_enchantments:has.<enchantment>%` | `%itemcomponent_mainhand:stored_enchantments:has.power%`
| `%itemcomponent_<slot>:stored_enchantments:level.<enchantment>%` | `%itemcomponent_mainhand:stored_enchantments:level.power%`
