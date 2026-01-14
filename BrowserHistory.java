import java.util.Stack;

public class BrowserHistory {
    public static void main(String[] args) {
        Stack<String> history = new Stack<>();
        history.push("google.com");
        history.push("github.com");

        System.out.println(history.pop());
    }
}
