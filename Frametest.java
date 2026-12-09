
import javax.swing.*;


public class Frametest
{
    public static void main(String A[])
    {
        SimpleFrame frame = new SimpleFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.show();

    }
}

class SimpleFrame extends JFrame
{
    public SimpleFrame()  // constructor
    {
        setSize(WIDTH, HEIGHT);
    }

    public static final int WIDTH = 300;
    public static final int HEIGHT = 200;
}