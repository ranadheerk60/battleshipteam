package battleship.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Player {
    String playerId;
    List<Ship> ships;
    int hitShipCount;

    public Player(String playerId) {
        this.playerId = playerId;
        this.ships = new ArrayList<>();
        this.hitShipCount = 0;
    }
}
