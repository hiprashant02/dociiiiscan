package com.ironsource.sdk.controller;

import android.content.Context;
import com.ironsource.e9;
import com.ironsource.gb;
import com.ironsource.wa;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f27532a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f27533b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e9 f27534c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ wa f27535d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f27536e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ gb f27537f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f27538g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f27539h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f27540i;

    public /* synthetic */ x(e eVar, Context context, e9 e9Var, wa waVar, int i10, gb gbVar, String str, String str2, String str3) {
        this.f27532a = eVar;
        this.f27533b = context;
        this.f27534c = e9Var;
        this.f27535d = waVar;
        this.f27536e = i10;
        this.f27537f = gbVar;
        this.f27538g = str;
        this.f27539h = str2;
        this.f27540i = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27532a.c(this.f27533b, this.f27534c, this.f27535d, this.f27536e, this.f27537f, this.f27538g, this.f27539h, this.f27540i);
    }
}
