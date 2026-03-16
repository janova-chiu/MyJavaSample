import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ArrowKeyTest extends JFrame {
    public ArrowKeyTest() {
        // 設定視窗
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel label = new JLabel("請按下上下左右鍵", JLabel.CENTER);
        add(label);

        // 添加鍵盤監聽器
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:    System.out.println("向上"); break;
                    case KeyEvent.VK_DOWN:  System.out.println("向下"); break;
                    case KeyEvent.VK_LEFT:  System.out.println("向左"); break;
                    case KeyEvent.VK_RIGHT: System.out.println("向右"); break;
                }
            }
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new ArrowKeyTest();
    }
}