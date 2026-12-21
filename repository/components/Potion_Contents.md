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
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_effects.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.count%` | Показывает количество эффектов
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.ambient%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.<index>.ambient%` | Показывает, должен ли эффект быть менее навязчивым на экране <br><br> `false` / `true`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.amplifier%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.<index>.amplifier%` | Показывает уровень эффекта
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.duration%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.<index>.duration%` | Показывает длительность эффекта (в тиках)
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.<index>.id%` | Показывает ID типа эффекта
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.show_icon%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.<index>.show_icon%` | Показывает, отображается ли иконка эффекта <br><br> `false` / `true`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:potion_contents:custom_effects.<index>.show_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_effects.<index>.show_particles%` | Показывает, отображаются ли частицы эффекта <br><br> `false` / `true`

> [!NOTE]
> `<index>` - номер строки (нумерация начинается с 0)

## Другое
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:potion_contents:custom_color.blue%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_color.blue%` | Показывает значение синего канала (`0`-`255`)
| `%itemcomponent_<slot>:potion_contents:custom_color.green%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_color.green%` | Показывает значение зелёного канала (`0`-`255`)
| `%itemcomponent_<slot>:potion_contents:custom_color.red%` <br><br> Пример: <br> `%itemcomponent_mainhand:potion_contents:custom_color.red%` | Показывает значение красного канала (`0`-`255`)
