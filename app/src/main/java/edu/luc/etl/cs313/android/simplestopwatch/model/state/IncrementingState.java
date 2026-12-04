package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.R;

class IncrementingState implements StopwatchState {

    public IncrementingState(final StopwatchSMStateView sm) {
        this.sm = sm;
    }

    private final StopwatchSMStateView sm;

    @Override
    public void onButtonClick() {
        if (sm.getTime() < 98) {
            sm.actionInc();
            sm.actionResetTicks();
        } else {
            sm.actionInc();
            sm.actionBeep();
            sm.actionRestartClock();
            sm.toRunningState();
        }
    }

    @Override
    public void onTick() {
        if (sm.getTicks() < 2) {
            sm.actionIncTicks();
        } else {
            sm.actionBeep();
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