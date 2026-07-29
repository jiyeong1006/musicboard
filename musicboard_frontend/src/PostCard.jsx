function PostCard({ post, onLike }) {
  return (
    <li>
      {post.title} - {post.authorNickname}
      <button onClick={() => onLike(post.id)}>
        좋아요 {post.likeCount || 0}
      </button>
    </li>
  )
}

export default PostCard   // ← 이 줄이 있는지 확인!