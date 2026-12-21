public final class MeetingRoomAllocationTest {
    private static void check(String name, int expected, int[][] meetings) {
        int actual = MeetingRoomAllocation.minMeetingRooms(meetings);
        if (actual != expected) {
            throw new AssertionError(name + ": expected " + expected + ", got " + actual);
        }
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        check("Partial overlap", 2, new int[][]{{0,30},{5,10},{15,20}});
        check("Unsorted disjoint", 1, new int[][]{{7,10},{2,4}});
        check("Nested intervals", 3, new int[][]{{1,10},{2,8},{3,6}});
        check("Empty input", 0, new int[][]{});
        check("Single meeting", 1, new int[][]{{1,2}});
        check("Adjacent meetings", 1, new int[][]{{1,2},{2,3}});
        check("Identical intervals", 3, new int[][]{{1,5},{1,5},{1,5}});
        check("Peak before final meeting", 3, new int[][]{{1,4},{1,5},{1,6},{8,9}});
    }
}
