package battleship.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;

@Getter
@Setter
public class Ship {
    String shipId;
    HashSet<Cell> cells;
    boolean isHit = false;

    public Ship(String shipId, int size, int x, int y) {
        this.shipId = shipId;
        for(int i = x; i < x+size; i++) {
            for(int j = y; j > y-size; j--) {
                cells.add(new Cell(i, j));
            }
        }
    }
}
