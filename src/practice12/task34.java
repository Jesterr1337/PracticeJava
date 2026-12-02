import java.util.*;

class task34 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static void run() {
            header(34, "Матричний індекс");
            int[][] matrix={{1,0,3,4,5},{2,7,8,0,1},{3,4,5,6,7},{5,0,3,9,1}};
            TreeSet<Integer> unique=new TreeSet<>();
            Set<Integer> first=new HashSet<>(), last=new HashSet<>();
            List<String> zeroCoordinates=new ArrayList<>();
            for(int r=0;r<matrix.length;r++) for(int c=0;c<matrix[r].length;c++) {
                unique.add(matrix[r][c]);
                if(matrix[r][c]==0) zeroCoordinates.add("[" + r + ", " + c + "]");
                if(r==0) first.add(matrix[r][c]);
                if(r==matrix.length-1) last.add(matrix[r][c]);
            }
            first.retainAll(last);
            ListIterator<String> li=zeroCoordinates.listIterator();
            while(li.hasNext()) {
                String[] parts=li.next().replace("[","").replace("]","").split(", ");
                li.set("[row=" + parts[0] + ", col=" + parts[1] + "]");
            }
            System.out.println("Унікальні значення: " + unique);
            System.out.println("Перетин першого й останнього рядків: " + first);
            System.out.println("Нулі: " + zeroCoordinates);
        }
    }
