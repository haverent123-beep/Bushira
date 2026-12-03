package com.aliya.backend.config;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.IOException;
@Component
public class AdminKeyFilter implements Filter {
  @Value("${app.admin-key:}") private String adminKey;
  @Override public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
    HttpServletRequest req=(HttpServletRequest)request; HttpServletResponse res=(HttpServletResponse)response;
    String path=req.getRequestURI();
    if(path.startsWith("/api/admin/") && !req.getMethod().equalsIgnoreCase("OPTIONS")) {
      String supplied=req.getHeader("X-Admin-Key");
      if(adminKey == null || adminKey.isBlank() || adminKey.equals("change-this-secret") || !adminKey.equals(supplied)) {
        res.setStatus(401); res.setContentType("application/json"); res.getWriter().write("{\"error\":\"Unauthorized. Check X-Admin-Key.\"}"); return;
      }
    }
    chain.doFilter(request,response);
  }
}
