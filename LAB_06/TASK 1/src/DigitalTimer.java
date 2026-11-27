
public class DigitalTimer {

    private Counter hours;
    private Counter minutes;

    public DigitalTimer() {
        hours = new Counter(23);
        minutes = new Counter(59);
    }

    public DigitalTimer(int hours, int minutes) {
        if (hours < 0 || hours > 23 ||
                minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Invalid time");
        }

        this.hours = new Counter(23);
        this.minutes = new Counter(59);

        this.hours.set(hours);
        this.minutes.set(minutes);
    }

    public String toString() {
        return hours.toString() + ":" + minutes.toString();
    }

    public void tick() {
        minutes.increment();

        if (minutes.getValue() == 0) {
            hours.increment();
        }
    }

    public void set(int hours, int minutes) {
        if (hours < 0 || hours > 23 ||
                minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException("Invalid time");
        }

        this.hours.set(hours);
        this.minutes.set(minutes);
    }
}

