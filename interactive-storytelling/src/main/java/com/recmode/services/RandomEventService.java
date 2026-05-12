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

        double chance = computeChance(morality);
        if (random.nextDouble() >= chance) return;

        pickEvent(morality);
    }

    private double computeChance(int morality) {
        if (morality <= -3) return 0.60;
        if (morality <= 0)  return 0.45;
        if (morality <= 3)  return 0.30;
        return 0.20;
    }

    private void pickEvent(int morality) {


        int threshold = -2;
        
        // if (true) {
        //     //new AsciiBrainEventView().execute();
        //     //Sleep.run(2000);
        //     //new MemoryDumpEventView().execute();
        //     //Sleep.run(2000);
        //     //new BrainTeaseEventView().execute();
        //     //Sleep.run(2000);
        //     //new BreathingEventView().execute();
        //     //Sleep.run(2000);
        //     //new DeviceNameEventView().execute();
        //     //Sleep.run(2000);
        //     //new GlitchEventView().execute();
        //     //Sleep.run(2000);
        //     //new HeartbeatEventView().execute();
        //     //Sleep.run(2000);
        //     //new SchizophreniaEventView().execute();
        //     //Sleep.run(2000);
        //     //new WhisperEventView().execute();
        //     //Sleep.run(2000);
        //     //new FakeCrashEventView().execute();
        //     //Sleep.run(2000);

        //     return;
        // }

        // Below threshold
        if (morality <= threshold) {
            int pick = random.nextInt(4);
            switch (pick) {
                case 0: new AsciiBrainEventView().execute(); break;
                case 1: new HeartbeatEventView().execute();  break;
                case 2: new FakeCrashEventView().execute();  break;
                case 3: new GlitchEventView().execute();     break;
            }
            return;
        }

        // Above threshold
        int pick = random.nextInt(6);
        switch (pick) {
            case 0: new BrainTeaseEventView().execute();   break;
            case 1: new MemoryDumpEventView().execute();   break;
            case 2: new BreathingEventView().execute();    break;
            case 3: new DeviceNameEventView().execute();   break;
            case 4: new SchizophreniaEventView().execute(); break;
            case 5: new WhisperEventView().execute();      break;
        }
    }
}