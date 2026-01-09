package x5;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import java.io.File;
import y5.l;
/* compiled from: PdfThumbnailFetcher.java */
/* loaded from: classes2.dex */
public class f implements com.bumptech.glide.load.data.d<Bitmap> {

    /* renamed from: a */
    String f54640a;

    /* renamed from: b */
    Context f54641b;

    /* renamed from: c */
    int f54642c;

    /* renamed from: d */
    float f54643d;

    public f(String str, Context context, int i10, float f10) {
        this.f54640a = str;
        this.f54641b = context;
        this.f54642c = i10;
        this.f54643d = f10;
    }

    public /* synthetic */ void h(File file, d.a aVar) {
        new Handler(Looper.getMainLooper()).post(new e(aVar, l.f(file, this.f54641b, this.f54642c, this.f54643d)));
    }

    @Override // com.bumptech.glide.load.data.d
    public Class<Bitmap> a() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(Priority priority, d.a<? super Bitmap> aVar) {
        a.a(new d(this, new File(this.f54640a), aVar));
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }
}
