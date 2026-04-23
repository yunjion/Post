import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class Main {
    private static ArrayList<User> users = new ArrayList<>();
    private static ArrayList<Post> posts = new ArrayList<>();
    private static int postIdCounter = 1;
    private static int commentIdCounter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        handleLoad(); // 시작 시 파일 불러오기

        while (true) {
            printMenu();
            String input = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력해주세요.");
                continue;
            }

            switch (choice) {
                case 1:  handleAddUser(sc); break;
                case 2:  handleCreatePost(sc); break;
                case 3:  handleViewPostList(); break;
                case 4:  handleViewPost(sc); break;
                case 5:  handleEditPost(sc); break;
                case 6:  handleDeletePost(sc); break;
                case 7:  handleAddComment(sc); break;
                case 8:  handleDeleteComment(sc); break;
                case 9:  handleSave(); break;
                case 11: System.out.println("프로그램을 종료합니다."); return;
                default: System.out.println("올바른 번호를 선택해주세요.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== 게시판 메뉴 ===");
        System.out.println("1. 사용자 등록");
        System.out.println("2. 게시글 작성");
        System.out.println("3. 게시글 목록 조회");
        System.out.println("4. 게시글 상세 조회");
        System.out.println("5. 게시글 수정");
        System.out.println("6. 게시글 삭제");
        System.out.println("7. 댓글 작성");
        System.out.println("8. 댓글 삭제");
        System.out.println("9. 저장");
        System.out.println("11. 종료");
        System.out.print("선택: ");
    }

    // 4.1 사용자 등록
    private static void handleAddUser(Scanner sc) {
        System.out.print("사용자 ID: ");
        String userId = sc.nextLine().trim();
        System.out.print("이름: ");
        String name = sc.nextLine().trim();

        if (findUserById(userId) != null) {
            System.out.println("이미 존재하는 사용자입니다");
            return;
        }
        users.add(new User(userId, name));
        System.out.println("사용자 등록 완료");
    }

    // 4.2 게시글 작성
    private static void handleCreatePost(Scanner sc) {
        System.out.print("작성자 ID: ");
        String authorId = sc.nextLine().trim();

        if (findUserById(authorId) == null) {
            System.out.println("사용자가 존재하지 않습니다");
            return;
        }

        System.out.print("제목: ");
        String title = sc.nextLine().trim();
        System.out.print("내용: ");
        String content = sc.nextLine().trim();

        posts.add(new Post(postIdCounter++, title, content, authorId));
        System.out.println("게시글 작성 완료");
    }

    // 4.3 게시글 목록 조회
    private static void handleViewPostList() {
        if (posts.isEmpty()) {
            System.out.println("출력할 게시글이 없습니다");
            return;
        }
        for (Post p : posts) {
            System.out.println("게시글ID: " + p.getPostId()
                    + ", 제목: " + p.getTitle()
                    + ", 작성자: " + p.getAuthorId());
        }
    }

    // 4.4 게시글 상세 조회
    private static void handleViewPost(Scanner sc) {
        System.out.print("게시글 ID: ");
        int postId;
        try { postId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("숫자를 입력해주세요."); return; }

        Post post = findPostById(postId);
        if (post == null) { System.out.println("게시글이 존재하지 않습니다"); return; }

        System.out.println("제목: " + post.getTitle());
        System.out.println("내용: " + post.getContent());
        System.out.println("작성자: " + post.getAuthorId());
        System.out.println("= 댓글 목록 =");
        ArrayList<Comment> comments = post.getComments();
        if (comments.isEmpty()) {
            System.out.println("댓글이 없습니다.");
        } else {
            for (int i = 0; i < comments.size(); i++) {
                Comment c = comments.get(i);
                System.out.println((i + 1) + ". " + c.getContent() + " (" + c.getAuthorId() + ")");
            }
        }
    }

    // 4.5 게시글 수정
    private static void handleEditPost(Scanner sc) {
        System.out.print("게시글 ID: ");
        int postId;
        try { postId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("숫자를 입력해주세요."); return; }

        Post post = findPostById(postId);
        if (post == null) { System.out.println("게시글이 존재하지 않습니다"); return; }

        System.out.print("수정할 제목: ");
        post.setTitle(sc.nextLine().trim());
        System.out.print("수정할 내용: ");
        post.setContent(sc.nextLine().trim());
        System.out.println("수정 완료");
    }

    // 4.6 게시글 삭제
    private static void handleDeletePost(Scanner sc) {
        System.out.print("게시글 ID: ");
        int postId;
        try { postId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("숫자를 입력해주세요."); return; }

        Post post = findPostById(postId);
        if (post == null) { System.out.println("게시글이 존재하지 않습니다"); return; }

        posts.remove(post); // 댓글도 함께 삭제됨 (Post 안에 포함)
        System.out.println("삭제 완료");
    }

    // 4.7 댓글 작성
    private static void handleAddComment(Scanner sc) {
        System.out.print("게시글 ID: ");
        int postId;
        try { postId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("숫자를 입력해주세요."); return; }

        System.out.print("작성자 ID: ");
        String authorId = sc.nextLine().trim();
        System.out.print("댓글 내용: ");
        String content = sc.nextLine().trim();

        Post post = findPostById(postId);
        if (post == null || findUserById(authorId) == null) {
            System.out.println("게시글 또는 사용자가 존재하지 않습니다");
            return;
        }

        post.addComment(new Comment(commentIdCounter++, postId, content, authorId));
        System.out.println("댓글 작성 완료");
    }

    // 4.8 댓글 삭제
    private static void handleDeleteComment(Scanner sc) {
        System.out.print("게시글 ID: ");
        int postId;
        try { postId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("숫자를 입력해주세요."); return; }

        System.out.print("댓글 ID: ");
        int commentId;
        try { commentId = Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("숫자를 입력해주세요."); return; }

        Post post = findPostById(postId);
        if (post == null) { System.out.println("게시글이 존재하지 않습니다"); return; }

        boolean exists = post.getComments().stream().anyMatch(c -> c.getCommentId() == commentId);
        if (!exists) { System.out.println("댓글이 존재하지 않습니다"); return; }

        post.removeComment(commentId);
        System.out.println("댓글 삭제 완료");
    }

    // 4.9 파일 저장
    private static void handleSave() {
        try {
            // users.txt
            BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt"));
            for (User u : users) bw.write(u.toFileString() + "\n");
            bw.close();

            // posts.txt
            bw = new BufferedWriter(new FileWriter("posts.txt"));
            for (Post p : posts) bw.write(p.toFileString() + "\n");
            bw.close();

            // comments.txt
            bw = new BufferedWriter(new FileWriter("comments.txt"));
            for (Post p : posts)
                for (Comment c : p.getComments()) bw.write(c.toFileString() + "\n");
            bw.close();

            System.out.println("저장 완료");
        } catch (IOException e) {
            System.out.println("저장 중 오류 발생: " + e.getMessage());
        }
    }

    // 4.10 파일 불러오기
    private static void handleLoad() {
        File uf = new File("users.txt");
        File pf = new File("posts.txt");
        File cf = new File("comments.txt");
        if (!uf.exists() || !pf.exists() || !cf.exists()) return;

        try {
            // users
            BufferedReader br = new BufferedReader(new FileReader(uf));
            String line;
            while ((line = br.readLine()) != null) {
                String[] t = line.split(",");
                if (t.length == 3 && t[0].equals("USER"))
                    users.add(new User(t[1], t[2]));
            }
            br.close();

            // posts
            br = new BufferedReader(new FileReader(pf));
            while ((line = br.readLine()) != null) {
                String[] t = line.split(",");
                if (t.length == 5 && t[0].equals("POST")) {
                    int id = Integer.parseInt(t[1]);
                    posts.add(new Post(id, t[2], t[3], t[4]));
                    if (id >= postIdCounter) postIdCounter = id + 1;
                }
            }
            br.close();

            // comments
            br = new BufferedReader(new FileReader(cf));
            while ((line = br.readLine()) != null) {
                String[] t = line.split(",");
                if (t.length == 5 && t[0].equals("COMMENT")) {
                    int cid = Integer.parseInt(t[1]);
                    int pid = Integer.parseInt(t[2]);
                    Post post = findPostById(pid);
                    if (post != null) post.addComment(new Comment(cid, pid, t[3], t[4]));
                    if (cid >= commentIdCounter) commentIdCounter = cid + 1;
                }
            }
            br.close();

        } catch (IOException e) {
            System.out.println("파일이 존재하지 않습니다");
        }
    }

    // 헬퍼 메서드
    private static User findUserById(String userId) {
        for (User u : users)
            if (u.getUserId().equals(userId)) return u;
        return null;
    }

    private static Post findPostById(int postId) {
        for (Post p : posts)
            if (p.getPostId() == postId) return p;
        return null;
    }
}