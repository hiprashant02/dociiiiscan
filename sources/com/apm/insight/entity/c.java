package com.apm.insight.entity;

import com.apm.insight.e;
import com.box.androidsdk.content.models.BoxEvent;
import com.ironsource.da;
/* compiled from: EventBody.java */
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: a  reason: collision with root package name */
    private String f8916a;

    private c(String str) {
        this.f8916a = str;
    }

    public static c a(StackTraceElement stackTraceElement, String str, String str2, String str3, boolean z10, String str4, String str5) {
        c cVar = new c(str5);
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        int lineNumber = stackTraceElement.getLineNumber();
        cVar.a(BoxEvent.FIELD_EVENT_TYPE, (Object) "exception");
        cVar.a("log_type", (Object) str5);
        cVar.a(da.a.f23979d, Long.valueOf(System.currentTimeMillis()));
        cVar.a("crash_time", Long.valueOf(System.currentTimeMillis()));
        cVar.a("class_ref", (Object) className);
        cVar.a("method", (Object) methodName);
        cVar.a("line_num", Integer.valueOf(lineNumber));
        cVar.a("stack", (Object) str);
        cVar.a("exception_type", (Object) 1);
        cVar.a("ensure_type", (Object) str4);
        cVar.a("is_core", Integer.valueOf(z10 ? 1 : 0));
        cVar.a("message", (Object) str2);
        cVar.a("process_name", (Object) com.apm.insight.l.a.d(e.g()));
        cVar.a("crash_thread_name", (Object) str3);
        d.b(cVar.c());
        return cVar;
    }
}
