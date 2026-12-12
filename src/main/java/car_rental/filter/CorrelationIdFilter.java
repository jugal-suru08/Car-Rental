
package car_rental.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.MDC;

import java.io.IOException;
import java.util.UUID;

public class CorrelationIdFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        String correlationId = UUID.randomUUID().toString();

        try {
            MDC.put("correlationId", correlationId);

            HttpServletResponse httpResponse = (HttpServletResponse) response;

            httpResponse.setHeader("X-Correlation-ID", correlationId);

            chain.doFilter(request, response);

        } finally {
            MDC.remove("correlationId");
        }
    }
}
