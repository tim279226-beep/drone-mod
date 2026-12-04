# Сборка мода (версия 1.1.0 с 3D-моделями)

## Через браузер (GitHub Codespaces)
1. Загрузите все распакованные файлы и папки в новый репозиторий на GitHub.
2. Нажмите **Code -> Codespaces -> Create codespace on main**.
3. В терминале выполните:
   `gradle build` (или `./gradlew build`, если добавлен wrapper, либо установите gradle в Codespace: `sdk install gradle 8.1.1 && gradle build`).
4. Готовый `.jar` появится в `build/libs/dronemod-1.1.0.jar`.
