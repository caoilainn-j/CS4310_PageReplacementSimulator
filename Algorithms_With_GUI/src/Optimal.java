import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Optimal {
    public static AlgorithmOutput run(ArrayList<Integer> reference, int frames) {
        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold
        ArrayList<ArrayList<Integer>> credit = new ArrayList<>();

        // initialize T=0 all ArrayLists to invalid values (no page will have a value of -1)
        ArrayList<Integer> initial = new ArrayList<>();
        for (int f = 0; f < frames; f++) {
            initial.add(-1);
        }
        frameList.add(initial);
        credit.add(initial);

        ArrayList<Integer> currentFrames = new ArrayList<>(initial); // the current frames

        int furthestOut = 0; // is the page to be referenced furthest out
        int indexOfFurthestOut = 0; // the placement of the furthest-out page in reference string that is also in frameList
        HashSet<Integer> faults = new HashSet<Integer>(); // keeps track of page faults

        // traverses entire reference string
        for(int i = 0; i < reference.size(); i++) {
            int page = reference.get(i); // new page to be referenced
            credit.add(new ArrayList<>(credit.get(credit.size() - 1)));

            // if page to be referenced is in frame, continue on
            if (currentFrames.contains(page)) {
                // no fault
            }
            // if there is an empty frame and if the page is not already in a frame, simply place page into frame
            else if (currentFrames.contains(-1)) {
                faults.add(frameList.size());
                int emptyIndex = currentFrames.indexOf(-1);
                currentFrames.set(emptyIndex, page);
                credit.get(credit.size() - 1).set(emptyIndex, i);
            }
            else {
                faults.add(frameList.size());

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
                    } else {
                        credit.get(credit.size() - 1).set(j, nextUse);
                    }

                    if (nextUse > indexOfFurthestOut) {
                        indexOfFurthestOut = nextUse;
                        furthestOut = j;
                    }
                }

                credit.get(credit.size() - 1).set(furthestOut, i);
                currentFrames.set(furthestOut, page);
            }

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