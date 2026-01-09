package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;
/* compiled from: LensFacingCameraFilter.java */
/* loaded from: classes.dex */
public class a1 implements androidx.camera.core.r {

    /* renamed from: b  reason: collision with root package name */
    private final int f2870b;

    public a1(int i10) {
        this.f2870b = i10;
    }

    public int a() {
        return this.f2870b;
    }

    @Override // androidx.camera.core.r
    public List<androidx.camera.core.s> filter(List<androidx.camera.core.s> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.s sVar : list) {
            androidx.core.util.i.b(sVar instanceof w, "The camera info doesn't contain internal implementation.");
            if (sVar.d() == this.f2870b) {
                arrayList.add(sVar);
            }
        }
        return arrayList;
    }
}
