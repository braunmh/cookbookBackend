package org.braun.cookbook.web.im;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.CustomFormAuthenticationMechanismDefinition;
import jakarta.security.enterprise.authentication.mechanism.http.LoginToContinue;

/**
 *
 * @author mbraun
 */
@CustomFormAuthenticationMechanismDefinition(
  loginToContinue = @LoginToContinue(
          loginPage = "/login.xhtml",
          useForwardToLogin = true,
          errorPage = ""
  )
        
)
@ApplicationScoped
public class AppConfigIm {
}