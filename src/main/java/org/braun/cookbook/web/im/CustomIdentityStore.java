package org.braun.cookbook.web.im;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.credential.Credential;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.security.enterprise.identitystore.CredentialValidationResult;
import jakarta.security.enterprise.identitystore.IdentityStore;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.braun.cookbook.web.model.User;

/**
 *
 * @author mbraun
 */
@ApplicationScoped
public class CustomIdentityStore implements IdentityStore {
    // init from a file or harcoded
    private Map<String, User> users = new HashMap<>();

    @PostConstruct
    public void init() {
        users.put("mbraun", new User().groups("admin", "user").name("mbraun").password("gesa0403"));
        users.put("bherrmannek", new User().groups("user").name("bherrmannek").password("sunny"));
    }
    
    @Override
    public int priority() {
        return 90;
    }

    @Override
    public Set<ValidationType> validationTypes() {
        return EnumSet.of(ValidationType.VALIDATE, ValidationType.PROVIDE_GROUPS);
    }

    @Override
    public CredentialValidationResult validate(Credential credential) {
        if (credential instanceof UsernamePasswordCredential upc) {
            User user = users.get(upc.getCaller());
            if (user.getPassword().equals(upc.getPasswordAsString())) {
                return new CredentialValidationResult(user.getName(), user.getGroups());
            } else {
                return CredentialValidationResult.INVALID_RESULT;
            }
        } 
        
        return CredentialValidationResult.INVALID_RESULT;
    }

    @Override
    public Set<String> getCallerGroups(CredentialValidationResult validationResult) {
        return (validationResult == null) ? Collections.emptySet() : validationResult.getCallerGroups();
    }
}