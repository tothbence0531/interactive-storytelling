package com.recmode.services;

import com.recmode.models.ReadOnlyPlayerState;
import com.recmode.views.*;
import java.util.Random;

public class RandomEventService {

    private final Random random = new Random();

    public void trigger(ReadOnlyPlayerState state) {

        // if (true) {
        //     pickEvent(0, 0); // DEBUG
        //     return;
        // }

        int morality = state.getHumanity() - state.getViolence();
        int truth = state.getTruth();

        double chance = computeChance(morality);
        if (random.nextDouble() >= chance) return;

        pickEvent(morality, truth);
    }

    private double computeChance(int morality) {
        if (morality <= -3) return 0.60;
        if (morality <= 0)  return 0.45;
        if (morality <= 3)  return 0.30;
        return 0.20;
    }

    private void pickEvent(int morality, int truth) {

        // DEBUG
        // if (true) {
        //     new MemoryDumpEventView().execute();
        //     return;
        // }

        // Extrém truth: mindig brain event
        if (Math.abs(truth) >= 3) {
            if (random.nextBoolean()) new BrainTeaseEventView().execute();
            else new AsciiBrainEventView().execute();
            return;
        }

        // Erőszakos játékos: durva eventek
        if (morality <= -3) {
            int pick = random.nextInt(3);
            switch (pick) {
                case 0: new GlitchEventView().execute();        break;
                case 1: new SchizophreniaEventView().execute(); break;
                case 2: new MemoryDumpEventView().execute();    break;
            }
            return;
        }

        // Közepesen sötét
        if (morality <= 0) {
            int pick = random.nextInt(4);
            switch (pick) {
                case 0: new GlitchEventView().execute();     break;
                case 2: new MemoryDumpEventView().execute(); break;
                case 3: new DeviceNameEventView().execute(); break;
            }
            return;
        }

        // Humánus játékos: szelíd eventek
        int pick = random.nextInt(3);
        switch (pick) {
            case 0: new WhisperEventView().execute();    break;
            case 1: new BreathingEventView().execute();  break;
            case 2: new HeartbeatEventView().execute();  break;
        }
    }
}