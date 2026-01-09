package com.bumptech.glide.request;
/* compiled from: RequestOptions.java */
/* loaded from: classes.dex */
public class h extends a<h> {
    public static h v0(Class<?> cls) {
        return new h().e(cls);
    }

    public static h w0(com.bumptech.glide.load.engine.i iVar) {
        return new h().g(iVar);
    }

    public static h x0(b3.b bVar) {
        return new h().m0(bVar);
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        if ((obj instanceof h) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return super.hashCode();
    }
}
