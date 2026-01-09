package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
/* compiled from: TextDrawableHelper.java */
/* loaded from: classes3.dex */
public class p {

    /* renamed from: c  reason: collision with root package name */
    private float f17522c;

    /* renamed from: f  reason: collision with root package name */
    private hb.d f17525f;

    /* renamed from: a  reason: collision with root package name */
    private final TextPaint f17520a = new TextPaint(1);

    /* renamed from: b  reason: collision with root package name */
    private final hb.f f17521b = new a();

    /* renamed from: d  reason: collision with root package name */
    private boolean f17523d = true;

    /* renamed from: e  reason: collision with root package name */
    private WeakReference<b> f17524e = new WeakReference<>(null);

    /* compiled from: TextDrawableHelper.java */
    /* loaded from: classes3.dex */
    class a extends hb.f {
        a() {
        }

        @Override // hb.f
        public void a(int i10) {
            p.this.f17523d = true;
            b bVar = (b) p.this.f17524e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // hb.f
        public void b(Typeface typeface, boolean z10) {
            if (!z10) {
                p.this.f17523d = true;
                b bVar = (b) p.this.f17524e.get();
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    /* compiled from: TextDrawableHelper.java */
    /* loaded from: classes3.dex */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public p(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f17520a.measureText(charSequence, 0, charSequence.length());
    }

    public hb.d d() {
        return this.f17525f;
    }

    public TextPaint e() {
        return this.f17520a;
    }

    public float f(String str) {
        if (!this.f17523d) {
            return this.f17522c;
        }
        float c10 = c(str);
        this.f17522c = c10;
        this.f17523d = false;
        return c10;
    }

    public void g(b bVar) {
        this.f17524e = new WeakReference<>(bVar);
    }

    public void h(hb.d dVar, Context context) {
        if (this.f17525f != dVar) {
            this.f17525f = dVar;
            if (dVar != null) {
                dVar.o(context, this.f17520a, this.f17521b);
                b bVar = this.f17524e.get();
                if (bVar != null) {
                    this.f17520a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f17520a, this.f17521b);
                this.f17523d = true;
            }
            b bVar2 = this.f17524e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z10) {
        this.f17523d = z10;
    }

    public void j(Context context) {
        this.f17525f.n(context, this.f17520a, this.f17521b);
    }
}
