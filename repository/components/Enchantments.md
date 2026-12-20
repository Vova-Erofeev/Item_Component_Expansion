# Компонент «Enchantments»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#enchantments)

> [!NOTE]
> Зачарования можно вводить двумя способами:
> - с префиксом. Например, `minecraft:power`
> - без префикса. Например, `power`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:enchantments:count%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:count%` | Показывает количество зачарований <br><br> **В других примерах: его значения используются, как `<index>` (счёт начинается с 0)** |
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments:all.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:all.id%` | Показывает все строчки со списком ID зачарований |
| `%itemcomponent_<slot>:enchantments:<index>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:0.id%` | Показывает ID зачарований |
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments:all.id_and_level%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:all.id_and_level%` | Показывает все строчки со списком ID и уровнем зачарований |
| `%itemcomponent_<slot>:enchantments:<index>.id_and_level%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:0.id_and_level%` | Показывает ID с уровнем зачарований |
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:enchantments:all.level%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:all.level%` | Показывает все строчки с уровнями зачарований |
| `%itemcomponent_<slot>:enchantments:<index>.level%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:0.level%` | Показывает уровень зачарования |

## Другое
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:enchantments:has.<enchantment>%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:has.power%` | Показывает есть ли зачарование <br><br> `false` / `true`|
| | |
| `%itemcomponent_<slot>:enchantments:level.<enchantment>%` <br><br> Пример: <br> `%itemcomponent_mainhand:enchantments:level.sharpness%` | Показывает уровень зачарования |
