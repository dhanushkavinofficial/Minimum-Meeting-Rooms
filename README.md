# Meeting Room Allocation

A Java implementation of the minimum meeting rooms problem using a greedy algorithm and a min heap.

## Problem
Given an array of half-open meeting intervals `[start, end)`, return the minimum number of rooms needed to schedule all meetings without conflicts. A room becomes available at its meeting's end time.

**Difficulty:** Medium | **Topics:** Arrays, Sorting, Greedy, Priority Queue

## Scope and constraints
- 0 to 100,000 meetings.
- Each interval satisfies `0 <= start < end <= 1,000,000,000`.
- Input may be unsorted. Empty input returns zero.
- Input is assumed valid and non-null; malformed-input validation is outside the algorithm's scope.
- Return the room count, not an assignment of meetings to individual rooms.

## Examples
| Input | Output |
| --- | --- |
| `[[0,30],[5,10],[15,20]]` | 2 |
| `[[7,10],[2,4]]` | 1 |
| `[[1,10],[2,8],[3,6]]` | 3 |
| `[[1,2],[2,3]]` | 1 |
| `[]` | 0 |

## Approach
1. Sort meetings by start time using a shallow copy of the outer array.
2. Maintain a min heap of end times of active meetings.
3. Before processing a meeting, remove all end times less than or equal to its start.
4. Insert the current meeting's end time and record the maximum heap size.

## Correctness
After each insertion, the heap contains exactly the processed meetings active at the current start time. Its size is therefore the number of simultaneous meetings. Any valid schedule needs at least the maximum simultaneous count. Conversely, assigning each new meeting to a free room whenever possible never needs more than that count: a new room is necessary only when all existing rooms are occupied. Thus the maximum heap size is both a lower bound and achievable, and is optimal.

## Complexity
- Time: O(n log n), including sorting and heap operations.
- Auxiliary space: O(n), including the copied array, sorting workspace and heap.
- <img width="427" height="98" alt="image" src="https://github.com/user-attachments/assets/5c4f081b-f439-4936-bf29-248d9107beaf" />


## Repository structure
```text
meeting-room-allocation/
├── MeetingRoomAllocation.java
├── MeetingRoomAllocationTest.java
├── README.md
└── .gitignore
```

## Run locally
Requires JDK 21 (no external dependencies).
```sh
javac MeetingRoomAllocation.java MeetingRoomAllocationTest.java
java MeetingRoomAllocation
java MeetingRoomAllocationTest
```
Expected demo output: `Minimum rooms required: 2`.

## Applications
The interval-overlap model is relevant to room booking, capacity planning and simplified resource scheduling. Real-world schedulers may additionally need priorities, resource constraints and dynamic arrivals.
