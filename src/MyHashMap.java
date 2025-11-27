import java.util.ArrayList;

// хеш-таблица с закрытым хешированием через цепочки
public class MyHashMap<K, V> {
    private static final int DEFAULT_SIZE = 10;
    // максимальное допустимое число элементов в ячейке
    private static final int MAX_BUCKET_SIZE = 10;

    private ArrayList<ArrayList<MyEntry<K, V>>> map;
    private int size;

    public MyHashMap() {
        this(DEFAULT_SIZE);
    }

    public MyHashMap(int size) {
        if (size <= 0)
            throw new IllegalArgumentException("Некорректный размер: " + size);
        this.map = new ArrayList<>(size);
        this.size = size;
        initBuckets();
    }

    public V put(K key, V value) {
        int index = key.hashCode() % size;
        V oldValue = null;

        if (map.get(index) == null) {
            map.add(index, new ArrayList<>());
        }
        int indexOfKey = -1;
        ArrayList<MyEntry<K, V>> bucket = map.get(index);

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getKey().equals(key)) {
                indexOfKey = i;
                break;
            }
        }
        if (indexOfKey == -1) {
            bucket.add(new MyEntry<>(key, value));
            if (bucket.size() > MAX_BUCKET_SIZE)
                resize();
        } else {
            oldValue = bucket.get(indexOfKey).getValue();
            bucket.get(indexOfKey).setValue(value);
        }
        return oldValue;
    }

    public V get(K key) {
        int index = key.hashCode() % size;

        for (MyEntry<K, V> entry : map.get(index)) {
            if (entry.getKey().equals(key))
                return entry.getValue();
        }
        return null;
    }

    public V remove(K key) {
        int index = key.hashCode() % size;
        V removedValue = null;

        for (MyEntry<K, V> entry : map.get(index)) {
            if (key.equals(entry.getKey())) {
                removedValue = entry.getValue();
                break;
            }
        }
        return removedValue;
    }

    // увеличение количества ячеек в 2 раза
    private void resize() {
        ArrayList<ArrayList<MyEntry<K, V>>> oldMap = map;
        size *= 2;
        map = new ArrayList<>(size);
        initBuckets();

        for (ArrayList<MyEntry<K, V>> bucket : oldMap) {
            for (MyEntry<K, V> entry : bucket) {
                int index = entry.getKey().hashCode() % size;
                map.get(index).add(entry);
            }
        }
    }

    @Override
    public String toString() {
        return "MyHashMap{" +
                "map=" + map.toString() +
                '}';
    }

    private void initBuckets() {
        for (int i = 0; i < size; i++) {
            map.add(i, new ArrayList<>());
        }
    }
}
