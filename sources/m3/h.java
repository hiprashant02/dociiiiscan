package m3;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.t;
/* compiled from: GifFrameResourceDecoder.java */
/* loaded from: classes.dex */
public final class h implements b3.e<z2.a, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final d3.d f48733a;

    public h(d3.d dVar) {
        this.f48733a = dVar;
    }

    @Override // b3.e
    /* renamed from: c */
    public t<Bitmap> b(z2.a aVar, int i10, int i11, b3.d dVar) {
        return com.bumptech.glide.load.resource.bitmap.g.d(aVar.b(), this.f48733a);
    }

    @Override // b3.e
    /* renamed from: d */
    public boolean a(z2.a aVar, b3.d dVar) {
        return true;
    }
}
