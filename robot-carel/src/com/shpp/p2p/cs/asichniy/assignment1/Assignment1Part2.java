package com.shpp.p2p.cs.asichniy.assignment1;

public class Assignment1Part2 extends ExtendedKarel {

    @Override
    public void run() throws Exception {
        goAndCheckFromFloorToCeil();
        while(frontIsClear()) {
            makeOverStep();
            goAndCheckFromFloorToCeil();
        }
        comeBack();
    }

    private void goAndCheckFromFloorToCeil() throws Exception {
        turnLeft();
        putBeeperIfNot();
        while(frontIsClear()) {
            move();
            putBeeperIfNot();
        }
        turnAround();
        moveTowardWall();
        turnLeft();
    }

    private void makeOverStep() throws Exception {
        for (int i = 0; i < 4; ++i) {
            move();
        }
    }

    // put beeper if closet empty
    private void putBeeperIfNot() throws Exception {
        if(noBeepersPresent()) {
            putBeeper();
        }
    }

    // come back to start position
    private void comeBack() throws Exception {
        turnAround();
        moveTowardWall();
        turnAround();
    }
}
