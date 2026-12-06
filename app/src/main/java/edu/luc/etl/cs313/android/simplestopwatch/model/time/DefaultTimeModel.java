package edu.luc.etl.cs313.android.simplestopwatch.model.time;

import static edu.luc.etl.cs313.android.simplestopwatch.common.Constants.*;

/**
 * An implementation of the timer's data model.
 */
public class DefaultTimeModel implements TimeModel {

    private int runningTime = 0; // remaining secs shown on display

    private int tickCount = 0; // ticks since last click (used for 3 sec timeout)

    @Override
    public void resetRuntime() {
        runningTime = 0;
    }

    @Override
    public void setRuntime(final int time) {
        runningTime = Math.max(0, Math.min(MAX_TIME, time));
    }

    @Override
    public void incRuntime() { if (runningTime < MAX_TIME) runningTime += SEC_PER_TICK; }

    @Override
    public void decRuntime() { if (runningTime > 0) runningTime -= SEC_PER_TICK; }

    @Override
    public int getRuntime() {
        return runningTime;
    }

    @Override public void resetTicks()   { tickCount = 0; }
    @Override public void incTicks()     { tickCount++; }
    @Override public int  getTicks()     { return tickCount; }

}