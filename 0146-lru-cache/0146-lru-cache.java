class LRUCache {
    HashMap<Integer, Integer> x;
    ArrayList<Integer> y;
    int c;

    public LRUCache(int capacity) {
        x = new HashMap<>();
        y = new ArrayList<>();
        c = capacity;
    }

    public int get(int key) {
        if (!x.containsKey(key)) 
            return -1;
        else {
            y.remove(Integer.valueOf(key));
            y.add(key);
            return x.get(key);
        }
    }

    public void put(int key, int value) {
        if (x.containsKey(key)) {
            y.remove(Integer.valueOf(key)); 
        } else if (c == y.size()) {
            int oldest = y.remove(0);
            x.remove(oldest);        
        }
        x.put(key, value);
        y.add(key);
    }
}