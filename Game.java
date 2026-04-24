/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package monopolyproj;
import java.util.*;

/**
 *
 * @author Toshiba
 */
public class Game {
    private static final int MAX_ROUNDS=20;//only got 20rounds in the game
    private static final int INITIAL_CASH=1500;//everyone starts with 1500
    private static final int SALARY=200;//pass Go, get 200!
    private static final int BOARD_SIZE=20;//board has 20 squares
    private final int jailPosition=9;
    
    private ArrayList<Player>players;//all players that joined in the start
    private ArrayList<Square> board;//the board duh
    private ArrayList<Player> activePlayers;//remaining players after each round(ppl could go broke and get eliminated)
    private final PropertyManager manager;
    private ChanceDeck chanceDeck;//deck of chance cards duh(class is yet to be finished)
    private int currentRound=1;//tracks round currently being played in
    
    public static void main(String[] args) {
        System.out.println("**************************************************");
        System.out.println("**             Welcome to RiyadhPoly!           **");
        System.out.println("**************************************************");
        
        Scanner input=new Scanner(System.in);
        System.out.println("How many players are joining? ");
        int numPlayers=input.nextInt();
        input.nextLine();
        
        Game game= new Game(numPlayers);
        game.startGame();
    }//entry point, game starts with welcome, asks how many players, then creates game object and starts.
    
    public Game(int numPlayers){
        this.manager = new PropertyManager();
        this.activePlayers = new ArrayList<>();
        this.board = new ArrayList<>();
        this.players = new ArrayList<>();
        this.chanceDeck=new ChanceDeck();
        
        initializeBoard();
        initializePlayers(numPlayers);
        initializeLeaderBoard();
    }//when creating new Game, it automatically builds the board(might get removed, depends on what the girls class looks like), adds the players and all that.
    public int getJailPosition(){
        return jailPosition;
    }
    private void initializeBoard(){
        Property p1  = new Property("Al-Bathaa", "BROWN", 60, 2, false);
        Property p2  = new Property("Al-Dirah", "BROWN", 60, 4, false);
        Property p3  = new Property("Al-Malaz", "BLUE", 100, 6, false);
        Property p4  = new Property("King Faisal Road", "BLUE", 120, 8, false);
        Property p5  = new Property("Al-Sahafa", "YELLOW", 180, 14, false);
        Property p6  = new Property("Al-Nafil", "YELLOW", 200, 16, false);
        Property p7  = new Property("Al-Munsiyah", "YELLOW", 220, 18, false);
        Property p8  = new Property("Al-Murabba", "RED", 240, 20, false);
        Property p9  = new Property("Riyadh Front", "RED", 260, 22, false);
        Property p10 = new Property("Tahlia Street", "GREEN", 300, 26, false);
        Property p11 = new Property("Olaya District", "GREEN", 320, 28, false);
        Property p12 = new Property("Kingdom Tower", "PURPLE", 450, 60, false);


        manager.addProperty(p1);
        manager.addProperty(p2);
        manager.addProperty(p3);
        manager.addProperty(p4);
        manager.addProperty(p5);
        manager.addProperty(p6);
        manager.addProperty(p7);
        manager.addProperty(p8);
        manager.addProperty(p9);
        manager.addProperty(p10);
        manager.addProperty(p11);
        manager.addProperty(p12);

        board.add(new GoSquare(0));     
        
        board.add(new PropertySquare(1, p1, manager));   // 1
        board.add(new ChanceSquare(2, chanceDeck));          // 2
        board.add(new PropertySquare(3, p2, manager));   // 3
        board.add(new TaxSquare(4, 100));                    // 4
        board.add(new PropertySquare(5, p3, manager));   // 5
        board.add(new PropertySquare(6, p4, manager));   // 6
        board.add(new FreeParkingSquare(7));                 // 7
        board.add(new JailSquare(8));                        // 8
        board.add(new PropertySquare(9, p5, manager));   // 9
        board.add(new NothingSquare(10));                    // 10
        board.add(new PropertySquare(11, p6, manager));  // 11
        board.add(new PropertySquare(12, p7, manager));  // 12
        board.add(new ChanceSquare(13, chanceDeck));         // 13
        board.add(new PropertySquare(14, p8, manager));  // 14
        board.add(new TaxSquare(15, 150));                   // 15
        board.add(new PropertySquare(16, p9, manager));  // 16
        board.add(new GoToJailSquare(17));                   // 17
        board.add(new PropertySquare(18, p10, manager)); // 18
        board.add(new PropertySquare(19, p11, manager));
    }
    
