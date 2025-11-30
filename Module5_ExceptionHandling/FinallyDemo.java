public class FinallyDemo {
    public static void main(String[] args) {
        try {
            int x = 10 / 0;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            System.out.println("Finally block executed.");
        }
    }