package relatedtomap;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

        map.put("Java", 1);
        map.put("Spring", 2);
        map.put("WebFlux", 3);

        System.out.println("ConcurrentHashMap: " + map);

        // Concurrent modification
        map.forEach((k, v) -> {
            System.out.println(k + " = " + v);
            if (k.equals("Spring")) {
                map.put("Kafka", 4); // SAFE
            }
        });

        System.out.println("After update: " + map);
    }
}

