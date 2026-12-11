import javax.swing.JFrame;

class A extends JFrame {

    A() {
        setVisible(true);
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}

public class AA {

        public static void main(String[] args) {

        new A();
        System.out.println("Hello, World!");
    }
}