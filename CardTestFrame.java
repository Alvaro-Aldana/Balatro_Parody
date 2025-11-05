import javax.swing.*;
import java.awt.*;

public class CardTestFrame extends JFrame {
    Card card;

    public CardTestFrame() {
        card = new Card(7, "Club");  // Create a card (make sure Cards/Heart.png exists)
        setTitle("Card Draw Test");
        setSize(200, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Custom panel to draw card
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                card.drawMe(g, 10, 10);
            }
        };
        add(panel);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CardTestFrame().setVisible(true);
        });
    }
}
