# Component «Bundle Contents»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#bundle_contents)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:bundle_contents:count%` | `%itemcomponent_mainhand:bundle_contents:count%`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:bundle_contents:all.amount%` | `%itemcomponent_mainhand:bundle_contents:all.amount%`
| `%itemcomponent_<slot>:bundle_contents:<index>.amount%` | `%itemcomponent_mainhand:bundle_contents:0.amount%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:bundle_contents:all.id%` | `%itemcomponent_mainhand:bundle_contents:all.id%`
| `%itemcomponent_<slot>:bundle_contents:<index>.id%` | `%itemcomponent_mainhand:bundle_contents:0.id%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:bundle_contents%` <br> `%itemcomponent_<slot>:bundle_contents:all.id_and_amount%` | `%itemcomponent_mainhand:bundle_contents%` <br> `%itemcomponent_mainhand:bundle_contents:all.id_and_amount%`
| `%itemcomponent_<slot>:bundle_contents:<index>.id_and_amount%` | `%itemcomponent_mainhand:bundle_contents:0.id_and_amount%`



## Other
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:bundle_contents:total_amount%` | `%itemcomponent_mainhand:bundle_contents:total_amount%`
