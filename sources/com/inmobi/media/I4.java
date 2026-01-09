package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
/* loaded from: classes4.dex */
public final class I4 implements ud {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M4 f21566a;

    public I4(M4 m42) {
        this.f21566a = m42;
    }

    @Override // com.inmobi.media.ud
    public final void a(ArrayList visibleViews, ArrayList invisibleViews) {
        Object obj;
        kotlin.jvm.internal.r.g(visibleViews, "visibleViews");
        kotlin.jvm.internal.r.g(invisibleViews, "invisibleViews");
        kotlin.jvm.internal.r.f(this.f21566a.f21702d, "access$getTAG$p(...)");
        Objects.toString(visibleViews);
        Objects.toString(invisibleViews);
        Iterator it2 = visibleViews.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            K4 k42 = (K4) this.f21566a.f21699a.get(view);
            if (k42 == null) {
                this.f21566a.a(view);
            } else {
                K4 k43 = (K4) this.f21566a.f21700b.get(view);
                Object obj2 = k42.f21611a;
                if (k43 != null) {
                    obj = k43.f21611a;
                } else {
                    obj = null;
                }
                if (!kotlin.jvm.internal.r.b(obj2, obj)) {
                    k42.f21614d = SystemClock.uptimeMillis();
                    this.f21566a.f21700b.put(view, k42);
                }
            }
        }
        Iterator it3 = invisibleViews.iterator();
        while (it3.hasNext()) {
            this.f21566a.f21700b.remove((View) it3.next());
        }
        M4 m42 = this.f21566a;
        if (!m42.f21703e.hasMessages(0)) {
            m42.f21703e.postDelayed(m42.f21704f, m42.f21705g);
        }
    }
}
