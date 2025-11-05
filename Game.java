
public class Game implements Runnable{
    private MyArrayList<ServerThread> players;
    private MyArrayList<String> logs;
    private MyArrayList<Card> deck, discards;
    private int roundCount;
    private int stage;
    private boolean actionInProgress,joker_waiting;
    private MyHashMap<Integer,MyArrayList<Card>> hands;


    private int playerCount, roundsToWin;
    String gameMode;


    public Game(int playerCount, int roundsToWin, String gameMode) {
        players = new MyArrayList<ServerThread>();
        //player_Hands = new 
        logs = new MyArrayList<String>();
        deck = new MyArrayList<Card>();
        discards = new MyArrayList<Card>();
        hands = new MyHashMap<Integer,MyArrayList<Card>>();

        // adds all the base cards to the deck
        shuffle_All();

        // stage is the amount of times to discard in a round
        stage = 0;
        // rounds played
        roundCount = 0;
        actionInProgress = true;
        this.playerCount=playerCount;
        this.roundsToWin=roundsToWin;
        this.gameMode=gameMode;


    }
    // server selection
    public String info() {
        String temp ="players:\n";
        for (ServerThread each: players) {
            temp = temp+ each.getName() +"\n";
        }
        temp = temp+ "\nRounds to Win: "+roundsToWin+"\n";
        temp = temp+ "game mode: "+gameMode+"\n";
        temp = temp+ "max players: "+playerCount+"\n";
        return temp;
    }
    public String toString() {
        return ""+players.size()+"/"+playerCount+"\t"+roundsToWin+"; "+gameMode;
    }
    public void add(ServerThread s) {
        if (players.size()<playerCount) {
            players.add(s);
        }
    }
    // chat
    public void broadcast(String msg){
        for(ServerThread each : players){
            each.send(msg);
        }
    }
    public void broadcast(String msg, ServerThread winner){
        for(ServerThread each : players){
            if (!each.equals(winner)) each.send(msg);
        }
    }



    // game mechanics
    public int getStage() {
        return stage;
    }
    public int getRound() {
        return roundCount;
    }
    public boolean ready() {
        int count = 0;
        if (players.size()==playerCount) {
            for(ServerThread each : players){
                if (each.ready()==true) {
                    count++;
                }  
            }
            broadcast("Server: "+count+"/"+playerCount+" players have readied up");
            if (count==playerCount) {
                return true;
            }
            else {
                return false;
            }
        }
        else {
            broadcast("Server: not enough players to start the game");
            return false;
        }
     
    }
    public void run() {
        broadcast("Server: starting round "+(roundCount+1));
        shuffle_All();
        deal();
        // 3 is the number of stages
        for (stage=1; stage<=3; stage++) {
            //broadcast("Server: starting stage "+stage);
            for(ServerThread each : players){
                actionInProgress = true;
                each.turn(true); 
                //broadcast("Server: it is "+each.getName()+"'s turn");
                while (actionInProgress) {
                    try {
                        Thread.sleep(3000); // Pause for 3 second
                    } catch (InterruptedException e) {}
                }
                each.turn(false);
                //broadcast("Server: "+each.getName()+"'s turn has ended");
            }  
        }
        broadcast("Server: round "+roundCount+" has ended");
        int maxPoints=0;
        ServerThread winner= null;
        MyHashMap<String, MyPair<Integer,MyArrayList<Card>>> playerHands = new MyHashMap<String, MyPair<Integer,MyArrayList<Card>>>();
        // count the points
        for(ServerThread each : players){
            int temp = each.calculate_points();
            if (temp>maxPoints) {
                maxPoints = temp;
                winner = each;
            }
            playerHands.put(each.getName(), new MyPair<Integer,MyArrayList<Card>>(each.getScore(),each.getPlayedCards()));
            hands.put(temp, each.get_hand());
        }
        sendScoreBoard(playerHands);
        System.out.println("waiting");
        try {
            Thread.sleep(10000); // Pause for 10 second
        } catch (InterruptedException e) {}
        


        // decide the round winner
        broadcast("Server: "+winner.getName()+" has won the round with "+maxPoints+" points");
        winner.add_VictoryPoint();




        // figure out if someone Won the game
        ServerThread temp = players.get(0);
        for(ServerThread each : players){
            if (temp.get_victories()<each.get_victories()) {
                temp = each;
            }
        }
        if (temp.get_victories()>= roundsToWin) {
            broadcast("Server: "+temp.getName()+" has won the game");
        }
        else {
            // here would be the card selection system for jokers
            Card tempCard = new Card("random");
            for (ServerThread each : players) {
                each.addJoker(tempCard);
            }

        
            
            broadcast(tempCard.infoOnAbility(),winner);


            
            // start next round
            roundCount++;
            run();
        }
    }
    public Card takeCard(int num) {
        if (deck.size()==0) {
            broadcast("Server: reshuffling the deck");
            for (Card each : discards) {
                deck.add(each);
            }
        }
        Card temp = deck.get(num);
        discards.add(temp);
        deck.remove(num);
        return temp;
    }

    public void shuffle_All() {
        for (int i= 2; i<=14; i++) {
           deck.add(new Card(i,"Heart"));
           deck.add(new Card(i,"Spade"));
           deck.add(new Card(i,"Club"));
           deck.add(new Card(i,"Diamond"));
        }
    }
    public void deal() {
        for(ServerThread each : players){
            MyArrayList<Card>  temp = new MyArrayList<Card>();
            for (int i=0; i<5; i++) {
                int ran = (int)(Math.random()*deck.size());
                temp.add(takeCard(ran));
            } 
            each.hand(temp);
        }
    }
    public  MyArrayList<Card> steal(int num) {
        MyArrayList<Card>  temp = new MyArrayList<Card>();
        for (int i=0; i<num; i++) {
                int ran = (int)(Math.random()*deck.size());
                temp.add(takeCard(ran));
            }  
        actionInProgress = false;
        return temp;
    }
    
      /*
High Card: 0
One Pair: 15
Two Pair: 40
Three of a Kind: 65
Straight: 90
Flush: 115
Full House: 140
Four of a Kind: 165
Straight Flush: 190
Royal Flush: 215

then add on the card values of the cards in play
    */ 

    public void send(Card card) {

    }
    public void sendScoreBoard(MyHashMap<String, MyPair<Integer,MyArrayList<Card>>> scoreboard) {
        for(ServerThread each : players){
            each.sendScoreboard(scoreboard);
        }
    }
}