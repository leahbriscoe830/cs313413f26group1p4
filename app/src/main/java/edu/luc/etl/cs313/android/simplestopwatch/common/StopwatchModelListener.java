package edu.luc.etl.cs313.android.simplestopwatch.common;

/**
 * A listener for UI update events.
 * This interface is typically implemented by the adapter, with the
 * events coming from the model.
 *
 * @author laufer
 */
public interface StopwatchModelListener {

    /**
     * Called when the displayed time changes.
     *
     * @param timeValue the remaining time in seconds (0 to 99)
     */
    void onTimeUpdate(int timeValue);

    /** called when the state changes
     *
     * @param stateId string resource id of the new state's name
     */
    void onStateUpdate(int stateId);

    /** called when one beep should be played */
    void onBeep();
}
