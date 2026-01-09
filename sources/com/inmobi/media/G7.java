package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes4.dex */
public final class G7 implements Iterator, kk.a {

    /* renamed from: a  reason: collision with root package name */
    public int f21520a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ H7 f21521b;

    public G7(H7 h72) {
        this.f21521b = h72;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f21520a < this.f21521b.B) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        try {
            ArrayList arrayList = this.f21521b.A;
            int i10 = this.f21520a;
            this.f21520a = i10 + 1;
            D7 d72 = (D7) arrayList.get(i10);
            kotlin.jvm.internal.r.d(d72);
            return d72;
        } catch (IndexOutOfBoundsException e10) {
            this.f21520a--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
