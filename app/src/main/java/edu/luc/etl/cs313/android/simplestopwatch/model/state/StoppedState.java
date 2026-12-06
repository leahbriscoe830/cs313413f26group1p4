package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.R;

/**
 * Remaining time is 0 and clock is off.
 * Button click adds the first second, resets the tick count,
 * starts the clock, and moves to IncrementingState.
 */
class StoppedState implements StopwatchState {

    public StoppedState(final StopwatchSMStateView sm) {
        this.sm = sm;
    }

    private final StopwatchSMStateView sm;

    @Override
    public void onButtonClick() {
        sm.actionInc(); // first click, time becomes 1
        sm.actionResetTicks(); // start counting 3 sec timeout from 0
        sm.actionStart(); // start clock so ticks can be counted
        sm.toIncrementingState();
    }

    @Override
    public void onTimeEntered(final int seconds) {
        if (seconds > 0) {
            sm.actionSetTime(seconds);
            sm.actionResetTicks();
            sm.actionStart();
            sm.toRunningState();
        }
    }

    @Override
    public void onTick() {
        // the clock is off while stopped, so ticks are ignored
    }

    @Override
    public void updateView() {
        sm.updateUIRuntime();
    }

    @Override
    public int getId() {
        return R.string.STOPPED;
    }
}
