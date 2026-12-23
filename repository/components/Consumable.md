# Компонент «Consumable»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#consumable)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:animation%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:animation%` | Показывает ID анимации, воспроизводящейся во время поедания предмета <br><br> `block`, `bow`, `brush`, `bundle`, `crossbow`, `drink`, `eat`, `none`, `spear`, `spyglass`, `toot_horn`, `trident`
| | |
| `%itemcomponent_<slot>:consumable:consume_seconds%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:consume_seconds%` | Показывает количество секунд для съедания предмета
| | |
| `%itemcomponent_<slot>:consumable:has_consume_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:has_consume_particles%` | Показывает, выделяются ли частицы при съедании предмета <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:consumable:sound%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:sound%` | Показывает ID звука, воспроизводящегося во время съедания предмета



## on_consume_effects
> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.count%` | Показывает количество строк
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.type%` | Показывает все строки с типом эффектов при съедании предмета <br><br> `apply_effects`, `clear_all_effects`, `play_sound`, `remove_effects`, `teleport_randomly`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.type%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.type%` | Показывает тип эффекта при съедании предмета <br><br> `apply_effects`, `clear_all_effects`, `play_sound`, `remove_effects`, `teleport_randomly`



### on_consume_effects/type/play_sound
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.sound%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.sound%` | Показывает все строки с ID звуков, воспроизводящихся при съедании предмета
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.sound%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.sound%` | Показывает ID звука, воспроизводящегося при съедании предмета



### on_consume_effects/type/remove_effects
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.remove_effects%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.remove_effects%` | Показывает все строки с ID эффектов, снимающихся при съедании предмета
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.remove_effects%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.remove_effects%` | Показывает ID эффектов, снимающихся при съедании предмета



### on_consume_effects/type/teleport_randomly
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.diameter%` <br><br> Пример: `%itemcomponent_mainhand:consumable:on_consume_effects.all.diameter%` | Показывает все строки с диаметрами, в пределах которых можно телепортироваться при съедании предмета
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.diameter%` <br><br> Пример: `%itemcomponent_mainhand:consumable:on_consume_effects.0.diameter%` | Показывает диаметр, в пределах которого можно телепортироваться при съедании предмета



### on_consume_effects/type/apply_effects
> [!NOTE]
> Вместо `<index_1>` и `<index_2>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.count%` | Показывает все строки с количеством применяемых эффектов
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.count%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.count%` | Показывает количество применяемых эффектов
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.probability%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.probability%` | Показывает все строки с шансами срабатывания эффекта <br><br> `0.0`-`1.0`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.probability%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.probability%` | Показывает шанс срабатывания эффекта <br><br> `0.0`-`1.0`



**on_consume_effects/type/apply_effects/ambient**
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.ambient%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.ambient%` | Показывает все строки с тем, должны ли эффекты быть менее навязчивыми на экране <br><br> `false` / `true`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.ambient%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.ambient%` | Показывает, должен ли эффект быть менее навязчивым на экране <br><br> `false` / `true`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.ambient%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.ambient%` | Показывает все строки с тем, должны ли эффекты быть менее навязчивыми на экране <br><br> `false` / `true`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.ambient%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.ambient%` | Показывает, должен ли эффект быть менее навязчивым на экране <br><br> `false` / `true`



**on_consume_effects/type/apply_effects/amplifier**
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.amplifier%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.amplifier%` | Показывает все строки с силой эффектов
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.amplifier%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.amplifier%` | Показывает силу эффекта
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.amplifier%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.amplifier%` | Показывает все строки с силой эффектов
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.amplifier%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.amplifier%` | Показывает силу эффекта



**on_consume_effects/type/apply_effects/duration**
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.duration%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.duration%` | Показывает все строки с длительностью эффектов в тиках
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.duration%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.duration%` | Показывает длительность эффекта в тиках
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.duration%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.duration%` | Показывает все строки с длительностью эффектов в тиках
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.duration%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.duration%` | Показывает длительность эффекта в тиках



**on_consume_effects/type/apply_effects/id**
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.id%` | Показывает все строки с ID эффектов
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.id%` | Показывает ID эффекта
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.id%` | Показывает все строки с ID эффектов
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.id%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.id%` | Показывает ID эффекта



**on_consume_effects/type/apply_effects/show_icon**
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.show_icon%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.show_icon%` | Показывает все строки с тем, отображаются ли иконки эффектов <br><br> `false` / `true`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.show_icon%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.show_icon%` | Показывает, отображается ли иконка эффекта <br><br> `false` / `true`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.show_icon%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.show_icon%` | Показывает все строки с тем, отображаются ли иконки эффектов <br><br> `false` / `true`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.show_icon%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.show_icon%` | Показывает, отображается ли иконка эффекта <br><br> `false` / `true`



**on_consume_effects/type/apply_effects/show_particles**
| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.all.show_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.all.show_particles%` | Показывает все строки с тем, отображаются ли частицы от эффектов <br><br> `false` / `true`
| `%itemcomponent_<slot>:consumable:on_consume_effects.all.effects.<index_2>.show_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.all.effects.0.show_particles%` | Показывает, отображаются ли частицы от эффекта <br><br> `false` / `true`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.all.show_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.all.show_particles%` | Показывает все строки с тем, отображаются ли частицы от эффектов <br><br> `false` / `true`
| `%itemcomponent_<slot>:consumable:on_consume_effects.<index_1>.effects.<index_2>.show_particles%` <br><br> Пример: <br> `%itemcomponent_mainhand:consumable:on_consume_effects.0.effects.0.show_particles%` | Показывает, отображаются ли частицы от эффекта <br><br> `false` / `true`
