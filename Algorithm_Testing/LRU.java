import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class LRU {
    public static void main(String[] args) {

        // this is just an example, should implement something to take in user input, etc. through GUI?
        String reference = "26924217305212957385";
        int frames = 3;

        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold
        // queue implemented to keep track of last-referenced pages
        // queue goes from least referenced (head) to most referenced (tail)
        Queue<Integer> pagesInQueue = new ArrayDeque<>(); 

        for(int i = 0; i < frames; i++) {
            frameList.add(new ArrayList<>()); // adds a new array inside the ArrayList to represent the frame holding a page
        }

        // initilize all ArrayLists to invalid values (no page will have a value of -1)
        for (int i = 0; i < frames; i++) {
            frameList.get(i).add(-1);
        }

        
        int leastReferenced; // is the page referenced the least / first to get replaced
        int faults = 0; // keeps track of number of page faults

        // traverses entire reference string
        for(int i = 0; i < reference.length(); i++) {
            int page = Integer.parseInt(Character.toString(reference.charAt(i))); // new page to be referenced
            int count = 0; // keeps track of what frame we're checking in frameList

            // check every frame when looking to reference a new page
            for(ArrayList<Integer> frame : frameList) {
                // if page is already found in any frame, move its place in queue and break loop
                if(frame.get(0).equals(page)) {
                    // move place in queue (delete old position, push to end)
                    pagesInQueue.remove(page);
                    pagesInQueue.add(page);
                    break;
                }
                // if there is an empty frame and if the page is not already in a frame, simply place page into frame and update queue
                else if(frame.get(0).equals(-1) && !pagesInQueue.contains(page)) {
                    faults++;
                    frame.set(0, page);
                    pagesInQueue.add(page);
                    break;
                }
                // if page cannot be found and we are at last frame to check, replace the page in the frame holding the last referenced page in queue
                else if ((count == frameList.size() - 1) && !pagesInQueue.isEmpty()) {
                    faults++;
                    // check queue and determine oldest
                    leastReferenced = pagesInQueue.poll();
                    // replace the page currently in "oldest frame" with the page in reference string
                    // need to go through all frames, find the frame with the least referenced page, and put new page in that frame
                    for(ArrayList<Integer> f : frameList) {
                        // System.out.println("f: " + f);
                        if(f.get(0) == leastReferenced) {
                            f.set(0, page);
                        }
                    }
                    // update queue
                    pagesInQueue.add(page);
                }
                count++;
            }

            // for display purposes
            System.out.println("At time " + (i + 1) + ":");
            // prints the pages in the queue
            System.out.print("Last-Referenced Page Queue (least to most referenced): ");
            for(int f : pagesInQueue) {
                System.out.print(f + " ");
            }
            System.out.println();
            for(int j = 0; j < frameList.size(); j++) {
                if(frameList.get(j).get(0) != -1) {
                    System.out.println("Frame " + j + " references page " + frameList.get(j).get(0));
                }
                else {
                    System.out.println("Frame " + j + " does not reference a page.");
                }
            }
            System.out.println();
        }

        // prints number of page faults
        System.out.println("Page faults: " + faults); 
    }
}