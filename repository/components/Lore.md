# Компонент «Lore»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#lore)

> [!NOTE]
> `<index>` - номер строки (нумерация начинается с 0)

| Placeholder | Описание |
| --- | --- |
| `%itemcomponent_<slot>:lore:count%` <br><br> Пример: <br> `%itemcomponent_mainhand:lore:count%` | Показывает количество строк описания предмета
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:lore%` <br> `%itemcomponent_<slot>:lore:plain%` <br><br> Примеры: <br> `%itemcomponent_mainhand:lore%` <br> `%itemcomponent_mainhand:lore:plain%` | Показывает все строки описания предмета без форматирования
| `%itemcomponent_<slot>:lore:<index>%` <br> `%itemcomponent_<slot>:lore:plain.<index>%` <br><br> Примеры: <br> `%itemcomponent_mainhand:lore:0%` <br> `%itemcomponent_mainhand:lore:plain.0%` | Показывает строку описания предмета без форматирования
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:lore:minimessage%` <br><br> Пример: <br> `%itemcomponent_mainhand:lore:minimessage%` | Показывает все строки описания предмета в формате **MiniMessage**
| `%itemcomponent_<slot>:lore:minimessage.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:lore:minimessage.0%` | Показывает строку описания предмета в формате **MiniMessage**

