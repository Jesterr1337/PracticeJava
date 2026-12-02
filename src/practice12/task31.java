import java.util.*;

class task31 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static final class Book {
            private final String isbn, title;
            private final int year;
            Book(String isbn, String title, int year) { this.isbn=isbn; this.title=title; this.year=year; }
            int getYear() { return year; }
            String getTitle() { return title; }
            public boolean equals(Object o) { return o instanceof Book b && isbn.equals(b.isbn); }
            public int hashCode() { return isbn.hashCode(); }
            public String toString() { return title + " (" + year + ", ISBN " + isbn + ")"; }
        }
        static void run() {
            header(31, "Бібліотечний каталог");
            Set<Book> unique = new HashSet<>(List.of(
                new Book("111","Java Basics",2018), new Book("222","Algorithms",2012),
                new Book("111","Java Basics — duplicate",2020), new Book("333","Collections",2022),
                new Book("444","Old Java",2010), new Book("555","OOP",2016)));
            TreeSet<Book> sorted = new TreeSet<>(Comparator.comparingInt(Book::getYear).reversed()
                .thenComparing(Book::getTitle));
            sorted.addAll(unique);
            Iterator<Book> it=sorted.iterator();
            while(it.hasNext()) if(it.next().getYear()<2015) it.remove();
            sorted.forEach(System.out::println);
        }
    }
