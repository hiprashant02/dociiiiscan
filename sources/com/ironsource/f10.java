package com.ironsource;

import android.content.Context;
import com.unity3d.ironsourceads.InitListener;
import com.unity3d.ironsourceads.InitRequest;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class f10 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InitRequest f24301a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f24302b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InitListener f24303c;

    public /* synthetic */ f10(InitRequest initRequest, Context context, InitListener initListener) {
        this.f24301a = initRequest;
        this.f24302b = context;
        this.f24303c = initListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vj.a(this.f24301a, this.f24302b, this.f24303c);
    }
}
