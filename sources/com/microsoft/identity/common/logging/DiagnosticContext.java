package com.microsoft.identity.common.logging;

import com.microsoft.identity.common.java.logging.IRequestContext;
/* loaded from: classes4.dex */
public class DiagnosticContext {
    public static final String CORRELATION_ID = "correlation_id";
    public static final String THREAD_ID = "thread_id";
    public static final String THREAD_NAME = "thread_name";

    public static void clear() {
        com.microsoft.identity.common.java.logging.DiagnosticContext.INSTANCE.clear();
    }

    public static IRequestContext getRequestContext() {
        return com.microsoft.identity.common.java.logging.DiagnosticContext.INSTANCE.getRequestContext();
    }

    public static void setRequestContext(IRequestContext iRequestContext) {
        com.microsoft.identity.common.java.logging.DiagnosticContext.INSTANCE.setRequestContext(iRequestContext);
    }
}
