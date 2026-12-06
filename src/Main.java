public class Main {
    public static void main(String[] args) throws Exception {

        OMasyvas<String> myArray = new OMasyvas<>(3);

        myArray.set(0, "value1");
        myArray.set(1, "value2");
        myArray.set(2, "value3");

        System.out.println(myArray);

        System.out.println(myArray.get(1));
    }
}