class OrderedStream {
    String[] arr;
    int ptr = 1;
    public OrderedStream(int n) {
        arr = new String[n + 1];
    }
    public List<String> insert(int idKey, String value) {
        List<String> result = new ArrayList<>();
        arr[idKey] = value;
        while (ptr < arr.length && arr[ptr] != null) {
            result.add(arr[ptr]);
            ptr++;
        }
        return result;
    }
}