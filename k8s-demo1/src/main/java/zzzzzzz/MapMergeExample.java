package zzzzzzz;

/**
 * @author zZZ.... <br/>
 * @description <br/>
 * @date 2025/12/3$  <br/>
 */
import java.util.HashMap;
import java.util.Map;

public class MapMergeExample {
    public static void main(String[] args) {
        Map<Integer, Double> map1 = new HashMap<>();
        Map<Integer, Double> map2 = new HashMap<>();

        // 示例数据
        map1.put(1, 10.5);
        map1.put(2, null);
        map1.put(3, 5.0);

        map2.put(1, 2.5);
        map2.put(2, 3.0);
        map2.put(4, null);

        // 合并到 result
        Map<Integer, Double> result = new HashMap<>(map1);

        for (Map.Entry<Integer, Double> entry : map2.entrySet()) {
            Integer key = entry.getKey();
            Double value2 = entry.getValue() == null ? 0.0 : entry.getValue();
            result.merge(key, value2, Double::sum);
        }

        System.out.println(result); // 输出: {1=13.0, 2=3.0, 3=5.0, 4=0.0}
    }
}
