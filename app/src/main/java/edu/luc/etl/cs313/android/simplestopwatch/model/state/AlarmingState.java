package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.R;

class AlarmingState implements StopwatchState {

    private final StopwatchSMStateView sm;

    public AlarmingState(final StopwatchSMStateView sm) { this.sm = sm; }

    @Override
    public void onButtonClick() {
        sm.actionReset(); // set time back to 0
        sm.actionResetTicks();
        sm.actionRestartClock();
        sm.toStoppedState();
    }

    @Override
    public void onTick() {
        sm.actionBeep();
    }

    @Override
    public void updateView() {
        sm.updateUIRuntime();
    }

    @Override
    public int getId() {
        return R.string.ALARMING;
    }

}
