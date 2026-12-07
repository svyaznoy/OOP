public abstract class Worker {
    public static final double HOURLY_RATE = 300.0;

    private final String name;
    private int shiftHours;
    private long shiftStartEpochSec;
    private long shiftEndEpochSec;
    private long busyUntilEpochSec;
    private double balance;

    public Worker(String name) {
        this.name = name;
        this.shiftHours = 0;
        this.shiftStartEpochSec = 0;
        this.shiftEndEpochSec = 0;
        this.busyUntilEpochSec = 0;
        this.balance = 0.0;
    }

    public void startShift(int hours, long startEpochSec) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Смена должна быть минимум 1 час");
        }
        this.shiftHours = hours;
        this.shiftStartEpochSec = startEpochSec;
        this.shiftEndEpochSec = startEpochSec + hours * 3600L;
        if (this.busyUntilEpochSec < startEpochSec) {
            this.busyUntilEpochSec = startEpochSec;
        }
    }

    public boolean isAvailableAt(long timestampSec) {
        return shiftHours > 0
                && timestampSec >= shiftStartEpochSec
                && timestampSec < shiftEndEpochSec
                && timestampSec >= busyUntilEpochSec;
    }

    protected void occupyUntil(long timestampSec) {
        this.busyUntilEpochSec = timestampSec;
    }

    public double finishShift() {
        double earned = this.shiftHours * HOURLY_RATE;
        this.balance += earned;
        this.shiftHours = 0;
        this.shiftStartEpochSec = 0;
        this.shiftEndEpochSec = 0;
        return earned;
    }

    public abstract String getRole();

    public String getName() {
        return name;
    }

    public int getShiftHours() {
        return shiftHours;
    }

    public long getShiftStartEpochSec() {
        return shiftStartEpochSec;
    }

    public long getShiftEndEpochSec() {
        return shiftEndEpochSec;
    }

    public long getBusyUntilEpochSec() {
        return busyUntilEpochSec;
    }

    public double getBalance() {
        return balance;
    }
}
