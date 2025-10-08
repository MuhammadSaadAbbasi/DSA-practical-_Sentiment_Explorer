import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import java.util.ArrayList;
import java.util.Comparator; 
import java.util.stream.Collectors;


public class postFunction {
    //HAsh map stores all Post that we can get by id(key)
    //flagged is a queue of post type having negative post stored
    //recentlyViewed is a stack of post type having recently viewed post stored



    HashMap<Integer,Post> map = new HashMap<>();
    Stack<Post> recentlyViewed = new Stack<>();//recently viewed
    Queue<Post> flagged = new LinkedList<>();
    int negCount=0;
    int posCount=0; 
    int nueCount=0;
    postFunction(){
        loadData();
    }

    String line = "";

    //function to get Pst data from file

   private void fetchData(){
        // Code to fetch data from a database or an API
        // try and carch was used bcz it is necessary to use when we are handling while other wise 
        //it wont run

        try (BufferedReader br = new BufferedReader(new FileReader("sentimentdataset.csv"))) {
            
            br.readLine();

            //skips first row

            String line;

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                //, splits row in excel
           int id = Integer.parseInt(values[0].trim()); // Unnamed: 0
            String text = values[2].trim();
            String sentiment = values[3].trim();
            String user = values[5].trim(); // User
            double likes = Double.parseDouble(values[8].trim()); // Likes

                Post post = new Post(id, user, text, sentiment, (int)likes);
                
                if(sentiment.equalsIgnoreCase("positive")){
                    posCount++;
                } 
                else if(sentiment.equalsIgnoreCase("negative")){
                    flagged.add(post);
                    //stores negative post
                    negCount++;
                }
                else{
                    nueCount++;
                }

                map.put(id, post);
                //stores all post

                System.out.println("Loaded Post: " + id + " → " + post);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void loadData(){
        fetchData();
        //It will reload data
    }
    Post getPostByID(int i){
        if(map.isEmpty())throw new IllegalArgumentException("No post on record");
        Post view = map.get(i);
        if(view==null){
        throw new NullPointerException("Wrong ID Input Try again");
        }
        recentlyViewed.push(view);
        return view;
        
    }

    void viewRecPosts(){
        
        for(Post p : recentlyViewed){
            display(p) ;
        }
        
    }
    void viewFlaggedPosts() {
    for(Post p : flagged) {
     display(p) ;  
    }
    }
    public void showSentimentCounts() {
    System.out.println("Negative Post Number" + negCount);
    System.out.println("Positive Post Number" + posCount);
    System.out.println("Nuetral Post Number" + nueCount);
    }

     
public void displayPostsByLikes(boolean ascending) {
    if (map.isEmpty()) {
        System.out.println("No posts to display.");
        return;
    }

    // ✅ Step 1: Extract all Post objects from HashMap
    List<Post> posts = new ArrayList<>(map.values());

    // ✅ Step 2: Sort the posts by likes
    if (ascending) {
        posts.sort(Comparator.comparingInt(Post::getLikes)); // ascending
    } else {
        posts.sort(Comparator.comparingInt(Post::getLikes).reversed()); // descending
    }

    // ✅ Step 3: Display sorted posts
    System.out.println("\n=== Posts Sorted by Likes (" + (ascending ? "Ascending" : "Descending") + ") ===");
    for (Post post : posts) {
        display(post);
    }
}    void display(Post p){
            System.out.println("**************************************************");
            System.out.println("POSTED BY : " + p.getUser());
            System.out.println("**************************************************");
            
            System.out.println("\" "+p.getText()+" \"");
            System.out.println("Likes : " + p.getLikes());
            System.out.println("Sentiment : " + p.getSentiment());
            
        
    }


}
