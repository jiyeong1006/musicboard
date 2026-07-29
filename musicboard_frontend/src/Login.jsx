import { useState } from 'react'

function Login({ onLoginSuccess }) {
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')

  function handleSubmit(e) {
    e.preventDefault()

    fetch('http://localhost:8080/login', {
      method: 'POST',
      credentials: 'include',
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded',
      },
      body: `username=${username}&password=${password}`,
    })
      .then(res => {
        if (res.ok) {
          return res.json()
        } else {
          throw new Error('로그인 실패')
        }
      })
      .then(data => {
        onLoginSuccess(data.username)
      })
      .catch(() => {
        setError('아이디 또는 비밀번호가 틀렸어요')
      })
  }

  return (
    <form onSubmit={handleSubmit}>
      <h2>로그인</h2>
      <div>
        <input
          type="text"
          placeholder="아이디"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
        />
      </div>
      <div>
        <input
          type="password"
          placeholder="비밀번호"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />
      </div>
      <button type="submit">로그인</button>
      {error && <p style={{ color: 'red' }}>{error}</p>}
    </form>
  )
}

export default Login