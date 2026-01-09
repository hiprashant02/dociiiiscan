package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
/* compiled from: Utils.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: b  reason: collision with root package name */
    public static final long f19363b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f19364c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d  reason: collision with root package name */
    private static h f19365d;

    /* renamed from: a  reason: collision with root package name */
    private final ed.a f19366a;

    private h(ed.a aVar) {
        this.f19366a = aVar;
    }

    public static h c() {
        return d(ed.b.a());
    }

    public static h d(ed.a aVar) {
        if (f19365d == null) {
            f19365d = new h(aVar);
        }
        return f19365d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g(String str) {
        return f19364c.matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.f19366a.currentTimeMillis();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(com.google.firebase.installations.local.b bVar) {
        if (TextUtils.isEmpty(bVar.b()) || bVar.h() + bVar.c() < b() + f19363b) {
            return true;
        }
        return false;
    }
}
