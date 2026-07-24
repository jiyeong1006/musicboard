import { useState } from 'react'
import './App.css'

function App() {
  // 나중엔 백엔드에서 받아올 데이터. 지금은 가짜(더미) 데이터로 시작.
  const [posts, setPosts] = useState([
    { id: 1, title: '첫 번째 글이에요', authorNickname: '지연' },
    { id: 2, title: 'React 배우는 중', authorNickname: '클로드' },
    { id: 3, title: '오늘 날씨 좋네요', authorNickname: '익명' },
  ])

  function handleLike(postId){
    setPosts(posts.map(post => 
      post.id === postId
      ? { ...post, likeCount: post.likeCount + 1 }
      : post
    ))
  }

  return (
    <div>
      <h1>게시글 목록</h1>
      <ul>
        {posts.map(post => (
          <li key={post.id}>
            {post.title} - {post.authorNickname}
          </li>
        ))}
      </ul>
    </div>
  )
}

export default App