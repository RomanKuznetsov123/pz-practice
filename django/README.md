# 🌐 Django & DRF (Python)

Веб-приложения по курсу Django: от первых представлений и шаблонов до админ-панели,
публикации и Django REST Framework. Проекты отсортированы по номеру практической работы.

| Проект | Исходная папка | Тема |
| :--- | :--- | :--- |
| [`PZ02_ViewParameters`](PZ02_ViewParameters/) | `ПЗ 2 Параметры представлений` | Параметры представлений |
| [`PZ03_Apps`](PZ03_Apps/) | `ПЗ 3 Приложения` | Приложения Django |
| [`PZ03_TemplateTags`](PZ03_TemplateTags/) | `ПЗ 3 Теги шаблонов` | Шаблоны и теги шаблонов |
| [`PZ04_Routing`](PZ04_Routing/) | `ПЗ 4 Маршрутизация` | Маршрутизация URL |
| [`PZ04_Forms`](PZ04_Forms/) | `ПЗ 4 Формы` | Формы |
| [`PZ05_FormFields`](PZ05_FormFields/) | `ПЗ 5 Поля форм` | Поля форм |
| [`PZ06_ProductAnalysis`](PZ06_ProductAnalysis/) | `ПЗ 6 Анализ продуктов` | Анализ продуктов (прототип сервиса) |
| [`PZ07_Database`](PZ07_Database/) | `ПЗ 7 Работа с БД` | Работа с базой данных, ORM |
| [`PZ08_BookModels`](PZ08_BookModels/) | `ПЗ 8 Модели книг` | Модели каталога книг |
| [`PZ09_BookWorld`](PZ09_BookWorld/) | `ПЗ 9 Мир книг` | «Мир книг»: шаблоны, статические файлы, представления |
| [`PZ10_PageRendering`](PZ10_PageRendering/) | `ПЗ 10 Формирование страниц` | Формирование страниц |
| [`PZ11_SitePublishing`](PZ11_SitePublishing/) | `ПЗ 11 Публикация сайта` | Публикация сайта |
| [`PZ12_BootstrapLayout`](PZ12_BootstrapLayout/) | `ПЗ 12 Макетирование Bootstrap` | Макетирование с Bootstrap |
| [`PZ13_BootstrapSpacing`](PZ13_BootstrapSpacing/) | `ПЗ 13 Отступы и рамки Bootstrap` | Отступы и рамки Bootstrap |
| [`PZ14_DjangoFormFields`](PZ14_DjangoFormFields/) | `ПЗ 14 Поля форм Django` | Поля форм Django |
| [`PZ15_AdvancedFormFields`](PZ15_AdvancedFormFields/) | `ПЗ 15 Сложные поля форм` | Сложные поля форм |
| [`PZ16_TableRelations`](PZ16_TableRelations/) | `ПЗ 16 Связи между таблицами` | Связи между таблицами |
| [`PZ17_ImagesAndFiles`](PZ17_ImagesAndFiles/) | `ПЗ 17 Изображения и файлы` | Загрузка изображений и файлов |
| [`PZ18_DjangoAdmin`](PZ18_DjangoAdmin/) | `ПЗ 18 Админ-панель Django` | Админ-панель Django |
| [`PZ19_Pagination`](PZ19_Pagination/) | `ПЗ 19 Пагинация` | Пагинация |
| [`PZ20_UserData`](PZ20_UserData/) | `ПЗ 20 Данные пользователя` | Работа с данными пользователя |
| [`PZ21_Deploy`](PZ21_Deploy/) | `ПЗ 21 Публикация в Интернете` | Публикация: `Procfile`, `.htaccess`, `requirements.txt` |
| [`PZ22_DRF_Part1`](PZ22_DRF_Part1/) | `ПЗ 22 DRF часть 1` | Django REST Framework, часть 1 |
| [`PZ23_DRF_Part3`](PZ23_DRF_Part3/) | `ПЗ 23 DRF часть 3` | Django REST Framework, часть 3 |
| [`PZ24_DRF_ReadData`](PZ24_DRF_ReadData/) | `ПЗ 24 DRF чтение данных` | DRF: чтение данных через API |

## Запуск любого проекта

```bash
cd django/PZ09_BookWorld
python -m venv .venv
pip install django          # или pip install -r requirements.txt, если файл есть
python manage.py migrate
python manage.py runserver
```

Базы данных `db.sqlite3` и собранная статика `staticfiles/` не хранятся в репозитории —
они создаются локально командами `migrate` и `collectstatic`. В папке каждого проекта
есть `Запустить сайт.bat` для быстрого запуска в Windows.

---
← [На главную](../README.md)
