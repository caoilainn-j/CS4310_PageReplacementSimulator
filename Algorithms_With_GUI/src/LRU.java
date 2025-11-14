import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;

public class LRU {
    public static void run() {

        // this is just an example, should implement something to take in user input, etc. through GUI?
        //String reference = "26924217305212957385";
        ArrayList<Integer> reference = new ArrayList<>(Arrays.asList(4,2,1,7,9,8,3,5,2,6,8,1,0,7,2,4,1,3,5,8));
        int frames = 3;

        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold
        // queue implemented to keep track of last-referenced pages
        // queue goes from least referenced (head) to most referenced (tail)
        Queue<Integer> pagesInQueue = new ArrayDeque<>();

        // initialize T=0 with invalid values (-1)
        ArrayList<Integer> initial = new ArrayList<>();
        for (int f = 0; f < frames; f++) {
            initial.add(-1);
        }
        frameList.add(initial);

        int leastReferenced; // is the page referenced the least / first to get replaced
        ArrayList<Integer> currentFrames = new ArrayList<>(initial); // current frame contents
        int faults = 0;

        // traverses entire reference string
        for(int i = 0; i < reference.size(); i++) {
            int page = reference.get(i); // new page to be referenced

            // if page is already found in any frame, move its place in queue
            if (currentFrames.contains(page)) {
                pagesInQueue.remove(page);
                pagesInQueue.add(page);
            }
            // if there is an empty frame and if the page is not already in a frame, simply place page into frame and update queue
            else if (currentFrames.contains(-1)) {
                int emptyIndex = currentFrames.indexOf(-1);
                currentFrames.set(emptyIndex, page);
                faults++;
                pagesInQueue.add(page);
            }
            // if page cannot be found, replace the page in the frame holding the last referenced page in queue
            else if (!pagesInQueue.isEmpty()) {
                faults++;
                // check queue and determine oldest
                leastReferenced = pagesInQueue.poll();
                // replace the page currently in "oldest frame" with the page in reference string
                int indexToReplace = currentFrames.indexOf(leastReferenced);
                currentFrames.set(indexToReplace, page);
                // update queue
                pagesInQueue.add(page);
            }

            frameList.add(new ArrayList<>(currentFrames));
        }

        for (int i = 0; i < frameList.size(); i++) {
            for (int j = 0; j < frameList.get(i).size(); j++) {
                System.out.print(frameList.get(i).get(j));
            }
            System.out.println();
        }

        // prints number of page faults
        System.out.println("Page faults: " + faults);
    }
}