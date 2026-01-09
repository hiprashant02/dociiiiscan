package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.model.FieldIndex;
import java.util.SortedSet;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0 implements xc.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SortedSet f18957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FieldIndex f18958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.model.k f18959c;

    public /* synthetic */ i0(SortedSet sortedSet, FieldIndex fieldIndex, com.google.firebase.firestore.model.k kVar) {
        this.f18957a = sortedSet;
        this.f18958b = fieldIndex;
        this.f18959c = kVar;
    }

    @Override // xc.h
    public final void accept(Object obj) {
        l0.K(this.f18957a, this.f18958b, this.f18959c, (Cursor) obj);
    }
}
