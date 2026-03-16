import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener {

    private JButton[][] buttons = new JButton[3][3];
    private char currentPlayer = 'X';
    private JLabel statusLabel;

    public TicTacToe() {
        setTitle("Tic-Tac-Toe");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 顯示狀態
        statusLabel = new JLabel("玩家 X 的回合");
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(statusLabel, BorderLayout.NORTH);

        // 棋盤
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,3));
        Font buttonFont = new Font("Arial", Font.BOLD, 60);

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(buttonFont);
                buttons[i][j].addActionListener(this);
                panel.add(buttons[i][j]);
            }
        }

        add(panel, BorderLayout.CENTER);

        // 重新開始按鈕
        JButton restartButton = new JButton("重新開始");
        restartButton.addActionListener(e -> resetBoard());
        add(restartButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton)e.getSource();

        if(!btn.getText().equals("")) return; // 已有棋子就不動作

        btn.setText(String.valueOf(currentPlayer));

        if(checkWin()){
            JOptionPane.showMessageDialog(this, "玩家 " + currentPlayer + " 獲勝！");
            disableBoard();
        } else if(checkDraw()){
            JOptionPane.showMessageDialog(this, "平手！");
            disableBoard();
        } else {
            switchPlayer();
            statusLabel.setText("玩家 " + currentPlayer + " 的回合");
        }
    }

    private void switchPlayer(){
        currentPlayer = (currentPlayer=='X') ? 'O' : 'X';
    }

    private boolean checkWin(){
        // 檢查行列
        for(int i=0;i<3;i++){
            if(buttons[i][0].getText().equals(""+currentPlayer) &&
               buttons[i][1].getText().equals(""+currentPlayer) &&
               buttons[i][2].getText().equals(""+currentPlayer)) return true;
            if(buttons[0][i].getText().equals(""+currentPlayer) &&
               buttons[1][i].getText().equals(""+currentPlayer) &&
               buttons[2][i].getText().equals(""+currentPlayer)) return true;
        }
        // 檢查對角線
        if(buttons[0][0].getText().equals(""+currentPlayer) &&
           buttons[1][1].getText().equals(""+currentPlayer) &&
           buttons[2][2].getText().equals(""+currentPlayer)) return true;
        if(buttons[0][2].getText().equals(""+currentPlayer) &&
           buttons[1][1].getText().equals(""+currentPlayer) &&
           buttons[2][0].getText().equals(""+currentPlayer)) return true;

        return false;
    }

    private boolean checkDraw(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(buttons[i][j].getText().equals("")) return false;
            }
        }
        return true;
    }

    private void disableBoard(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                buttons[i][j].setEnabled(false);
            }
        }
    }

    private void resetBoard(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(true);
            }
        }
        currentPlayer='X';
        statusLabel.setText("玩家 X 的回合");
    }

    public static void main(String[] args){
        new TicTacToe();
    }
}
