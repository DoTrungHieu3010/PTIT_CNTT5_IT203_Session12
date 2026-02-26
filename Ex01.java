import java.util.*;

public class Ex01 {
    public static void main(String[] args) {

        ArrayList<Double> list = new ArrayList<>(
                Arrays.asList(36.5, 40.2, 37.0, 12.5, 39.8, 99.9, 36.8)
        );

        System.out.println("Ban đầu: " + list);

        Iterator<Double> iterator = list.iterator();

        while (iterator.hasNext()) {
            double t = iterator.next();
            if (t < 34 || t > 42) {
                iterator.remove();
            }
        }

        System.out.println("Sau lọc: " + list);

        double sum = 0;
        for (double t : list) sum += t;

        System.out.println("Trung bình: " + sum / list.size());
    }
}
