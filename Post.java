
public class Post {
    private int postID , likes;
    private String user;
    private String text;
    private String sentiment;
    // public postFunction initialize = new postFunction();
    
    public Post(int postID, String user, String text, String sentiment , int likes) {
        this.postID = postID;
        this.user = user;
        this.text = text;
        this.sentiment = sentiment;
        this.likes = likes;
    }
    
    
    public int getPostID() {
        return postID;
    }
    public String getUser() {
        return user;
    }

    public String getText() {
        return text;
    }
    public String getSentiment() {
        return sentiment;
    }
    
    public int getLikes() {
        return likes;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }
    public void setText(String text) {
        this.text = text;
    }
    
    public void setUser(String user) {
        this.user = user;
    }
    public void setPostID(int postID) {
        this.postID = postID;
    }

    


    @Override
    public String toString() {
        return "Post{" +
                "postID='" + postID + '\'' +
                ", user='" + user + '\'' +
                ", text='" + text + '\'' +
                ", sentiment='" + sentiment + '\'' +
                '}';
    }


    

}
