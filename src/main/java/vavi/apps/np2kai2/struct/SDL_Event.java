// ported from np2kai: None

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SDL_Event
 */
public final class SDL_Event {

    private SDL_Event() {}

    public static final int SIZEOF = 56;

    /** u32 */
    public static final int type = 0;
    /** struct SDL_CommonEvent */
    public static final int common = 0;
    /** struct SDL_DisplayEvent */
    public static final int display = 0;
    /** struct SDL_WindowEvent */
    public static final int window = 0;
    /** struct SDL_KeyboardEvent */
    public static final int key = 0;
    /** struct SDL_TextEditingEvent */
    public static final int edit = 0;
    /** struct SDL_TextEditingExtEvent */
    public static final int editExt = 0;
    /** struct SDL_TextInputEvent */
    public static final int text = 0;
    /** struct SDL_MouseMotionEvent */
    public static final int motion = 0;
    /** struct SDL_MouseButtonEvent */
    public static final int button = 0;
    /** struct SDL_MouseWheelEvent */
    public static final int wheel = 0;
    /** struct SDL_JoyAxisEvent */
    public static final int jaxis = 0;
    /** struct SDL_JoyBallEvent */
    public static final int jball = 0;
    /** struct SDL_JoyHatEvent */
    public static final int jhat = 0;
    /** struct SDL_JoyButtonEvent */
    public static final int jbutton = 0;
    /** struct SDL_JoyDeviceEvent */
    public static final int jdevice = 0;
    /** struct SDL_JoyBatteryEvent */
    public static final int jbattery = 0;
    /** struct SDL_ControllerAxisEvent */
    public static final int caxis = 0;
    /** struct SDL_ControllerButtonEvent */
    public static final int cbutton = 0;
    /** struct SDL_ControllerDeviceEvent */
    public static final int cdevice = 0;
    /** struct SDL_ControllerTouchpadEvent */
    public static final int ctouchpad = 0;
    /** struct SDL_ControllerSensorEvent */
    public static final int csensor = 0;
    /** struct SDL_AudioDeviceEvent */
    public static final int adevice = 0;
    /** struct SDL_SensorEvent */
    public static final int sensor = 0;
    /** struct SDL_QuitEvent */
    public static final int quit = 0;
    /** struct SDL_UserEvent */
    public static final int user = 0;
    /** struct SDL_SysWMEvent */
    public static final int syswm = 0;
    /** struct SDL_TouchFingerEvent */
    public static final int tfinger = 0;
    /** struct SDL_MultiGestureEvent */
    public static final int mgesture = 0;
    /** struct SDL_DollarGestureEvent */
    public static final int dgesture = 0;
    /** struct SDL_DropEvent */
    public static final int drop = 0;
    /** u8[56] */
    public static final int padding = 0;
}
