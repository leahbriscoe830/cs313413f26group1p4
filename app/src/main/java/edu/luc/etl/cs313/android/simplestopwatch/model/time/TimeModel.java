package edu.luc.etl.cs313.android.simplestopwatch.model.time;

/**
 * The passive data model of the stopwatch.
 * Stores the two extended state variables of the state machine, the remaining time and tick count,
 * and does not emit any events.
 *
 * @author laufer
 */
public interface TimeModel {
    /** sets remaining time to 0 */
    void resetRuntime();
    /** sets remaining time to seconds */
    void setRuntime(int time);
    /** adds 1 sec to remaining time */
    void incRuntime();
    /** subtracts 1 sec from the remaining time */
    void decRuntime();
    /** @return remaining time in secs */
    int getRuntime();
    /** sets tick counter to 0 */
    void resetTicks();
    /** adds 1 tick */
    void incTicks();
    /** @return number of ticks since last button click */
    int getTicks();
}
