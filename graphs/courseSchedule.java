import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class courseSchedule {
    class Solution {
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
         List<Integer>[] unlocks = new List[numCourses];   // unlocks[c] = the courses that finishing c unlocks
        int[] prereqsLeft = new int[numCourses];          // prereqsLeft[c] = how many prerequisites c still needs
        List<Integer> takenCourses = new ArrayList<>();   // courses we've managed to take, in order

        // Step 1: build the graph
        for (int[] pair : prerequisites) {                // each pair says "to take pair[0], first take pair[1]"
            int course = pair[0];                         // the course you want to take
            int prereq = pair[1];                         // the course you need first
            if (unlocks[prereq] == null) {                // no list for this prerequisite yet?
                unlocks[prereq] = new ArrayList<>();      // create it the first time we need it
            }
            unlocks[prereq].add(course);                  // finishing prereq brings course closer to unlocked
            prereqsLeft[course]++;                        // course has one more prerequisite to wait for
        }

    
        Queue<Integer> readyToTake = new LinkedList<>();  // courses with all prerequisites done
        for (int c = 0; c < numCourses; c++) {            // check every course
            if (prereqsLeft[c] == 0) {                    // no prerequisites at all?
                readyToTake.add(c);                     // it can be taken right away
            }
        }

        // Step 3: take courses one at a time (BFS)
        while (!readyToTake.isEmpty()) {                  // while some course can be taken
            int current = readyToTake.remove();             // take the next ready course
            takenCourses.add(current);                    // record that we took it

            if (unlocks[current] != null) {               // does finishing it unlock anything?
                for (int next : unlocks[current]) {       // look at each course that depended on it
                    prereqsLeft[next]--;                  // that course has one fewer prerequisite to wait for
                    if (prereqsLeft[next] == 0) {         // all its prerequisites are done now?
                        readyToTake.add(next);          // it's ready to take
                    }
                }
            }
        }

        // Step 4: did we take everything?
        return takenCourses.size() == numCourses;         // if some courses never became ready, there's a cycle
    }
}
}

// Time:  O(V + E). Each course goes through the queue once, and each prerequisite edge is checked once.
// Space: O(V + E) for the graph, the counts array, and the queue.
}
