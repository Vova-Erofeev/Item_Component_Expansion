# Компонент «Equippable»
Подробнее см. на [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#equippable)

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:equippable:asset_id%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:asset_id%` | Показывает ID модели надетого предмета
| | |
| `%itemcomponent_<slot>:equippable:camera_overlay%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:camera_overlay%` | Показывает ID текстуры оверлея на экране при надевании предмета (как у тыквы)
| | |
| `%itemcomponent_<slot>:equippable:can_be_sheared%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:can_be_sheared%` | Показывает, можно ли снять предмет, используя ножницы <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:equippable:damage_on_hurt%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:damage_on_hurt%` | Показывает, теряет ли предмет прочность при получении урона по тому, кто её надел <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:equippable:dispensable%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:dispensable%` | Показывает, может ли предмет надеваться из раздатчика <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:equippable:equip_on_interact%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:equip_on_interact%` | Показывает, можно ли надеть предмет на сущность, используя ПКМ <br><br> `false` / `true`
| | |
| `%itemcomponent_<slot>:equippable:equip_sound%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:equip_sound%` | Показывает ID звука при надевании предмета
| | |
| `%itemcomponent_<slot>:equippable:shearing_sound%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:shearing_sound%` | Показывает ID звука при снятии предмета, используя ножницы
| | |
| `%itemcomponent_<slot>:equippable:slot%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:slot%` | Показывает слот для надевания предмета
| | |
| `%itemcomponent_<slot>:equippable:swappable%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:swappable%` | Показывает, можно ли быстро менять экипировку из слота, используя ПКМ <br><br> `false` / `true`



## allowed_entities
> [!IMPORTANT]
> `<index>` - номер строки (нумерация начинается с 0)

> [!NOTE]
> Вместо `<index>` можно использовать `all`

| Placeholder | Описание |
|-|-|
| `%itemcomponent_<slot>:equippable:allowed_entities.count%` <br><br> Пример: `%itemcomponent_mainhand:equippable:allowed_entities.count%` | Показывает количество строк с тэгом или ID тех, кто может надевать предмет
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:equippable:allowed_entities%` <br> `%itemcomponent_<slot>:equippable:allowed_entities.all%` <br><br> Примеры: <br> `%itemcomponent_mainhand:equippable:allowed_entities%` <br> `%itemcomponent_mainhand:equippable:allowed_entities.all%` | Показывает тэг или все строки с ID тех, кто может надевать предмет
| `%itemcomponent_<slot>:equippable:allowed_entities.<index>%` <br><br> Пример: <br> `%itemcomponent_mainhand:equippable:allowed_entities.0%` | Показывает тэг или ID того, кто может надевать предмет
