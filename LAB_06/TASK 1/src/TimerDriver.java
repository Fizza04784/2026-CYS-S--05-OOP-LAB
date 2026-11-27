
public class TimerDriver {
    public static void main(String[] args) {

        DigitalTimer t1 = new DigitalTimer();
        System.out.println(t1);

        DigitalTimer t2 = new DigitalTimer(9, 59);
        System.out.println(t2);

        t2.tick();
        System.out.println(t2);

        DigitalTimer t3 = new DigitalTimer(23, 59);
        t3.tick();
        System.out.println(t3);
    }
}
