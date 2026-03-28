package task6;

import java.util.concurrent.*;

public class Main {
//    Thread pool - bu oldindan yaratilgan va qayta ishlatiladigan threadlar to'plami ya'ni har safar yangi thread yaratmasdan tayyor threaddan foydalanamiz.
//    Nimaga aynan thread pool yaratilgan, sababi har safat yangi thread yaratilsa xotiradan ko'p joy egallayudi kodlar kopayib ketadi va threadlarni boshqarish qiyin boladi shu sababli thread pool qoshilgan
static void main() {
    ExecutorService executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    Executor executor = Executors.newSingleThreadExecutor();
    ScheduledExecutorService scheduledExecutorService =  Executors.newSingleThreadScheduledExecutor();

//    eng ko'p ishlatiladigan thread pool lar shular hisoplanadi.
}
}
