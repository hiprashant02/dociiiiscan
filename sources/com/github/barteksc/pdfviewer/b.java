package com.github.barteksc.pdfviewer;

import android.icu.text.BreakIterator;
/* compiled from: BreakIteratorHelper.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    static final boolean f16234c = true;

    /* renamed from: a  reason: collision with root package name */
    BreakIterator f16235a;

    /* renamed from: b  reason: collision with root package name */
    java.text.BreakIterator f16236b;

    public b() {
        if (f16234c) {
            this.f16235a = BreakIterator.getWordInstance();
        } else {
            this.f16236b = java.text.BreakIterator.getWordInstance();
        }
    }

    public int a(int i10) {
        if (f16234c) {
            return this.f16235a.following(i10);
        }
        return this.f16236b.following(i10);
    }

    public int b() {
        if (f16234c) {
            return this.f16235a.previous();
        }
        return this.f16236b.previous();
    }

    public void c(String str) {
        if (f16234c) {
            this.f16235a.setText(str);
        } else {
            this.f16236b.setText(str);
        }
    }
}
