package edu.luc.etl.cs313.android.simplestopwatch.model.state;

import edu.luc.etl.cs313.android.simplestopwatch.common.StopwatchModelListener;
import edu.luc.etl.cs313.android.simplestopwatch.model.clock.ClockModel;
import edu.luc.etl.cs313.android.simplestopwatch.model.time.TimeModel;

/**
 * An implementation of the state machine for the timer.
 *
 * @author laufer
 */
public class DefaultStopwatchStateMachine implements StopwatchStateMachine {

    public DefaultStopwatchStateMachine(final TimeModel timeModel, final ClockModel clockModel) {
        this.timeModel = timeModel;
        this.clockModel = clockModel;
    }

    private final TimeModel timeModel;

    private final ClockModel clockModel;

    private StopwatchState state;

    private StopwatchModelListener listener;

    protected void setState(final StopwatchState state) {
        this.state = state;
        listener.onStateUpdate(state.getId());
    }

    @Override
    public void setModelListener(final StopwatchModelListener listener) {
        this.listener = listener;
    }

    // forward event uiUpdateListener methods to the current state
    // these must be synchronized because events can come from the
    // UI thread or the timer thread
    @Override public synchronized void onTick()      { state.onTick(); }

    @Override public synchronized void onButtonClick() { state.onButtonClick(); }

    @Override public synchronized void onTimeEntered(final int seconds) { state.onTimeEntered(seconds); }

    @Override public void updateUIRuntime() { listener.onTimeUpdate(timeModel.getRuntime()); }

    // known states
    private final StopwatchState STOPPED     = new StoppedState(this);
    private final StopwatchState RUNNING     = new RunningState(this);
    private final StopwatchState ALARMING     = new AlarmingState(this);
    private final StopwatchState INCREMENTING = new IncrementingState(this);

    // transitions
    @Override public void toRunningState()    { setState(RUNNING); }
    @Override public void toStoppedState()    { setState(STOPPED); }
    @Override public void toAlarmingState()    { setState(ALARMING); }
    @Override public void toIncrementingState() { setState(INCREMENTING); }

    // actions
    // each forwards to the time model, clock model, or listener
    @Override public void actionInit()       { toStoppedState(); actionReset(); }
    @Override public void actionStart()      { clockModel.start(); }
    @Override public void actionStop()       { clockModel.stop(); }
    @Override public void actionInc()        { timeModel.incRuntime(); actionUpdateView(); }
    @Override public void actionUpdateView() { state.updateView(); }
    @Override public void actionReset()        { timeModel.resetRuntime(); timeModel.resetTicks(); actionUpdateView(); }
    @Override public void actionDec()          { timeModel.decRuntime(); actionUpdateView(); }
    @Override public void actionSetTime(final int seconds) { timeModel.setRuntime(seconds); actionUpdateView(); }
    @Override public void actionResetTicks()   { timeModel.resetTicks(); }
    @Override public void actionIncTicks()     { timeModel.incTicks(); }
    //restarting makes next tick arrive 1 sec later
    @Override public void actionRestartClock() { clockModel.stop(); clockModel.start(); }
    // sound played by adapter
    @Override public void actionBeep()         { listener.onBeep(); }
    @Override public int  getTime()            { return timeModel.getRuntime(); }
    @Override public int  getTicks()           { return timeModel.getTicks(); }
}
