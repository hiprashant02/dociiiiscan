package com.lowagie.text.pdf;

import com.lowagie.text.ExceptionConverter;
import java.io.IOException;
import java.util.ArrayList;
/* compiled from: PdfPages.java */
/* loaded from: classes4.dex */
public class r2 {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<u1> f29910a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<u1> f29911b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private int f29912c = 10;

    /* renamed from: d  reason: collision with root package name */
    private final q3 f29913d;

    /* renamed from: e  reason: collision with root package name */
    private u1 f29914e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r2(q3 q3Var) {
        this.f29913d = q3Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(d1 d1Var) {
        try {
            if (this.f29910a.size() % this.f29912c == 0) {
                this.f29911b.add(this.f29913d.f0());
            }
            ArrayList<u1> arrayList = this.f29911b;
            d1Var.D(a2.H8, arrayList.get(arrayList.size() - 1));
            u1 M = this.f29913d.M();
            this.f29913d.E(d1Var, M);
            this.f29910a.add(M);
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1 b() {
        int i10;
        int i11;
        if (!this.f29910a.isEmpty()) {
            ArrayList<u1> arrayList = this.f29911b;
            ArrayList<u1> arrayList2 = this.f29910a;
            ArrayList<u1> arrayList3 = new ArrayList<>();
            int i12 = 1;
            while (true) {
                int i13 = this.f29912c;
                i12 *= i13;
                int size = arrayList2.size();
                int i14 = this.f29912c;
                int i15 = size % i14;
                if (i15 != 0) {
                    i14 = i15;
                }
                for (int i16 = 0; i16 < arrayList.size(); i16++) {
                    if (i16 == arrayList.size() - 1) {
                        i10 = this.f29910a.size() % i12;
                        if (i10 == 0) {
                            i10 = i12;
                        }
                        i11 = i14;
                    } else {
                        i10 = i12;
                        i11 = i13;
                    }
                    d1 d1Var = new d1(a2.D8);
                    d1Var.D(a2.f29011b3, new d2(i10));
                    int i17 = i16 * i13;
                    d1Var.D(a2.I6, new p0(arrayList2.subList(i17, i11 + i17)));
                    if (arrayList.size() > 1) {
                        if (i16 % this.f29912c == 0) {
                            arrayList3.add(this.f29913d.f0());
                        }
                        d1Var.D(a2.H8, arrayList3.get(i16 / this.f29912c));
                    }
                    this.f29913d.E(d1Var, arrayList.get(i16));
                }
                if (arrayList.size() == 1) {
                    u1 u1Var = arrayList.get(0);
                    this.f29914e = u1Var;
                    return u1Var;
                }
                arrayList2 = arrayList;
                arrayList = arrayList3;
                arrayList3 = new ArrayList<>();
            }
        } else {
            throw new IOException(p003if.a.a("the.document.has.no.pages"));
        }
    }
}
