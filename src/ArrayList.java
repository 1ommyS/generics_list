/*
import java.util.Arrays;

public class ArrayList<T> {
    private T[] elements;
    // size - кол-во элементов, которые не равны null
    private int size = 0;

    // длина массива
    private int capacity = 10;

    public ArrayList(T[] elements, int size, int capacity) {
        this.elements = elements;
        this.size = size;
        this.capacity = capacity;
    }

    public ArrayList() {
        elements = (T[]) new Object[capacity];
    }

    public ArrayList(int capacity) {
        this.capacity = capacity;
        elements = (T[]) new Object[capacity];
    }

    public ArrayList(T[] elements) {
        this.elements = elements;
        capacity = elements.length;

        for (T element : elements) {
            if (element != null) size++;
        }
    }

    public void add(T element) {
        if (element == null) return;

        // проверяем, весь ли массив у нас заполнен
        if (size + 1 == capacity) {
            resize();
        }

        elements[size] = element;
        size++;
    }

    */
/*
    функция, которая увеличивает размер массива в 2 раза:
    1) создаеем новый массив с размером capacity * 2
    2) копируем все элементы из старого массива в новый
    3) говорим, что elements = новый массив
     *//*

    private void resize() {

//        дефолтная реализация
//        capacity = (capacity * 3) / 2 + 1;
        capacity *= 2;
        T[] newArr = (T[]) new Object[capacity];

        for (int i = 0; i < elements.length; i++) {
            newArr[i] = elements[i];
        }
        elements = newArr;
    }

    public void remove(int index) {
        for (int i = index; i < size; i++) {
            elements[i] = elements[i + 1];
        }

        size -= 1;
//        elements[--size] = null;
    }

    public T get(int index) {
        if (index < 0 || index >= capacity) throw new IndexOutOfBoundsException("Индекс за пределами массива");

        return elements[index];
    }

    @Override
    public String toString() {
        return "ArrayList{" +
                "elements=" + Arrays.toString(elements) +
                ", size=" + size +
                ", capacity=" + capacity +
                '}';
    }
}
*/