    private void initializePlayers(int numPlayers){
        Scanner input=new Scanner(System.in);
        String[] tokens={"🚗", "🐶", "🎩", "🛳"};
        for(int i=0;i<numPlayers;i++){
            System.out.println("Enter name for Player "+ (i+1) +": ");
            String name=input.nextLine();
            Player p=new Player( (i+1), name, tokens[i], INITIAL_CASH);
            players.add(p);
            activePlayers.add(p);
        }
        // Decide player order by having each player roll dice once
        determinePlayerOrder();
    }//asks for each players name, assigns a token to each, and creates Player object(adds em into previously made lists)
    
    
    private void determinePlayerOrder(){
        Random rand=new Random();
        ArrayList<Player> tempList= new ArrayList<>();
        HashMap<Player, Integer> rolls=new HashMap<>();
        
        System.out.println("\nRolling dice to decide order of players...");
        for(Player p:players){
            int roll=rand.nextInt(6)+1+rand.nextInt(6)+1;//two dice
            rolls.put(p, roll);
            System.out.println(p.getToken()+" "+p.getName()+" rolled "+roll);
            tempList.add(p);
        }
        //sort players by their roll result in descending order
        Collections.sort(tempList, (a,b)-> rolls.get(b)-rolls.get(a));
        
        //re add the active players into list in order 
        activePlayers.clear();
        activePlayers.addAll(tempList);
        
        //print the order
        System.out.println("\nPlaying Order: ");
        for(int i=0; i<activePlayers.size();i++){
            Player p=activePlayers.get(i);
            System.out.print(p.getToken()+" "+p.getName());
           //[rints arrow after every name, in order of player dirction, but now afetr the last player
            if(i!=activePlayers.size()-1)
                System.out.print("->");
        }
        System.out.println();
    }//player rolls 2 dice, person with highest roll value goes first(sorted from biggest to smallest), store each person and the no. they got from the die into hashmap
    
    private void startGame(){
        while(currentRound<=MAX_ROUNDS && activePlayers.size()>1){
            System.out.println("\n*************** ROUND"+currentRound+" ***************");
            ArrayList<Player> toBeRemoved=new ArrayList<>();
            for(Player currentPlayer: activePlayers){
                if(currentPlayer.getInJail()){
                    handleJailTurn(currentPlayer);
                    continue;
                }
                playTurn(currentPlayer);
                if(checkBankruptcy(currentPlayer)){
                    toBeRemoved.add(currentPlayer);
                }
            }
            // remove bankrupt players after loop ends
            activePlayers.removeAll(toBeRemoved);
            
            //update leaderboard for the current round
            updateLeaderBoard();
            
            //move to next round
            currentRound++;
        }
        
        //when loop ends, announce the winner
        announceWinner();
    }//as long as the maximum rounds hasnt been reached, and theres more then one active player, the game goes on. after each round, leaderboard is updated. after all rounds, winner is announced
    
    private void playTurn(Player currentPlayer){
        
        System.out.println(currentPlayer.getToken()+" "+currentPlayer.getName()+"'s turn!");
        int dice1=rollDice();
        int dice2=rollDice();
        int steps= dice1+dice2;
        System.out.println("You rolled "+dice1+" + "+dice2+" = "+steps);
        
        int oldPosition=currentPlayer.getPosition();
        int newPosition=(oldPosition + steps)%BOARD_SIZE;
        if(newPosition<oldPosition){
            currentPlayer.setCashBalance(currentPlayer.getCashBalance()+SALARY);
            System.out.println("💰 Passed GO! Collected $"+SALARY);
        }
        
        currentPlayer.setPosition(newPosition);
        System.out.println("You are now on Square "+newPosition);
        Square s= board.get(newPosition);
        s.action(currentPlayer, this);
    }//rolls two dice and adds numbrs to move forward. once u pass Go, u get 200 and players posiiton gets updated
    
    private void handleJailTurn(Player player){
        if(player.getInJail()){
            System.out.println(player.getToken()+" "+player.getName() +" is in jail. Skipping turn.");
            player.setTurnsInJail(player.getTurnsInJail()-1);
        }
        else{
            
            System.out.println(player.getToken()+" "+player.getName()+" has been released from jail.");
        }
    }//skips turns of whoever is in jail, releases players who have served their time.
    
    private boolean checkBankruptcy(Player player){
        if(player.NetWorth()<0){
            System.out.println(player.getName()+" is bankrupt and out of the game..wompwomp..");
            return true;
        }
        return false;
    }//removes broke ppl
    
    private void updateLeaderBoard(){
        Collections.sort(activePlayers);//assuming Player implements comparable by net worth
        System.out.println("***************  LEADERBOARD  ***************");
        int rank=1;
        for(Player p:activePlayers){
            System.out.println(rank +"- "+p.getToken()+" "+p.getName()+": Net Worth= "+p.NetWorth());
            rank++;
        }
        System.out.println("*********************************************");
        
    }//sorts players by networth and ranks them accordingly, shows progress of every round and how the players are performing compared to eachother
    
    private void announceWinner(){
        if(activePlayers.isEmpty()){
            System.out.println("All players went bankrupt. No Winner! wompwomp");
            return;
        }
        Player winner=Collections.min(activePlayers);
        System.out.println("🏆🏆 The Winner is: "+winner.getToken()+" "+winner.getName()+" with $"+winner.NetWorth()+" !!! 🏆🏆");
    }//finds richest of them all and declares player winner
    
    private void initializeLeaderBoard(){
        // initial leaderboard will print
        updateLeaderBoard();
    }
    
    private int rollDice(){
        return new Random().nextInt(6)+1;
    }//called twice per turn. generates random number from 1 to 6 aka rolls to 6sided dice
    
}
