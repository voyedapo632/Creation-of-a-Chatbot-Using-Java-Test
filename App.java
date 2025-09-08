import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Intent> data = Arrays.asList(
            new Intent(
                "greeting", 
                Arrays.asList("Hey!", "Hi!", "Hello!"), 
                "", 
                Arrays.asList("Hey!", "Hi!", "Hello!"), 
                Arrays.asList(), 
                "defaultAction"
            ),

            new Intent(
                "personal", 
                Arrays.asList("How are you?", "How do you do?", "How is it going today?"), 
                "", 
                Arrays.asList("Just fine.", "Quite well.", "Good!"), 
                Arrays.asList(), 
                "defaultAction"
            )
        );

        Chatbot chatbot = new Chatbot(data);

        chatbot.run("How do you happen to be doing today???");
        
        List<Double> results = chatbot.getResults();
        Intent outIntent = new Intent();

        for (int i = 0; i < results.size(); i++) {
            if (results.get(i) == listMax(results)) {
                outIntent = data.get(i);
                break;
            }
        }

        System.out.println(outIntent.patterns.get(0));
    }

    private static Double listMax(List<Double> list) {
        for (Double num : list) {
            if (num > list.get(0)) {
                list.set(0, num);
            }
        }

        return list.get(0);
    }
}
