package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class Y7 implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0852d8 f22112a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f22113b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ D7 f22114c;

    public Y7(C0852d8 c0852d8, ArrayList arrayList, D7 d72) {
        this.f22112a = c0852d8;
        this.f22113b = arrayList;
        this.f22114c = d72;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v10) {
        kotlin.jvm.internal.r.g(v10, "v");
        this.f22112a.f22398l.a(this.f22113b);
        C1087t7 c1087t7 = this.f22112a.f22388b;
        D7 a10 = c1087t7.a(c1087t7.f22942b, this.f22114c);
        D7 d72 = this.f22114c;
        C1087t7 c1087t72 = this.f22112a.f22388b;
        if (a10 == null) {
            a10 = d72;
        }
        d72.a("creativeView", c1087t72.a(a10), (C0971l7) null, this.f22112a.f22392f);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v10) {
        kotlin.jvm.internal.r.g(v10, "v");
        v10.removeOnAttachStateChangeListener(this);
        Z0 z02 = this.f22112a.f22398l;
        ArrayList<Y0> arrayList = this.f22113b;
        z02.getClass();
        if (arrayList != null) {
            for (Y0 y02 : arrayList) {
                y02.f22092a.cancel();
            }
            z02.f22179b.removeAll(arrayList);
        }
    }
}
