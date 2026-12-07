public final class Picker extends Worker {
    private int pickedOrdersCount;

    public Picker(String name) {
        super(name);
        this.pickedOrdersCount = 0;
    }

    // Сборка одного уникального id товара занимает 45 секунд
    public long pickOrder(Order order, long startEpochSec) {
        if (!isAvailableAt(startEpochSec)) {
            throw new IllegalStateException("Сборщик недоступен в момент сборки");
        }
        int uniqueIds = order.getConfirmedItems().size();
        long durationSec = uniqueIds * 45L;
        long finishSec = startEpochSec + durationSec;
        occupyUntil(finishSec);
        this.pickedOrdersCount++;
        order.markPicked(this, durationSec, finishSec);
        return finishSec;
    }

    @Override
    public String getRole() {
        return "Кладовщик-сборщик";
    }

    public int getPickedOrdersCount() {
        return pickedOrdersCount;
    }
}
