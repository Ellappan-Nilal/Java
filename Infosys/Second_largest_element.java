class Second_largest_element {
    public static void main(String[] args){
    int arr[] ={1,2,3,4,5};
    int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                secMax = max;
                max = num;
            } else if (num > secMax && num != max) {
                secMax = num;
            }
        }
        System.out.print(secMax);
    }
}
