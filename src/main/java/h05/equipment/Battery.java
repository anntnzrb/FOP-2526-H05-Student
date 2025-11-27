package h05.equipment;

import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A battery is a type of equipment that defines the lifetime of an entity.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
public class Battery implements Equipment {

    private double durability = 100;

    /**
     * Constructs a new {@link Battery} instance.
     */
    public Battery() {
    }

    /**
     * Increases the durability of this battery by the specified value.
     *
     * @param value the value to increase the durability by
     */
    @StudentImplementationRequired("H5.2.2")
    public void increaseDurability(double value) {
        if (getCondition() != EquipmentCondition.BROKEN) {
            setDurability(getDurability() + value);
        }
    }

    @StudentImplementationRequired("H5.2")
    @Override
    public @NotNull String getName() {
        return "Battery";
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

    @Override
    public boolean isUsable() {
        return false;
    }

    @Override
    public boolean isTool() {
        return false;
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
