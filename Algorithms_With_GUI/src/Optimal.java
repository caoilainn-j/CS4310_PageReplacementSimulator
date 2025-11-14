import java.util.ArrayList;
import java.util.Arrays;

public class Optimal {
    public static void run() {
        // this is just an example, should implement something to take in user input, etc. through GUI?
        // String reference = "70120304230321201701";
        //String reference = "26924217305212957385";
        ArrayList<Integer> reference = new ArrayList<>(Arrays.asList(4,2,1,7,9,8,3,5,2,6,8,1,0,7,2,4,1,3,5,8));
        int frames = 3;

        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold

        // initialize T=0 all ArrayLists to invalid values (no page will have a value of -1)
        ArrayList<Integer> initial = new ArrayList<>();
        for (int f = 0; f < frames; f++) {
            initial.add(-1);
        }
        frameList.add(initial);

        ArrayList<Integer> currentFrames = new ArrayList<>(initial); // the current frames

        int furthestOut = 0; // is the page to be referenced furthest out
        int indexOfFurthestOut = 0; // the placement of the furthest-out page in reference string that is also in frameList
        int faults = 0; // keeps track of number of page faults

        // traverses entire reference string
        for(int i = 0; i < reference.size(); i++) {
            int page = reference.get(i); // new page to be referenced

            // if page to be referenced is in frame, continue on
            if (currentFrames.contains(page)) {
                // no fault
            }
            // if there is an empty frame and if the page is not already in a frame, simply place page into frame
            else if (currentFrames.contains(-1)) {
                faults++;
                int emptyIndex = currentFrames.indexOf(-1);
                currentFrames.set(emptyIndex, page);
            }
            else {
                faults++;

                for (int j = 0; j < currentFrames.size(); j++) {
                    int currentPage = currentFrames.get(j);
                    int nextUse = -1;

                    for (int k = i + 1; k < reference.size(); k++) {
                        int futurePage = reference.get(k);
                        if (futurePage == currentPage) {
                            nextUse = k;
                            break;
                        }
                    }

                    if (nextUse == -1) {
                        furthestOut = j;
                        break;
                    }

                    if (nextUse > indexOfFurthestOut) {
                        indexOfFurthestOut = nextUse;
                        furthestOut = j;
                    }
                }

                currentFrames.set(furthestOut, page);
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