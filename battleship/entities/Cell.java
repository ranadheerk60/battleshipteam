package battleship.entities;

import battleship.enums.CellStatus;

public class Cell {
    int x;
    int y;
    CellStatus cellStatus;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        cellStatus = CellStatus.OCCUPIED;
    }
}
