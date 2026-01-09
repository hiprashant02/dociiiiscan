package n3;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.t;
import java.io.ByteArrayOutputStream;
/* compiled from: BitmapBytesTranscoder.java */
/* loaded from: classes.dex */
public class a implements e<Bitmap, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap.CompressFormat f49046a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49047b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // n3.e
    public t<byte[]> a(t<Bitmap> tVar, b3.d dVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        tVar.get().compress(this.f49046a, this.f49047b, byteArrayOutputStream);
        tVar.recycle();
        return new j3.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i10) {
        this.f49046a = compressFormat;
        this.f49047b = i10;
    }
}
