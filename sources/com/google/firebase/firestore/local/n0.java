package com.google.firebase.firestore.local;

import android.database.Cursor;
import java.util.List;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p0 f19006a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int[] f19007b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f19008c;

    public /* synthetic */ n0(p0 p0Var, int[] iArr, List list) {
        this.f19006a = p0Var;
        this.f19007b = iArr;
        this.f19008c = list;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        this.f19006a.w(this.f19007b, this.f19008c, (Cursor) obj);
    }
}
