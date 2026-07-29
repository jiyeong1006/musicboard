import { useState } from 'react'

function WriteForm({ onPostCreated }) {
  const [title, setTitle] = useState('')
  const [content, setContent] = useState('')

  function handleSubmit(e) {
    e.preventDefault()

    fetch('http://localhost:8080/api/posts', {
      method: 'POST',
      credentials: 'include',
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded',
      },
      body: `title=${encodeURIComponent(title)}&content=${encodeURIComponent(content)}`,
    })
      .then(res => res.json())
      .then(newPost => {
        onPostCreated(newPost)
        setTitle('')
        setContent('')
      })
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>글쓰기</h2>
      <div>
        <input
          type="text"
          placeholder="제목"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
        />
      </div>
      <div>
        <textarea
          placeholder="내용"
          value={content}
          onChange={(e) => setContent(e.target.value)}
        />
      </div>
      <button type="submit">등록</button>
    </form>
  )
}

export default WriteForm