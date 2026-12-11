class BrowserHistory {
    ArrayList<String> arr = new ArrayList<>();
    int ptr = 0;
    public BrowserHistory(String homepage) {
        arr.add(homepage);
    }
    public void visit(String url) {
        while (arr.size() > ptr + 1) {
            arr.remove(arr.size() - 1);
        }
        arr.add(url);
        ptr++;
    }
    public String back(int steps) {
        ptr = Math.max(0, ptr - steps);
        return arr.get(ptr);
    }
    public String forward(int steps) {
        ptr = Math.min(arr.size() - 1, ptr + steps);
        return arr.get(ptr);
    }
}