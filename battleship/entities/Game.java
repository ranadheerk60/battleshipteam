package battleship.entities;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Game {
    String gameId;
    Player player1;
    Player player2;
    Board board;
    int size;

    public Game(String gameId, int size) {
        this.gameId = gameId;
        this.board = new Board(size);
        this.size = size;
        player1 = new Player("p1");
        player2 = new Player("p2");
    }

    public void addShip(String shipId, int size, int x1, int y1, int x2, int y2) {


        Ship newShip1 = new Ship(player1.getPlayerId() + shipId, size, x1, y1);
        Ship newShip2 = new Ship(player2.getPlayerId() + shipId, size, x2, y2);

        System.out.println("newShip1" + newShip1);
        System.out.println(newShip2);


        player1.ships.add(newShip1);
        player2.ships.add(newShip2);
    }


}
