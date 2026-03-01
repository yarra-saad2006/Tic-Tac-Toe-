import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class TicTacToe {
    int board_width=600;
    int board_height=650;
    JFrame frame = new JFrame("Tic Tac Toe");
    JLabel text_label = new JLabel();
    JPanel text_panel = new JPanel();
    JPanel board_panel = new JPanel();
    JButton[][] board=new JButton[3][3];
    String player_x ="X";
    String player_o="O";
    String current_player=player_x;
    boolean game_over = false;
    int turns=0;

    //constructor
    TicTacToe(){
        frame.setVisible(true);
        frame.setSize(board_width,board_height);
        frame.setLocationRelativeTo(null); //center of screen
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //terminate the program
        frame.setLayout(new BorderLayout());

        text_label.setBackground(Color.PINK);
        text_label.setForeground(Color.white);
        text_label.setFont(new Font("Arial",Font.BOLD,50));
        text_label.setHorizontalAlignment(JLabel.CENTER);
        text_label.setText("Tic Tac Toe");
        text_label.setOpaque(true);

        text_panel.setLayout(new BorderLayout());
        text_panel.add(text_label);
        frame.add(text_panel,BorderLayout.NORTH);

        board_panel.setLayout(new GridLayout(3,3));
        board_panel.setBackground(Color.PINK);
        frame.add(board_panel);

        for(int r=0;r<3;r++){
            for(int c=0;c<3;c++)
            {
                JButton button = new JButton();
                board[r][c]=button;
                board_panel.add(button);

                button.setBackground(Color.PINK);
                button.setForeground(Color.white);
                button.setFont(new Font("Arial",Font.BOLD,120));
                button.setFocusable(false);
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if(game_over) return;
                        JButton button =(JButton) e.getSource();
                        if(button.getText()=="")
                        {
                            button.setText(current_player);
                            turns++;
                            check_winner();
                            if(!game_over)
                            {
                                current_player = current_player==player_x ? player_o : player_x;
                                text_label.setText(current_player+" turn");
                            }

                        }


                    }
                });
            }
        }

    }
void check_winner() {
    //horizontal
    for (int r = 0; r < 3; r++) {
        if (board[r][0].getText() == "") continue;
        if (board[r][0].getText() == board[r][1].getText() && board[r][1].getText() == board[r][2].getText()) {
            for (int i = 0; i < 3; i++) {
                if_winner(board[r][i]);
            }
            game_over = true;
            return;
        }
    }
    //vertical
    for (int c = 0; c < 3; c++) {
        if (board[0][c].getText() == "") continue;
        if (board[0][c].getText() == board[1][c].getText() && board[1][c].getText() == board[2][c].getText()) {
            for (int i = 0; i < 3; i++) {
                if_winner(board[i][c]);
            }
            game_over = true;
            return;
        }
    }
    //diagonal
    if (board[0][0].getText() == board[1][1].getText() && board[1][1].getText() == board[2][2].getText() && board[0][0].getText() != "") {
        for (int i = 0; i < 3; i++) {
            if_winner(board[i][i]);
        }
        game_over = true;
        return;
    }
    // anti diagonal
    if (board[0][2].getText() == board[1][1].getText() && board[1][1].getText() == board[2][0].getText() && board[0][2].getText() != "") {
        if_winner(board[0][2]);
        if_winner(board[1][1]);
        if_winner(board[2][0]);
        game_over = true;
        return;
    }
    if(turns==9)
    {
        for(int r=0;r<3;r++)
        {
            for(int c=0;c<3;c++)
            {
                game_is_over(board[r][c]);
            }
        }
        game_over=true;
    }

}
void if_winner(JButton button)
{
    button.setForeground(Color.GRAY);
    button.setBackground(Color.pink);
    text_label.setText(current_player + " is win !");
}
void game_is_over(JButton button)
{
    button.setForeground(Color.yellow);
    button.setBackground(Color.pink);
    text_label.setText("Draw !");
}
}
