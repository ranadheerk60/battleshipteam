package battleship.services;

import battleship.FireStrategy;
import battleship.entities.Cell;
import battleship.entities.Game;
import battleship.entities.Player;
import battleship.entities.Ship;
import java.util.HashSet;

public class GameService {
    Game game;
    HashSet<Cell> firedCordinates;
    Player currentPlayer;
    Player opponentPlayer;
    FireStrategy fireStrategy;

    // POST /v1/game -> {"gameId"}
    // { "name":
    //   "size":
    // }
    public void initGame(int size) {
        game = new Game("new game10", size);
        currentPlayer = game.getPlayer1();
        opponentPlayer = game.getPlayer2();
        fireStrategy = new RandomFiring();
        firedCordinates = new HashSet<>();
        System.out.println("Game init done");
    }


    // POST /v1/ship ->
    // { "gameId", "shipId", cells }
    public boolean addShip(String shipId, int size, int x1, int y1, int x2, int y2) {
        boolean result = false;
        try {
            game.addShip(shipId, size, x1, y1, x2, y2);
            result = true;
        } catch (Exception ex) {
            System.out.println("Exception while adding ship " + shipId);
        }
        return result;
    }

    Ship fireMissile(Cell fireCordinates) {
        //check hit or miss
        Ship shipHit = null;

        for (Ship ship : opponentPlayer.getShips()) {
            if (ship.getCells().contains(fireCordinates)) {
                shipHit = ship;
                break;
            }
        }
        return shipHit;
    }

    // POST /v1/game/start -> winner Player
    //{"gameId",
    public void startGame() {
        do {
            System.out.println(currentPlayer.getPlayerId() + " turn");

            Cell newfireCordinates;

            //get fresh firing cordinates
            do {
                newfireCordinates = fireStrategy.fireCordinates(game.getSize());
            } while (firedCordinates.contains(newfireCordinates));

            firedCordinates.add(newfireCordinates);

            //fireMissile
            Ship hitShip = fireMissile(newfireCordinates);

            if (hitShip != null) {
                //hit
                System.out.println("HIT");
                opponentPlayer.setHitShipCount(opponentPlayer.getHitShipCount() + 1);
                System.out.println(opponentPlayer + " " + hitShip.getShipId() + " got hit");

            } else {
                System.out.println("Miss");
            }

            takeTurn();

        } while (opponentPlayer.getShips().size() != opponentPlayer.getHitShipCount());

        System.out.println(currentPlayer + " is winner");
    }

    void takeTurn() {
        Player tempPlayer = currentPlayer;
        currentPlayer = opponentPlayer;
        opponentPlayer = tempPlayer;
    }
}

    //GET /v1/game ->
//    {
//        "player1":[ "ship1": cell[]]
//        "player2":[ "ship1": cell[]]
//    }

