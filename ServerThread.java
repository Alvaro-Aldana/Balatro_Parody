import java.net.*;
import java.io.*;


public class ServerThread implements Runnable{	
	private Socket socket;
    ObjectOutputStream out; 
	ObjectInputStream in;
    String name;
    int joinCode;
    Game game;
    MyArrayList<Card> hand, playedCards;
    Manager m;
    boolean ready;
    int victories;
    MyArrayList<Card> jokers;
    int score;


    
    
	public ServerThread(Socket socket, Manager m, String name){
        this.m = m;
        this.name=name;
        victories =0;
        joinCode=0;
        score = 0;
        playedCards = new MyArrayList<Card>();
        name= "temp";
        hand = new MyArrayList<Card>();
        jokers = new MyArrayList<Card>();
		try {

			out = new ObjectOutputStream(socket.getOutputStream());
			in = new ObjectInputStream(socket.getInputStream());

            out.writeObject(name);



		} catch(IOException ex) {
			System.out.println("Error listening for a connection");
			System.out.println(ex.getMessage());
		}


	}
    public int getScore() {
        return score;
    }
    public MyArrayList<Card> getPlayedCards() {
        return playedCards;
    }
    public boolean ready() {
        return ready;
    }
    public String getName() {
        return name;
    }
    public void add_VictoryPoint() {
        victories++;
    }
    public int get_victories() {
        return victories;
    }
    public void joinGame(int join_code) {
        m.joinGame(this,join_code);
    }
    public void joinGame(Game game) {
        this.game = game;
    }
    public void hand(MyArrayList<Card> hand) {
        this.hand = hand;
        send(hand);
    }
    public MyArrayList<Card> get_hand() {
        return hand;
    }
    public void steal(MyArrayList<Card> discards) {
        for (Card each : discards) {
            hand.remove(each);
        }

        MyArrayList<Card> drawn_cards =game.steal(discards.size());
        // for (Card each : drawn_cards) {
        //     hand.add(each);
        // }
        for (Card each : drawn_cards) {
            hand.add(each);
        }
        send(drawn_cards);
    }
    public void send(String msg) {
        try{
                out.reset();
                out.writeObject(msg);
            }catch(IOException exc){}
    }
    public void turn(boolean turn) {
        try{
                out.reset();
                out.writeObject(turn);
            }catch(IOException exc){}
    }
    public void send(MyArrayList<Card> hand) {
            try{
                out.reset();
                out.writeObject(hand);
            }catch(IOException exc){}
    }
    public void sendGames() {
        String temp ="";
        for (int each : m.serverList().keySet()) {
            temp=temp+each+": "+m.serverList().get(each)+"\n";
        }   
        try{
                out.reset();
                out.writeObject(temp);
            }catch(IOException exc){
                System.out.println("failed");
            }
    }
    public void sendInfo() {
        String temp =m.serverList().get(joinCode).info();
        try{
                out.reset();
                out.writeObject(temp);
            }catch(IOException exc){
                System.out.println("failed");
            }
    }
    public void sendScoreboard(MyHashMap<String, MyPair<Integer,MyArrayList<Card>>> scoreboard) {
        try{
                out.reset();
                out.writeObject(scoreboard);
            }catch(IOException exc){
                System.out.println("failed");
            }
    }
	public void run(){
        
		System.out.println(Thread.currentThread().getName() + ": connection opened.");

        
        try {
            name = (String) in.readObject();
            sendGames();
            while(true) {
                Object temp = in.readObject();
                
                if (temp instanceof String) {
                    String temp2 = (String) temp;
                    if (game==null) { // find info on game
                        joinCode = Integer.parseInt(temp2);
                        sendInfo();
                    }
                    else { // message center
                        game.broadcast(temp2);
                    }
                }
                if (temp instanceof Boolean) {
                    if (game==null) { // joining game
                        joinGame(joinCode);
                    }
                    else { //ready up
                        ready=true;
                        if (game.ready()) {
                            Thread thread = new Thread(game);
                            thread.start();   
                        }
                    }
                }
                // playing game
                if (temp instanceof MyArrayList) {
                    MyArrayList<Card> temp2 = (MyArrayList<Card>) temp;
                    // if round is 3/3 then these are the chosen playing cards
                    // other wise they are discards
                    steal(temp2);                    
                }
                
                
                
            }
        }catch(ClassNotFoundException e) {
            System.err.println("Class does not exist" + e);
            System.exit(1);
            }
            catch(IOException e) {
            }

	}
    public void addJoker(Card add) {
        jokers.add(add);
    }
    public MyArrayList<Card> jokers() {
        return jokers;
    }
    public int jokers(MyHashMap<Integer,MyArrayList<Card>> winning_types) {

        int mult = 1;
        int count = 0;
        for (Card each : jokers) {
            winning_types = each.joker_ability(winning_types);
        }
        for (int each : winning_types.keySet()) {
            count+=sum(winning_types.get(each))+each;
            addCards(playedCards,winning_types.get(each), false);

        }
        score = count;
        return count;
        // issue with all the played card because there are duplicate cards at times

    }

