package com.shpp.p2p.cs.asichniy.assignment1;

public class Assignment1Part1 extends ExtendedKarel {
    @Override
    public void run() throws Exception {
        goToDoor();
        takeAllPapers();
        comeBack();
    }

    private void goToDoor() throws Exception {
        moveTowardWall();
        turnRight();
        move();
        turnLeft();
    }

    private void takeAllPapers() throws Exception {
        make2Steps();
        while(beepersPresent()) {
            pickBeeper();
        }
        turnAround();
        make2Steps();
    }

    private void comeBack() throws Exception {
        for (int i = 0; i < 2; ++i) {
            moveTowardWall();
            turnRight();
        }
    }

    private void make2Steps() throws Exception {
        for (int i = 0; i < 2; ++i) {
            move();
        }
    }
}
