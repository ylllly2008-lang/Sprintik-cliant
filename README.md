# Sprintik Client (Fabric 1.21.11)

Client-side каркас мода для Minecraft 1.21.11 на Fabric (Java 17) в стиле Delta Client.

> **Предупреждение:** Используйте мод только на разрешённых серверах, в одиночной игре или в приватных тестах. Все модули являются безопасными заглушками/UI-компонентами без обхода античитов и эксплойтов.

## Сборка в готовый .jar
1. Установите JDK 17 (или JDK 21) и Gradle 8.13+ (либо откройте проект в IntelliJ IDEA с плагином Minecraft Development).
2. Запустите `build.bat` (Windows) или `./build.sh` (Linux/macOS), либо вручную:
```bash
gradle wrapper --gradle-version 8.13
./gradlew build
```
3. Готовый файл мода появится по пути: `build/libs/sprintikclient-1.0.0.jar`.
4. Скопируйте `sprintikclient-1.0.0.jar` в папку `.minecraft/mods/`.
