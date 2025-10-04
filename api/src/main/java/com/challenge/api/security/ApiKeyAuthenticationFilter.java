package com.challenge.api.security;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Set;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * API Key Authentication Filter for protecting the REST API.
 * Validates the X-API-KEY header against configured valid API keys.
 */
@Component
@Order(1)
public class ApiKeyAuthenticationFilter implements Filter {

    private static final String API_KEY_HEADER = "X-API-KEY";

    // In a real application, these would come from a database or configuration service
    private static final Set<String> VALID_API_KEYS =
            Set.of("test-api-key-12345");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String requestPath = httpRequest.getRequestURI();
        if (!requestPath.startsWith("/api/")) {
            chain.doFilter(request, response);
            return;
        }

        String apiKey = httpRequest.getHeader(API_KEY_HEADER);

        if (apiKey == null || apiKey.trim().isEmpty()) {
            sendUnauthorizedResponse(httpResponse, "Missing API key. Please provide X-API-KEY header.");
            return;
        }

        if (!VALID_API_KEYS.contains(apiKey)) {
            sendUnauthorizedResponse(httpResponse, "Invalid API key.");
            return;
        }

        chain.doFilter(request, response);
    }

    private void sendUnauthorizedResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter()
                .write(String.format("{\"error\": \"Unauthorized\", \"message\": \"%s\", \"status\": 401}", message));
    }
}
