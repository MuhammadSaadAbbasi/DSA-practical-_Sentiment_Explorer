import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         postFunction manager = new postFunction();
         manager.loadData();

        while (true) {
            System.out.println("\n===== Social Media Sentiment Explorer =====");
            System.out.println("1. View Post by ID");
            System.out.println("2. Show Recently Viewed Posts");
            System.out.println("3. Show Sentiment Counts");
            System.out.println("4. Show Flagged Posts (Negative)");
            System.out.println("5. Show All Posts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Post ID: ");
                        int id = sc.nextInt();
                        sc.nextLine(); // consume newline
                        Post p = manager.getPostByID(id);
                        manager.display(p);
                        break;

                    case 2:
                        manager.viewRecPosts();
                        break;

                    case 3:
                        manager.showSentimentCounts();
                        break;

                    case 4:
                        manager.viewFlaggedPosts();
                        break;
                     
                    case 5:
                       manager.displayPostsByLikes(true);
                        return;
    

                    case 6:
                        System.out.println("Exiting program...");
                        sc.close();
                        return;

                        

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
