# Dependency Lookup, Dependency Injection, IoC, Spring Context

Учебный Maven-проект по занятию «2.2. Dependency Lookup, Dependency Injection, IoC, Spring, Application Context» (Нетология). Основан на [проекте с сервлетами](https://github.com/OrionFLASH/Netology_DZ_Java_Maven_Servlet_Containers). Код инициализации зависимостей в сервлете заменён на получение бинов из Spring Application Context (DI).

## Задание

В методе `init()` сервлета вместо ручного создания репозитория и сервиса используется Spring:

- **Ветка `feature/di-java`** — конфигурация бинов через **Java Config** (класс с `@Configuration` и методами `@Bean`).
- **Ветка `feature/di-annotation`** — конфигурация через **Annotation Config** (`@ComponentScan`, бины помечены `@Repository` / `@Service`).

CRUD постов (GET/POST/DELETE `/api/posts/`) сохранён и работает в обоих вариантах.

## Структура проекта

- **`src/main/java/ru/netology/servlets/`**
  - **`model/Post.java`** — модель поста (id, content).
  - **`repository/PostRepository.java`** — интерфейс репозитория.
  - **`repository/InMemoryPostRepository.java`** — реализация репозитория; в ветке `feature/di-annotation` помечена `@Repository`.
  - **`service/PostService.java`** — сервисный слой; в ветке `feature/di-annotation` помечен `@Service`.
  - **`config/JavaConfig.java`** — конфигурация Spring через Java (методы `@Bean`). Используется в ветке `feature/di-java`.
  - **`config/AnnotationConfig.java`** — конфигурация Spring через сканирование компонентов. Используется в ветке `feature/di-annotation`.
  - **`servlet/PostsServlet.java`** — в `init()` получает `PostService` из `WebApplicationContext` (ContextLoaderListener).
- **`src/main/webapp/`**
  - **`WEB-INF/web.xml`** — регистрация `ContextLoaderListener`, `contextConfigLocation` (указывает на `JavaConfig` или `AnnotationConfig` в зависимости от ветки), маппинг сервлета на `/api/posts/*`.
  - **`index.html`** — стартовая страница.
- **`Docs/05_di/`** — формулировка задания из репозитория Нетологии.

## Требования

- Java 11+
- Maven 3.6+

## Сборка и запуск

1. Сборка WAR:
   ```bash
   mvn clean package
   ```
2. Запуск встроенного Tomcat (порт 8080):
   ```bash
   mvn tomcat7:run
   ```
3. В браузере:
   - Стартовая страница: [http://localhost:8080/](http://localhost:8080/)
   - Список постов (API): [http://localhost:8080/api/posts/](http://localhost:8080/api/posts/)

## Переключение между Java Config и Annotation Config

В `src/main/webapp/WEB-INF/web.xml` параметр `contextConfigLocation` задаёт класс конфигурации:

- **Java Config (ветка `feature/di-java`):**
  ```xml
  <param-value>ru.netology.servlets.config.JavaConfig</param-value>
  ```
- **Annotation Config (ветка `feature/di-annotation`):**
  ```xml
  <param-value>ru.netology.servlets.config.AnnotationConfig</param-value>
  ```

В текущем состоянии репозитория в `web.xml` указан `JavaConfig`. В ветке `feature/di-annotation` значение заменено на `AnnotationConfig`.

## API постов

| Действие       | Метод  | URL             | Параметры / тело     |
|----------------|--------|------------------|----------------------|
| Список постов  | GET    | /api/posts/      | —                    |
| Пост по id     | GET    | /api/posts/{id}  | —                    |
| Создать пост   | POST   | /api/posts/      | id=0, content=...    |
| Обновить пост  | POST   | /api/posts/      | id={id}, content=...  |
| Удалить пост   | DELETE | /api/posts/{id}  | —                    |

## Соответствие заданию (05_di)

- Проект взят с предыдущей лекции (Servlet Containers CRUD).
- Ветки созданы: `feature/di-java`, `feature/di-annotation`.
- Код в методе `init()` сервлета заменён на DI со Spring: получение `PostService` из `WebApplicationContext` вместо `new PostRepository()` / `new PostService(repository)`.
- **Java Config** (ветка `feature/di-java` и `main`): бины объявлены в классе `JavaConfig` методами с `@Bean`.
- **Annotation Config** (ветка `feature/di-annotation`): бины регистрируются через `@ComponentScan`, классы помечены `@Repository` и `@Service`.
- CRUD постов (GET/POST/DELETE `/api/posts/`) сохранён и проверен в обеих ветках.

## Проверка работы

1. Запустить `mvn tomcat7:run`, открыть [http://localhost:8080/](http://localhost:8080/) и нажать «Загрузить список» — должен отобразиться пустой массив `[]`.
2. Создать пост:
   ```bash
   curl -X POST "http://localhost:8080/api/posts/" -d "id=0&content=Первый пост"
   ```
   Ожидается ответ с `id=1` и указанным content.
3. GET [http://localhost:8080/api/posts/](http://localhost:8080/api/posts/) — в списке один пост.
4. GET [http://localhost:8080/api/posts/1](http://localhost:8080/api/posts/1) — пост с id=1.
5. Обновить: `curl -X POST "http://localhost:8080/api/posts/" -d "id=1&content=Обновлённый текст"`.
6. DELETE [http://localhost:8080/api/posts/1](http://localhost:8080/api/posts/1) — удаление поста (204 No Content).

## Результаты тестирования

- **Сборка:** `mvn clean package` выполняется успешно в ветках `main` и `feature/di-annotation`.
- **main (Java Config):** GET список `[]`, POST создание `{"id":1,"content":"..."}`, GET по id, POST обновление, DELETE возвращает 204, список снова пустой.
- **feature/di-annotation:** те же сценарии проходят; Spring поднимает контекст по `AnnotationConfig`, CRUD работает.

## История изменений

- **1.0** — Проект на основе Servlet Containers CRUD. Добавлен слой `PostService`, зависимость от репозитория внедряется через Spring. Реализованы ветки `feature/di-java` (Java Config) и `feature/di-annotation` (Annotation Config). В `init()` сервлета — получение `PostService` из `WebApplicationContext`. Документация в `Docs/05_di/`.
- **1.1** — Тестирование реализации (сборка, CRUD в обеих ветках). Добавлены разделы «Соответствие заданию» и «Результаты тестирования» в README.
