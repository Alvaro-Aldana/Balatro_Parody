import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import javax.sound.sampled.*;

public class ClientScreen extends JPanel implements ActionListener, MouseListener {
    private String logs;
    JTextArea logs_TA, games_TA, gameInfo_TA;
    private JTextField textInput, nameInput, serverSearch;
    JButton joinB, startB, readyUpB, discardB;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    String name, joinCode;
    MyArrayList<Card> hand;
    MyHashMap<String, MyPair<Integer, MyArrayList<Card>>> scoreboard;
    boolean scoreboardTF;
    private Image gifImage;

    public ClientScreen() {
        logs = "";
        joinCode = "";
        name = "temp";
        scoreboardTF = false;
        gifImage = new ImageIcon("balatro_bg.gif").getImage();
        hand = new MyArrayList<>();
        scoreboard = new MyHashMap<>();

        this.setLayout(null);
        this.setFocusable(true);
        addMouseListener(this);

        nameInput = new JTextField();
        nameInput.setBounds(300, 450, 200, 30);
        this.add(nameInput);
        nameInput.addActionListener(this);

        startB = new JButton("Start Game");
        startB.setBounds(300, 400, 125, 30);
        this.add(startB);
        startB.setVisible(false);
        startB.addActionListener(this);

        games_TA = new JTextArea();
        this.add(games_TA);
        games_TA.setBounds(400, 50, 300, 600);
        games_TA.setVisible(false);
        games_TA.setEditable(false);

        gameInfo_TA = new JTextArea();
        this.add(gameInfo_TA);
        gameInfo_TA.setBounds(50, 200, 300, 400);
        gameInfo_TA.setVisible(false);
        gameInfo_TA.setEditable(false);

        serverSearch = new JTextField();
        serverSearch.setBounds(200, 120, 125, 30);
        this.add(serverSearch);
        serverSearch.setVisible(false);
        serverSearch.addActionListener(this);

        joinB = new JButton("Join Server");
        joinB.setBounds(200, 160, 125, 30);
        this.add(joinB);
        joinB.setVisible(false);
        joinB.addActionListener(this);

        textInput = new JTextField();
        textInput.setBounds(800, 670, 300, 30);
        this.add(textInput);
        textInput.setVisible(false);
        textInput.addActionListener(this);

        logs_TA = new JTextArea();
        this.add(logs_TA);
        logs_TA.setBounds(800, 0, 300, 670);
        logs_TA.setVisible(false);
        logs_TA.setEditable(false);

        readyUpB = new JButton("Ready Up");
        readyUpB.setBounds(650, 670, 125, 30);
        this.add(readyUpB);
        readyUpB.setVisible(false);
        readyUpB.addActionListener(this);

        discardB = new JButton("discard");
        discardB.setBounds(600, 650, 125, 30);
        this.add(discardB);
        discardB.setVisible(false);
        discardB.addActionListener(this);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.drawImage(gifImage, 0, 0, 1500, 700, this);

        if (nameInput.isVisible()) {
            g.drawString("Enter your name: ", 300, 400);
        } else if (startB.isVisible()) {
            g.drawString("Balatro: Multiplayer Parody", 300, 150);
        } else if (games_TA.isVisible()) {
            g.drawString("search for Game room using join code", 50, 120);
            g.drawString("Join Code: players/player count     rounds to win", 400, 25);
        } else {
            if (readyUpB.isVisible()) {
                g.drawString("Instructions", 20, 60);
                g.drawString("5-Hand Poker Showdown", 50, 100);
                g.drawString("Win rounds to reach the score limit!", 50, 130);
                g.drawString("On your turn, you may discard up to 5 cards.", 50, 160);
                g.drawString("Earn points from poker tricks AND card values.", 50, 190);
                g.drawString("Examples: a Flush, a Straight, or Two Pair.", 50, 220);
                g.drawString("After each round, a random joker is added to the game.", 50, 250);
                g.drawString("Jokers modify point rules without the winner knowing.", 50, 280);
                g.drawString("Example Jokers:", 50, 310);
                g.drawString("- Face cards give 0 points", 70, 340);
                g.drawString("- Straights are worth double", 70, 370);
                g.drawString("- Diamonds give double card points", 70, 400);
                g.drawString("Adapt, strategize, and outscore your opponent!", 50, 450);
            } else {
                if (scoreboardTF) {
                    int tempCount1 = 1;
                    for (String name2 : scoreboard.keySet()) {
                        int tempCount2 = 1;
                        g.drawString(name2 + ", score: " + scoreboard.get(name2).getKey(), 50, tempCount1 * 200);
                        for (Card each : scoreboard.get(name2).getValue()) {
                            each.drawMe(g, 100 * tempCount2 + 100, tempCount1 * 200);
                            tempCount2++;
                        }
                        tempCount1++;
                    }
                }
                int tempCount = 1;
                for (Card each : hand) {
                    each.drawMe(g, 100 * tempCount, 525);
                    tempCount++;
                }
                g.setColor(Color.WHITE);
                g.drawString("TRICKS & POINT VALUES", 1150, 100);
                g.drawString("High Card .............. 0 pts", 1150, 140);
                g.drawString("One Pair ............... 15 pts", 1150, 170);
                g.drawString("Two Pair ............... 40 pts", 1150, 200);
                g.drawString("Three of a Kind ........ 65 pts", 1150, 230);
                g.drawString("Straight ............... 90 pts", 1150, 260);
                g.drawString("Flush .................. 115 pts", 1150, 290);
                g.drawString("Full House ............. 140 pts", 1150, 320);
                g.drawString("Four of a Kind ......... 165 pts", 1150, 350);
                g.drawString("Straight Flush ......... 190 pts", 1150, 380);
                g.drawString("Royal Flush ............ 215 pts", 1150, 410);
                g.drawString("Card Value Bonus: Add total of all card ranks.", 1150, 460);
                g.drawString("Jokers may secretly alter how these work!", 1150, 490);
            }
        }
        g.drawString(name, 10, 15);
    }

