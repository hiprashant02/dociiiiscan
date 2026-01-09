package com.tbuonomo.viewpagerdotsindicator;

import java.util.Iterator;
import yj.h0;
/* compiled from: OnPageChangeListenerHelper.kt */
/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    private int f40710a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f40711b = -1;

    public abstract int a();

    public final void b(int i10, float f10) {
        boolean z10;
        ok.d l10;
        float f11 = i10 + f10;
        float a10 = a() - 1;
        if (f11 == a10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            f11 = a10 - 1.0E-4f;
        }
        int i11 = (int) f11;
        int i12 = i11 + 1;
        if (i12 <= a10 && i11 >= 0) {
            c(i11, i12, f11 % 1);
            int i13 = this.f40710a;
            if (i13 != -1) {
                if (i11 > i13) {
                    l10 = ok.g.l(i13, i11);
                    Iterator<Integer> it2 = l10.iterator();
                    while (it2.hasNext()) {
                        d(((h0) it2).a());
                    }
                }
                int i14 = this.f40711b;
                if (i12 < i14) {
                    d(i14);
                    Iterator<Integer> it3 = new ok.d(i12 + 1, this.f40711b).iterator();
                    while (it3.hasNext()) {
                        d(((h0) it3).a());
                    }
                }
            }
            this.f40710a = i11;
            this.f40711b = i12;
        }
    }

    public abstract void c(int i10, int i11, float f10);

    public abstract void d(int i10);
}
