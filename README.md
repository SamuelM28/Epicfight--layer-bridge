# Epic Fight Layer Bridge (Forge 1.20.1)

Addon cliente para puentear capas de render de otros mods que Epic Fight no dibuja en modo combate: Energy Swirl de Iron's Spells, piel/alas/cuernos de AntiMagic y otras capas.

## Modos
- `overlay`: captura RenderType y color de la capa vanilla y lo dibuja sobre el mesh de armadura de Epic Fight.
- `overlay-skin`: igual, usando el mesh de piel del jugador.
- `joint;Hueso;tx;ty;tz;rx;ry;rz`: vincula una capa a un hueso.
- `direct`: llama la capa vanilla con la transformación normal.
- `hide`: omite la capa.

Las reglas se configuran en `config/epicfight_layer_bridge-client.toml`. El mod es solo de cliente.

## Compilación
GitHub Actions compila con Java 17, Gradle 8.1.1, Minecraft 1.20.1 y Forge 47.4.0. Epic Fight 20.14.17 se resuelve desde Curse Maven usando su ID de archivo 8049910.

## Estado
El código fuente todavía requiere validación de compilación y pruebas dentro del juego. Los offsets de las reglas `joint` y el aspecto del modo `overlay` pueden necesitar ajustes.