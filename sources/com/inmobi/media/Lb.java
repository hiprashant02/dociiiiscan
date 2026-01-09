package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.b9;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class Lb {

    /* renamed from: a  reason: collision with root package name */
    public static final Lb f21688a = new Lb();

    /* renamed from: b  reason: collision with root package name */
    public static String f21689b = null;

    /* renamed from: c  reason: collision with root package name */
    public static String f21690c = "dir";

    public static final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f21690c = str;
    }

    public static /* synthetic */ void b() {
    }

    public static final String c() {
        return "10.8.3";
    }

    public static final String d() {
        return f21690c;
    }

    public static final String f() {
        return f21689b;
    }

    public static final void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f21689b = str;
    }

    public static final String a() {
        return !TextUtils.isEmpty("") ? "pr-SAND-10.8.3-20250505-" : "pr-SAND-10.8.3-20250505";
    }

    public final String a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6 a10 = AbstractC0850d6.a(context, "sdk_version_store");
        kotlin.jvm.internal.r.g("sdk_version", b9.h.W);
        return a10.f22432a.getString("sdk_version", null);
    }

    public final boolean b(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6 a10 = AbstractC0850d6.a(context, "sdk_version_store");
        kotlin.jvm.internal.r.g("db_deletion_failed", b9.h.W);
        return a10.f22432a.getBoolean("db_deletion_failed", false);
    }

    public final void a(Context context, String str) {
        kotlin.jvm.internal.r.g(context, "context");
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6.a(AbstractC0850d6.a(context, "sdk_version_store"), "sdk_version", str, false, 4, (Object) null);
    }

    public final void a(Context context, boolean z10) {
        kotlin.jvm.internal.r.g(context, "context");
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6.a(AbstractC0850d6.a(context, "sdk_version_store"), "db_deletion_failed", z10, false, 4, (Object) null);
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }
}
