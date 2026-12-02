import java.util.*;

class task30 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        interface ElementFilter<T> { boolean accept(T element); }
        static class FilteredIterator<T> implements Iterator<T> {
            private final Iterator<T> source;
            private final ElementFilter<T> filter;
            private T next;
            private boolean ready;
            FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
                this.source=source; this.filter=filter; advance();
            }
            private void advance() {
                ready=false; next=null;
                while (source.hasNext()) {
                    T candidate=source.next();
                    if (filter.accept(candidate)) { next=candidate; ready=true; break; }
                }
            }
            public boolean hasNext() { return ready; }
            public T next() {
                if (!ready) throw new NoSuchElementException();
                T result=next; advance(); return result;
            }
            public void remove() { throw new UnsupportedOperationException("Видалення не підтримується"); }
        }
        static class Student {
            final String name; final double gpa;
            Student(String name, double gpa) { this.name=name; this.gpa=gpa; }
            public String toString() { return name + "(" + gpa + ")"; }
        }
        static <T> List<T> collect(Iterator<T> it) {
            List<T> out=new ArrayList<>(); while(it.hasNext()) out.add(it.next()); return out;
        }
        static void run() {
            header(30, "FilteredIterator");
            List<Student> students=List.of(new Student("Anna",95),new Student("Oleh",82),new Student("Marta",91));
            System.out.println("GPA >= 90: " + collect(new FilteredIterator<>(students.iterator(), s -> s.gpa >= 90)));
            Set<Integer> nums=new LinkedHashSet<>(List.of(7,10,14,21,25,28));
            System.out.println("Кратні 7: " + collect(new FilteredIterator<>(nums.iterator(), n -> n % 7 == 0)));
        }
    }
