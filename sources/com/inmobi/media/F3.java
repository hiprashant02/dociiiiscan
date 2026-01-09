package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public final class F3 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L3 f21483a;

    public F3(L3 l32) {
        this.f21483a = l32;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f21483a) {
            L3 l32 = this.f21483a;
            if (l32.f21652j != null) {
                while (l32.f21651i > l32.f21648f) {
                    l32.d((String) ((Map.Entry) l32.f21653k.entrySet().iterator().next()).getKey());
                }
                if (this.f21483a.a()) {
                    this.f21483a.d();
                    this.f21483a.f21654l = 0;
                }
                return null;
            }
            return null;
        }
    }
}
