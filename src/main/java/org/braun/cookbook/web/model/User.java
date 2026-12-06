package org.braun.cookbook.web.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author mbraun
 */
public class User implements Serializable {
    
    private String name;
    
    private String password;
    
    private Set<String> groups;

    public User name(String value) {
        name = value;
        return this;
    }
    
    public User password(String value) {
        password = value;
        return this;
    }
    
    public User groups(String... values) {
        if (groups == null) {
            groups = new HashSet<>();
        }
        if (values != null) {
            for (String value : values) {
                groups.add(value);
            }
        }
        return this;
    }
    
    public User groups(Set<String> values) {
        if (groups == null) {
            groups = new HashSet<>();
        }
        if (values != null) {
            groups.addAll(values);
        }
        return this;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<String> getGroups() {
        return groups;
    }

    public void setGroups(Set<String> groups) {
        this.groups = groups;
    }
}
