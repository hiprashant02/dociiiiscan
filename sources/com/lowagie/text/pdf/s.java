package com.lowagie.text.pdf;

import java.util.ArrayList;
/* compiled from: FontSelector.java */
/* loaded from: classes4.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    protected ArrayList<com.lowagie.text.l> f29941a = new ArrayList<>();

    public s() {
        com.lowagie.text.m.g("font-fallback/LiberationSans-Regular.ttf", "sans");
        this.f29941a.add(com.lowagie.text.m.b("sans", "Identity-H"));
    }

    public void a(com.lowagie.text.l lVar) {
        if (lVar.b() != null) {
            ArrayList<com.lowagie.text.l> arrayList = this.f29941a;
            arrayList.add(arrayList.size() - 1, lVar);
            return;
        }
        com.lowagie.text.l lVar2 = new com.lowagie.text.l(lVar.c(true), lVar.k(), lVar.f(), lVar.g());
        ArrayList<com.lowagie.text.l> arrayList2 = this.f29941a;
        arrayList2.add(arrayList2.size() - 1, lVar2);
    }

    public com.lowagie.text.d0 b(String str) {
        com.lowagie.text.f fVar;
        int size = this.f29941a.size();
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        StringBuilder sb2 = new StringBuilder();
        com.lowagie.text.d0 d0Var = new com.lowagie.text.d0();
        int i10 = -1;
        int i11 = 0;
        while (i11 < length) {
            char c10 = charArray[i11];
            if (c10 != '\n' && c10 != '\r') {
                if (com.lowagie.text.n0.h(charArray, i11)) {
                    int d10 = com.lowagie.text.n0.d(charArray, i11);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size) {
                            break;
                        } else if (this.f29941a.get(i12).b().a(d10)) {
                            if (i10 != i12) {
                                if (sb2.length() > 0 && i10 != -1) {
                                    d0Var.add(new com.lowagie.text.f(sb2.toString(), this.f29941a.get(i10)));
                                    sb2.setLength(0);
                                }
                                i10 = i12;
                            }
                            sb2.append(c10);
                            int i13 = i11 + 1;
                            if (charArray.length > i13) {
                                sb2.append(charArray[i13]);
                                i11 = i13;
                            }
                        } else {
                            i12++;
                        }
                    }
                } else {
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            break;
                        } else if (this.f29941a.get(i14).b().a(c10)) {
                            if (i10 != i14) {
                                if (sb2.length() > 0 && i10 != -1) {
                                    d0Var.add(new com.lowagie.text.f(sb2.toString(), this.f29941a.get(i10)));
                                    sb2.setLength(0);
                                }
                                i10 = i14;
                            }
                            sb2.append(c10);
                        } else {
                            i14++;
                        }
                    }
                }
            } else {
                sb2.append(c10);
            }
            i11++;
        }
        if (sb2.length() > 0) {
            if (i10 == -1) {
                fVar = new com.lowagie.text.f(sb2.toString());
            } else {
                fVar = new com.lowagie.text.f(sb2.toString(), this.f29941a.get(i10));
            }
            d0Var.add(fVar);
        }
        return d0Var;
    }
}
