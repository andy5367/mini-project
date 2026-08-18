import { useState } from 'react'

const initialForm = {
  exerciseName: '',
  weight: '',
  reps: '',
  sets: '',
}

function App() {
  const [form, setForm] = useState(initialForm)
  const [isSubmitting, setIsSubmitting] = useState(false)
  const [message, setMessage] = useState('')

  const handleChange = (event) => {
    const { name, value } = event.target
    setForm((current) => ({ ...current, [name]: value }))
  }

  const handleSubmit = async (event) => {
    event.preventDefault()
    const exerciseName = form.exerciseName.trim()

    if (!exerciseName) {
      setMessage('운동명을 입력해 주세요.')
      return
    }

    setIsSubmitting(true)
    setMessage('')

    try {
      const response = await fetch('/api/exercises', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          exerciseName,
          weight: Number(form.weight),
          reps: Number(form.reps),
          sets: Number(form.sets),
        }),
      })

      if (!response.ok) {
        throw new Error('운동 기록을 등록하지 못했습니다.')
      }

      setForm(initialForm)
      setMessage('운동 기록이 등록되었습니다.')
    } catch (error) {
      setMessage(error.message)
    } finally {
      setIsSubmitting(false)
    }
  }

  return (
    <main>
      <h1>운동 기록 등록</h1>

      <form onSubmit={handleSubmit}>
        <p>
          <label>
            운동명
            <input
              name="exerciseName"
              value={form.exerciseName}
              onChange={handleChange}
              maxLength="100"
              required
            />
          </label>
        </p>

        <p>
          <label>
            중량
            <input
              name="weight"
              type="number"
              value={form.weight}
              onChange={handleChange}
              min="0"
              step="0.01"
              required
            />
          </label>
        </p>

        <p>
          <label>
            횟수
            <input
              name="reps"
              type="number"
              value={form.reps}
              onChange={handleChange}
              min="1"
              step="1"
              required
            />
          </label>
        </p>

        <p>
          <label>
            세트
            <input
              name="sets"
              type="number"
              value={form.sets}
              onChange={handleChange}
              min="1"
              step="1"
              required
            />
          </label>
        </p>

        <button type="submit" disabled={isSubmitting}>
          {isSubmitting ? '등록 중...' : '등록'}
        </button>
      </form>

      {message && <p role="status">{message}</p>}
    </main>
  )
}

export default App
