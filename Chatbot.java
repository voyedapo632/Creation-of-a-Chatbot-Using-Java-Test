import java.util.ArrayList;
import java.util.List;

public class Chatbot {
    public List<Intent> data;
    private List<Double> results;

    public Chatbot(List<Intent> _data) {
        data = _data;
        results = new ArrayList<Double>();
    }

    public void run(String input) {
        String clearedInput = simplify(input);
        String[] splitInput = clearedInput.split(" ");

        results.clear();

        for (Intent intent : data) {
            Double score = 0.0;

            for (String pattern : intent.patterns) {
                String clearedPattern = simplify(pattern);
                String[] splitPattern = clearedPattern.split(" ");

                for (String word : splitPattern) {
                    for (String inputWord : splitInput) {
                        if (inputWord.startsWith(word)) {
                            score++;
                        }
                    }
                }
                
            }

            results.add(score);
        }
    }

    public List<Double> getResults() {
        return results;
    }

    public String simplify(String str) {
        String newStr = "";
        String pattern = "!@#$%^&*()-_=+[]{}|;:'";

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if (!pattern.contains(c + "")) {
                newStr += c;
            }
        }

        return newStr.toLowerCase();
    }
}
