import java.util.ArrayList;

public class FIFO {
    // should restructure better as a class, just kind of runs an example right now
    public static void main(String[] args) {

        // this is just an example, should implement something to take in user input, etc. through GUI?
        String reference = "42179835268107241358";
        int frames = 3;

        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold
        
        for(int i = 0; i < frames; i++) {
            frameList.add(new ArrayList<>()); // adds a new array inside the ArrayList to represent the frame holding a page
        }

        // initilize all ArrayLists to invalid values (no page will have a value of -1)
        for (int i = 0; i < frames; i++) {
            frameList.get(i).add(-1);
        }

        
        int currentFrame = 0; // is the page referenced the least / first to get replaced
        int faults = 0; // keeps track of number of page faults

        // traverses entire reference string
        for(int i = 0; i < reference.length(); i++) {
            int page = Integer.parseInt(Character.toString(reference.charAt(i)));
            
            int count = 0; // keeps track of what frame we're checking in frameList
            for(ArrayList<Integer> frame : frameList) {
                // if page is already found in any frame, continue on
                if(frame.get(0).equals(page)) {
                    break;
                }
                // if page cannot be found and we are at last frame to check, replace oldest page
                else if(count == frameList.size() - 1) {
                    frameList.get(currentFrame).set(0, page);
                    faults++;

                    // check to see if we can simply go to next oldest frame or "loop" back around to frame 0
                    if(currentFrame < frames - 1) {
                        currentFrame++;
                    }
                    else {
                        currentFrame = 0; // the "loop back around"
                    }
                }
                count++;
            }

            // for display purposes
            System.out.println("At time " + (i + 1) + ":");
            for(int j = 0; j < frameList.size(); j++) {
                if(frameList.get(j).get(0) != -1) {
                    System.out.println("Frame " + j + " holds page " + frameList.get(j).get(0));
                }
                else {
                    System.out.println("Frame " + j + " does not hold a page.");
                }
            }
            System.out.println();
        }

        // prints number of page faults
        System.out.println("Page faults: " + faults);
        
    }
}