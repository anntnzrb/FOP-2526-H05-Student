package h05.equipment;

import h05.entity.Miner;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A telephoto lens is a type of usable equipment that can enhance a miner's camera visibility range.
 *
 * @author Nhan Huynh, Nico Schnieders
 */
public class TelephotoLens implements UsableEquipment {

    private double durability = 100;
    private final int rangeEnhancement;

    /**
     * Constructs a new {@link TelephotoLens} instance with the specified range enhancement.
     *
     * @param rangeEnhancement the range enhancement of the telephoto lens
     */
    public TelephotoLens(int rangeEnhancement) {
        this.rangeEnhancement = rangeEnhancement;
    }

    /**
     * Returns the range enhancement of this telephoto lens.
     *
     * @return the range enhancement of this telephoto lens
     */
    public int getRangeEnhancement() {
        return rangeEnhancement;
    }

    @StudentImplementationRequired("H5.2.5")
    @Override
    public void use(@NotNull Miner miner) {
        if (getCondition() != EquipmentCondition.BROKEN) {
            Camera camera = miner.getCamera();
            camera.setVisibilityRange(camera.getVisibilityRange() + rangeEnhancement);
            setDurability(0);
        }
    }

    @StudentImplementationRequired("H5.2")
    @Override
    public @NotNull String getName() {
        return "TelephotoLens";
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
