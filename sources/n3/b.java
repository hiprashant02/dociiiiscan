package n3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.resource.bitmap.c0;
import t3.k;
/* compiled from: BitmapDrawableTranscoder.java */
/* loaded from: classes.dex */
public class b implements e<Bitmap, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f49048a;

    public b(Resources resources) {
        this.f49048a = (Resources) k.d(resources);
    }

    @Override // n3.e
    public t<BitmapDrawable> a(t<Bitmap> tVar, b3.d dVar) {
        return c0.d(this.f49048a, tVar);
    }
}
