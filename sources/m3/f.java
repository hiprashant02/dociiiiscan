package m3;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.t;
import java.security.MessageDigest;
import t3.k;
/* compiled from: GifDrawableTransformation.java */
/* loaded from: classes.dex */
public class f implements b3.g<c> {

    /* renamed from: b  reason: collision with root package name */
    private final b3.g<Bitmap> f48709b;

    public f(b3.g<Bitmap> gVar) {
        this.f48709b = (b3.g) k.d(gVar);
    }

    @Override // b3.g
    public t<c> a(Context context, t<c> tVar, int i10, int i11) {
        c cVar = tVar.get();
        t<Bitmap> gVar = new com.bumptech.glide.load.resource.bitmap.g(cVar.e(), com.bumptech.glide.b.c(context).f());
        t<Bitmap> a10 = this.f48709b.a(context, gVar, i10, i11);
        if (!gVar.equals(a10)) {
            gVar.recycle();
        }
        cVar.m(this.f48709b, a10.get());
        return tVar;
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        this.f48709b.b(messageDigest);
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f48709b.equals(((f) obj).f48709b);
        }
        return false;
    }

    @Override // b3.b
    public int hashCode() {
        return this.f48709b.hashCode();
    }
}
