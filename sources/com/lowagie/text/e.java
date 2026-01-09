package com.lowagie.text;
/* compiled from: ChapterAutoNumber.java */
/* loaded from: classes4.dex */
public class e extends d {

    /* renamed from: o  reason: collision with root package name */
    protected boolean f28861o;

    public int z(int i10) {
        if (!this.f28861o) {
            int i11 = i10 + 1;
            super.w(i11);
            this.f28861o = true;
            return i11;
        }
        return i10;
    }
}
