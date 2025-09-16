import java.util.ArrayList;
import java.util.List;

public class DeliveryServiceMap<K, V> {
    protected List<DeliveryCostPair<K, V>> pairs = new ArrayList<>();

    public void put(K key, V value) {
        for (DeliveryCostPair<K, V> kv : pairs) {
            if (kv.getKey().equals(key)) {
                kv.setValue(value);
                return;
            }
        }
        DeliveryCostPair<K, V> newKv = new DeliveryCostPair<>(key, value);
        pairs.add(newKv);
    }

    public V get(K key) {
        for (DeliveryCostPair<K, V> kv : pairs) {
            if (kv.getKey().equals(key)) {
                return kv.getValue();
            }
        }
        return null;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public int size() {
        return pairs.size();
    }
}