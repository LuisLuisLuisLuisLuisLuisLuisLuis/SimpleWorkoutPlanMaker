package org.example.workoutplan;

public class ErrorMessageFormatting {

    /**
     * Make this JSON {ErrMsg_User : "YOUR MESSAGE", ErrMsg_Dev : ""}
     * @param errMsgUser YOUR MESSAGE
     * @return the JSON
     */
    public static String makeErrorMsgJSON(String errMsgUser) {
        return "{ErrMsg_User: \"" + errMsgUser +  "\", ErrMsg_Dev:\"";
    }

    /**
     * Make this JSON {ErrMsg_User : "YOUR MESSAGE", ErrMsg_Dev : exception.getMessage()}
     * @param errMsgUser YOUR MESSAGE
     * @return the JSON
     */
    public static String makeErrorMsgJSON(String errMsgUser, Exception exception) {
        return "{ErrMsg_User: \"" + errMsgUser +  "\", ErrMsg_Dev:\"" + exception.getMessage() + "\"";
    }
}
