package edu.luc.etl.cs313.android.simplestopwatch.model.time;

import static edu.luc.etl.cs313.android.simplestopwatch.common.Constants.*;

/**
 * An implementation of the stopwatch data model.
 */
public class DefaultTimeModel implements TimeModel {

    private int runningTime = 0; // remaining secs shown on display

    private int tickCount = 0; // ticks since last click (used for 3 sec timeout)

    @Override
    public void resetRuntime() {
        runningTime = 0;
    }

    @Override
    public void incRuntime() {
        runningTime = (runningTime + SEC_PER_TICK) % SEC_PER_HOUR;
    }

    @Override
    public void decRuntime() { runningTime--; }

    @Override
    public int getRuntime() {
        return runningTime;
    }

    @Override public void resetTicks()   { tickCount = 0; }
    @Override public void incTicks()     { tickCount++; }
    @Override public int  getTicks()     { return tickCount; }

}