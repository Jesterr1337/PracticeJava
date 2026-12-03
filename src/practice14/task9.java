import java.util.*;

public class task9 {
    public static void main(String[] args) throws Exception {
        enum OrderStatus{NEW,PROCESSING,SHIPPED,DELIVERED,CANCELLED}EnumMap<OrderStatus,Integer> stats=new EnumMap<>(OrderStatus.class);for(OrderStatus s:OrderStatus.values())stats.put(s,0);OrderStatus[] orders={OrderStatus.NEW,OrderStatus.PROCESSING,OrderStatus.SHIPPED,OrderStatus.NEW,OrderStatus.DELIVERED,OrderStatus.CANCELLED,OrderStatus.PROCESSING,OrderStatus.SHIPPED,OrderStatus.NEW,OrderStatus.DELIVERED};for(OrderStatus s:orders)stats.merge(s,1,Integer::sum);System.out.println(stats);
    }

}
