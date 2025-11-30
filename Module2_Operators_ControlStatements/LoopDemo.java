public class LoopDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) System.out.println(i);

        int j = 1;
        while (j <= 3) System.out.println(j++);

        int k = 1;
        do { System.out.println(k++); } while (k <= 3);

        String[] arr = {"A", "B", "C"};
        for (String s : arr) System.out.println(s);
    }
}