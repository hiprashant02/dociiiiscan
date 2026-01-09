package z;

import androidx.concurrent.futures.c;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements c.InterfaceC0040c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.f f55451a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledExecutorService f55452b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f55453c;

    public /* synthetic */ e(com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, long j10) {
        this.f55451a = fVar;
        this.f55452b = scheduledExecutorService;
        this.f55453c = j10;
    }

    @Override // androidx.concurrent.futures.c.InterfaceC0040c
    public final Object a(c.a aVar) {
        Object s10;
        s10 = n.s(this.f55451a, this.f55452b, this.f55453c, aVar);
        return s10;
    }
}
