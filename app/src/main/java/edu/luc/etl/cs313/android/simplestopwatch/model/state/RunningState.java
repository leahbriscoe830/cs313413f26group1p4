package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.R;

/**
 * The timer counts down, and the clock is on.
 * Each tick subtracts 1 second while there is more than 1 second remaining.
 * A tick at time == 1 brings the time to 0, beeps once, and moves to AlarmingState.
 * A button click stops the clock, resets time to 0 and machine moves to StoppedState
 */
class RunningState implements StopwatchState {

    public RunningState(final StopwatchSMStateView sm) {
        this.sm = sm;
    }

    private final StopwatchSMStateView sm;

    @Override
    public void onButtonClick() {
        sm.actionStop(); // cancel, stop clock
        sm.actionReset(); // set time back to 0
        sm.toStoppedState();
    }

    @Override
    public void onTick() {
        if (sm.getTime() > 1) {
            sm.actionDec();
        } else {
            sm.actionDec(); // last second: time becomes 0
            sm.actionBeep();
            sm.toAlarmingState(); // keep clock running because ticks drive the alarm beeps
        }
    }

    @Override
    public void updateView() {
        sm.updateUIRuntime();
    }

    @Override
    public int getId() {
        return R.string.RUNNING;
    }
}