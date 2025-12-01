# Page Replacement Algorithm Simulation

Note: This project was developed in IntelliJ IDEA using its build tools

## Getting Started

When the program is first open, there will be 4 visible inputs

- Reference String
- Number of Frames
- Algorithm Selection
- Run

The reference string should be comma separated. Any invalid request in the reference string will be set to a request for 0. The reference string will have requests read from left to right with the first request coming in at time 1. The program will assume all frames are empty initially.

The number of frames can be any int of at least one and is guarded to this standered at the input level.

The choice between FIFO, LRU, or Optimal is made through radio buttons.

After all other inputs are to the user's satisfaction, clicking Run will update the below table.

## Reading the Table

The table divided into 4 vertical sections, the Time, Request (RS), Frames, and Faults. Time and Requests line up with eachother and reflect the Reference String input. At each time, empty frames are marked with grey, just updated frames are marked with yellow, frames that have not changed are marked with white, and an "!" in the Faults row marks a fault occured. To know why a given Frame x Time cell hold the value it does, simply hover the cursor over and the cell at fault will be darkened along with the hovered cell.
