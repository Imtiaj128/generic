
public class OMasyvas<T> {

    private T[] array;


    public OMasyvas(int size) {
        array = (T[]) new Object[size];
    }

    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index is out of bounds");
        }

        array[index] = value;
    }

    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index is out of bounds");
        }

        return array[index];
    }

    @Override
    public String toString() {
        String result = "[";

        for (int i = 0; i < array.length; i++) {
            result += i + "=>" + array[i];

            if (i < array.length - 1) {
                result += ", ";
            }
        }

        result += "]";

        return result;
    }
}
