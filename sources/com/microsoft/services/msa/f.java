package com.microsoft.services.msa;

import android.text.TextUtils;
/* compiled from: LiveConnectUtils.java */
/* loaded from: classes4.dex */
final class f {
    public static void a(Object obj, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (obj != null) {
                return;
            }
            throw new NullPointerException(String.format("Input parameter '%1$s' is invalid. '%1$s' cannot be null.", str));
        }
        throw new AssertionError();
    }

    public static void b(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            a(str, str2);
            if (!TextUtils.isEmpty(str)) {
                return;
            }
            throw new IllegalArgumentException(String.format("Input parameter '%1$s' is invalid. '%1$s' cannot be empty.", str2));
        }
        throw new AssertionError();
    }
}
