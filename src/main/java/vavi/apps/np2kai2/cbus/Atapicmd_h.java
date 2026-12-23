// ported from np2kai: cbus/atapicmd.h

package vavi.apps.np2kai2.cbus;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * atapicmd.h
 */
@SuppressWarnings("unused")
public final class Atapicmd_h {

    private Atapicmd_h() {}

    public static final int ATAPI_SK_NO_SENSE = 0;
    public static final int ATAPI_SK_RECOVERED_ERROR = 1;
    public static final int ATAPI_SK_NOT_READY = 2;
    public static final int ATAPI_SK_MEDIUM_ERROR = 3;
    public static final int ATAPI_SK_HARDWARE_ERROR = 4;
    public static final int ATAPI_SK_ILLEGAL_REQUEST = 5;
    public static final int ATAPI_SK_UNIT_ATTENTIOn = 6;
    public static final int ATAPI_SK_DATA_PROTECT = 7;
    public static final int ATAPI_SK_ABORTED_COMMAND = 11;
    public static final int ATAPI_SK_MISCOMPARE = 14;
    public static final int ATAPI_SK_MAX = 15;
    public static final int ATAPI_ASC_NO_ADDITIONAL_SENSE_INFORMATION = 0;
    public static final int ATAPI_ASC_PARAMETER_LIST_LENGTH_ERROR = 26;
    public static final int ATAPI_ASC_INVALID_COMMAND_OPERATION_CODE = 32;
    public static final int ATAPI_ASC_INVALID_FIELD_IN_CDB = 36;
    public static final int ATAPI_ASC_NOT_READY_TO_READY_TRANSITION = 40;
    public static final int ATAPI_ASC_POWER_ON_RESET_OR_BUS_DEVICE_RESET_OCCURRED = 41;
    public static final int ATAPI_ASC_SAVING_PARAMETERS_NOT_SUPPORTED = 57;
    public static final int ATAPI_ASC_MEDIUM_NOT_PRESENT = 58;
    public static final int ATAPI_ASC_MEDIUM_NOT_PRESENT_TRAY_CLOSED = 314;
    public static final int ATAPI_ASC_MEDIUM_NOT_PRESENT_TRAY_OPEN = 570;
    public static final int ATAPI_ASC_MAX = 571;
}
