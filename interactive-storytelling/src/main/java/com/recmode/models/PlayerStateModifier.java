package com.recmode.models;

public interface PlayerStateModifier {
    void setHumanity(int humanity);
    void setViolence(int violence);
    void setTruth(int truth);

    void incrementHumanity(int number);
    void incrementViolence(int number);
    void incrementTruth(int number);

    void decrementHumanity(int number);
    void decrementViolence(int number);
    void decrementTruth(int number);
}
