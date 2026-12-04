package edu.luc.etl.cs313.android.simplestopwatch.model.time;

/**
 * The passive data model of the stopwatch.
 * It does not emit any events.
 *
 * @author laufer
 */
public interface TimeModel {
    void resetRuntime(); // set remaining time to 0
    void incRuntime(); // add 1 sec
    void decRuntime(); // subtract 1 sec
    int getRuntime(); // remaining time in secs
    void resetTicks(); // set tick counter to 0
    void incTicks(); // add 1 tick
    int getTicks(); // ticks since last button click
}
