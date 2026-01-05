package eist;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AccessControlList {

    private Map<String, Set<String>> accessControlMap;

    public AccessControlList() {
        accessControlMap = new HashMap<>();
    }

    //TODO: fill accessControlMap instance with the given user and permission information.
    public void grantAccess(String user, String permission) {
        if (!accessControlMap.containsKey(user)) {
            accessControlMap.put(user, new HashSet<>());
        }
        accessControlMap.get(user).add(permission);
    }

    //TODO: check if accessControlMap instance has given user and permission. Return result in a boolean.
    public boolean hasAccess(String user, String permission) {
        return accessControlMap.containsKey(user) && accessControlMap.get(user).contains(permission);
    }

    @Override
    public String toString() {
        return accessControlMap.toString();
    }

    public Map<String, Set<String>> getAccessControlMap() {
        return accessControlMap;
    }

    public void setAccessControlMap(Map<String, Set<String>> accessControlMap) {
        this.accessControlMap = accessControlMap;
    }
}
