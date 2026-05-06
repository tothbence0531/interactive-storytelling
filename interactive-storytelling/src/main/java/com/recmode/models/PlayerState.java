package com.recmode.models;

public class PlayerState implements ReadOnlyPlayerState, PlayerStateModifier {
    private int humanity;
    private int violence;
    private int truth;

    @Override
    public int getHumanity() {
        return humanity;
    }

    @Override
    public int getViolence() {
        return violence;
    }

    @Override
    public int getTruth() {
        return truth;
    }

    @Override
    public void setHumanity(int humanity) {
        this.humanity = humanity;
    }

    @Override
    public void setViolence(int violence) {
        this.violence = violence;
    }

    @Override
    public void setTruth(int truth) {
        this.truth = truth;
    }

    @Override
    public void incrementHumanity(int number) {
        this.humanity += number;
    }

    @Override
    public void incrementViolence(int number) {
        this.violence += number;
    }

    @Override
    public void incrementTruth(int number) {
        this.truth += number;
    }

    @Override
    public void decrementHumanity(int number) {
        this.humanity -= number;
    }

    @Override
    public void decrementViolence(int number) {
        this.violence -= number;
    }

    @Override
    public void decrementTruth(int number){
        this.truth -= number;
    }
}