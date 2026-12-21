# Компонент «Potion Contents»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#potion_contents)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_name%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_name%` | Показывает название зелья
| | |
| `%itemcomponent_<slot>:potion_contents:potion%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:potion%` | Показывает ID типа зелья

## custom_color
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_color.hex%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_color.hex%` | Показывает значение цвета зелья в формате **HEX**
| | |
| `%itemcomponent_<slot>:potion_contents:custom_color%` <br> `%itemcomponent_<slot>:potion_contents:custom_color.rgb%` <br><br> Примеры: <br> `%itemcomponent_mainhand:potion_contents:custom_color%` <br> `%itemcomponent_mainhand:potion_contents:custom_color.rgb%` | Показывает значение цвета зелья в формате **RGB**

## custom_effects
> [!NOTE]
> `<index>` - номер строки (нумерация начинается с 0)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.count%` | Показывает количество эффектов
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.ambient%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.all.ambient%` | Показывает все строки с тем, должны ли эффекты быть менее навязчивыми на экране <br><br> `false` / `true`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.ambient%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.0.ambient%` | Показывает, должен ли эффект быть менее навязчивым на экране <br><br> `false` / `true`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.amplifier%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.all.amplifier%` | Показывает все строки с уровнями эффектов
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.amplifier%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.0.amplifier%` | Показывает уровень эффекта
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.duration%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.all.duration%` | Показывает все строки с длительностью эффектов (в тиках)
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.duration%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.0.duration%` | Показывает длительность эффекта (в тиках)
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.all.id%` | Показывает все строки с ID эффектов
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.0.id%` | Показывает ID эффекта
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.show_icon%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.all.show_icon%` | Показывает все строки с тем, отображаются ли иконки эффектов <br><br> `false` / `true`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.show_icon%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.0.show_icon%` | Показывает, отображается ли иконка эффекта <br><br> `false` / `true`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.all.show_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.all.show_particles%` | Показывает все строки с тем, отображаются ли частицы эффектов <br><br> `false` / `true`
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.show_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.0.show_particles%` | Показывает, отображаются ли частицы эффекта <br><br> `false` / `true`

## Другое
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_color.blue%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_color.blue%` | Показывает значение синего канала (`0`-`255`)
| `%itemcomponent_<slot>:potion_contents:custom_color.green%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_color.green%` | Показывает значение зелёного канала (`0`-`255`)
| `%itemcomponent_<slot>:potion_contents:custom_color.red%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_color.red%` | Показывает значение красного канала (`0`-`255`)
