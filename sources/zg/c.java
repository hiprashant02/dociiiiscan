package zg;

import java.util.concurrent.atomic.AtomicLong;
import sg.j;
/* compiled from: DefaultIdDistributorImpl.java */
/* loaded from: classes2.dex */
public class c<Identifiable extends j> extends b<Identifiable> {

    /* renamed from: b  reason: collision with root package name */
    private final AtomicLong f56747b = new AtomicLong(-2);

    @Override // sg.i
    public long c(Identifiable identifiable) {
        return this.f56747b.decrementAndGet();
    }
}
