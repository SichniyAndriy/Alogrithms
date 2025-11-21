package com.shpp.p2p.cs.asichniy.assignment1;

import com.shpp.karel.KarelTheRobot;

public class ExtendedKarel extends KarelTheRobot {

    void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }

    void moveTowardWall() throws Exception {
        while(frontIsClear()) {
            move();
        }
    }
}
