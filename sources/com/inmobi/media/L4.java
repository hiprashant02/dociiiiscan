package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes4.dex */
public final class L4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final String f21658a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f21659b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference f21660c;

    public L4(M4 impressionTracker) {
        kotlin.jvm.internal.r.g(impressionTracker, "impressionTracker");
        this.f21658a = L4.class.getSimpleName();
        this.f21659b = new ArrayList();
        this.f21660c = new WeakReference(impressionTracker);
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.r.d(this.f21658a);
        M4 m42 = (M4) this.f21660c.get();
        if (m42 != null) {
            for (Map.Entry entry : m42.f21700b.entrySet()) {
                View view = (View) entry.getKey();
                K4 k42 = (K4) entry.getValue();
                kotlin.jvm.internal.r.d(this.f21658a);
                Objects.toString(k42);
                if (SystemClock.uptimeMillis() - k42.f21614d >= k42.f21613c) {
                    kotlin.jvm.internal.r.d(this.f21658a);
                    m42.f21706h.a(view, k42.f21611a);
                    this.f21659b.add(view);
                }
            }
            Iterator it2 = this.f21659b.iterator();
            while (it2.hasNext()) {
                m42.a((View) it2.next());
            }
            this.f21659b.clear();
            if (!m42.f21700b.isEmpty() && !m42.f21703e.hasMessages(0)) {
                m42.f21703e.postDelayed(m42.f21704f, m42.f21705g);
            }
        }
    }
}
