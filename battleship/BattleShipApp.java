package battleship;

import battleship.services.GameService;

public class BattleShipApp {
    private static GameService gameService = null;

    private BattleShipApp(){
    }

    private static synchronized GameService getInstance() {
        if(gameService == null) {
                gameService = new GameService();
        }
        return gameService;
    }

    public static void main(String[] args) {
        gameService = getInstance();

        gameService.initGame(6);

        gameService.addShip("SH1", 2, 1, 5, 4, 4);

        gameService.startGame();
    }
}
