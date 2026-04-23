import java.util.ArrayList;

public class Post {
    private int postId;
    private String title;
    private String content;
    private String authorId;
    private ArrayList<Comment> comments;

    public Post(int postId, String title, String content, String authorId) {
        this.postId = postId;
        this.title = title;
        this.content = content;
        this.authorId = authorId;
        this.comments = new ArrayList<>();
    }

    public int getPostId() { return postId; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getAuthorId() { return authorId; }
    public ArrayList<Comment> getComments() { return comments; }

    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public void removeComment(int commentId) {
        comments.removeIf(c -> c.getCommentId() == commentId);
    }

    public String toFileString() {
        return "POST," + postId + "," + title + "," + content + "," + authorId;
    }
}