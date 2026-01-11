public class TraceB {
    public static void main(String[] args) {
        String sentence = "OOP,Java,Python:C++";
        String[] words = sentence.split("[,;:]");

        for (String word : words)
            System.out.println(word);
    }
}
