# Компонент «Enchantments»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#enchantments)

> [!NOTE]
> Зачарования можно вводить двумя способами:
> - с префиксом. Например, `minecraft:power`
> - без префикса. Например, `power`

> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:enchantments:count%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:count%` | Показывает количество зачарований на предмете
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments:all.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:all.id%` | Показывает все строки со списком ID зачарований
| `%itemcomponent_<slot>:enchantments:<index>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:0.id%` | Показывает ID зачарования
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments%` <br> `%itemcomponent_<slot>:enchantments:all.id_and_level%` <br><br> Примеры: <br> `%itemcomponent_mainhand:enchantments%` <br> `%itemcomponent_mainhand:enchantments:all.id_and_level%` | Показывает все строки со списком ID и уровнем зачарований
| `%itemcomponent_<slot>:enchantments:<index>.id_and_level%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:0.id_and_level%` | Показывает ID с уровнем зачарования
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments:all.level%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:all.level%` | Показывает все строки с уровнями зачарований
| `%itemcomponent_<slot>:enchantments:<index>.level%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:0.level%` | Показывает уровень зачарования



## Другое
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:enchantments:has.<enchantment>%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:has.power%` | Показывает, есть ли зачарование на предмете <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:enchantments:level.<enchantment>%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:level.sharpness%` | Показывает уровень зачарования
