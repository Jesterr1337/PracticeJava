import java.util.*;

class task26 {
    private static void header(int n, String title) {
        System.out.println("\n========== TASK " + n + ": " + title + " ==========");
    }
        static final class Song {
            private final String title, artist;
            private final int durationSec;
            Song(String title, String artist, int durationSec) {
                if (durationSec < 0) throw new IllegalArgumentException("Тривалість не може бути від'ємною");
                this.title = title; this.artist = artist; this.durationSec = durationSec;
            }
            int getDurationSec() { return durationSec; }
            public boolean equals(Object o) {
                return o instanceof Song s && title.equals(s.title) && artist.equals(s.artist);
            }
            public int hashCode() { return Objects.hash(title, artist); }
            public String toString() { return title + " — " + artist; }
        }
        static class Playlist implements Iterable<Song> {
            private final Set<Song> tracks = new LinkedHashSet<>();
            void add(Song song) { tracks.add(Objects.requireNonNull(song)); }
            Set<Song> getTracksCopy() { return new LinkedHashSet<>(tracks); }
            public Iterator<Song> iterator() {
                return Collections.unmodifiableSet(tracks).iterator();
            }
            int totalDuration() {
                int total = 0;
                for (Song s : this) total += s.getDurationSec();
                return total;
            }
        }
        static void run() {
            header(26, "Playlist із захисним копіюванням");
            Playlist p = new Playlist();
            p.add(new Song("Numb", "Linkin Park", 185));
            p.add(new Song("Believer", "Imagine Dragons", 204));
            p.add(new Song("Numb", "Linkin Park", 185));
            Set<Song> copy = p.getTracksCopy(); copy.clear();
            System.out.println("Треки: " + p.getTracksCopy());
            System.out.println("Тривалість: " + p.totalDuration() + " сек.");
        }
    }
