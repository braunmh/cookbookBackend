package org.braun.cookbook.web.ui;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author mbraun
 */
public class BaseBean {

    private HttpServletRequest request;
    private HttpServletResponse response;
    
    protected HttpServletRequest getHttpRequestFromFacesContext() {
        if (request == null) {
            request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        }
        return request;
    }
     
    protected HttpServletResponse getHttpResponseFromFacesContext() {
        if (response == null) {
            response = (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
        }
        return response;
    }
    
    protected void addInfoMessage(String clientId, String message) {
        FacesContext.getCurrentInstance().addMessage(clientId, new FacesMessage(FacesMessage.SEVERITY_INFO, message, message));
    }
    
    protected void addErrorMessage(String clientId, String message) {
        FacesContext.getCurrentInstance().addMessage(clientId, new FacesMessage(FacesMessage.SEVERITY_ERROR, message, message));
    }
    
    protected void addWarnMessage(String clientId, String message) {
        FacesContext.getCurrentInstance().addMessage(clientId, new FacesMessage(FacesMessage.SEVERITY_WARN, message, message));
    }
    
}
