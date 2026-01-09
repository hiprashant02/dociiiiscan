package com.lowagie.text.pdf;

import java.util.LinkedList;
import java.util.List;
/* compiled from: PdfTextArray.java */
/* loaded from: classes4.dex */
public class n3 {

    /* renamed from: b  reason: collision with root package name */
    private String f29815b;

    /* renamed from: c  reason: collision with root package name */
    private Float f29816c;

    /* renamed from: a  reason: collision with root package name */
    private List<Object> f29814a = new LinkedList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f29817d = false;

    private void d(Object obj) {
        if (this.f29817d) {
            this.f29814a.set(0, obj);
            return;
        }
        List<Object> list = this.f29814a;
        list.set(list.size() - 1, obj);
    }

    public void a(float f10) {
        if (f10 != 0.0f) {
            Float f11 = this.f29816c;
            int i10 = 0;
            if (f11 != null) {
                Float valueOf = Float.valueOf(f10 + f11.floatValue());
                this.f29816c = valueOf;
                if (valueOf.floatValue() != 0.0f) {
                    d(this.f29816c);
                } else {
                    List<Object> list = this.f29814a;
                    if (!this.f29817d) {
                        i10 = list.size() - 1;
                    }
                    list.remove(i10);
                }
            } else {
                Float valueOf2 = Float.valueOf(f10);
                this.f29816c = valueOf2;
                if (this.f29817d) {
                    this.f29814a.add(0, valueOf2);
                } else {
                    this.f29814a.add(valueOf2);
                }
            }
            this.f29815b = null;
        }
    }

    public void b(String str) {
        if (this.f29817d) {
            str = new StringBuffer(str).reverse().toString();
        }
        if (str.length() > 0) {
            if (this.f29815b != null) {
                if (this.f29817d) {
                    this.f29815b = str + this.f29815b;
                } else {
                    this.f29815b += str;
                }
                d(this.f29815b);
            } else {
                this.f29815b = str;
                if (this.f29817d) {
                    this.f29814a.add(0, str);
                } else {
                    this.f29814a.add(str);
                }
            }
            this.f29816c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List c() {
        return this.f29814a;
    }

    public void e(boolean z10) {
        this.f29817d = z10;
    }
}
