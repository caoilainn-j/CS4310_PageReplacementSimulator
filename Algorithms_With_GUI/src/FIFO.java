import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class FIFO {
    public static AlgorithmOutput run(ArrayList<Integer> reference, int frames) {
        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold
        ArrayList<ArrayList<Integer>> credit = new ArrayList<>();

        // initilize T=0 all ArrayLists to invalid values (no page will have a value of -1)
        ArrayList<Integer> initial = new ArrayList<>();
        for (int f = 0; f < frames; f++) {
            initial.add(-1);
        }
        frameList.add(initial);
        credit.add(initial);

        ArrayList<Integer> currentFrames = new ArrayList<>(initial); // the current frames
        int currentFrame = 0; // is the page referenced the least / first to get replaced
        HashSet<Integer> faults = new HashSet<Integer>(); // keeps track of page faults


        // traverses entire reference string
        for(int i = 0; i < reference.size(); i++) {
            //int page = Integer.parseInt(Character.toString(reference.charAt(i)));
            int page = reference.get(i);
            credit.add(new ArrayList<>(credit.get(credit.size() - 1)));

            // if page cannot be found and we are at last frame to check, replace oldest page
            if (!currentFrames.contains(page)) {
                currentFrames.set(currentFrame, page);
                credit.get(credit.size() - 1).set(currentFrame, i);
                faults.add(frameList.size());

                // check to see if we can simply go to next oldest frame or "loop" back around to frame 0
                if(currentFrame < frames - 1) {
                    currentFrame++;
                }
                else {
                    currentFrame = 0; // the "loop back around"
                }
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