    public int sum(MyArrayList<Card> cards) {
        int n=0;
        for (Card each : cards) {
            n+=each.getValue();
        }
        return n;
    }

    public void addCards(MyArrayList<Card> toAddTo, MyArrayList<Card> toAddFrom, boolean tf) {
        for (Card each : toAddFrom) {
            boolean checkifthere = false;
            for (Card each2 : toAddTo) {
                if (each.equals(each2)) {
                    checkifthere = true;
                }
            }
            if (!checkifthere) {
                toAddTo.add(each);
            }
        }
    }

    public int calculate_points() {
        int n = hand.size();
        MyHashMap<Integer, MyArrayList<Card>> winning_types = new MyHashMap<Integer, MyArrayList<Card>>();

        // Sort hand by value (bubble sort)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (hand.get(j).getValue() > hand.get(j + 1).getValue()) {
                    Card temp = hand.get(j);
                    hand.set(j, hand.get(j + 1));
                    hand.set(j + 1, temp);
                }
            }
        }

        MyArrayList<Card> flushCards = new MyArrayList<Card>();
        MyArrayList<Card> straightCards = new MyArrayList<Card>();
        boolean flush = false;
        boolean straight = false;
        String suit = hand.get(0).getSuit();
        for (int i = 1; i < n; i++) {
            if (hand.get(i).getSuit().equals(suit) && flushCards.size()<5) {
                flushCards.add(hand.get(i));
            }
            if (hand.get(i).getValue() == hand.get(i - 1).getValue() + 1 && straightCards.size()<5) {
                straightCards.add(hand.get(i)); 
            }
        }
        if (flushCards.size()==5) {
            flush = true;
            winning_types.put(115,flushCards);
        }
        if (straightCards.size()==5) {
            straight = true;
            winning_types.put(90,straightCards);
        }


        // organize all cards into a hasmap with the key being the number and the value being the amount of each of that card number
        MyHashMap<Integer,MyArrayList<Card>> counts = new MyHashMap<Integer,MyArrayList<Card>>();
        for (int i = 0; i < n; i++) {
            int val = hand.get(i).getValue();
            MyArrayList<Card> count = counts.get(val);
            if (count == null) count = new MyArrayList<Card>();
            count.add(hand.get(i));
            counts.put(val,count);
        }


        
        for (int val : counts.keySet()) {
            MyArrayList<Card> count = counts.get(val); // cards of that card value
            if (count.size() == 4) {
                winning_types.put(165,count);
            } else if (count.size() == 3) {
                winning_types.put(65,count);
            } else if (count.size() == 2) {
                winning_types.put(15,count);
            }
        }
        if (winning_types.size()==0) {
            MyArrayList<Card> tempList = new MyArrayList<Card>();
            tempList.add(hand.get(hand.size()-1));
            winning_types.put(0, tempList);
        }
        return jokers(winning_types);
    }

}