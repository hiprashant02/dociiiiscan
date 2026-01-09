package com.vungle.ads.internal.util;

import android.os.Build;
import android.webkit.URLUtil;
/* compiled from: Utils.kt */
/* loaded from: classes5.dex */
public final class x {
    public static final x INSTANCE = new x();

    private x() {
    }

    public final boolean isOSVersionInvalid() {
        if (Build.VERSION.SDK_INT < 25) {
            return true;
        }
        return false;
    }

    public final boolean isUrlValid(String str) {
        boolean z10;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return false;
        }
        if (!URLUtil.isHttpsUrl(str) && !URLUtil.isHttpUrl(str)) {
            return false;
        }
        return true;
    }
}
