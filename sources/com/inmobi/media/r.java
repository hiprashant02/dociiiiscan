package com.inmobi.media;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.inmobi.media.InterfaceC0879f5;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InterfaceC0879f5 f22861a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f22862b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f22863c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(InterfaceC0879f5 interfaceC0879f5, Context context, long j10) {
        super(0);
        this.f22861a = interfaceC0879f5;
        this.f22862b = context;
        this.f22863c = j10;
    }

    @Override // jk.a
    /* renamed from: a */
    public final xj.e0 invoke() {
        if (C1065s.f22906d.compareAndSet(false, true)) {
            final InterfaceC0879f5 interfaceC0879f5 = this.f22861a;
            final Context context = this.f22862b;
            final long j10 = this.f22863c;
            ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue()).execute(new Runnable() { // from class: af.l6
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.r.a(InterfaceC0879f5.this, context, j10);
                }
            });
            return xj.e0.f54843a;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22861a;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).c("AdAudioTracker", "Audio volume tracking is already started");
            return xj.e0.f54843a;
        }
        return null;
    }

    public static final void a(InterfaceC0879f5 interfaceC0879f5, Context context, long j10) {
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Starting audio volume tracking");
        }
        if (C1065s.f22904b == null) {
            Object systemService = context.getSystemService("audio");
            kotlin.jvm.internal.r.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            C1065s.f22904b = (AudioManager) systemService;
        }
        C1065s c1065s = C1065s.f22903a;
        C1065s.a(j10);
        C1038q c1038q = new C1038q(j10);
        C1065s.f22910h = c1038q;
        Kb.f().a(new int[]{102, 101}, c1038q);
        C1065s.f22905c = new C0993n();
        context.registerReceiver(C1065s.f22905c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
        C1065s.a(Float.valueOf(c1065s.a()));
    }
}
