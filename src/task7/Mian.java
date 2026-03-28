package task7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;


public class Mian {
    //    Thread safe - bu bir nechta thread bitta objectdan foydalanyotganda natija o'zgarmasa bu thread safe deyiladi. Qisqacha qilib aytganda Race Conditiondan holi bo'lgan thread lar deyiladi.
//    Javada Collections yordamida oddiy collectionlarni thread safe qilsa bo'ladi. Buni synchronized orqali amalga oshiriladi.


    static void main() {
        List<String> list = Collections.synchronizedList(new ArrayList<>());


        list.add("Ali");
        System.out.println();
        list.add("Vali");
        System.out.println();
        list.add("Gani");
        System.out.println();

       synchronized (list){
           Iterator<String> iterator = list.iterator();
           while (iterator.hasNext()){
               System.out.println(iterator.next());
           }
       }
    }
}
