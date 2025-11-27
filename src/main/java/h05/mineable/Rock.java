package h05.mineable;

import h05.equipment.Tool;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * Represents a rock that can be mined using tools.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
public class Rock implements Mineable {

    private double durability = 100;

    /**
     * Constructs a new {@link Rock} instance.
     */
    public Rock() {
    }

    @StudentImplementationRequired("H5.3")
    @Override
    public @NotNull String getName() {
        return "Rock";
    }

    @StudentImplementationRequired("H5.3")
    @Override
    public @NotNull MiningProgress getProgress() {
        if (durability == 100) {
            return MiningProgress.UNSTARTED;
        } else if (durability > 0) {
            return MiningProgress.IN_PROGRESS;
        } else {
            return MiningProgress.COMPLETED;
        }
    }

    @StudentImplementationRequired("H5.3")
    @Override
    public boolean onMined(@Nullable Tool tool) {
        double reduction;
        if (tool == null) {
            reduction = 5;
        } else if (tool.getName().equals("Axe")) {
            reduction = 1.5 * tool.getMiningPower();
        } else if (tool.getName().equals("Pickaxe")) {
            reduction = 2 * tool.getMiningPower();
        } else {
            reduction = 0;
        }
        reduceDurability(reduction);
        return getDurability() == 0;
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
