package com.microsoft.identity.common.java.util;

import java.io.PrintWriter;
import java.io.StringWriter;
/* loaded from: classes4.dex */
public class ThrowableUtil {
    public static synchronized String getStackTraceAsString(Throwable th2) {
        String stringWriter;
        synchronized (ThrowableUtil.class) {
            StringWriter stringWriter2 = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter2);
            th2.printStackTrace(printWriter);
            printWriter.flush();
            stringWriter = stringWriter2.toString();
        }
        return stringWriter;
    }
}
