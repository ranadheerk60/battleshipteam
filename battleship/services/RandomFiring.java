package battleship.services;

import battleship.FireStrategy;
import battleship.entities.Cell;

import java.util.Random;

public class RandomFiring implements FireStrategy {

    @Override
    public Cell fireCordinates(int size) {
        Random cellX = new Random();
        Random cellY = new Random();
        return new Cell(cellX.nextInt(size), cellY.nextInt(size));
    }
}
