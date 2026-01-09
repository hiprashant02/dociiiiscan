package com.google.android.material.snackbar;

import android.view.View;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Snackbar f17746a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f17747b;

    public /* synthetic */ c(Snackbar snackbar, View.OnClickListener onClickListener) {
        this.f17746a = snackbar;
        this.f17747b = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Snackbar.g0(this.f17746a, this.f17747b, view);
    }
}
