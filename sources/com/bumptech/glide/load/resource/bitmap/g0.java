package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.resource.bitmap.u;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: StreamBitmapDecoder.java */
/* loaded from: classes.dex */
public class g0 implements b3.e<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final u f9846a;

    /* renamed from: b  reason: collision with root package name */
    private final d3.b f9847b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static class a implements u.b {

        /* renamed from: a  reason: collision with root package name */
        private final e0 f9848a;

        /* renamed from: b  reason: collision with root package name */
        private final t3.d f9849b;

        a(e0 e0Var, t3.d dVar) {
            this.f9848a = e0Var;
            this.f9849b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public void a(d3.d dVar, Bitmap bitmap) {
            IOException b10 = this.f9849b.b();
            if (b10 != null) {
                if (bitmap != null) {
                    dVar.c(bitmap);
                }
                throw b10;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public void b() {
            this.f9848a.c();
        }
    }

    public g0(u uVar, d3.b bVar) {
        this.f9846a = uVar;
        this.f9847b = bVar;
    }

    @Override // b3.e
    /* renamed from: c */
    public com.bumptech.glide.load.engine.t<Bitmap> b(InputStream inputStream, int i10, int i11, b3.d dVar) {
        boolean z10;
        e0 e0Var;
        if (inputStream instanceof e0) {
            e0Var = (e0) inputStream;
            z10 = false;
        } else {
            z10 = true;
            e0Var = new e0(inputStream, this.f9847b);
        }
        t3.d c10 = t3.d.c(e0Var);
        try {
            return this.f9846a.f(new t3.i(c10), i10, i11, dVar, new a(e0Var, c10));
        } finally {
            c10.release();
            if (z10) {
                e0Var.release();
            }
        }
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(InputStream inputStream, b3.d dVar) {
        return this.f9846a.p(inputStream);
    }
}
