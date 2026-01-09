package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class ex implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d5 f24283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImpressionDataListener f24284b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImpressionData f24285c;

    public /* synthetic */ ex(d5 d5Var, ImpressionDataListener impressionDataListener, ImpressionData impressionData) {
        this.f24283a = d5Var;
        this.f24284b = impressionDataListener;
        this.f24285c = impressionData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d5.b(this.f24283a, this.f24284b, this.f24285c);
    }
}