    public Dimension getPreferredSize() {
        return new Dimension(1500, 700);
    }

    public void send(String msg) {}

    public void send(MyArrayList<Card> card) {}

    private void playSound(String fileName) {
        try {
            AudioInputStream audioInput = AudioSystem.getAudioInputStream(new File(fileName));
            Clip clip = AudioSystem.getClip();
            clip.open(audioInput);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mouseClicked(MouseEvent e) {
        for (Card each : hand) {
            if (e.getX() > each.x() && e.getX() < each.x() + 75 &&
                e.getY() > each.y() && e.getY() < each.y() + 105) {
                if (each.selected()) {
                    each.deselect();
                } else {
                    each.select();
                }
                playSound("click.wav");
            }
        }
        repaint();
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nameInput) {
            name = nameInput.getText();
            try {
                out.reset();
                out.writeObject(name);
                nameInput.setVisible(false);
                startB.setVisible(true);
            } catch (IOException exc) {}
        }

        if (e.getSource() == startB) {
            startB.setVisible(false);
            games_TA.setVisible(true);
            serverSearch.setVisible(true);
            gameInfo_TA.setVisible(true);
        }

        if (e.getSource() == serverSearch) {
            try {
                out.reset();
                out.writeObject(serverSearch.getText());
            } catch (IOException exc) {}
        }

        if (e.getSource() == joinB) {
            try {
                out.reset();
                out.writeObject(true);
                joinCode = serverSearch.getText();
                games_TA.setVisible(false);
                serverSearch.setVisible(false);
                gameInfo_TA.setVisible(false);
                joinB.setVisible(false);
                textInput.setVisible(true);
                logs_TA.setVisible(true);
                readyUpB.setVisible(true);
            } catch (IOException exc) {}
        }

        if (e.getSource() == textInput) {
            try {
                out.reset();
                out.writeObject(name + ": " + textInput.getText());
            } catch (IOException exc) {}
            textInput.setText("");
        }

        if (e.getSource() == readyUpB) {
            try {
                out.reset();
                out.writeObject(true);
                readyUpB.setVisible(false);
            } catch (IOException exc) {}
        }

        if (e.getSource() == discardB) {
            try {
                MyArrayList<Card> discards = new MyArrayList<>();
                for (Card each : hand) {
                    if (each.selected()) {
                        discards.add(each);
                    }
                }
                for (Card each : discards) {
                    hand.remove(each);
                }
                out.reset();
                out.writeObject(discards);
                discardB.setVisible(false);
                playSound("discard.wav");
            } catch (IOException exc) {}
        }

        repaint();
    }

    public void connect() throws IOException {
        String hostName = "10.210.15.144";
        int portNumber = 1024;
        Socket socket = new Socket(hostName, portNumber);
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());

        try {
            name = (String) in.readObject();
            repaint();

            while (true) {
                Object temp = in.readObject();
                if (temp instanceof String) {
                    if (joinCode.equals("")) {
                        if (serverSearch.getText().equals("")) {
                            games_TA.setText((String) temp);
                        } else {
                            gameInfo_TA.setText((String) temp);
                            joinB.setVisible(true);
                        }
                    } else {
                        logs_TA.append((String) temp + "\n");
                    }
                } else if (temp instanceof Boolean) {
                    discardB.setVisible((boolean) temp);
                } else if (temp instanceof MyArrayList) {
                    MyArrayList<Card> temp_hand = (MyArrayList<Card>) temp;
                    scoreboardTF = false;
                    for (Card each : temp_hand) {
                        hand.add(each);
                    }
                } else if (temp instanceof MyHashMap) {
                    scoreboard = (MyHashMap<String, MyPair<Integer, MyArrayList<Card>>>) temp;
                    hand = new MyArrayList<>();
                    scoreboardTF = true;
                } else {
                    System.out.println("not receiving correct object type");
                }

                repaint();
            }
        } catch (ClassNotFoundException | IOException e) {
            System.err.println("Error: " + e);
            System.exit(1);
        }
    }
}



/* sorry for not finishing all the requirements i've been really busy with things lately and I haven't beeen able to put 
the hours I wanted to into this project. its 3:15 am right now and I know if I try to work more I'm only going to 
go backwards

 */