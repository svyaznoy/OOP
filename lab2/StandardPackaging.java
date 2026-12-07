public class StandardPackaging extends Packaging {
    private String paperDensity;
    private boolean hasAddressWindow;
    private String stampColor;

    public StandardPackaging() {
        super("Крафт-бумага", 5.0);
        this.paperDensity = "120 г/м2";
        this.hasAddressWindow = true;
        this.stampColor = "Синий";
    }

    @Override
    public String getProtectionLevel() {
        return "Базовая (от пыли и легких царапин)";
    }

    public void applyPostalStamp(String color) {
        this.stampColor = color;
    }

    public void reinforceCorners() {
        this.paperDensity = "160 г/м2 (усиленная)";
    }

    public String getEnvelopeSpecs() {
        return "Плотность: " + paperDensity + ", штамп: " + stampColor;
    }

    public String getPaperDensity() {
        return paperDensity;
    }

    public void setPaperDensity(String paperDensity) {
        this.paperDensity = paperDensity;
    }

    public boolean isHasAddressWindow() {
        return hasAddressWindow;
    }

    public void setHasAddressWindow(boolean hasAddressWindow) {
        this.hasAddressWindow = hasAddressWindow;
    }

    public String getStampColor() {
        return stampColor;
    }

    public void setStampColor(String stampColor) {
        this.stampColor = stampColor;
    }
}
