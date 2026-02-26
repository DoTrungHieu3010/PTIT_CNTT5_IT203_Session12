import java.util.*;
public class Ex02 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>(Arrays.asList("Paracetamol", "Ibuprofen", "Panadol", "Paracetamol", "Aspirin", "Ibuprofen"));
        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if (!result.contains(s)) {
                result.add(s);
            }
        }

        Collections.sort(result);
        System.out.println(result);
    }
}
