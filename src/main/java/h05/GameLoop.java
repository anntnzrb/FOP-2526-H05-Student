package h05;

import h05.base.game.GameLoopBase;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import fopbot.World;
import fopbot.Wall;
import h05.base.entity.Gear;
import h05.base.entity.Loot;
import h05.equipment.Pickaxe;
import h05.equipment.Axe;
import h05.equipment.WallBreaker;
import h05.equipment.Powerbank;
import h05.equipment.TelephotoLens;
import h05.mineable.Rock;
import h05.mineable.Tree;
import h05.entity.MineBot;
import h05.entity.TeleportRepairBot;

/**
 * The game loop for simulating the MineBot world.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
public class GameLoop extends GameLoopBase {

    /**
     * Constructs a new {@link GameLoop} instance for simulating the MineBot world.
     */
    @DoNotTouch
    public GameLoop() {
    }

    @StudentImplementationRequired("H5.6")
    @Override
    protected void setupWorld() {
        // Place walls
        World.getGlobalWorld().placeFieldEntity(new Wall(1, 1, true));
        World.getGlobalWorld().placeFieldEntity(new Wall(2, 2, false));
        World.getGlobalWorld().placeFieldEntity(new Wall(3, 3, true));

        // Place equipment using Gear
        World.getGlobalWorld().placeFieldEntity(new Gear(1, 0, new Pickaxe()));
        World.getGlobalWorld().placeFieldEntity(new Gear(5, 0, new Axe()));
        World.getGlobalWorld().placeFieldEntity(new Gear(3, 3, new WallBreaker()));
        World.getGlobalWorld().placeFieldEntity(new Gear(0, 5, new Powerbank(50)));
        World.getGlobalWorld().placeFieldEntity(new Gear(6, 5, new TelephotoLens(2)));

        // Place loot using Loot
        World.getGlobalWorld().placeFieldEntity(new Loot(2, 4, new Rock()));
        World.getGlobalWorld().placeFieldEntity(new Loot(4, 2, new Tree()));
        World.getGlobalWorld().placeFieldEntity(new Loot(5, 5, new Rock()));
    }

    @StudentImplementationRequired("H5.6")
    @Override
    protected void initRobots() {
        new MineBot(0, 0, getGameSettings());
        new TeleportRepairBot(6, 0, getGameSettings(), 3);
    }
}
