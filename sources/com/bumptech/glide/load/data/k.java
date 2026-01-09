package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.resource.bitmap.e0;
import java.io.InputStream;
/* compiled from: InputStreamRewinder.java */
/* loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final e0 f9579a;

    /* compiled from: InputStreamRewinder.java */
    /* loaded from: classes.dex */
    public static final class a implements e.a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final d3.b f9580a;

        public a(d3.b bVar) {
            this.f9580a = bVar;
        }

        @Override // com.bumptech.glide.load.data.e.a
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        /* renamed from: c */
        public e<InputStream> b(InputStream inputStream) {
            return new k(inputStream, this.f9580a);
        }
    }

    public k(InputStream inputStream, d3.b bVar) {
        e0 e0Var = new e0(inputStream, bVar);
        this.f9579a = e0Var;
        e0Var.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
        this.f9579a.release();
    }

    public void c() {
        this.f9579a.c();
    }

    @Override // com.bumptech.glide.load.data.e
    /* renamed from: d */
    public InputStream a() {
        this.f9579a.reset();
        return this.f9579a;
    }
}
