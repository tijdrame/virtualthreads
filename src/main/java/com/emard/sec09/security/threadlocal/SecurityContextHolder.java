package com.emard.sec09.security.threadlocal;

import com.emard.sec09.security.SecurityContext;
import com.emard.sec09.security.UserRole;

public class SecurityContextHolder {
    public static final SecurityContext ANONYMOUS_CONTEXT = new SecurityContext(0, UserRole.ANONYMOUS);
    private static final ThreadLocal<SecurityContext> contextHolder = ThreadLocal
            .withInitial(()->ANONYMOUS_CONTEXT);

    //private method package
    static void setContext(SecurityContext securityContext){
        contextHolder.set(securityContext);
    }
    static void clear(){
        contextHolder.remove();
    }
    public static SecurityContext getContext(){
        return contextHolder.get();
    }
}
