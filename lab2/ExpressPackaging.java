public class ExpressPackaging extends Packaging {
    private String securitySealCode;
    private boolean isWaterproof;
    private int shockAbsorberLayers;

    public ExpressPackaging() {
        super("Армированный полиэтилен + термослой", 20.0);
        this.securitySealCode = "SEAL-9901";
        this.isWaterproof = true;
        this.shockAbsorberLayers = 3;
    }

    @Override
    public String getProtectionLevel() {
        return "Максимальная (влагозащита + амортизация)";
    }

    public void updateSecuritySeal(String newCode) {
        this.securitySealCode = newCode;
    }

    public void addShockLayer() {
        this.shockAbsorberLayers++;
    }

    public String getSecurityDetails() {
        return "Пломба: " + securitySealCode + ", слоев защиты: " + shockAbsorberLayers;
    }

    public String getSecuritySealCode() {
        return securitySealCode;
    }

    public void setSecuritySealCode(String securitySealCode) {
        this.securitySealCode = securitySealCode;
    }

    public boolean isWaterproof() {
        return isWaterproof;
    }

    public void setWaterproof(boolean waterproof) {
        this.isWaterproof = waterproof;
    }

    public int getShockAbsorberLayers() {
        return shockAbsorberLayers;
    }

    public void setShockAbsorberLayers(int shockAbsorberLayers) {
        this.shockAbsorberLayers = shockAbsorberLayers;
    }
}
