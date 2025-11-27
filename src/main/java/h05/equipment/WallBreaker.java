package h05.equipment;

import fopbot.Direction;
import fopbot.Wall;
import h05.entity.Miner;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * Usable equipment that allows the miner entity to break walls in the world.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
public class WallBreaker implements UsableEquipment {

    private double durability = 100;

    /**
     * Constructs a new {@link WallBreaker} instance.
     */
    public WallBreaker() {
    }

    @StudentImplementationRequired("H5.2.5")
    @Override
    public void use(@NotNull Miner miner) {
        if (getCondition() == EquipmentCondition.BROKEN) {
            return;
        }

        int x = miner.getX();
        int y = miner.getY();
        Direction direction = miner.getDirection();

        Wall wall = null;
        boolean horizontal = false;

        switch (direction) {
            case UP:
                horizontal = true;
                wall = miner.getGameSettings().getWallAt(x, y, horizontal);
                break;
            case RIGHT:
                horizontal = false;
                wall = miner.getGameSettings().getWallAt(x, y, horizontal);
                break;
            case DOWN:
                horizontal = true;
                wall = miner.getGameSettings().getWallAt(x, y - 1, horizontal);
                break;
            case LEFT:
                horizontal = false;
                wall = miner.getGameSettings().getWallAt(x - 1, y, horizontal);
                break;
        }

        if (wall != null) {
            miner.getGameSettings().removeEntity(wall);
            reduceDurability(10);
        }
    }

    @StudentImplementationRequired("H5.2")
    @Override
    public @NotNull String getName() {
        return "WallBreaker";
    }

    @StudentImplementationRequired("H5.2.1")
    @Override
    public @NotNull EquipmentCondition getCondition() {
        double d = getDurability();
        if (d >= 81) return EquipmentCondition.NEW;
        if (d >= 41) return EquipmentCondition.USED;
        if (d >= 1) return EquipmentCondition.DAMAGED;
        return EquipmentCondition.BROKEN;
    }

    @StudentImplementationRequired("H5.1")
    @Override
    public double getDurability() {
        return durability;
    }

    @StudentImplementationRequired("H5.1")
    @Override
    public void setDurability(double durability) {
        this.durability = Math.max(0, Math.min(100, durability));
    }

    @StudentImplementationRequired("H5.1")
    @Override
    public void reduceDurability(double amount) {
        setDurability(getDurability() - amount);
    }
}
