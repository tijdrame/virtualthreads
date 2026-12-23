package com.emard.sec09.security.scopedvalue;

import com.emard.sec09.security.SecurityContext;
import com.emard.sec09.security.UserRole;

public class SecurityContextHolder {
    public static final SecurityContext ANONYMOUS_CONTEXT = new SecurityContext(0, UserRole.ANONYMOUS);
    private static final ScopedValue<SecurityContext> CONTEXT = ScopedValue.newInstance();

    // package private
    static ScopedValue<SecurityContext> getScopedValue(){
        return CONTEXT;
    }
    public static SecurityContext getContext(){
        return CONTEXT.orElse(ANONYMOUS_CONTEXT);
    }
}
