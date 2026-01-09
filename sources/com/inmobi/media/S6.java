package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class S6 implements R6 {

    /* renamed from: a  reason: collision with root package name */
    public final R6 f21963a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f21964b;

    public S6(R6 mediaChangeReceiver) {
        kotlin.jvm.internal.r.g(mediaChangeReceiver, "mediaChangeReceiver");
        this.f21963a = mediaChangeReceiver;
        this.f21964b = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.R6
    public final void a() {
        if (this.f21964b.getAndSet(false)) {
            this.f21963a.a();
        }
    }

    @Override // com.inmobi.media.R6
    public final void b() {
        if (!this.f21964b.getAndSet(true)) {
            this.f21963a.b();
        }
    }
}
