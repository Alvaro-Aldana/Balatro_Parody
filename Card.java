import java.awt.Graphics;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import javax.imageio.ImageIO;

public class Card implements Serializable, Comparable<Card> {
    int number;
    String suit;
    int hashCode;
    transient BufferedImage image;
    boolean selected;
    int x,y;
    String joker;
    String[] jokers;
    public Card(int number, String suit) {
        x=0;
        y=0;
        joker=null;
        
        this.number = number;
        this.suit = suit;
        selected = false;
        image = null;
        try {
            image = ImageIO.read(new File("Cards/"+suit+".png"));
        } catch (IOException e) {
            System.out.println(suit+" failed");
            e.printStackTrace();
        }

        

    }

    public Card(String joker) {
        jokers = new String[] {"Mult","Black&White","FaceCardDebuff"};
        if (joker.equals("random")) {
            joker = jokers[(int)(Math.random()*jokers.length)];
        }
        x=0;
        y=0;
        
        this.number = 0;
        this.suit = "";
        selected = false;
        image = null;
        // try {
        //     image = ImageIO.read(new File("cards/"+suit+"_"+number+".png"));
        // } catch (IOException e) {
        //     e.printStackTrace();
        // }

    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card other = (Card) obj;
        return this.number == other.number && this.suit.equals(other.suit);
    }
    public int hashCode() {
    int suitValue = switch (suit) {
        case "Heart" -> 0;
        case "Spade" -> 1;
        case "Club" -> 2;
        case "Diamond" -> 3;
        default -> 4; // invalid suit
    };
    return suitValue * 15 + number;
}
    @Override
    public int compareTo(Card other) {
        return Integer.compare(this.number, other.number);
    }
    public void select() {
        selected = true;
    }
    public void deselect() {
        selected = false;

    }
    public boolean selected() {
        return selected;
    }
    public int x() {
        return x;
    }
    public int y() {
        return y;
    }
    public String getSuit() {
        return suit;
    }
    public int getValue() {
        return number;
    }
    public String toString() {
        return getDisplayValue() + ", " + suit;
    }
    public void makeIMG() {
        try {
            image = ImageIO.read(new File("Cards/"+suit+".png"));
        } catch (IOException e) {
            System.out.println(suit+" failed");
            e.printStackTrace();
        }
    }

    private String getDisplayValue() {
        return switch (number) {
            case 11 -> "J";
            case 12 -> "Q";
            case 13 -> "K";
            case 14 -> "A";
            default -> String.valueOf(number);
        };
    }
    public void drawMe(Graphics g, int x, int y) {
        this.x=x;
        this.y=y;
        g.setColor(Color.BLACK);
        g.drawRect(x,y,75,105);
        
        g.drawString(toString(), x+5,y+10);
        if (image==null) makeIMG();
        if (image!=null) g.drawImage(image, x,y,75,105,null);
        g.drawString(getDisplayValue(), x+15,y+25);

        if (selected) {
            g.setColor(Color.RED);
            g.drawRect(x-5,y-5,75+10,105+10);
        }
    }
    // joker abilities
    // turn all spades into clubs for one player
    // debuff face cards (0 point card value)
    // multiplier streak for not playing face cards
    public MyHashMap<Integer,MyArrayList<Card>> joker_ability(MyHashMap<Integer,MyArrayList<Card>> winning_types) {
        


        return winning_types;
    }

    public String infoOnAbility() {
        return "Joker ability";
    }
}



