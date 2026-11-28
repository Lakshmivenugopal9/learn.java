class forEach {
    public static void main(String[] args) {
        //foreach is a way of accessing and traversing every element of an array without using the index.
        int[] numbers = {10, 20, 30, 40, 50};
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
