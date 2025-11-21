package com.shpp.p2p.cs.asichniy.assignment1;

public class Assignment1Part3 extends ExtendedKarel {
    @Override
    public void run() throws Exception {
        putBeepersOnTheAllCeil();
        turnAround();
        putAllBeepersInFirstCeil();
    }

    private void putBeepersOnTheAllCeil() throws Exception {
        putBeeper();
        if (frontIsClear()) {
            move();
            putBeepersOnTheAllCeil();
        }
    }

    private void putAllBeepersInFirstCeil() throws Exception {
        while(beepersPresent() && frontIsClear()) {
            putBeeperInFirstCeil();
            while (beepersPresent()) {
                move();
            }
            doStepBack();
        }
        turnAround();
    }

    private void putBeeperInFirstCeil() throws Exception {
        pickBeeper();
        moveTowardWall();
        putBeeper();
        turnAround();
        move();
    }

    private void doStepBack() throws Exception {
        turnAround();
        move();
    }
}
