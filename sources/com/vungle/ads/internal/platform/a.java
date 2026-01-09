package com.vungle.ads.internal.platform;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f41059a;

    public /* synthetic */ a(c cVar) {
        this.f41059a = cVar;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        c.m65updateAppSetID$lambda4(this.f41059a, (AppSetIdInfo) obj);
    }
}
