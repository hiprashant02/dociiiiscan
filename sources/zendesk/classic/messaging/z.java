package zendesk.classic.messaging;

import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: ObservableCounter.java */
/* loaded from: classes5.dex */
class z {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f56655a = new AtomicInteger();

    /* renamed from: b  reason: collision with root package name */
    private final a f56656b;

    /* compiled from: ObservableCounter.java */
    /* loaded from: classes5.dex */
    interface a {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(a aVar) {
        this.f56656b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i10) {
        this.f56655a.addAndGet(i10);
    }
}
