# Компонент «Banner Patterns»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#banner_patterns)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:banner_patterns:count%` <br><br> Пример: <br> `%itemcomponent_mainhand:banner_patterns:count%` | Показывает количество слоёв узоров на флаге или щите



## color
> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:banner_patterns:all.color%` <br><br> Пример: <br> `%itemcomponent_mainhand:banner_patterns:all.color%` | Показывает весь список цветов всех слоёв узоров
| `%itemcomponent_<slot>:banner_patterns:<index>.color%` <br><br> Пример: <br> `%itemcomponent_mainhand:banner_patterns:0.color%` | Показывает цвет слоя узора



## pattern
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:banner_patterns:all.pattern%` <br><br> Пример: <br> `%itemcomponent_mainhand:banner_patterns:all.pattern%` | Показывает весь список ID всех узоров
| `%itemcomponent_<slot>:banner_patterns:<index>.pattern%` <br><br> Пример: <br> `%itemcomponent_mainhand:banner_patterns:0.pattern%` | Показывает ID узора
