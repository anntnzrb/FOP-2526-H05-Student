package h05.equipment;

import h05.entity.Miner;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A powerbank is a type of usable equipment that can recharge a miner's battery.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
public class Powerbank implements UsableEquipment {

    private double durability = 100;
    private final double capacity;

    /**
     * Constructs a new {@link Powerbank} instance with the specified capacity.
     *
     * @param capacity the capacity of the powerbank
     */
    public Powerbank(double capacity) {
        this.capacity = capacity;
    }

    /**
     * Returns the capacity of this powerbank.
     *
     * @return the capacity of this powerbank
     */
    public double getCapacity() {
        return capacity;
    }

    @StudentImplementationRequired("H5.2.5")
    @Override
    public void use(@NotNull Miner miner) {
        if (getCondition() != EquipmentCondition.BROKEN) {
            miner.getBattery().setDurability(100);
            reduceDurability(capacity / 2);
        }
    }

    @StudentImplementationRequired("H5.2")
    @Override
    public @NotNull String getName() {
        return "Powerbank";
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
