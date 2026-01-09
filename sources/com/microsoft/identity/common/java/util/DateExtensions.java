package com.microsoft.identity.common.java.util;

import java.util.Date;
/* loaded from: classes4.dex */
public final class DateExtensions {
    private DateExtensions() {
    }

    public static Date createCopy(Date date) {
        if (date != null) {
            return new Date(date.getTime());
        }
        return date;
    }
}
