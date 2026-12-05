package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.R;
import static edu.luc.etl.cs313.android.simplestopwatch.common.Constants.*;

/**
 * User is adding seconds, and the clock is on.
 * A button click while time < 98 adds 1 second, resets tick count, and 3-second
 * timeout counts from this
 * A click at time = 98 brings time to maximum of 99, so it beeps
 * and restarts the clock at moves to RunningState.
 * The third tick without a click beeps once and moves to RunningState without changing the display.
 */
class IncrementingState implements StopwatchState {

    public IncrementingState(final StopwatchSMStateView sm) {
        this.sm = sm;
    }

    private final StopwatchSMStateView sm;

    @Override
    public void onButtonClick() {
        // 98 + 1 reaches maximum 99
        if (sm.getTime() < MAX_TIME - 1) {
            sm.actionInc();
            sm.actionResetTicks(); // click to restart timeout
            sm.actionRestartClock(); // next tick is exactly 1 sec after this click
        } else {
            sm.actionInc(); // time is now 99
            sm.actionBeep();
            sm.actionRestartClock(); // so, display first counts down from 1 sec from now
            sm.toRunningState();
        }
    }

    @Override
    public void onTick() {
        // ticks 1 and 2 are counted, and 3rd tick is the timeout
        if (sm.getTicks() < TICKS_BEFORE_TIMEOUT) {
            sm.actionIncTicks();
        } else {
            sm.actionBeep(); // beep once, the display changes on next tick
            sm.toRunningState();
        }
    }

    @Override
    public void updateView() {
        sm.updateUIRuntime();
    }

    @Override
    public int getId() {
        return R.string.INCREMENTING;
    }
}