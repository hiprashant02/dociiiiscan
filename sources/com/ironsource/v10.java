package com.ironsource;

import android.view.View;
import com.ironsource.w6;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class v10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ w6 f28025a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f28026b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f28027c;

    public /* synthetic */ v10(w6 w6Var, View view, View view2) {
        this.f28025a = w6Var;
        this.f28026b = view;
        this.f28027c = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w6.a.a(this.f28025a, this.f28026b, this.f28027c);
    }
}
