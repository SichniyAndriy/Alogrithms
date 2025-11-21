package com.shpp.p2p.cs.asichniy.assignment1;

public class Assignment1PartReactor extends ExtendedKarel {
    @Override
    public void run() throws Exception {
        if(noBeepersPresent()) {
            cleanSideClosets();
        }

        while(frontIsClear()) {
            move();
            //if beeper present clean both closets
            if(noBeepersPresent() && leftIsClear() && rightIsClear()) {
                cleanSideClosets();
            }
        }
        //come back to start position
        turnAround();
        moveTowardWall();
        turnAround();
    }

    private void cleanSideClosets() throws Exception {
        turnLeft();
        cleanCloset();
        cleanCloset();
        turnRight();
    }

    //method for cleaning one closet and back in the middle
    private void cleanCloset() throws Exception {
        move();
        while(beepersPresent()) {
            pickBeeper();
        }
        turnAround();
        move();
    }
}
