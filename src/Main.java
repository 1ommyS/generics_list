import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     /*   int a = 5;

        // у оберток есть 'кеширование' для значений от -128 до 127
        Integer aa = 129;
        Integer a2 = 129;
        System.out.println(aa == a2);

        Double b = 5.0;
        Float c = 5.0f;
        Character ch = 'a';
        Short sh = 5;
        Byte bb = 10;
        Long l = 100L;
        Boolean bool = true;

        // класс для работы с дроями с произвольной точностью
        // класс для работы с деньгаим
        BigDecimal bd = new BigDecimal(10.5);

        BoxWithGift<Double, Integer> box = new BoxWithGift<>(b, a);
//        var box2 = new BoxWithGift(l);
//        var box3 = new BoxWithGift(bool);
//        var box4 = new BoxWithGift(sh);


        Double gift = box.getGift();

        box.print("a");
        box.print(3);
        box.print(1.5);*/

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            list.add(i);
        }

//        System.out.println(list);

        var st = System.nanoTime();
        list.remove(100000-1);
        var end = System.nanoTime();

        System.out.println("Удаление с конца заняло " + (end - st) + " ns");
//        System.out.println(list);

//        ArrayList<Integer> list2 = new ArrayList<>();
//        for (int i = 10; i < 200000; i++) {
//            list2.add(i);
//        }
//
////        System.out.println(list2);
//
//        var st2 = System.nanoTime();
//        list2.remove(0);
//        var end2 = System.nanoTime();
//        System.out.println("Удаление с начала заняло " + (end2 - st2) + " ns");


    }
}

// 14542
// 2907917