class OverloadExample {
    void display() { System.out.println("No parameters"); }
    void display(int a) { System.out.println(a); }
    void display(String s) { System.out.println(s); }

    public static void main(String[] args) {
        OverloadExample o = new OverloadExample();
        o.display();
        o.display(10);
        o.display("Hello");
    }
}