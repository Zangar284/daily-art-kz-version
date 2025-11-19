import { useEffect, useMemo, useState } from 'react'

interface Card {
  id: number
  title: string
  subtitle?: string
  content: string
  imageUrl?: string
  author?: string
  city?: string
  period?: string
  sourceUrl?: string
  category?: string
  publishDate?: string
}

export default function App() {
  const [card, setCard] = useState<Card | null>(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)

  useEffect(() => {
    (async () => {
      try {
        setLoading(true)
        const res = await fetch('/api/cards/daily')
        if (!res.ok) throw new Error('Failed to load daily card')
        const data: Card = await res.json()
        setCard(data)
      } catch (e: any) {
        setError(e.message || 'Error')
      } finally {
        setLoading(false)
      }
    })()
  }, [])

  const likeKey = useMemo(() => (card ? `dailykz_like_${card.id}` : ''), [card])
  const [likes, setLikes] = useState<number>(0)
  const [liked, setLiked] = useState<boolean>(false)

  useEffect(() => {
    if (!likeKey) return
    const raw = localStorage.getItem(likeKey)
    if (raw) {
      try {
        const parsed = JSON.parse(raw)
        setLikes(parsed.count || 0)
        setLiked(!!parsed.liked)
      } catch {}
    }
  }, [likeKey])

  const toggleLike = () => {
    if (!card || !likeKey) return
    const nextLiked = !liked
    const nextCount = Math.max(0, likes + (nextLiked ? 1 : -1))
    setLiked(nextLiked)
    setLikes(nextCount)
    localStorage.setItem(likeKey, JSON.stringify({ liked: nextLiked, count: nextCount }))
  }

  const share = async () => {
    if (!card) return
    const url = window.location.href
    const text = card.title
    try {
      if (navigator.share) {
        await navigator.share({ title: 'DailyKZ', text, url })
      } else {
        await navigator.clipboard.writeText(url)
        alert('Ссылка скопирована')
      }
    } catch {}
  }

  if (loading) return <div className="container">Загрузка…</div>
  if (error) return <div className="container error">Ошибка: {error}</div>
  if (!card) return <div className="container">Нет данных</div>

  return (
    <div className="container">
      <header className="header">
        <div className="brand">DailyKZ</div>
        <nav className="nav">
          <a href="#">Архив</a>
        </nav>
      </header>

      <main className="daily">
        <section className="card-hero">
          {card.imageUrl && <img src={card.imageUrl} alt="image" className="hero-img" />}
          <div className="hero-meta">
            <h1>{card.title}</h1>
            {card.subtitle && <h2 className="subtitle">{card.subtitle}</h2>}
            <div className="meta">
              {card.author && <span>{card.author}</span>}
              {card.city && <span> · {card.city}</span>}
              {card.period && <span> · {card.period}</span>}
            </div>
            <div className="actions">
              <button className="btn" onClick={toggleLike}>{liked ? '💙' : '🤍'} {likes}</button>
              <button className="btn btn-outline" onClick={share}>Поделиться</button>
            </div>
          </div>
        </section>
        <article className="content">
          {card.content.split('\n').map((p, i) => (
            <p key={i}>{p}</p>
          ))}
        </article>
        {card.sourceUrl && (
          <div className="source">Источник: <a href={card.sourceUrl} target="_blank" rel="noreferrer">{card.sourceUrl}</a></div>
        )}
      </main>

      <footer className="footer">© DailyKZ</footer>
    </div>
  )
}
