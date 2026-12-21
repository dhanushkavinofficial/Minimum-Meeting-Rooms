import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public final class MeetingRoomAllocation {
    private MeetingRoomAllocation() {}

    public static int minMeetingRooms(int[][] intervals) {
        int[][] meetings = intervals.clone();
        Arrays.sort(meetings, Comparator.comparingInt(meeting -> meeting[0]));
        PriorityQueue<Integer> endTimes = new PriorityQueue<>();
        int peakRooms = 0;

        for (int[] meeting : meetings) {
            // Release every room whose meeting has already ended.
            while (!endTimes.isEmpty() && endTimes.peek() <= meeting[0]) {
                endTimes.poll();
            }
            endTimes.offer(meeting[1]);
            peakRooms = Math.max(peakRooms, endTimes.size());
        }
        return peakRooms;
    }

    public static void main(String[] args) {
        int[][] meetings = {{0, 30}, {5, 10}, {15, 20}};
        System.out.println("Minimum rooms required: " + minMeetingRooms(meetings));
    }
}
