package org.braun.cookbook.web.im;

import jakarta.inject.Inject;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author mbraun
 */
@WebFilter(filterName = "securityFilter", urlPatterns = "*.xhtml")
public class SecurityFilter implements Filter {

    private String redirectTo;
    
    @Inject
    protected SessionUserBean sessionUserBean;
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        redirectTo = filterConfig.getInitParameter("org.braun.security.redirectto");
        if (redirectTo != null && redirectTo.isBlank()) {
            redirectTo = null;
        }
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        if (req instanceof HttpServletRequest request) {
            HttpServletResponse response = (HttpServletResponse) res;
            if (!sessionUserBean.isInitialized()) {
                sessionUserBean.initialize(request);
            }
            if (redirectTo == null) {
                chain.doFilter(req, res);
            } else {
               response.sendRedirect(request.getContextPath() + "/" + redirectTo);
            }
        } else {
            chain.doFilter(req, res);
        }

    }
    
}
