package com.bumptech.glide;

import com.bumptech.glide.i;
import t3.k;
import t3.l;
/* compiled from: TransitionOptions.java */
/* loaded from: classes.dex */
public abstract class i<CHILD extends i<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private r3.g<? super TranscodeType> f9536a = r3.e.c();

    /* renamed from: a */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r3.g<? super TranscodeType> b() {
        return this.f9536a;
    }

    public final CHILD d(r3.g<? super TranscodeType> gVar) {
        this.f9536a = (r3.g) k.d(gVar);
        return c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return l.e(this.f9536a, ((i) obj).f9536a);
        }
        return false;
    }

    public int hashCode() {
        r3.g<? super TranscodeType> gVar = this.f9536a;
        if (gVar != null) {
            return gVar.hashCode();
        }
        return 0;
    }

    private CHILD c() {
        return this;
    }
}
