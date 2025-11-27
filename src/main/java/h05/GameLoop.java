package h05;

import h05.base.game.GameLoopBase;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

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
        fopbot.World.getGlobalWorld().placeFieldEntity(new fopbot.Wall(1, 1, true));
        fopbot.World.getGlobalWorld().placeFieldEntity(new fopbot.Wall(2, 2, false));
        fopbot.World.getGlobalWorld().placeFieldEntity(new fopbot.Wall(3, 3, true));

        // Place equipment using Gear
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Gear(1, 0, new h05.equipment.Pickaxe()));
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Gear(5, 0, new h05.equipment.Axe()));
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Gear(3, 3, new h05.equipment.WallBreaker()));
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Gear(0, 5, new h05.equipment.Powerbank(50)));
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Gear(6, 5, new h05.equipment.TelephotoLens(2)));

        // Place loot using Loot
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Loot(2, 4, new h05.mineable.Rock()));
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Loot(4, 2, new h05.mineable.Tree()));
        fopbot.World.getGlobalWorld().placeFieldEntity(new h05.base.entity.Loot(5, 5, new h05.mineable.Rock()));
    }

    @StudentImplementationRequired("H5.6")
    @Override
    protected void initRobots() {
        new h05.entity.MineBot(0, 0, getGameSettings());
        new h05.entity.TeleportRepairBot(6, 0, getGameSettings(), 3);
    }
}
