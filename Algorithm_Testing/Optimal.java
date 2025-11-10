import java.util.ArrayList;

public class Optimal {
    public static void main(String[] args) {
        // this is just an example, should implement something to take in user input, etc. through GUI?
        // String reference = "70120304230321201701";
        String reference = "26924217305212957385";
        int frames = 3;

        ArrayList<ArrayList<Integer>> frameList = new ArrayList<>(); // 2-D ArrayList, keeps track of the frames and what pages they hold
        for(int i = 0; i < frames; i++) {
            frameList.add(new ArrayList<>()); // adds a new array inside the ArrayList to represent the frame holding a page
        }
        // initilize all ArrayLists to invalid values (no page will have a value of -1)
        for (int i = 0; i < frames; i++) {
            frameList.get(i).add(-1);
        }

        int furthestOut = 0; // is the page to be referenced furthest out
        int indexOfFurthestOut = 0; // the placement of the furthest-out page in reference string that is also in frameList
        int faults = 0; // keeps track of number of page faults

        // keeps track of all pages currently in a frame, used to compare which page will
        // be referenced the furthest out in the entire string
        ArrayList<Integer> pagesInFrames = new ArrayList<>();

        // traverses entire reference string
        for(int i = 0; i < reference.length(); i++) {
            int page = Integer.parseInt(Character.toString(reference.charAt(i))); // new page to be referenced
            int count = 0; // keeps track of what frame we're checking in frameList

            // check every frame when looking to reference a new page
            for(ArrayList<Integer> frame : frameList) {
                // if page to be referenced is in frame, continue on
                if (frame.get(0).equals(page)) {
                    break;
                }
                // if there is an empty frame and if the page is not already in a frame, simply place page into frame
                else if (frame.get(0).equals(-1) && !pagesInFrames.contains(page)) {
                    faults++;
                    frame.set(0, page);
                    pagesInFrames.add(page); // add page to all pages currently in a frame
                    indexOfFurthestOut = frameList.indexOf(frame);
                    break;
                }
                // if page cannot be found and we are at last frame to check, replace the page in the frame that has 
                    // the page the furthest out to be called again in reference string
                else if ((count == frameList.size() - 1) && !pagesInFrames.isEmpty()) {
                    int[] checkForFurthest = {-1, -1, -1}; 
                    faults++;
                    // start looking at reference string from one index beyond where we are currently at in string
                    for(int s = i + 1; s < reference.length(); s++) {
                        int next = Integer.parseInt(Character.toString(reference.charAt(s)));
                        furthestOut = 0;
                        // need to look at page in each frame and see if it matches "next," then see where
                            // its page occurs in reference string, noting down its index and adding to ArrayList
                        for(ArrayList<Integer> f : frameList) {
                            if(f.get(0) == next && checkForFurthest[frameList.indexOf(f)] == -1) {
                                checkForFurthest[frameList.indexOf(f)] = s;
                            }
                        }
                    }
                    // after all frames have been looked at, find the one with the largest index
                    // and find the page at that index in reference string
                    for(int o = 0; o < checkForFurthest.length; o++) {
                        // NOTE: if an index in checkForFurthest has a value of -1, it means that it has the 
                            // "furthest out" since it's page does not occur again in reference string and can replace
                            // its value with the page needing to be referenced
                        if(checkForFurthest[o] > furthestOut) {
                            furthestOut = checkForFurthest[o];
                            indexOfFurthestOut = o; // set furthestOut equal to the page at largest value in checkForFurthest
                        }
                        else if(checkForFurthest[o] == -1) {
                            indexOfFurthestOut = o;
                            break;
                        }
                    }  
                    // find index of furthestOut inside pagesInFrames and change the value inside, 
                    // aslo update current frameList
                    furthestOut = frameList.get(indexOfFurthestOut).get(0);
                    frameList.get(indexOfFurthestOut).set(0, page);
                    pagesInFrames.set(indexOfFurthestOut, page);
                    
                }
                count++; // increment what frame we're looking at
            }

            // for display purposes
            System.out.println("At time " + (i + 1) + ":");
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