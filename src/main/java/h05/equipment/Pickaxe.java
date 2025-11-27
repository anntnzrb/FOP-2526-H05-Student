package h05.equipment;

import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A pickaxe is a type of tool that can be used for mining.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
public class Pickaxe implements Tool {

    private double durability = 100;

    /**
     * Constructs a new {@link Pickaxe} instance.
     */
    public Pickaxe() {
    }

    @StudentImplementationRequired("H5.2.4")
    @Override
    public double getMiningPower() {
        return 15;
    }

    @StudentImplementationRequired("H5.2")
    @Override
    public @NotNull String getName() {
        return "Pickaxe";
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
