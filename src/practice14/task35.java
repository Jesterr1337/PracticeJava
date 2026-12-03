import java.util.*;

public class task35 {
    public static void main(String[] args) throws Exception {
        enum Department{ENGINEERING,DESIGN,MARKETING}EnumMap<Department,TreeMap<String,Double>> payroll=new EnumMap<>(Department.class);for(Department d:Department.values())payroll.put(d,new TreeMap<>());payroll.get(Department.ENGINEERING).put("Іваненко",55000.0);payroll.get(Department.ENGINEERING).put("Петренко",62000.0);payroll.get(Department.DESIGN).put("Коваль",48000.0);payroll.get(Department.DESIGN).put("Мельник",51000.0);payroll.get(Department.MARKETING).put("Шевченко",45000.0);double total=0;for(var e:payroll.entrySet()){double sum=e.getValue().values().stream().mapToDouble(Double::doubleValue).sum();total+=sum;System.out.println(e.getKey()+" "+e.getValue()+" фонд="+sum);}System.out.println("Загальний бюджет="+total);
    }

}
