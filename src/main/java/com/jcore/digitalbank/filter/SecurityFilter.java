package com.jcore.digitalbank.filter;

import com.jcore.digitalbank.tracker.ExecutionTracker;
import jakarta.servlet.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.logging.LogRecord;

@Component
@Order(1)
public class SecurityFilter  implements Filter {

    @Autowired
    private ExecutionTracker tracker;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        tracker.addStep("SecurityFilter: doFilter");
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
