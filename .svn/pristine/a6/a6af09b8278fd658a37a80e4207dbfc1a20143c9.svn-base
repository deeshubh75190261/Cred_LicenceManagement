package com.credentek.fantailp.config;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;
public class InputSanitizationFilter implements Filter {
    private static final String ALLOWED_CHARACTERS_REGEX = "^[a-zA-Z0-9 ]+$";

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Filter initialization if needed
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        boolean valid = true;

        // Check all request parameters
        for (String paramName : request.getParameterMap().keySet()) {
            String[] paramValues = request.getParameterValues(paramName);
            for (String value : paramValues) {
                if (!value.matches(ALLOWED_CHARACTERS_REGEX)) {
                    valid = false;
                    break;
                }
            }
            if (!valid) break;
        }

        if (valid) {
            chain.doFilter(request, response);
        } else {
            throw new ServletException("Invalid input detected.");
        }
    }

    @Override
    public void destroy() {
        // Cleanup if needed
    }
}
