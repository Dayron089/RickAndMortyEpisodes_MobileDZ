Rick and Morty Episodes App

Студент: Пелих Дмитрий Александрович
Вариант: RAM-EP-MOD_E23_NEXT_PREV

API Endpoints
Список эпизодов  GET /api/episode?page=1 
Детали эпизода  GET /api/episode/{id} 

Base URL: https://rickandmortyapi.com

Модификатор MOD_E23_NEXT_PREV

В экране деталей реализованы кнопки Previous и Next для переключения между эпизодами из текущего списка без открытия новых экранов. Отображается индикатор позиц ии (например, 3 / 20). Кнопки отключаются на краях списка.

Стек

- Kotlin + Jetpack Compose (Material 3)
- Retrofit + OkHttp
- Hilt (DI)
- Kotlin Coroutines + StateFlow
- Jetpack Navigation

Архитектура

Data Layer (DTO) → Domain Model → Repository → ViewModel → UI

Каждый экран поддерживает три состояния: Loading, Content, Error (с кнопкой Retry).

Скриншоты

![Список эпизодов](<Снимок экрана 2026-02-27 в 18.20.47.png>)
![Детали эпизода](<Снимок экрана 2026-02-27 в 18.20.57.png>)
