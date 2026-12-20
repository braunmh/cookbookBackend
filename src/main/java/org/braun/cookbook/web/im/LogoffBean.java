package org.braun.cookbook.web.im;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.braun.cookbook.web.ui.BaseBean;

/**
 *
 * @author mbraun
 */
@Named("logoffBeanCB")
@RequestScoped
public class LogoffBean extends BaseBean {
    
    private static final Logger LOG = LogManager.getLogger();
    
    public void logoff() {
        HttpSession session = getHttpRequestFromFacesContext().getSession(false);
        if (session != null) {
            session.invalidate();
        }
        try {
            getHttpRequestFromFacesContext().logout();
        } catch (ServletException e) {
            LOG.error(e.getMessage(), e);
        }
    }
    
}
