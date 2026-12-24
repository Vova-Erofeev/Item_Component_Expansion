# Component «Block State»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#block_state)

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:block_state:count%` | `%itemcomponent_mainhand:block_state:count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:block_state:all.key%` | `%itemcomponent_mainhand:block_state:all.key%`
| `%itemcomponent_<slot>:block_state:<index>.key%` | `%itemcomponent_mainhand:block_state:0.key%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:block_state%` <br> `%itemcomponent_<slot>:block_state:all.key_and_value%` | `%itemcomponent_mainhand:block_state%` <br> `%itemcomponent_mainhand:block_state:all.key_and_value%`
| `%itemcomponent_<slot>:block_state:<index>.key_and_value%` | `%itemcomponent_mainhand:block_state:0.key_and_value%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:block_state:all.value%` | `%itemcomponent_mainhand:block_state:all.value%`
| `%itemcomponent_<slot>:block_state:<index>.value%` | `%itemcomponent_mainhand:block_state:0.value%`



## Other
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:block_state:has.<property>%` | `%itemcomponent_mainhand:block_state:has.facing%`
| `%itemcomponent_<slot>:block_state:value.<property>%` | `%itemcomponent_mainhand:block_state:value.facing%`
