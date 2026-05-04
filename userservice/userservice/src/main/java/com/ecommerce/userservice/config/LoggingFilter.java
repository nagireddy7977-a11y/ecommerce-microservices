package com.ecommerce.userservice.config;

import com.sun.net.httpserver.HttpExchange;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.xml.crypto.dsig.spec.XPathType;
import java.io.IOException;

@Slf4j
@Component
public class LoggingFilter implements Filter {
    @Override
    public  void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)throws IOException, ServletException {
        HttpServletRequest req=(HttpServletRequest) request;
        log.info("Incoming Request: {} {}",req.getMethod(),req.getRequestURI());
        chain.doFilter(request,response);
        log.info("Request Completed: {} {}",req.getMethod(),req.getRequestURI());
    }


}
