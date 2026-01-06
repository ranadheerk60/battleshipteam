package battleship.entities;

public class Board {
    String boardId;
    Cell[] cell;

    Board(int size) {
        cell = new Cell[size];
    }
}
