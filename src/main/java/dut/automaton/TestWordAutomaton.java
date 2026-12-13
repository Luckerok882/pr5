package dut.automaton;

// скінченний автомат, який шукає в рядку слово "TEST"
public class TestWordAutomaton {

    public State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Рядок не може бути null");
        }
        State state = State.S;
        for (char c : input.toCharArray()) {
            state = nextState(state, c);
        }
        return state;
    }

    public State nextState(State state, char c) {
        return switch (state) {
            case S -> c == 'T' ? State.ONE : State.S;
            // фікс: якщо замість очікуваної літери прийшла 'T', вона може бути початком нового "TEST",
            // тому йдемо в стан 1, а не в S (за схемою тут був перехід в S, і "TTEST" не знаходився)
            case ONE -> switch (c) {
                case 'E' -> State.TWO;
                case 'T' -> State.ONE;
                default -> State.S;
            };
            case TWO -> switch (c) {
                case 'S' -> State.THREE;
                case 'T' -> State.ONE;
                default -> State.S;
            };
            // в стані 3 'T' і так веде в F, тому тут змінювати нічого не треба
            case THREE -> c == 'T' ? State.F : State.S;
            case F -> State.F;
        };
    }
}
