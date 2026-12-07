public abstract class Packaging {
    private String material;
    private double maxLoadKg;
    private boolean isSealed;

    public Packaging(String material, double maxLoadKg) {
        setMaterial(material);
        setMaxLoadKg(maxLoadKg);
        this.isSealed = false;
    }

    public abstract String getProtectionLevel();

    public void sealPackage() {
        this.isSealed = true;
    }

    public boolean canHoldWeight(double weightKg) {
        return weightKg <= this.maxLoadKg;
    }

    public String getPackagingInfo() {
        return String.format("Упаковка: %s (до %.1f кг) | Защита: %s | Опечатано: %s",
                material, maxLoadKg, getProtectionLevel(), isSealed ? "Да" : "Нет");
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getMaxLoadKg() {
        return maxLoadKg;
    }

    public void setMaxLoadKg(double maxLoadKg) {
        this.maxLoadKg = maxLoadKg;
    }

    public boolean isSealed() {
        return isSealed;
    }

    public void setSealed(boolean sealed) {
        this.isSealed = sealed;
    }
}
