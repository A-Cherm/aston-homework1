public class Main {
    public static void main(String[] args) {
        MyHashMap<Integer, Integer> intMap = new MyHashMap<>();

        System.out.println("get из пустой карты");
        System.out.println(intMap.get(0));
        System.out.println(intMap.get(2));

        System.out.println("Добавление и получение элемента");
        intMap.put(1, 15);
        System.out.println(intMap);
        System.out.println(intMap.get(1));
        System.out.println(intMap.get(11));

        System.out.println("Добавление дубля");
        System.out.println(intMap.put(2, -1));
        System.out.println(intMap.put(2, -1));
        intMap.put(7, 1);
        intMap.put(12, 3);
        System.out.println(intMap);
        System.out.println(intMap.get(2));
        System.out.println(intMap.get(12));

        System.out.println("Удаление элементов");
        intMap.remove(1);
        System.out.println(intMap);
        intMap.remove(2);
        System.out.println(intMap);
        intMap.remove(12);
        System.out.println(intMap);
        intMap.remove(1);
        System.out.println(intMap);

        System.out.println("Удвоение размера при переполнении");
        for (int i = 1; i < 111; i += 10) {
            intMap.put(i, i);
        }
        System.out.println(intMap);
    }
}