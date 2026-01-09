package com.ironsource;

import android.app.Activity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class dz implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f24042a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ hl f24043b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f24044c;

    public /* synthetic */ dz(Activity activity, hl hlVar, String str) {
        this.f24042a = activity;
        this.f24043b = hlVar;
        this.f24044c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hl.a(this.f24042a, this.f24043b, this.f24044c);
    }
}
