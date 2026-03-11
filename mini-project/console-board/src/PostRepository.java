public class PostRepository {
    private final Post[] posts = new Post[100];
    private int count = 0;
    private int nextId = 1;

    public Post save(String title, String content) {
        Post post = new Post(nextId++, title, content);
        posts[count++] = post;
        return post;
    }

    public Post[] findAll() {
        return posts;
    }

    public int getCount() {
        return count;
    }
}
