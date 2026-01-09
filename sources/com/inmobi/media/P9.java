package com.inmobi.media;

import android.content.Context;
/* loaded from: classes4.dex */
public abstract class P9 {
    public static final boolean a(Context context, String permission) {
        kotlin.jvm.internal.r.g(permission, "permission");
        if (context == null) {
            return false;
        }
        try {
            if (context.checkCallingOrSelfPermission(permission) != 0) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
