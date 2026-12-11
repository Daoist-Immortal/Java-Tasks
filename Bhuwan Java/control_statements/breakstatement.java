package control_statements;

public class breakstatement {
    public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            if (i == 43) {
                break;
            }
            System.out.println(i);
        }
    }
}
