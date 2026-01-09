package com.cv.lufick.common.helper;

import android.content.ContentValues;
/* compiled from: SyncDataToScope.java */
/* loaded from: classes2.dex */
public class t4 {
    public static void a(String str) {
        try {
            ContentValues d10 = w2.d(str, false);
            if (d10 != null) {
                com.cv.lufick.cloudsystem.sync.b0.a(d10, false, null);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
