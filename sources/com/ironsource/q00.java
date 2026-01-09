package com.ironsource;

import com.ironsource.q4;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class q00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q4 f26747a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f26748b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f26749c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f26750d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ q4.d f26751e;

    public /* synthetic */ q00(q4 q4Var, long j10, List list, List list2, q4.d dVar) {
        this.f26747a = q4Var;
        this.f26748b = j10;
        this.f26749c = list;
        this.f26750d = list2;
        this.f26751e = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q4.c.a(this.f26747a, this.f26748b, this.f26749c, this.f26750d, this.f26751e);
    }
}
