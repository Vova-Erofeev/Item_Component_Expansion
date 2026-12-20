# Компонент «Custom Model Data»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#custom_model_data)

## colors
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:colors.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:colors.count%` | Показывает количество строк со значениями цветов из списка `colors` <br><br> **В других примерах: его значения используются, как `<index>` (счёт начинается с 0)** |
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:colors.all%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:colors.all%` | Показывает все значения цветов из списка `colors` в формате **HEX**, используемые для окрашивания слоёв модели предмета в ресурспаке |
| `%itemcomponent_<slot>:custom_model_data:colors.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:colors.0%` | Показывает значение цвета из списка `colors` в формате **HEX**, используемое для окрашивания слоёв модели предмета в ресурспаке |


## flags
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:flags.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:flags.count%` | Показывает количество строк со значениями (`false` / `true`) из списка `flags` <br><br> **В других примерах: его значения используются, как `<index>` (счёт начинается с 0)** | 
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:flags.all%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:flags.all%` | Показывает все значения (`false` / `true`) из списка `flags`, используемые для переключения состояний модели в ресурспаке |
| `%itemcomponent_<slot>:custom_model_data:flags.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:flags.0%` | Показывает значение (`false` / `true`) из списка `flags`, используемое для переключения состояний модели в ресурспаке |

## floats
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:floats.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:floats.count%` | Показывает количество строк с дробными числами из списка `floats` <br><br> **В других примерах: его значения используются, как `<index>` (счёт начинается с 0)** |
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:floats.all%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:floats.all%` | Показывает все дробные числа из списка `floats`, используемые для выбора модели предмета в ресурспаке |
| `%itemcomponent_<slot>:custom_model_data:floats.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:floats.0%` | Показывает дробное число из списка `floats`, используемое для выбора модели предмета в ресурспаке |

## strings
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:strings.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:strings.count%` | Показывает количество строк со строчками из списка `strings` <br><br> **В других примерах: его значения используются, как `<index>` (счёт начинается с 0)** |
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:strings.all%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:strings.all%` | Показывает все строки из списка `strings`, используемые для определения варианта текстуры или модели в ресурспаке |
| `%itemcomponent_<slot>:custom_model_data:strings.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:strings.0%` | Показывает строку из списка `strings`, используемую для определения варианта текстуры или модели в ресурспаке |
