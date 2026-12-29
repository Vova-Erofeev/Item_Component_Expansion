# Component «Attribute Modifiers»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#attribute_modifiers)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:count%` | `%itemcomponent_mainhand:attribute_modifiers:count%`

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`



## amount
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.amount%` | `%itemcomponent_mainhand:attribute_modifiers:all.amount%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.amount%` | `%itemcomponent_mainhand:attribute_modifiers:0.amount%`



## id
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.id%` | `%itemcomponent_mainhand:attribute_modifiers:all.id%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.id%` | `%itemcomponent_mainhand:attribute_modifiers:0.id%`



## operation
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.operation%` | `%itemcomponent_mainhand:attribute_modifiers:all.operation%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.operation%` | `%itemcomponent_mainhand:attribute_modifiers:0.operation%`



## slot
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.slot%` | `%itemcomponent_mainhand:attribute_modifiers:all.slot%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.slot%` | `%itemcomponent_mainhand:attribute_modifiers:0.slot%`



## type
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.type%` | `%itemcomponent_mainhand:attribute_modifiers:all.type%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.type%` | `%itemcomponent_mainhand:attribute_modifiers:0.type%`



## display
### display/type
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.display.type%` | `%itemcomponent_mainhand:attribute_modifiers:all.display.type%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.display.type%` | `%itemcomponent_mainhand:attribute_modifiers:0.display.type%`



### display/value
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.display.value%` <br> `%itemcomponent_<slot>:attribute_modifiers:all.display.value_plain%` | `%itemcomponent_mainhand:attribute_modifiers:all.display.value%` <br> `%itemcomponent_mainhand:attribute_modifiers:all.display.value_plain%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.display.value%` <br> `%itemcomponent_<slot>:attribute_modifiers:<index>.display.value_plain%` | `%itemcomponent_mainhand:attribute_modifiers:0.display.value%` <br> `%itemcomponent_mainhand:attribute_modifiers:0.display.value_plain%`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.display.value_minimessage%` | `%itemcomponent_mainhand:attribute_modifiers:all.display.value_minimessage%`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.display.value_minimessage%` | `%itemcomponent_mainhand:attribute_modifiers:0.display.value_minimessage%`
