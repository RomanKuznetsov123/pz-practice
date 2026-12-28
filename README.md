<div align="center">

# Практические задания (ПЗ)

![Android](https://img.shields.io/badge/Android-Java-3DDC84?logo=android&logoColor=white)
![Django](https://img.shields.io/badge/Backend-Django-092E20?logo=django&logoColor=white)
![C#](https://img.shields.io/badge/Desktop-C%23%20WinForms-512BD4?logo=dotnet&logoColor=white)
![Projects](https://img.shields.io/badge/Projects-47-blue)
![Files](https://img.shields.io/badge/Source%20files-912-green)

Аккуратно собранный архив учебных проектов по трём технологическим направлениям:
Android, Django и C# / Windows Forms.

</div>

## Содержание

| Направление | Папка | Проектов | Подробнее |
| :--- | :--- | :---: | :--- |
| 🤖 **Android** (Java) | [`android/`](android/) | 8 | [Список работ →](android/README.md) |
| 🌐 **Django** (Python) | [`django/`](django/) | 25 | [Список работ →](django/README.md) |
| 🖥️ **C# / WinForms** | [`csharp/`](csharp/) | 14 | [Список работ →](csharp/README.md) |

## Структура репозитория

```text
pz-practice/
├── android/     # PZ01–PZ09: приложения Android (Java, XML, Gradle)
├── django/      # PZ02–PZ24: веб-приложения Django и DRF
├── csharp/      # PZ16–PZ28: консольные приложения и Windows Forms
├── .gitignore   # исключает кэш, БД, IDE-конфиги и билд-артефакты
└── README.md    # этот файл
```

Папки проектов переименованы в единый аккуратный формат `PZNN_ShortName`
(исходные русские названия сохранены в таблицах соответствующих разделов).

## Как запускать

### Android
Открыть папку проекта в **Android Studio** (например, `android/PZ01_HelloApp`) и запустить эмулятор
или подключённое устройство. Файл `local.properties` с путём к Android SDK создаётся студией
автоматически и не хранится в репозитории.

### Django
```bash
cd django/PZ09_BookWorld
python -m venv .venv
# активация: .venv\Scripts\activate (Windows) или source .venv/bin/activate (Linux/macOS)
pip install django
python manage.py migrate
python manage.py runserver
```
Для проектов с дополнительными зависимостями (например, `PZ21_Deploy`) используется
`pip install -r requirements.txt`. Запуск через `python manage.py collectstatic`
собирает статику в `staticfiles/` (папка ignorится).

### C# / Windows Forms
Открыть `.sln` в **Visual Studio** (F5) либо запустить из папки проекта:
```bash
dotnet run
```
Проекты Windows Forms рассчитаны на ОС Windows и `.NET Framework` / `net8.0-windows`.

## Примечания

- В репозиторий включены исходный код, отчёты (`.docx`), блок-схемы и скриншоты.
- Исключены служебные файлы: `__pycache__`, `*.pyc`, `.idea`, `*.iml`, `local.properties`,
  `staticfiles/`, `*.sqlite3`, `bin/`, `obj/`, `build/`, `.gradle/`, `*.user`, логи сборки.
- Базы данных `db.sqlite3` создаются заново командами `migrate` / `makemigrations`.
