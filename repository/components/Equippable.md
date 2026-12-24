# Component «Equippable»
For more details, see [Minecraft Wiki](https://minecraft.wiki/w/Data_component_format#equippable)

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:equippable:asset_id%` | `%itemcomponent_mainhand:equippable:asset_id%`
| `%itemcomponent_<slot>:equippable:camera_overlay%` | `%itemcomponent_mainhand:equippable:camera_overlay%`
| `%itemcomponent_<slot>:equippable:can_be_sheared%` | `%itemcomponent_mainhand:equippable:can_be_sheared%`
| `%itemcomponent_<slot>:equippable:damage_on_hurt%` | `%itemcomponent_mainhand:equippable:damage_on_hurt%`
| `%itemcomponent_<slot>:equippable:dispensable%` | `%itemcomponent_mainhand:equippable:dispensable%`
| `%itemcomponent_<slot>:equippable:equip_on_interact%` | `%itemcomponent_mainhand:equippable:equip_on_interact%`
| `%itemcomponent_<slot>:equippable:equip_sound%` | `%itemcomponent_mainhand:equippable:equip_sound%`
| `%itemcomponent_<slot>:equippable:shearing_sound%` | `%itemcomponent_mainhand:equippable:shearing_sound%`
| `%itemcomponent_<slot>:equippable:slot%` | `%itemcomponent_mainhand:equippable:slot%`
| `%itemcomponent_<slot>:equippable:swappable%` | `%itemcomponent_mainhand:equippable:swappable%`



## allowed_entities
> [!IMPORTANT]
> `<index>` - line number (numbering starts from `0`)

> [!NOTE]
> Instead of `<index>` can use `all`

| Placeholder | Example |
|-|-|
| `%itemcomponent_<slot>:equippable:allowed_entities.count%` | `%itemcomponent_mainhand:equippable:allowed_entities.count%`
|ㅤ|ㅤ|
| `%itemcomponent_<slot>:equippable:allowed_entities%` <br> `%itemcomponent_<slot>:equippable:allowed_entities.all%` | `%itemcomponent_mainhand:equippable:allowed_entities%` <br> `%itemcomponent_mainhand:equippable:allowed_entities.all%`
| `%itemcomponent_<slot>:equippable:allowed_entities.<index>%` | `%itemcomponent_mainhand:equippable:allowed_entities.0%`
