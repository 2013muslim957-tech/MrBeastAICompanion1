ELEMENTX SUPERPOWER — исходный проект мода
Minecraft Java Edition 1.21.11 | Forge 61.2.5 | ForgeGradle 7 | Java 21

ЧТО ЕСТЬ В МОДЕ
- Сверхмощный факел: настоящий блок, постоянно выдаёт редстоун-сигнал 15 во все стороны, светит на 15.
- Отрицательный факел: настоящий блок, каждые 3 тика гасит всю редстоуновую пыль в радиусе 8 блоков.
- Динамит x2 (сила 16), x4 (32), x8 (64), x16 (100), x32 (150), x64 (200), x128 (400), x256 (800), x512 (1600), x1024 (3200). Начиная с x4 поджигает.
  Взрывается сразу при использовании по блоку. x16 и выше могут надолго повесить игру или сервер.

КАК ПОЛУЧИТЬ JAR ЧЕРЕЗ GITHUB
1. Создай пустой репозиторий на GitHub.
2. Распакуй этот ZIP в отдельную папку.
3. Загрузи ВСЕ файлы и папки проекта в репозиторий (включая .github).
4. Открой вкладку Actions и дождись зелёной галочки у "Build ElementX mod".
5. Открой завершённый запуск workflow, найди Artifacts и скачай
   ElementX-Superpower-JAR.
6. Внутри будет .jar. Положи его в папку mods своего профиля Forge 1.21.11.

ЕСЛИ ХОЧЕШЬ СОБРАТЬ ЛОКАЛЬНО
Нужен JDK 21 и Gradle 9.3.0 (ForgeGradle 7 не работает со старым Gradle 8). В папке проекта выполни:
    gradle build
Готовый JAR появится в build/libs/.

ПРЕДМЕТЫ ДЛЯ ВЫДАЧИ
/give @p elementx:super_torch
/give @p elementx:negative_torch
/give @p elementx:tnt_x2
/give @p elementx:tnt_x4
/give @p elementx:tnt_x8
/give @p elementx:tnt_x16
/give @p elementx:tnt_x32
/give @p elementx:tnt_x64
/give @p elementx:tnt_x128
/give @p elementx:tnt_x256
/give @p elementx:tnt_x512
/give @p elementx:tnt_x1024

Forge 1.21.11 требует Java 21. Установи Forge той же версии 1.21.11 на клиенте.
