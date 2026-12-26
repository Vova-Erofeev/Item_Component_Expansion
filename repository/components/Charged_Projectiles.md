# Component «Charged Projectiles»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#charged_projectiles)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:charged_projectiles:count%` | `%itemcomponent_mainhand:charged_projectiles:count%`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:charged_projectiles:all.amount%` | `%itemcomponent_mainhand:charged_projectiles:all.amount%`
| `%itemcomponent_<slot>:charged_projectiles:<index>.amount%` | `%itemcomponent_mainhand:charged_projectiles:0.amount%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:charged_projectiles:all.id%` | `%itemcomponent_mainhand:charged_projectiles:all.id%`
| `%itemcomponent_<slot>:charged_projectiles:<index>.id%` | `%itemcomponent_mainhand:charged_projectiles:0.id%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:charged_projectiles%` <br> `%itemcomponent_<slot>:charged_projectiles:all.id_and_amount%` | `%itemcomponent_mainhand:charged_projectiles%` <br> `%itemcomponent_mainhand:charged_projectiles:all.id_and_amount%`
| `%itemcomponent_<slot>:charged_projectiles:<index>.id_and_amount%` | `%itemcomponent_mainhand:charged_projectiles:0.id_and_amount%`



## Other
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:charged_projectiles:total_amount%` | `%itemcomponent_mainhand:charged_projectiles:total_amount%`
