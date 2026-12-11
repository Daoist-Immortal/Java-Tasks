public class task11 {
    public static void main(String[] args) {
        int age = 20;
        boolean citizen = true;

        String result = (age >= 18 && citizen) ? "Eligible to vote" : "Not eligible to vote";

        System.out.println(result);
    }
}
