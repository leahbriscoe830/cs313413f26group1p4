package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.R;

// an alarm sound plays at each tick
// a click stops the alarm sound, resets the clock,
// and returns the model to the Stopped state

class AlarmingState implements StopwatchState {

    private final StopwatchSMStateView sm;

    public AlarmingState(final StopwatchSMStateView sm) { this.sm = sm; }

    @Override
    public void onButtonClick() {
        sm.actionStop(); // stop the clock to reset ticking
        sm.actionReset(); // set time back to 0
        sm.toStoppedState(); // stop alarming and switch to stopped state
    }

    @Override
    public void onTick() {
        sm.actionBeep(); // continuously play alarm sound on tick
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
