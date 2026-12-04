package org.example.workoutplan;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;

@Controller
public class CustomErrorController implements ErrorController {

    Logger logger = Logger.getLogger(CustomErrorController.class.getName());

    @RequestMapping("/error")
    public Object handleError(HttpServletRequest request) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        String originalUri = (String) request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
        Object errorMessageObj = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
        String errorMessage = errorMessageObj != null ? errorMessageObj.toString() : "Unknown error";

        int statusCode = status != null ? Integer.parseInt(status.toString()) : 500;

        logger.log(Level.WARNING, "status="+status);
        logger.log(Level.WARNING, originalUri);

        if (originalUri.startsWith("/api")) {
            String msg = statusCode == 404 ? "This page does not exist: " + originalUri : errorMessage;
            return APICommunication.makeAPIErrorResponse(msg, statusCode);
        } else {
            if (statusCode == 404) return "forward:/error.html";
            else return "redirect:/error.html?reason=" + URLEncoder.encode(errorMessage, StandardCharsets.UTF_8);
        }
    }
}
