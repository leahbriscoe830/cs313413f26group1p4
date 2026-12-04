package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.R;

// timer counts down 1 sec per tick
// a click cancels
// reaching 0 starts the alarm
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
        }
        // else: time == 1 -> Alarm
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