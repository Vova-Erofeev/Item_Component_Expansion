# Component «Container»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#container)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:container:count%` | `%itemcomponent_mainhand:container:count%`

> [!IMPORTANT]
> `<index>` - slot number in container (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:container:all.amount%` | `%itemcomponent_mainhand:container:all.amount%`
| `%itemcomponent_<slot>:container:<index>.amount%` | `%itemcomponent_mainhand:container:0.amount%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:container:all.id%` | `%itemcomponent_mainhand:container:all.id%`
| `%itemcomponent_<slot>:container:<index>.id%` | `%itemcomponent_mainhand:container:0.id%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:container%` <br> `%itemcomponent_<slot>:container:all.id_and_amount%` | `%itemcomponent_mainhand:container%` <br> `%itemcomponent_mainhand:container:all.id_and_amount%`
| `%itemcomponent_<slot>:container:<index>.id_and_amount%` | `%itemcomponent_mainhand:container:0.id_and_amount%`



## Other
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:container:empty_count%` | `%itemcomponent_mainhand:container:empty_count%`
| `%itemcomponent_<slot>:container:occupied_count%` | `%itemcomponent_mainhand:container:occupied_count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:container:total_amount%` | `%itemcomponent_mainhand:container:total_amount%`
