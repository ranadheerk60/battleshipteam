package battleship;

import battleship.entities.Game;
import battleship.services.GameService;

public class GameServiceTest {

    @InjectMock
    GameService gameService;

    @Mock
    Game game;

    @Mock
    FireStrategy fireStrategy;

    @Test(Exception = AddShipFailureExpection)
    public void addShipWorkingCase(){
        boolean actualREsult = gameService.addShip("SH1", 2, 1, 42, 22, 2);
        assert(Boolean.TRUE, actualREsult);

    }
}
