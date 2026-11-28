public class Main {
    public static void main(String[] args) {
        Stack s = new Stack();

        s.push(10);
        s.push(20);
        s.push(30);

        s.display();
        System.out.println(s.peek());
        System.out.println(s.pop() + " removed");

        s.display();
        System.out.println(s.size());
        System.out.println(s.isEmpty());

        System.out.println(s.pop() + " removed");
        System.out.println(s.pop() + " removed");

        System.out.println(s.isEmpty());
        s.pop();
    }
}
