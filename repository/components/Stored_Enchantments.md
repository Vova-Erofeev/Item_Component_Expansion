# Компонент «Stored Enchantments»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#stored_enchantments)

> [!TIP]
> Зачарования можно вводить двумя способами:
> - с префиксом. Например, `minecraft:power`
> - без префикса. Например, `power`

> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:stored_enchantments:count%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:count%` | Показывает количество зачарований на предмете
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:stored_enchantments:all.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:all.id%` | Показывает все строки со списком ID зачарований
| `%itemcomponent_<slot>:stored_enchantments:<index>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:0.id%` | Показывает ID зачарования
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:stored_enchantments%` <br> `%itemcomponent_<slot>:stored_enchantments:all.id_and_level%` <br><br> Примеры: <br> `%itemcomponent_mainhand:stored_enchantments%` <br> `%itemcomponent_mainhand:stored_enchantments:all.id_and_level%` | Показывает все строки с ID и уровнями зачарований
| `%itemcomponent_<slot>:stored_enchantments:<index>.id_and_level%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:0.id_and_level%` | Показывает ID и уровень зачарования
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:stored_enchantments:all.level%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:all.level%` | Показывает все строки с уровнями зачарований
| `%itemcomponent_<slot>:stored_enchantments:<index>.level%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:0.level%` | Показывает уровень зачарования



## Другое
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:stored_enchantments:has.<enchantment>%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:has.power%` | Показывает, есть ли зачарование на предмете <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:stored_enchantments:level.<enchantment>%` <br><br> Пример: <br> `%itemcomponent_mainhand:stored_enchantments:level.power%` | Показывает уровень зачарования
