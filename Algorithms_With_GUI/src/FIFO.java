import java.util.ArrayList;
import java.util.Arrays;

public class FIFO {
    public static void run() {
        // this is just an example, should implement something to take in user input, etc. through GUI?
        //String reference = "42179835268107241358";
        ArrayList<Integer> reference = new ArrayList<>(Arrays.asList(4,2,1,7,9,8,3,5,2,6,8,1,0,7,2,4,1,3,5,8));
        int frames = 3;

        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold

        for(int i = 0; i < frames; i++) {
            frameList.add(new ArrayList<>()); // adds a new array inside the ArrayList to represent the frame holding a page
        }

        // initilize T=0 all ArrayLists to invalid values (no page will have a value of -1)
        ArrayList<Integer> initial = new ArrayList<>();
        for (int f = 0; f < frames; f++) {
            initial.add(-1);
        }
        frameList.add(initial);

        ArrayList<Integer> currentFrames = new ArrayList<>(initial); // the current frames
        int currentFrame = 0; // is the page referenced the least / first to get replaced
        int faults = 0; // keeps track of number of page faults

        // traverses entire reference string
        for(int i = 0; i < reference.size(); i++) {
            //int page = Integer.parseInt(Character.toString(reference.charAt(i)));
            int page = reference.get(i);

            // if page cannot be found and we are at last frame to check, replace oldest page
            if (!currentFrames.contains(page)) {
                currentFrames.set(currentFrame, page);
                faults++;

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
