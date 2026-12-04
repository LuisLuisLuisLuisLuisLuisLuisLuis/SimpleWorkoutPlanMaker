package org.example.workoutplan;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.logging.Level;
import java.util.logging.Logger;

public class APICommunication {

    private static final Logger logger = Logger.getLogger(APICommunication.class.getName());

    /**
     * @param state 0 -> OK. <br> 1 -> Error
     * @param data data string
     * @param dataType type of the data
     * @param errMsgUser explains what went wrong in commonly understandable terms
     * @param errMsgDev explains what went wrong in dev terms, e.g. exception.getMessage()
     */
    private record APIFormat(
            int state,
            Object data,
            String dataType,
            String errMsgUser,
            String errMsgDev
    ) {}

    /**
     * Creates an error API response with the given message.
     * @param errMsgUser An understandable message from which the user can benefit.
     * @return JSON
     */
    public static ResponseEntity<String> makeAPIErrorResponse(String errMsgUser, int status) {
        return makeErrorMsgJSON(errMsgUser, "", status);
    }

    /**
     * Creates an error API response with the given message and exception.
     * @param errMsgUser An understandable message from which the user can benefit.
     * @return JSON
     */
    public static ResponseEntity<String> makeAPIErrorResponse(String errMsgUser, Exception exception, int status) {
        return makeErrorMsgJSON(errMsgUser, exception, status);
    }

    /**
     * Creates an error API response with the given message and exception.
     * @param errMsgUser An understandable message from which the user can benefit.
     * @param errMsgDev A message intended for developers.
     * @return JSON
     */
    public static ResponseEntity<String> makeAPIErrorResponse(String errMsgUser, String errMsgDev, int status) {
        return makeErrorMsgJSON(errMsgUser, errMsgDev, status);
    }

    /**
     * Formats an API response with the given data. If an error occurs when processing the data, an error response will
     * be created.
     * @param data any object
     * @return JSON
     */
    public static ResponseEntity<String> makeAPIResponse(Object data) {
        try {
            APIFormat apiFormat = makeAPIFormat(data);
            String result = Util.ObjectMapper.writeValueAsString(apiFormat);
            logger.log(Level.INFO, "CREATED JSON: " + result);
            return ResponseEntity.status(apiFormat.state).contentType(MediaType.APPLICATION_JSON).body(result);
        } catch (JsonProcessingException jsonProcessingException) {
            return makeErrorMsgJSON("An unexpected error occurred.", jsonProcessingException, 500);
        }
    }

    /**
     * Creates an APIFormat from the given object.
     * @param data any object
     * @return APIFormat
     */
    private static APIFormat makeAPIFormat(Object data) {
        return new APIFormat(
                200,
                data,
                data != null ? data.getClass().getSimpleName() : "null",
                "",
                "");
    }


    private static ResponseEntity<String> makeErrorMsgJSON(String errMsgUser, Exception exception, int status) {
        return makeErrorMsgJSON(errMsgUser, exception.getMessage(), status);
    }

    /**
     * @param errMsgUser An understandable message from which the user can benefit.
     * @param errMsgDev A message intended for developers.
     * @return JSON
     */
    private static ResponseEntity<String> makeErrorMsgJSON(String errMsgUser, String errMsgDev, int status) {
        try {
            String result = Util.ObjectMapper.writeValueAsString(new APIFormat(status,null,null,errMsgUser, errMsgDev));
            logger.log(Level.WARNING, "CREATED ERROR JSON: " + result);
            return ResponseEntity.status(status).contentType(MediaType.APPLICATION_JSON).body(result);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e.getOriginalMessage()); //shouldn't happen since the mapper only needs to transform strings and basic types.
        }
    }
}
