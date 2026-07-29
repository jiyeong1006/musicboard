import { useEffect, useState } from 'react'
import './App.css'
import PostCard from './PostCard'
import Login from "./Login"
import WriteForm from './writeForm'

function App() {
  // 나중엔 백엔드에서 받아올 데이터. 지금은 가짜(더미) 데이터로 시작.
  const [posts, setPosts] = useState([])
  const [loggedInUser, setLoggedInUser] = useState(null)

  useEffect(() => {
    fetch('http://localhost:8080/api/posts')
    .then(res => res.json())
    .then(data => setPosts(data))
  },[])

  function handleLike(postId) {
    fetch(`http://localhost:8080/api/posts/${postId}/like`, {
      method: 'POST',
      credentials: 'include',
    })
      .then(res => res.json())
      .then(newLikeCount => {
        setPosts(posts.map(post =>
          post.id === postId
            ? { ...post, likeCount: newLikeCount }
            : post
        ))
      })
  }

  function handleLoginSuccess(username){
    setLoggedInUser(username)
  }

  function handlePostCreated(newPost){
    setPosts([newPost, ...posts])
  }

  if(!loggedInUser){
    return <Login onLoginSuccess = {handleLoginSuccess} />
  }

  return (
    <div>
      <h1>게시글 목록</h1>
      <p>{loggedInUser}님, 환영합니다</p>
      <WriteForm onPostCreated={handlePostCreated} />
      <ul>
        {posts.map(post => (
          <PostCard key = {post.id} post = {post} onLike = {handleLike} />
        ))}
      </ul>
    </div>
  )
}

export default App
