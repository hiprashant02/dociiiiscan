package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C0994n0;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.n0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0994n0 {

    /* renamed from: a  reason: collision with root package name */
    public final AdConfig.AdQualityConfig f22743a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f22744b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f22745c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f22746d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f22747e;

    /* renamed from: f  reason: collision with root package name */
    public final CopyOnWriteArrayList f22748f;

    /* renamed from: g  reason: collision with root package name */
    public AdQualityControl f22749g;

    /* renamed from: h  reason: collision with root package name */
    public qd f22750h;

    /* renamed from: i  reason: collision with root package name */
    public AdQualityResult f22751i;

    /* renamed from: j  reason: collision with root package name */
    public String f22752j;

    /* renamed from: k  reason: collision with root package name */
    public JSONObject f22753k;

    /* renamed from: l  reason: collision with root package name */
    public final AtomicBoolean f22754l;

    public C0994n0(AdConfig.AdQualityConfig adQualityConfig, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(adQualityConfig, "adQualityConfig");
        this.f22743a = adQualityConfig;
        this.f22744b = interfaceC0879f5;
        this.f22745c = new AtomicBoolean(false);
        this.f22746d = new AtomicBoolean(false);
        this.f22747e = new AtomicBoolean(false);
        this.f22748f = new CopyOnWriteArrayList();
        this.f22750h = qd.f22857a;
        this.f22752j = "";
        this.f22753k = new JSONObject();
        this.f22754l = new AtomicBoolean(false);
    }

    public final boolean a() {
        if (this.f22745c.get()) {
            a("ad quality session is already in progress. skipping...");
            return false;
        } else if (!this.f22743a.getEnabled()) {
            a("config kill switch - false. ad quality will skip");
            return false;
        } else if (this.f22749g == null) {
            a("setup not done. skipping");
            return false;
        } else {
            qd qdVar = this.f22750h;
            if (qdVar == qd.f22857a || qdVar == qd.f22858b) {
                a("ad view is not visible. skipping");
                return false;
            }
            return true;
        }
    }

    public final void a(AdQualityResult adQualityResult, boolean z10) {
        if (adQualityResult.getBeaconUrl().length() == 0) {
            a("beacon is empty");
            return;
        }
        C1146xa process = new C1146xa(adQualityResult);
        C0904h0 c0904h0 = new C0904h0(this, z10);
        C0919i0 shouldProcess = C0919i0.f22551a;
        kotlin.jvm.internal.r.g(process, "process");
        kotlin.jvm.internal.r.g(shouldProcess, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
        C0859e0.a(0L, new C0843d(shouldProcess, process, c0904h0));
    }

    public final void a(final Ya ya2, final long j10, final boolean z10, final La la2) {
        a("isCapture started - " + this.f22754l.get() + ", isReporting - " + z10);
        if (this.f22754l.get() && !z10) {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        } else {
            ya2.post(new Runnable() { // from class: af.d6
                @Override // java.lang.Runnable
                public final void run() {
                    C0994n0.a(C0994n0.this, ya2, j10, z10, la2);
                }
            });
        }
    }

    public static final void a(C0994n0 this$0, View adView, long j10, boolean z10, La la2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adView, "$adView");
        kotlin.jvm.internal.r.g("AdQualityManager", "tag");
        kotlin.jvm.internal.r.g("starting capture - draw", "message");
        Log.i("AdQualityManager", "starting capture - draw");
        this$0.getClass();
        kotlin.jvm.internal.r.g(adView, "adView");
        Gb process = new Gb(adView, this$0.f22743a);
        if (!z10) {
            this$0.f22748f.add(process);
        }
        C0964l0 c0964l0 = new C0964l0(this$0, process, z10, la2);
        C0979m0 shouldProcess = new C0979m0(this$0);
        kotlin.jvm.internal.r.g(process, "process");
        kotlin.jvm.internal.r.g(shouldProcess, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
        C0859e0.a(j10, new C0843d(shouldProcess, process, c0964l0));
        this$0.f22754l.set(!z10);
    }

    public final void a(final Activity activity, final long j10, final boolean z10, final La la2) {
        a("isCapture started - " + this.f22754l.get() + ", isReporting - " + z10);
        if (this.f22754l.get() && !z10) {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        } else {
            activity.getWindow().getDecorView().post(new Runnable() { // from class: af.e6
                @Override // java.lang.Runnable
                public final void run() {
                    C0994n0.a(C0994n0.this, activity, j10, z10, la2);
                }
            });
        }
    }

    public static final void a(C0994n0 this$0, Activity activity, long j10, boolean z10, La la2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(activity, "$activity");
        this$0.a("activity is visible");
        Window window = activity.getWindow();
        kotlin.jvm.internal.r.f(window, "getWindow(...)");
        kotlin.jvm.internal.r.g(window, "window");
        S9 process = new S9(window, this$0.f22743a);
        if (!z10) {
            this$0.f22748f.add(process);
        }
        C0964l0 c0964l0 = new C0964l0(this$0, process, z10, la2);
        C0979m0 shouldProcess = new C0979m0(this$0);
        kotlin.jvm.internal.r.g(process, "process");
        kotlin.jvm.internal.r.g(shouldProcess, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
        C0859e0.a(j10, new C0843d(shouldProcess, process, c0964l0));
        this$0.f22754l.set(!z10);
    }

    public final void a(String str, byte[] bArr, boolean z10) {
        Context d10 = Kb.d();
        if (d10 != null) {
            Wb process = new Wb(d10.getFilesDir().getAbsolutePath() + "/adQuality/screenshots", bArr);
            if (!z10) {
                this.f22748f.add(process);
            }
            C0934j0 c0934j0 = new C0934j0(this, z10, process, str);
            C0949k0 shouldProcess = C0949k0.f22638a;
            kotlin.jvm.internal.r.g(process, "process");
            kotlin.jvm.internal.r.g(shouldProcess, "shouldProcess");
            ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
            C0859e0.a(0L, new C0843d(shouldProcess, process, c0934j0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r13) {
        /*
            r12 = this;
            java.lang.String r0 = "AdQualityManager"
            java.lang.String r1 = "tag"
            kotlin.jvm.internal.r.g(r0, r1)
            java.lang.String r2 = "checking for trigger"
            java.lang.String r3 = "message"
            kotlin.jvm.internal.r.g(r2, r3)
            android.util.Log.i(r0, r2)
            com.inmobi.adquality.models.AdQualityControl r2 = r12.f22749g
            if (r2 == 0) goto Le6
            java.lang.String r7 = r2.getBeacon()
            if (r7 == 0) goto Le6
            java.util.concurrent.CopyOnWriteArrayList r2 = r12.f22748f
            boolean r2 = r2.isEmpty()
            r11 = 1
            if (r2 == 0) goto L55
            java.util.concurrent.atomic.AtomicBoolean r2 = r12.f22746d
            boolean r2 = r2.get()
            if (r2 == 0) goto L55
            java.util.concurrent.atomic.AtomicBoolean r2 = r12.f22747e
            boolean r2 = r2.get()
            if (r2 != 0) goto L55
            java.util.concurrent.atomic.AtomicBoolean r13 = r12.f22747e
            r13.set(r11)
            java.lang.String r13 = "session end - queuing result"
            r12.a(r13)
            com.inmobi.adquality.models.AdQualityResult r13 = r12.f22751i
            if (r13 != 0) goto L51
            com.inmobi.adquality.models.AdQualityResult r13 = new com.inmobi.adquality.models.AdQualityResult
            java.lang.String r5 = "null"
            r6 = 0
            r8 = 0
            r9 = 8
            r10 = 0
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
        L51:
            r12.a(r13, r11)
            return
        L55:
            java.util.concurrent.atomic.AtomicBoolean r2 = r12.f22746d
            boolean r2 = r2.get()
            if (r2 == 0) goto Lac
            if (r13 != 0) goto Lac
            java.util.concurrent.atomic.AtomicBoolean r13 = r12.f22747e
            boolean r13 = r13.get()
            if (r13 != 0) goto Lac
            java.util.concurrent.atomic.AtomicBoolean r13 = r12.f22747e
            r13.set(r11)
            java.lang.String r13 = "session stop - queuing result"
            r12.a(r13)
            java.util.concurrent.ScheduledExecutorService r13 = com.inmobi.media.C0859e0.f22420a
            if (r13 == 0) goto L97
            r13.shutdown()
            r13.shutdownNow()     // Catch: java.lang.InterruptedException -> L7d
            goto L97
        L7d:
            r13.shutdownNow()     // Catch: java.lang.Exception -> L81
            goto L90
        L81:
            r13 = move-exception
            java.lang.String r0 = "AdQualityComponent"
            kotlin.jvm.internal.r.g(r0, r1)
            java.lang.String r1 = "shutdown fail"
            kotlin.jvm.internal.r.g(r1, r3)
            android.util.Log.e(r0, r1, r13)
        L90:
            java.lang.Thread r13 = java.lang.Thread.currentThread()
            r13.interrupt()
        L97:
            com.inmobi.adquality.models.AdQualityResult r13 = r12.f22751i
            if (r13 != 0) goto La8
            com.inmobi.adquality.models.AdQualityResult r13 = new com.inmobi.adquality.models.AdQualityResult
            java.lang.String r5 = "null"
            r6 = 0
            r8 = 0
            r9 = 8
            r10 = 0
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
        La8:
            r12.a(r13, r11)
            return
        Lac:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r2 = "list size - "
            r13.<init>(r2)
            java.util.concurrent.CopyOnWriteArrayList r2 = r12.f22748f
            int r2 = r2.size()
            r13.append(r2)
            java.lang.String r2 = " session end triggered - "
            r13.append(r2)
            java.util.concurrent.atomic.AtomicBoolean r2 = r12.f22746d
            boolean r2 = r2.get()
            r13.append(r2)
            java.lang.String r2 = " queue triggered - "
            r13.append(r2)
            java.util.concurrent.atomic.AtomicBoolean r2 = r12.f22747e
            r13.append(r2)
            java.lang.String r2 = " waiting"
            r13.append(r2)
            java.lang.String r13 = r13.toString()
            kotlin.jvm.internal.r.g(r0, r1)
            kotlin.jvm.internal.r.g(r13, r3)
            android.util.Log.i(r0, r13)
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0994n0.a(boolean):void");
    }

    public final void a(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22744b;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("AdQualityManager", str);
        }
    }

    public final void a(Exception exc, String str) {
        xj.e0 e0Var;
        if (exc != null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22744b;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("AdQualityManager", str, exc);
                e0Var = xj.e0.f54843a;
            } else {
                e0Var = null;
            }
            if (e0Var != null) {
                return;
            }
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22744b;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).b("AdQualityManager", AbstractC0889g0.a("Error with null exception : ", str));
            xj.e0 e0Var2 = xj.e0.f54843a;
        }
    }
}
