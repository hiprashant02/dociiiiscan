package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.e6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0865e6 {

    /* renamed from: b  reason: collision with root package name */
    public static final ConcurrentHashMap f22431b = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f22432a;

    public C0865e6(Context context, String str) {
        this.f22432a = context.getSharedPreferences(str, 0);
    }

    public static final C0865e6 a(Context context, String str) {
        return AbstractC0850d6.a(context, str);
    }

    public final void b() {
        SharedPreferences.Editor edit = this.f22432a.edit();
        edit.clear();
        edit.apply();
    }

    public final boolean a(String key) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(key, "key");
        if (this.f22432a.contains(key)) {
            SharedPreferences.Editor edit = this.f22432a.edit();
            edit.remove(key);
            edit.apply();
            return true;
        }
        return false;
    }

    public static void a(C0865e6 c0865e6, String key, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c0865e6.getClass();
        kotlin.jvm.internal.r.g(key, "key");
        SharedPreferences.Editor edit = c0865e6.f22432a.edit();
        edit.putString(key, str);
        if (z10) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static /* synthetic */ void a(C0865e6 c0865e6, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        c0865e6.a(str, i10, z10);
    }

    public final void a(String key, int i10, boolean z10) {
        kotlin.jvm.internal.r.g(key, "key");
        SharedPreferences.Editor edit = this.f22432a.edit();
        edit.putInt(key, i10);
        if (z10) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static /* synthetic */ void a(C0865e6 c0865e6, String str, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c0865e6.a(str, j10, z10);
    }

    public final void a(String key, long j10, boolean z10) {
        kotlin.jvm.internal.r.g(key, "key");
        SharedPreferences.Editor edit = this.f22432a.edit();
        edit.putLong(key, j10);
        if (z10) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static void a(C0865e6 c0865e6, String key, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        c0865e6.getClass();
        kotlin.jvm.internal.r.g(key, "key");
        SharedPreferences.Editor edit = c0865e6.f22432a.edit();
        edit.putBoolean(key, z10);
        if (z11) {
            edit.commit();
        } else {
            edit.apply();
        }
    }
}
