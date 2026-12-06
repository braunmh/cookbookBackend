package org.braun.cookbook.web.im;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.security.enterprise.AuthenticationStatus;
import jakarta.security.enterprise.SecurityContext;
import jakarta.security.enterprise.authentication.mechanism.http.AuthenticationParameters;
import jakarta.security.enterprise.credential.Credential;
import jakarta.security.enterprise.credential.Password;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.braun.cookbook.util.DialogBean;
import org.braun.cookbook.util.DialogParameters;
import org.primefaces.PrimeFaces;
import org.primefaces.model.DialogFrameworkOptions;

/**
 *
 * @author mbraun
 */
@Named
@RequestScoped
public class LoginBean implements DialogBean {

    private static final Logger LOG = LogManager.getLogger();
    
    @Inject
    private SecurityContext securityContext;

    @Inject
    private SessionUserBean sessionUserBean;
    
    @Inject
    HttpServletRequest requestCdi;
    
    @NotNull private String username;

    @NotNull private String password;

    public static void openDialog(int innerWidth) {
        DialogFrameworkOptions options = DialogFrameworkOptions.builder()
               .modal(true)
               .minHeight(400)
               .fitViewport(true)
               .responsive(true)
               .resizable(false)
               .draggable(false)
               .closeOnEscape(true)
               .build();
        if (innerWidth < 640) {
            options.setContentWidth(String.valueOf(innerWidth) + "px");
        }
        PrimeFaces.current().dialog().openDynamic("/im/loginDialog", options, 
                DialogParameters.builder()
                .build());
    }
    
    public void login() {
        
        Credential credential = new UsernamePasswordCredential(
          username, new Password(password));
        try {
            HttpServletRequest request = getHttpRequestFromFacesContext();
            HttpServletResponse response = getHttpResponseFromFacesContext();
        AuthenticationStatus status = securityContext
          .authenticate(
            request,
            response,
            withParams(credential));
        switch (status) {
            case AuthenticationStatus.SEND_FAILURE ->  {
                FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Userid or Password invalid", "Userid or Password invalid"));
            }   
            case AuthenticationStatus.SUCCESS -> {
                initUser();
            }
            case SEND_CONTINUE -> {
                initUser();
            }
            default -> {
                LOG.info("Unhandeled AuthenticationStatus {}", status );
            }
        }
        } catch (Exception e) {
            LOG.error("Exception doing Login {}", e.getMessage());
        }
    }
     
    private void initUser() {
        if (securityContext.getCallerPrincipal() == null) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Bitte versuchen Sie es noch einmal", "Bitte versuchen Sie es noch einmal"));
            return;
        }
        securityContext.getCallerPrincipal().getName();
        Set<String> groups = new HashSet<>();
        if (securityContext.isCallerInRole("admin")) {
            groups.add("admin");
        }
        groups.add("user");
        sessionUserBean.authenticate(username, groups);
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Sie wurden angemeldet. Sie können den Dialog schliessen.", "Sie wurden angemeldet. Sie können den Dialog schliessen."));
    }
    HttpServletRequest getHttpRequestFromFacesContext()  {
        return (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
    }
     
    HttpServletResponse getHttpResponseFromFacesContext()  {
        return (HttpServletResponse) FacesContext.getCurrentInstance().getExternalContext().getResponse();
    }
    
     AuthenticationParameters withParams(Credential credential) {
         return new  AuthenticationParameters().credential(credential);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public void onload() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}