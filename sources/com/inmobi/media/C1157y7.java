package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
/* renamed from: com.inmobi.media.y7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1157y7 implements ud {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1171z7 f23131a;

    public C1157y7(C1171z7 c1171z7) {
        this.f23131a = c1171z7;
    }

    @Override // com.inmobi.media.ud
    public final void a(ArrayList visibleViews, ArrayList invisibleViews) {
        kotlin.jvm.internal.r.g(visibleViews, "visibleViews");
        kotlin.jvm.internal.r.g(invisibleViews, "invisibleViews");
        Iterator it2 = visibleViews.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            rd rdVar = (rd) this.f23131a.f23167f.get(view);
            if (rdVar != null) {
                rdVar.a(view, true);
            }
        }
        Iterator it3 = invisibleViews.iterator();
        while (it3.hasNext()) {
            View view2 = (View) it3.next();
            rd rdVar2 = (rd) this.f23131a.f23167f.get(view2);
            if (rdVar2 != null) {
                rdVar2.a(view2, false);
            }
        }
    }
}
