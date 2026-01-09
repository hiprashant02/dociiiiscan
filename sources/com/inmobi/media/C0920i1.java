package com.inmobi.media;

import android.app.Application;
import android.content.Context;
import java.util.LinkedHashSet;
/* renamed from: com.inmobi.media.i1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0920i1 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0920i1 f22552a = new C0920i1();

    /* renamed from: b  reason: collision with root package name */
    public static LinkedHashSet f22553b;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f22554c;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
        if (r0.importance != 100) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(com.inmobi.media.C0920i1 r2, android.content.Context r3) {
        /*
            r2.getClass()
            java.lang.String r2 = "activity"
            java.lang.Object r2 = r3.getSystemService(r2)     // Catch: java.lang.Exception -> L41
            java.lang.String r0 = "null cannot be cast to non-null type android.app.ActivityManager"
            kotlin.jvm.internal.r.e(r2, r0)     // Catch: java.lang.Exception -> L41
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2     // Catch: java.lang.Exception -> L41
            java.util.List r2 = r2.getRunningAppProcesses()     // Catch: java.lang.Exception -> L41
            if (r2 == 0) goto L48
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L1d
            goto L48
        L1d:
            java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Exception -> L41
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L41
        L25:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L48
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> L41
            android.app.ActivityManager$RunningAppProcessInfo r0 = (android.app.ActivityManager.RunningAppProcessInfo) r0     // Catch: java.lang.Exception -> L41
            java.lang.String r1 = r0.processName     // Catch: java.lang.Exception -> L41
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Exception -> L41
            if (r1 == 0) goto L25
            int r2 = r0.importance     // Catch: java.lang.Exception -> L41
            r3 = 100
            if (r2 != r3) goto L48
            r2 = 1
            goto L49
        L41:
            java.lang.String r2 = "i1"
            java.lang.String r3 = "TAG"
            kotlin.jvm.internal.r.f(r2, r3)
        L48:
            r2 = 0
        L49:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0920i1.a(com.inmobi.media.i1, android.content.Context):boolean");
    }

    public static final /* synthetic */ String b() {
        return "i1";
    }

    public final void c() {
        f22554c = true;
    }

    public final void d() {
        f22554c = false;
    }

    public static final void a(C0920i1 c0920i1, boolean z10) {
        LinkedHashSet<InterfaceC0890g1> linkedHashSet;
        c0920i1.getClass();
        if (Kb.d() == null || (linkedHashSet = f22553b) == null) {
            return;
        }
        for (InterfaceC0890g1 interfaceC0890g1 : linkedHashSet) {
            try {
                ((Sc) interfaceC0890g1).a(z10);
            } catch (Exception unused) {
                kotlin.jvm.internal.r.f("i1", "TAG");
            }
        }
    }

    public final void a(Context context, InterfaceC0890g1 listener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(listener, "listener");
        if (f22553b == null) {
            f22553b = new LinkedHashSet();
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                try {
                    application.registerActivityLifecycleCallbacks(new C0905h1(context));
                } catch (Throwable unused) {
                }
            }
        }
        LinkedHashSet linkedHashSet = f22553b;
        if (linkedHashSet != null) {
            linkedHashSet.add(listener);
        }
    }
}
