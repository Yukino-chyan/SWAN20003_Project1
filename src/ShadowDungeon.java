import bagel.*;
import bagel.util.Point;

import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Properties;

public class ShadowDungeon extends AbstractGame {

    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;
    private Room prepRoom,roomA,roomB,endRoom,restartRoom,currentRoom;
    private Player player;
    public ShadowDungeon(Properties gameProps, Properties messageProps) {
        super(Integer.parseInt(gameProps.getProperty("window.width")),
                Integer.parseInt(gameProps.getProperty("window.height")),
                messageProps.getProperty("title"));

        this.GAME_PROPS = gameProps;
        this.MESSAGE_PROPS = messageProps;
        this.player = new Player(
                IOUtils.parseCoords(GAME_PROPS.getProperty("player.start")),
                Integer.parseInt(GAME_PROPS.getProperty("initialCoins")),
                Integer.parseInt(GAME_PROPS.getProperty("initialHealth")),
                Integer.parseInt(GAME_PROPS.getProperty("movingSpeed")),
                GAME_PROPS,MESSAGE_PROPS);
        Doors tmp = IOUtils.parseDoors(GAME_PROPS.getProperty("door.prep"));
        Point restartPos = IOUtils.parseCoords(GAME_PROPS.getProperty("restartarea.prep"));
        prepRoom = new PrepRoom(tmp,restartPos,GAME_PROPS,MESSAGE_PROPS);
        currentRoom = prepRoom;
    }
    /**
     * Render the relevant screen based on the keyboard input given by the user and the status of the gameplay.
     * @param input The current mouse/keyboard input.
     */
    @Override
    protected void update(Input input) {
        if (input.wasPressed(Keys.ESCAPE)) {
            Window.close();
        }
        currentRoom.show(input);
        player.show(input);
        if(input.isDown(Keys.W)){
            player.setterPosy(player.getterPosy()-player.getterSpeed());
        }
        if(input.isDown(Keys.A)){
            player.setterPosx(player.getterPosx()-player.getterSpeed());
        }
        if(input.isDown(Keys.S)){
            player.setterPosy(player.getterPosy()+player.getterSpeed());
        }
        if(input.isDown(Keys.D)){
            player.setterPosx(player.getterPosx()+player.getterSpeed());
        }

    }
    /**
     * The main entry point of the Shadow Dungeon game.
     *
     * This method loads the game properties and message files, initializes the game,
     * and starts the game loop.
     *
     * @param args Command-line arguments (not used in this game).
     */
    public static void main(String[] args) {
        Properties gameProps = IOUtils.readPropertiesFile("res/app.properties");
        Properties messageProps = IOUtils.readPropertiesFile("res/message.properties");
        ShadowDungeon game = new ShadowDungeon(gameProps, messageProps);
        game.run();
    }
}
