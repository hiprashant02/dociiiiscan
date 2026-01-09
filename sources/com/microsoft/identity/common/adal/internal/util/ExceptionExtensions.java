package com.microsoft.identity.common.adal.internal.util;

import java.io.PrintWriter;
import java.io.StringWriter;
/* loaded from: classes4.dex */
public final class ExceptionExtensions {
    private ExceptionExtensions() {
    }

    public static String getExceptionMessage(Exception exc) {
        if (exc != null) {
            String message = exc.getMessage();
            if (message == null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                return stringWriter.toString();
            }
            return message;
        }
        return null;
    }
}
