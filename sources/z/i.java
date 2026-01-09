package z;

import androidx.concurrent.futures.c;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements c.InterfaceC0040c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.f f55459a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledExecutorService f55460b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f55461c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f55462d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f55463e;

    public /* synthetic */ i(com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, Object obj, boolean z10, long j10) {
        this.f55459a = fVar;
        this.f55460b = scheduledExecutorService;
        this.f55461c = obj;
        this.f55462d = z10;
        this.f55463e = j10;
    }

    @Override // androidx.concurrent.futures.c.InterfaceC0040c
    public final Object a(c.a aVar) {
        Object v10;
        v10 = n.v(this.f55459a, this.f55460b, this.f55461c, this.f55462d, this.f55463e, aVar);
        return v10;
    }
}
