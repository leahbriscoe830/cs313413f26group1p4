package edu.luc.etl.cs313.android.simplestopwatch.android;

import android.app.Activity;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Locale;

import edu.luc.etl.cs313.android.simplestopwatch.R;
import edu.luc.etl.cs313.android.simplestopwatch.common.StopwatchModelListener;
import edu.luc.etl.cs313.android.simplestopwatch.model.ConcreteStopwatchModelFacade;
import edu.luc.etl.cs313.android.simplestopwatch.model.StopwatchModelFacade;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import java.io.IOException;

/**
 * A thin adapter component for the stopwatch.
 *
 * @author laufer
 *
 * Forwards button clicks from layout to the model
 * Applies model's updates (time, state name, beep) to the screen
 *
 */
public class StopwatchAdapter extends Activity implements StopwatchModelListener {

    private static String TAG = "stopwatch-android-activity";

    /**
     * The state-based dynamic model.
     */
    private StopwatchModelFacade model;

    private boolean isStopped = true;

    protected void setModel(final StopwatchModelFacade model) {
        this.model = model;
    }

    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        this.setModel(new ConcreteStopwatchModelFacade());
        model.setModelListener(this);

        final EditText timeInput = findViewById(R.id.timeInput);
        timeInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE
                    || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER
                    && event.getAction() == KeyEvent.ACTION_DOWN)) {
                submitTypedTime(timeInput);
                return true;
            }
            return false;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(final Menu menu) {
        getMenuInflater().inflate(R.menu.activity_main, menu);
        return true;
    }

    @Override
    protected void onStart() {
        super.onStart();
        model.start();
    }

    /**
     * Shows remaining time as exactly 2 digits.
     *
     * @param time the remaining time in seconds (0-99)
     */
    public void onTimeUpdate(final int time) {
        runOnUiThread(() -> {
            final TextView display = findViewById(R.id.timeDisplay);
            display.setText(String.format(Locale.getDefault(), "%02d", time));
        });
    }

    /**
     * Shows the name of the current state above the display.
     *
     * @param stateId the string resource id of the state's name
     */
    public void onStateUpdate(final int stateId) {
        //Called by the button's onClick attribute in activity_main.xml.
        // What the click does (increment, cancel, or stop alarm) is decided by the model's current state
        runOnUiThread(() -> {
            final TextView stateName = findViewById(R.id.stateName);
            stateName.setText(getString(stateId));
            final EditText timeInput = findViewById(R.id.timeInput);
            final boolean stopped = getString(stateId).equalsIgnoreCase("Stopped");
            isStopped = stopped;
            timeInput.setEnabled(stopped);
            if (!stopped) {
                timeInput.setText("");
            }
        });
    }

    /** Handles clicks on the button
     * What the click does is decided by the model's current state.
     * @param view the click button
     */
    public void onStartStop(final View view) {
        final EditText timeInput = findViewById(R.id.timeInput);
        if (isStopped && timeInput != null && timeInput.getText().length() > 0) {
            submitTypedTime(timeInput);
        } else {
            model.onButtonClick();
        }
    }

    private void submitTypedTime(final EditText timeInput) {
        final String raw = timeInput.getText().toString().trim();
        if (!raw.isEmpty()) {
            final int seconds = Integer.parseInt(raw);
            timeInput.setText("");
            model.onTimeEntered(seconds);
        }
    }

    /**
     * Plays exactly one beep.
     * Called for the timeout beep,
     * and once per tick when alarm is sounding, making the alarm a series of beeps
     */
    @Override
    public void onBeep() {
        runOnUiThread(this::playDefaultNotification);
    }

    /**
     * plays device's default notification sound once
     */
    protected void playDefaultNotification() {
        final Uri defaultRingtoneUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        final MediaPlayer mediaPlayer = new MediaPlayer();
        final Context context = getApplicationContext();
        try {
            mediaPlayer.setDataSource(context, defaultRingtoneUri);
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build());
            mediaPlayer.prepare();
            //free the player when the sound ends so beeps don't "pile up"
            mediaPlayer.setOnCompletionListener(MediaPlayer::release);
            mediaPlayer.start();
        } catch (final IOException ex) {
            throw new RuntimeException(ex);
        }
    }



}
