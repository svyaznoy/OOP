import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Order {
    private static int nextId = 1;

    private final int id;
    private final User user;
    private final Map<Product, Integer> requestedItems;
    private final Map<Product, Integer> confirmedItems;
    private String status;
    private Picker assignedPicker;
    private Courier assignedCourier;
    private final long createdAtEpochSec;
    private long pickingDurationSec;
    private long deliveryDurationSec;
    private long returnDurationSec;
    private long deliveredAtEpochSec;
    private long courierReturnedAtEpochSec;

    public Order(User user, Map<Product, Integer> requestedItems, long createdAtEpochSec) {
        this.id = nextId++;
        this.user = user;
        this.requestedItems = new HashMap<>(requestedItems);
        this.confirmedItems = new HashMap<>();
        this.status = "CREATED";
        this.createdAtEpochSec = createdAtEpochSec;
    }

    public void confirmItem(Product product, int count) {
        if (count > 0) {
            confirmedItems.put(product, count);
        }
    }

    public void markPicked(Picker picker, long pickingDurationSec, long pickedAtSec) {
        this.assignedPicker = picker;
        this.pickingDurationSec = pickingDurationSec;
        this.status = "PICKED";
    }

    public void markDelivered(Courier courier, long deliveryDurationSec, long returnDurationSec,
                              long deliveredAtSec, long returnedAtSec) {
        this.assignedCourier = courier;
        this.deliveryDurationSec = deliveryDurationSec;
        this.returnDurationSec = returnDurationSec;
        this.deliveredAtEpochSec = deliveredAtSec;
        this.courierReturnedAtEpochSec = returnedAtSec;
        this.status = "DELIVERED";
    }

    public void markRejected(String reason) {
        this.status = "REJECTED: " + reason;
    }

    public double calculateTotalPrice() {
        double sum = 0.0;
        for (Map.Entry<Product, Integer> entry : confirmedItems.entrySet()) {
            sum += entry.getKey().getPrice() * entry.getValue();
        }
        return sum;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Map<Product, Integer> getRequestedItems() {
        return Collections.unmodifiableMap(requestedItems);
    }

    public Map<Product, Integer> getConfirmedItems() {
        return Collections.unmodifiableMap(confirmedItems);
    }

    public String getStatus() {
        return status;
    }

    public Picker getAssignedPicker() {
        return assignedPicker;
    }

    public Courier getAssignedCourier() {
        return assignedCourier;
    }

    public long getCreatedAtEpochSec() {
        return createdAtEpochSec;
    }

    public long getPickingDurationSec() {
        return pickingDurationSec;
    }

    public long getDeliveryDurationSec() {
        return deliveryDurationSec;
    }

    public long getReturnDurationSec() {
        return returnDurationSec;
    }

    public long getDeliveredAtEpochSec() {
        return deliveredAtEpochSec;
    }

    public long getCourierReturnedAtEpochSec() {
        return courierReturnedAtEpochSec;
    }
}
