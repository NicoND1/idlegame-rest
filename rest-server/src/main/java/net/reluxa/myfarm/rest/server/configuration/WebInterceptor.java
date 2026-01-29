package net.reluxa.myfarm.rest.server.configuration;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * This {@link HandlerInterceptor} logs the request details and the process time for debugging purposes.
 *
 * @author Nico_ND1
 */
@Component
@Log4j2
public class WebInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull Object handler) throws Exception {
        request.setAttribute("process-begin", System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, @NotNull Object handler, Exception ex) throws Exception {
        long processTime = System.currentTimeMillis() - (long) request.getAttribute("process-begin");

        StringBuilder debugMessage = new StringBuilder();
        debugMessage.append("Request completed: ")
            .append("Method=").append(request.getMethod())
            .append(", URL=").append(request.getRequestURL())
            .append(", Status=").append(response.getStatus())
            .append(", RemoteAddress=").append(request.getRemoteAddr())
            .append(", ProcessTime=").append(processTime).append("ms");

        // Include exception details if one was thrown
        if (ex != null) {
            debugMessage.append(", Exception=").append(ex.getClass().getSimpleName())
                .append(", Message=").append(ex.getMessage());
        }

        log.debug(debugMessage.toString());
    }
}
