# Компонент «Attribute Modifiers»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#attribute_modifiers)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:count%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:count%` | Показывает количество модификаторов на предмете

> [!NOTE]
> `<index>` - номер строчки (нумерация начинается с 0)

## amount
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.amount%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:all.amount%` | Показывает все строчки с числовыми значениями модификаторов
| `%itemcomponent_<slot>:attribute_modifiers:<index>.amount%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:0.amount%` | Показывает числовое значение модификатора

## id
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:all.id%` | Показывает все строчки с уникальными ID модификаторов
| `%itemcomponent_<slot>:attribute_modifiers:<index>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:0.id%` | Показывает уникальный ID модификатора

## operation
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.operation%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:all.operation%` | Показывает все строчки с типами операций модификаторов
| `%itemcomponent_<slot>:attribute_modifiers:<index>.operation%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:0.operation%` | Показывает тип операции модификатора

## slot
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.slot%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:all.slot%` | Показывает все строчки со слотами модификаторов
| `%itemcomponent_<slot>:attribute_modifiers:<index>.slot%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:0.slot%` | Показывает слот модификатора

## type
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:all.type%` | Показывает все строчки с типами модификаторов
| `%itemcomponent_<slot>:attribute_modifiers:<index>.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:0.type%` | Показывает тип модификатора

## display

### type
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.display.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:all.display.type%` | Показывает все строчки с режимами отображения модификаторов <br><br> `default`, `hidden`, `override`
| `%itemcomponent_<slot>:attribute_modifiers:<index>.display.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:0.display.type%` | Показывает режим отображения модификатора <br><br> `default`, `hidden`, `override`

### value
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:attribute_modifiers:all.display.value%` <br> `%itemcomponent_<slot>:attribute_modifiers:all.display.value_plain%` <br><br> Примеры: <br> `%itemcomponent_mainhand:attribute_modifiers:all.display.value%` <br> `%itemcomponent_mainhand:attribute_modifiers:all.display.value_plain%` | Показывает все строчки с текстом модификаторов без форматирования (если режим `override`)
| `%itemcomponent_<slot>:attribute_modifiers:<index>.display.value%` <br> `%itemcomponent_<slot>:attribute_modifiers:<index>.display.value_plain%` <br><br> Примеры: <br> `%itemcomponent_mainhand:attribute_modifiers:0.display.value%` <br> `%itemcomponent_mainhand:attribute_modifiers:0.display.value_plain%` | Показывает текст модификатора без форматирования (если режим `override`)
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:attribute_modifiers:all.display.value_minimessage%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:all.display.value_minimessage%` | Показывает все строчки с текстом модификаторов в формате **MiniMessage** (если режим `override`)
| `%itemcomponent_<slot>:attribute_modifiers:<index>.display.value_minimessage%` <br><br> Пример: <br> `%itemcomponent_mainhand:attribute_modifiers:0.display.value_minimessage%` | Показывает текст модификатора в формате **MiniMessage** (если режим `override`)
