# Компонент «Block State»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#block_state)

> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:block_state:count%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:count%` | Показывает количество свойств состояния у блока
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:block_state:all.key%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:all.key%` | Показывает список названий всех свойств у блока
| `%itemcomponent_<slot>:block_state:<index>.key%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:0.key%` | Показывает название свойства
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:block_state%` <br> `%itemcomponent_<slot>:block_state:all.key_and_value%` <br><br> Примеры: <br> `%itemcomponent_mainhand:block_state%` <br> `%itemcomponent_mainhand:block_state:all.key_and_value%` | Показывает список всех свойств и их значений у блока
| `%itemcomponent_<slot>:block_state:<index>.key_and_value%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:0.key_and_value%` | Показывает название и значение свойства
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:block_state:all.value%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:all.value%` | Показывает список значений всех свойств у блока
| `%itemcomponent_<slot>:block_state:<index>.value%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:0.value%` | Показывает значение свойства



## Другое
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:block_state:has.<property>%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:has.facing%` | Проверяет, есть ли свойство в компоненте <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:block_state:value.<property>%` <br><br> Пример: <br> `%itemcomponent_mainhand:block_state:value.facing%` | Показывает значение свойства по его имени
