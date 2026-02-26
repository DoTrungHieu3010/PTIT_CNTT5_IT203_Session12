import java.util.*;

public class Ex03 {
    public static <T> List<T> findCommonPatients(List<T> a, List<T> b) {
        List<T> result = new ArrayList<>();

        for (int i = 0; i < a.size(); i++) {
            T value = a.get(i);
            if (b.contains(value) && !result.contains(value)) {
                result.add(value);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(101, 102, 105);
        List<Integer> list2 = Arrays.asList(102, 105, 108);

        System.out.println(findCommonPatients(list1, list2));

        List<String> list3 = Arrays.asList("DN01", "DN02", "DN03");
        List<String> list4 = Arrays.asList("DN02", "DN04");

        System.out.println(findCommonPatients(list3, list4));
    }
}
