package edu.luc.etl.cs313.android.simplestopwatch.common;

/**
 * Constants for the time calculations used by the stopwatch.
 */
public enum Constants {

    ;

    public static final int SEC_PER_TICK = 1;
    public static final int SEC_PER_MIN = 60;
    public static final int SEC_PER_HOUR = 3600;
    public static final int MAX_TIME = 99; // max time the timer can show
    public static final int TICKS_BEFORE_TIMEOUT = 2; // ticks counted before the timeout, 3rd tick -> timeout

}