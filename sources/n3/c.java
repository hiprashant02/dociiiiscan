package n3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.t;
/* compiled from: DrawableBytesTranscoder.java */
/* loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final d3.d f49049a;

    /* renamed from: b  reason: collision with root package name */
    private final e<Bitmap, byte[]> f49050b;

    /* renamed from: c  reason: collision with root package name */
    private final e<m3.c, byte[]> f49051c;

    public c(d3.d dVar, e<Bitmap, byte[]> eVar, e<m3.c, byte[]> eVar2) {
        this.f49049a = dVar;
        this.f49050b = eVar;
        this.f49051c = eVar2;
    }

    @Override // n3.e
    public t<byte[]> a(t<Drawable> tVar, b3.d dVar) {
        Drawable drawable = tVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f49050b.a(com.bumptech.glide.load.resource.bitmap.g.d(((BitmapDrawable) drawable).getBitmap(), this.f49049a), dVar);
        }
        if (drawable instanceof m3.c) {
            return this.f49051c.a(b(tVar), dVar);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static t<m3.c> b(t<Drawable> tVar) {
        return tVar;
    }
}
