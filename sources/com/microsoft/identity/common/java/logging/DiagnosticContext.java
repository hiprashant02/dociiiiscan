package com.microsoft.identity.common.java.logging;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
/* loaded from: classes4.dex */
public enum DiagnosticContext {
    INSTANCE;
    
    public static final String CORRELATION_ID = "correlation_id";
    public static final String THREAD_ID = "thread_id";
    public static final String THREAD_NAME = "thread_name";
    private final transient ThreadLocal<IRequestContext> REQUEST_CONTEXT_THREAD_LOCAL = new AnonymousClass1();

    /* renamed from: com.microsoft.identity.common.java.logging.DiagnosticContext$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends ThreadLocal<IRequestContext> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: initialValue */
        public IRequestContext initialValue2() {
            RequestContext requestContext = new RequestContext();
            requestContext.put("thread_id", String.valueOf(Thread.currentThread().getId()));
            requestContext.put("thread_name", Thread.currentThread().getName());
            requestContext.put("correlation_id", TelemetryEventStrings.Value.UNSET);
            return requestContext;
        }
    }

    DiagnosticContext() {
    }

    public void clear() {
        this.REQUEST_CONTEXT_THREAD_LOCAL.remove();
    }

    public IRequestContext getRequestContext() {
        return this.REQUEST_CONTEXT_THREAD_LOCAL.get();
    }

    public void setRequestContext(IRequestContext iRequestContext) {
        if (iRequestContext == null) {
            clear();
            return;
        }
        iRequestContext.put("thread_id", String.valueOf(Thread.currentThread().getId()));
        iRequestContext.put("thread_name", Thread.currentThread().getName());
        this.REQUEST_CONTEXT_THREAD_LOCAL.set(iRequestContext);
    }
}
