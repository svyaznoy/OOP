public final class Courier extends Worker {
    private int deliveredOrdersCount;

    public Courier(String name) {
        super(name);
        this.deliveredOrdersCount = 0;
    }

    // 1 у.е. = 30 сек + 60 сек выход со склада + 60 сек выдача + время возврата
    public long deliverOrder(Order order, int warehouseX, int warehouseY, long pickupEpochSec) {
        if (!isAvailableAt(pickupEpochSec)) {
            throw new IllegalStateException("Курьер недоступен в момент взятия заказа");
        }
        User user = order.getUser();
        double distance = Math.hypot(user.getX() - warehouseX, user.getY() - warehouseY);
        long travelOneWaySec = Math.round(distance * 30.0);
        long deliveryDurationSec = 60L + travelOneWaySec + 60L;
        long deliveredAtSec = pickupEpochSec + deliveryDurationSec;
        long returnedAtSec = deliveredAtSec + travelOneWaySec;

        // Пока курьер возвращается на склад, на него нельзя повесить новый заказ
        occupyUntil(returnedAtSec);
        this.deliveredOrdersCount++;
        order.markDelivered(this, deliveryDurationSec, travelOneWaySec, deliveredAtSec, returnedAtSec);
        return returnedAtSec;
    }

    @Override
    public String getRole() {
        return "Курьер";
    }

    public int getDeliveredOrdersCount() {
        return deliveredOrdersCount;
    }
}
