package dut.automaton;

public class Main {
    public static void main(String[] args) {
        TestWordAutomaton automaton = new TestWordAutomaton();
        String[] examples = {"abcTESTabc", "abcTES", "TTEST", "hello"};

        for (String s : examples) {
            System.out.println("\"" + s + "\" -> " + automaton.run(s));
        }
    }
}
