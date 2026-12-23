# Компонент «Custom Model Data»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#custom_model_data)

> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`



## colors
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:colors.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:colors.count%` | Показывает количество строк со значениями цветов из списка `colors`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:colors.all.hex%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:colors.all.hex%` | Показывает все строки со значениями цветов из списка `colors` в формате **HEX**, используемые для окрашивания слоёв модели предмета в ресурспаке
| `%itemcomponent_<slot>:custom_model_data:colors.<index>.hex%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:colors.0.hex%` | Показывает значение цвета из списка `colors` в формате **HEX**, используемое для окрашивания слоёв модели предмета в ресурспаке
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:colors%` <br> `%itemcomponent_<slot>:custom_model_data:colors.all%` <br> `%itemcomponent_<slot>:custom_model_data:colors.all.rgb%` <br><br> Примеры: <br> `%itemcomponent_mainhand:custom_model_data:colors%` <br> `%itemcomponent_mainhand:custom_model_data:colors.all%` <br> `%itemcomponent_mainhand:custom_model_data:colors.all.rgb%` | Показывает все значения цветов из списка `colors` в формате **RGB**, используемые для окрашивания слоёв модели предмета в ресурспаке
| `%itemcomponent_<slot>:custom_model_data:colors.<index>%` <br> `%itemcomponent_<slot>:custom_model_data:colors.<index>.rgb%` <br><br> Примеры: <br> `%itemcomponent_mainhand:custom_model_data:colors.0%` <br> `%itemcomponent_mainhand:custom_model_data:colors.0.rgb%` | Показывает значение цвета из списка `colors` в формате **RGB**, используемые для окрашивания слоёв модели предмета в ресурспаке



## flags
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:flags.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:flags.count%` | Показывает количество строк со значениями `false` или `true` из списка `flags`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:flags%` <br> `%itemcomponent_<slot>:custom_model_data:flags.all%` <br><br> Примеры: <br> `%itemcomponent_mainhand:custom_model_data:flags%` <br> `%itemcomponent_mainhand:custom_model_data:flags.all%` | Показывает все значения `false` или `true` из списка `flags`, используемые для переключения состояний модели в ресурспаке
| `%itemcomponent_<slot>:custom_model_data:flags.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:flags.0%` | Показывает значение `false` или `true` из списка `flags`, используемое для переключения состояний модели в ресурспаке



## floats
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:floats.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:floats.count%` | Показывает количество строк с дробными числами из списка `floats`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:floats%` <br> `%itemcomponent_<slot>:custom_model_data:floats.all%` <br><br> Примеры: <br> `%itemcomponent_mainhand:custom_model_data:floats%` <br> `%itemcomponent_mainhand:custom_model_data:floats.all%` | Показывает все дробные числа из списка `floats`, используемые для выбора модели предмета в ресурспаке
| `%itemcomponent_<slot>:custom_model_data:floats.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:floats.0%` | Показывает дробное число из списка `floats`, используемое для выбора модели предмета в ресурспаке



## strings
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:custom_model_data:strings.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:strings.count%` | Показывает количество строк со строчками из списка `strings`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:custom_model_data:strings%` <br> `%itemcomponent_<slot>:custom_model_data:strings.all%` <br><br> Примеры: <br> `%itemcomponent_mainhand:custom_model_data:strings%` <br> `%itemcomponent_mainhand:custom_model_data:strings.all%` | Показывает все строки из списка `strings`, используемые для определения варианта текстуры или модели в ресурспаке
| `%itemcomponent_<slot>:custom_model_data:strings.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:custom_model_data:strings.0%` | Показывает строку из списка `strings`, используемую для определения варианта текстуры или модели в ресурспаке
