package edu.luc.etl.cs313.android.simplestopwatch.model.state;

/**
 * The restricted view states have of their surrounding state machine.
 * This is a client-specific interface in Peter Coad's terminology.
 *
 * @author laufer
 */
interface StopwatchSMStateView {

    // transitions
    void toRunningState();
    void toStoppedState();
    void toAlarmingState();
    void toIncrementingState();

    // actions
    void actionInit();
    void actionReset();
    void actionInc();
    void actionDec();
    void actionResetTicks();
    void actionIncTicks();
    void actionStart();
    void actionStop();
    void actionRestartClock();
    void actionBeep();
    void actionAlarm();
    boolean isTimerZero();
    void actionUpdateView();
    int getTime();
    int getTicks();

    // state-dependent UI updates
    void updateUIRuntime();
}
