package edu.luc.etl.cs313.android.simplestopwatch.common;

/**
 * A listener for stopwatch events coming from the UI.
 * The timer has a single multifunction button, so there is a single event.
 *
 * This interface is implemented by the model. The adapter calls it when the user clicks the button.
 *
 * @author laufer
 */
public interface StopwatchUIListener {
    /**
     * Called when the user clicks the button.
     * What the click does depends on the current state.
     */
    void onButtonClick();

    /**
     * Called when the user enters a 2-digit time while stopped.
     */
    void onTimeEntered(int seconds);
}
