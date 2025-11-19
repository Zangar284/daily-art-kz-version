# DailyKZ Frontend

React + Vite (TypeScript)

## Запуск в dev
1. Перейти в папку frontend
2. Установить зависимости
   - npm install
3. Запустить dev-сервер (порт 5173)
   - npm run dev

Vite проксирует запросы на `/api/*` к бэкенду `http://localhost:8080`.
Открой: http://localhost:5173/

## Билд
- npm run build
- npm run preview

## Что делает главная
- Загружает карточку дня с `GET /api/cards/daily`
- Показывает заголовок, автора, изображение и содержимое
- Лайк (локально, через localStorage)
- Поделиться (Web Share API, или копирует URL)
