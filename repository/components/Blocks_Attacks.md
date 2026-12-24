# Компонент «Blocks Attacks»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#blocks_attacks)

> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:block_delay_seconds%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:block_delay_seconds%` | Показывает задержку в секундах, в течение которой нужно удерживать предмет перед началом блокирования атак
| | |
| `%itemcomponent_<slot>:blocks_attacks:block_sound%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:block_sound%` | Показывает ID звука при блокировании атаки
| | |
| `%itemcomponent_<slot>:blocks_attacks:bypassed_by%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:bypassed_by%` | Показывает тег или список ID типов урона, игнорирующих блокирование
| | |
| `%itemcomponent_<slot>:blocks_attacks:disable_cooldown_scale%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:disable_cooldown_scale%` | Показывает множитель длительности отключения предмета при пробитии щита
| | |
| `%itemcomponent_<slot>:blocks_attacks:disable_sound%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:disable_sound%` | Показывает ID звука при отключении предмета от пробивающей атаки



## item_damage
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:item_damage.base%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:item_damage.base%` | Показывает базовое значение урона прочности, наносимого предмету при превышении порога
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:blocks_attacks:item_damage.factor%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:item_damage.factor%` | Показывает множитель урона прочности от входящего урона
| | |
| `%itemcomponent_<slot>:blocks_attacks:item_damage.threshold%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:item_damage.threshold%` | Показывает минимальный порог входящего урона, начиная с которого тратится прочность предмета



## damage_reductions
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.count%`



### damage_reductions/base
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.base%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.base%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.base%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.base%`



### damage_reductions/factor
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.factor%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.factor%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.factor%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.factor%`



### damage_reductions/horizontal_blocking_angle
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.horizontal_blocking_angle%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.horizontal_blocking_angle%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.horizontal_blocking_angle%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.horizontal_blocking_angle%`



### damage_reductions/type
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.all.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions.all.type%`
| `%itemcomponent_<slot>:blocks_attacks:damage_reductions.<index>.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:blocks_attacks:damage_reductions:0.type%`
