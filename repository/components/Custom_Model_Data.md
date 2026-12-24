# Component «Custom Model Data»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#custom_model_data)

> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`



## colors
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:colors.count%` | `%itemcomponent_mainhand:custom_model_data:colors.count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:colors.all.hex%` | `%itemcomponent_mainhand:custom_model_data:colors.all.hex%`
| `%itemcomponent_<slot>:custom_model_data:colors.<index>.hex%` | `%itemcomponent_mainhand:custom_model_data:colors.0.hex%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:colors%` <br> `%itemcomponent_<slot>:custom_model_data:colors.all%` <br> `%itemcomponent_<slot>:custom_model_data:colors.all.rgb%` | `%itemcomponent_mainhand:custom_model_data:colors%` <br> `%itemcomponent_mainhand:custom_model_data:colors.all%` <br> `%itemcomponent_mainhand:custom_model_data:colors.all.rgb%`
| `%itemcomponent_<slot>:custom_model_data:colors.<index>%` <br> `%itemcomponent_<slot>:custom_model_data:colors.<index>.rgb%` | `%itemcomponent_mainhand:custom_model_data:colors.0%` <br> `%itemcomponent_mainhand:custom_model_data:colors.0.rgb%`



## flags
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:flags.count%` | `%itemcomponent_mainhand:custom_model_data:flags.count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:flags%` <br> `%itemcomponent_<slot>:custom_model_data:flags.all%` | `%itemcomponent_mainhand:custom_model_data:flags%` <br> `%itemcomponent_mainhand:custom_model_data:flags.all%`
| `%itemcomponent_<slot>:custom_model_data:flags.<index>%` | `%itemcomponent_mainhand:custom_model_data:flags.0%`



## floats
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:floats.count%` | `%itemcomponent_mainhand:custom_model_data:floats.count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:floats%` <br> `%itemcomponent_<slot>:custom_model_data:floats.all%` | `%itemcomponent_mainhand:custom_model_data:floats%` <br> `%itemcomponent_mainhand:custom_model_data:floats.all%`
| `%itemcomponent_<slot>:custom_model_data:floats.<index>%` | `%itemcomponent_mainhand:custom_model_data:floats.0%`



## strings
| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:strings.count%` | `%itemcomponent_mainhand:custom_model_data:strings.count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:strings%` <br> `%itemcomponent_<slot>:custom_model_data:strings.all%` | `%itemcomponent_mainhand:custom_model_data:strings%` <br> `%itemcomponent_mainhand:custom_model_data:strings.all%`
| `%itemcomponent_<slot>:custom_model_data:strings.<index>%` | `%itemcomponent_mainhand:custom_model_data:strings.0%`
