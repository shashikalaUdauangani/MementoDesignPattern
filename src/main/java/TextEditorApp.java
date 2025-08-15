import java.util.Stack;

class State {
    private final String state;

    public State(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
}

class TextEditor_memento {
    private String content = "";

    public void type(String words) {
        this.content += words;
    }

    public String getContent() {
        return content;
    }

    public State Save() {
        return new State(content);
    }

    public void Restore(State state) {
        this.content = state.getState();
    }
}

class Taker {
    private final Stack<State> history = new Stack<>();

    public void Save(TextEditor_memento editor) {
        history.push(editor.Save());
    }

    public void Undo(TextEditor_memento editor) {
        if (!history.isEmpty()) {
            editor.Restore(history.pop());
        } else {
            System.out.println("No previous state to restore.");
        }
    }
}

public class TextEditorApp {
    public static void main(String[] args) {
        Taker taker = new Taker();
        TextEditor_memento editor = new TextEditor_memento();

        editor.type("Hello ");
        taker.Save(editor);

        editor.type("Java Institute! ");
        taker.Save(editor);

        editor.type("This is the final text.");
        System.out.println("Current Content: " + editor.getContent());

        taker.Undo(editor);
        System.out.println("After 1st Undo: " + editor.getContent());

        taker.Undo(editor);
        System.out.println("After 2nd Undo: " + editor.getContent());

        taker.Undo(editor);
    }
}