package edu.luc.etl.cs313.android.simplestopwatch.model.state;

/**
 * The restricted view states have of their surrounding state machine.
 * This is a client-specific interface in Peter Coad's terminology.
 *
 * @author laufer
 */
interface StopwatchSMStateView {

    // transitions: move state machine to another state

    /** Moves to Running State (counting down) */
    void toRunningState();
    /** Moves to Stopped State (time is 0, clock off) */
    void toStoppedState();
    /** Moves to Alarming State (time reached 0, beeping) */
    void toAlarmingState();
    /** Moves to Incrementing State (user is incrementing seconds) */
    void toIncrementingState();

    // actions: what the state asks the state machine to do

    /** Enters initial state (Stopped, time reset to 0) */
    void actionInit();
    /** Sets remaining time and tick count to 0, updates display */
    void actionReset();
    /** add 1 second to remaining time and update display */
    void actionInc();
    /** subtract 1 second from remaining time and update display */
    void actionDec();
    /** sets remaining time in seconds and updates display */
    void actionSetTime(int seconds);
    /** set tick counter to 0 (restarts 3 sec timeout) */
    void actionResetTicks();
    /** count +1 clock tick */
    void actionIncTicks();
    /** start clock, so first tick comes 1 sec from now */
    void actionStart();
    /** stops clock */
    void actionStop();
    /** stops and starts clock, next tick is 1 sec away */
    void actionRestartClock();
    /** Asks adapter to play one beep */
    void actionBeep();
    /** Asks current state to refresh display */
    void actionUpdateView();
    /** @return remaining time in secs */
    int getTime();
    /** @return number of ticks counted since last button click */
    int getTicks();

    // state-dependent UI updates

    /** Sends current remaining time to listener, which displays it */
    void updateUIRuntime();
}
