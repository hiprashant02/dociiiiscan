package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public final class B4 implements ud {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C4 f21325a;

    public B4(C4 c42) {
        this.f21325a = c42;
    }

    @Override // com.inmobi.media.ud
    public final void a(ArrayList visibleViews, ArrayList invisibleViews) {
        kotlin.jvm.internal.r.g(visibleViews, "visibleViews");
        kotlin.jvm.internal.r.g(invisibleViews, "invisibleViews");
        Iterator it2 = visibleViews.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            rd rdVar = (rd) this.f21325a.f21355i.get(view);
            if (rdVar != null) {
                rdVar.a(view, true);
            }
        }
        Iterator it3 = invisibleViews.iterator();
        while (it3.hasNext()) {
            View view2 = (View) it3.next();
            rd rdVar2 = (rd) this.f21325a.f21355i.get(view2);
            if (rdVar2 != null) {
                rdVar2.a(view2, false);
            }
        }
    }
}
