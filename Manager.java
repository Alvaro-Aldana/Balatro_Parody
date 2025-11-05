
public class Manager {
    // list of all connected clients
    private MyArrayList<ServerThread> connections;
    // list of all possible games, join code + game
    private MyHashMap<Integer, Game> servers;



    public Manager(){
        connections = new MyArrayList<ServerThread>();
        servers = new  MyHashMap<Integer, Game>();
        servers.put(134, new Game(6,10,""));
        servers.put(567, new Game(2,3,""));

    }

    public int clients_size() {
        return connections.size();
    }

    public MyHashMap<Integer,Game> serverList () {
        return servers;
    }
    public MyArrayList<ServerThread> connections () {
        return connections;
    }


    public void joinGame(ServerThread s, int joinCode) {
        System.out.println(s.getName()+" Joined server "+joinCode);
        servers.get(joinCode).add(s);
        s.joinGame( servers.get(joinCode));
    }

    public void add(ServerThread s){
        connections.add(s);
        System.out.println("Thread added");  //Debug statement
    }







}
