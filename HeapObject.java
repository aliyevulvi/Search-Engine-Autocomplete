
public class HeapObject implements Comparable<HeapObject> {
    public int[] interval = null;
    public int rank = -1;
    public int frequency = -1;

    public HeapObject(int[] interval, int rank, int frequency) {
        this.interval = interval;
        this.rank = rank;
        this.frequency = frequency;
    }

    public int compareTo(HeapObject other) {
        // Büyük frequency önce gelsin (Max-Heap)
        if (this.frequency != other.frequency) {
            return Integer.compare(other.frequency, this.frequency);
        }
        // Eşitlikte küçük rank önce gelsin
        return Integer.compare(this.rank, other.rank);
    }
}