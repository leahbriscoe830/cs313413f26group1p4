package edu.luc.etl.cs313.android.simplestopwatch.model.state;

/**
 * The restricted view states have of their surrounding state machine.
 * This is a client-specific interface in Peter Coad's terminology.
 *
 * @author laufer
 */
interface StopwatchSMStateView {

    // transitions: move state machine to another state
    void toRunningState(); // counting down
    void toStoppedState(); // time is 0, clock off
    void toAlarmingState(); // time reached 0, beeping
    void toIncrementingState(); // user is incrementing seconds

    // actions: what the state asks the state machine to do
    void actionInit();
    void actionReset();
    void actionInc(); // add 1 second and update display
    void actionDec(); // subtract 1 second and update display
    void actionResetTicks(); // set tick counter to 0 (restarts 3 sec timeout)
    void actionIncTicks(); // count +1 clock tick
    void actionStart(); // start 1 sec clock
    void actionStop(); // stop clock
    void actionRestartClock(); // stop and start clock, next tick is 1 sec away
    void actionBeep(); // adapter plays one beep
    boolean isTimerZero(); // True if remaining time is 0
    void actionUpdateView();
    int getTime(); // remaining time in secs
    int getTicks(); // ticks counted since last button click

    // state-dependent UI updates
    void updateUIRuntime();
}
