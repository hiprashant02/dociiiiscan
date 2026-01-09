package x5;

import android.content.Context;
import android.graphics.Bitmap;
import g3.o;
import g3.p;
import g3.s;
/* compiled from: GlidePdfThumbnailModelLoaderFactory.java */
/* loaded from: classes2.dex */
public class c implements p<String, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f54634a;

    public c(Context context) {
        this.f54634a = context;
    }

    @Override // g3.p
    public o<String, Bitmap> e(s sVar) {
        return new b(this.f54634a);
    }

    @Override // g3.p
    public void d() {
    }
}
