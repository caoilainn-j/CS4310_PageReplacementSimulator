import java.util.*;

public class LRU {
    public static AlgorithmOutput run(ArrayList<Integer> reference, int frames) {
        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold
        ArrayList<ArrayList<Integer>> credit = new ArrayList<>();
        // queue implemented to keep track of last-referenced pages
        // queue goes from least referenced (head) to most referenced (tail)
        Queue<Integer> pagesInQueue = new ArrayDeque<>();

        // initialize T=0 with invalid values (-1)
        ArrayList<Integer> initial = new ArrayList<>();
        for (int f = 0; f < frames; f++) {
            initial.add(-1);
        }
        frameList.add(initial);
        credit.add(initial);

        int leastReferenced; // is the page referenced the least / first to get replaced
        ArrayList<Integer> currentFrames = new ArrayList<>(initial); // current frame contents
        HashSet<Integer> faults = new HashSet<Integer>(); // keeps track of page faults

        // traverses entire reference string
        for(int i = 0; i < reference.size(); i++) {
            int page = reference.get(i); // new page to be referenced
            credit.add(new ArrayList<>(credit.get(credit.size() - 1)));

            // if page is already found in any frame, move its place in queue
            if (currentFrames.contains(page)) {
                pagesInQueue.remove(page);
                pagesInQueue.add(page);
            }
            // if there is an empty frame and if the page is not already in a frame, simply place page into frame and update queue
            else if (currentFrames.contains(-1)) {
                int emptyIndex = currentFrames.indexOf(-1);
                currentFrames.set(emptyIndex, page);
                faults.add(frameList.size());
                pagesInQueue.add(page);
            }
            // if page cannot be found, replace the page in the frame holding the last referenced page in queue
            else if (!pagesInQueue.isEmpty()) {
                faults.add(frameList.size());
                // check queue and determine oldest
                leastReferenced = pagesInQueue.poll();
                // replace the page currently in "oldest frame" with the page in reference string
                int indexToReplace = currentFrames.indexOf(leastReferenced);
                currentFrames.set(indexToReplace, page);
                // update queue
                pagesInQueue.add(page);
            }

            credit.get(credit.size() - 1).set(currentFrames.indexOf((Integer) page), i);
            frameList.add(new ArrayList<>(currentFrames));
        }

        /*
        for (int i = 0; i < frameList.size(); i++) {
            for (int j = 0; j < frameList.get(i).size(); j++) {
                System.out.print(frameList.get(i).get(j));
            }
            System.out.println();
        }


        // prints number of page faults
        System.out.println("Page faults: " + faults.size());
        */

        AlgorithmOutput algorithmOutput = new AlgorithmOutput();
        algorithmOutput.frameList = frameList;
        algorithmOutput.faults = faults;
        algorithmOutput.credit = credit;
        return algorithmOutput;
    }
}