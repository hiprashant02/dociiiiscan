package com.vungle.ads.internal.presenter;

import android.content.DialogInterface;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class k implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f41069a;

    public /* synthetic */ k(l lVar) {
        this.f41069a = lVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        l.m73showGdpr$lambda9(this.f41069a, dialogInterface);
    }
}
