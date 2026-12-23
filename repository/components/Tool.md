# Компонент «Tool»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#tool)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:tool:can_destroy_blocks_in_creative%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:can_destroy_blocks_in_creative%` | Показывает, можно ли в Творческом режиме разрушать блоки, используя инструмент
| | |
| `%itemcomponent_<slot>:tool:damage_per_block%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:damage_per_block%` | Показывает количество прочности, отнимаемую у инструмента за разрушение блока
| | |
| `%itemcomponent_<slot>:tool:default_mining_speed%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:default_mining_speed%` | Показывает изначальную скорость копания инструмента



## rules
> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:tool:rules.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:rules.count%` | Показывает количество правил у инструмента
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:tool:rules.all.blocks%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:rules.all.blocks%` | Показывает строки с тэгом или ID блоков, применяемые в правилах
| `%itemcomponent_<slot>:tool:rules.<index>.blocks%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:rules.0.blocks%` | Показывает тэг или ID блоков, применяемых в правиле
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:tool:rules.all.correct_for_drops%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:rules.all.correct_for_drops%` | Показывает все строки с тем, считается ли инструмент подходящим для добычи ресурсов с максимальной эффективностью и выпадения лута (если совпадает с блоками из `rules/blocks`)
| `%itemcomponent_<slot>:tool:rules.<index>.correct_for_drops%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:rules.0.correct_for_drops%` | Показывает, считается ли инструмент подходящим для добычи ресурсов с максимальной эффективностью и выпадения лута (если совпадает с блоками из `rules/blocks`)
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:tool:rules.all.speed%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:rules.all.speed%` | Показывает все строки со скоростью копания блоков, установленных в `rules/blocks`
| `%itemcomponent_<slot>:tool:rules.<index>.speed%` <br><br> Пример: <br> `%itemcomponent_mainhand:tool:rules.0.speed%` | Показывает скорость копания блоков, установленных в `rules/blocks`
