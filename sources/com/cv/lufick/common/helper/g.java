package com.cv.lufick.common.helper;

import java.util.HashMap;
/* compiled from: ApplicationHelper.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static g f13393a = new g();

    /* renamed from: b  reason: collision with root package name */
    public static HashMap<String, Object> f13394b = new HashMap<>();

    private g() {
    }

    @Deprecated
    public synchronized String a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        f13394b.put(str, obj);
        return str;
    }

    @Deprecated
    public synchronized Object b(String str, boolean z10) {
        if (str == null) {
            return null;
        }
        Object obj = f13394b.get(str);
        if (z10) {
            try {
                f13394b.remove(str);
            } catch (Exception unused) {
            }
        }
        return obj;
    }
}
