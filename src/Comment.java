public class Comment {
    private int commentId;
    private int postId;
    private String content;
    private String authorId;

    public Comment(int commentId, int postId, String content, String authorId) {
        this.commentId = commentId;
        this.postId = postId;
        this.content = content;
        this.authorId = authorId;
    }

    public int getCommentId() { return commentId; }
    public int getPostId() { return postId; }
    public String getContent() { return content; }
    public String getAuthorId() { return authorId; }

    public String toFileString() {
        return "COMMENT," + commentId + "," + postId + "," + content + "," + authorId;
    }
}