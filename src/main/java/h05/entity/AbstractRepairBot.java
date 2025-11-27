package h05.entity;

import fopbot.Direction;
import fopbot.Robot;
import fopbot.RobotFamily;
import h05.Durable;
import h05.base.game.GameSettings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.awt.Point;

/**
 * A skeleton implementation of the {@link Durable} interface used to simplify the implementation of
 * repair bot in the world which only differ in the way they move to the repair location.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
@DoNotTouch
public abstract class AbstractRepairBot extends Robot implements Repairer {

    /**
     * The game settings of this repair bot, which provides access to the world and other entities.
     */
    @DoNotTouch
    private final @NotNull GameSettings settings;

    /**
     * The radius of this repair bot, which determines how far it can scan for entities to repair.
     */
    @DoNotTouch
    private final int radius;

    /**
     * Constructs a new {@link AbstractRepairBot} instance with the specified position, game settings, and radius.
     *
     * @param x        the x-coordinate of the repair bot
     * @param y        the y-coordinate of the repair bot
     * @param settings the game settings of this repair bot, which provides access to the world and other entities
     * @param radius   the radius of this repair bot, which determines how far it can scan for entities to repair
     */
    @DoNotTouch
    public AbstractRepairBot(int x, int y, @NotNull GameSettings settings, int radius) {
        super(x, y, Direction.UP, 0, RobotFamily.SQUARE_RED);
        this.settings = settings;
        this.radius = radius;
    }

    @DoNotTouch
    @Override
    public @NotNull GameSettings getGameSettings() {
        return settings;
    }

    @DoNotTouch
    @Override
    public int getRadius() {
        return radius;
    }

    @StudentImplementationRequired("H5.5")
    @Override
    public @Nullable Point scan() {
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                int x = getX() + dx, y = getY() + dy;
                if (x >= 0 && x < h05.base.game.GameConstants.WORLD_WIDTH &&
                    y >= 0 && y < h05.base.game.GameConstants.WORLD_HEIGHT) {
                    h05.entity.Miner miner = settings.getMinerAt(x, y);
                    if (miner != null) {
                        return new Point(x, y);
                    }
                }
            }
        }
        return null;
    }

    @StudentImplementationRequired("H5.5")
    @Override
    public void repair(@NotNull Point point) {
        move(point);
        h05.entity.Miner miner = settings.getMinerAt(point.x, point.y);
        if (miner == null) return;

        // Replace broken battery/camera
        if (miner.getBattery().getCondition() == h05.equipment.EquipmentCondition.BROKEN) {
            miner.equip(new h05.equipment.Battery());
        }
        if (miner.getCamera().getCondition() == h05.equipment.EquipmentCondition.BROKEN) {
            miner.equip(new h05.equipment.Camera());
        }

        // Remove other broken equipment
        h05.equipment.Equipment[] eqs = miner.getEquipments();
        for (int i = eqs.length - 1; i >= 2; i--) {
            if (eqs[i] != null && eqs[i].getCondition() == h05.equipment.EquipmentCondition.BROKEN) {
                miner.unequip(i - 2);
            }
        }
    }

    /**
     * Moves this repair bot to the specified point in the world.
     *
     * @param point the point to move to
     */
    @DoNotTouch
    protected abstract void move(@NotNull Point point);
}
