package k3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.t;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
/* compiled from: AnimatedImageDecoder.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final List<ImageHeaderParser> f47358a;

    /* renamed from: b  reason: collision with root package name */
    private final d3.b f47359b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedImageDecoder.java */
    /* loaded from: classes.dex */
    public static final class a implements t<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private final AnimatedImageDrawable f47360a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f47360a = animatedImageDrawable;
        }

        @Override // com.bumptech.glide.load.engine.t
        /* renamed from: a */
        public AnimatedImageDrawable get() {
            return this.f47360a;
        }

        @Override // com.bumptech.glide.load.engine.t
        public Class<Drawable> b() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.engine.t
        public int getSize() {
            int intrinsicWidth;
            int intrinsicHeight;
            intrinsicWidth = this.f47360a.getIntrinsicWidth();
            intrinsicHeight = this.f47360a.getIntrinsicHeight();
            return intrinsicWidth * intrinsicHeight * t3.l.j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // com.bumptech.glide.load.engine.t
        public void recycle() {
            this.f47360a.stop();
            this.f47360a.clearAnimationCallbacks();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedImageDecoder.java */
    /* loaded from: classes.dex */
    public static final class b implements b3.e<ByteBuffer, Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private final h f47361a;

        b(h hVar) {
            this.f47361a = hVar;
        }

        @Override // b3.e
        /* renamed from: c */
        public t<Drawable> b(ByteBuffer byteBuffer, int i10, int i11, b3.d dVar) {
            ImageDecoder.Source createSource;
            createSource = ImageDecoder.createSource(byteBuffer);
            return this.f47361a.b(createSource, i10, i11, dVar);
        }

        @Override // b3.e
        /* renamed from: d */
        public boolean a(ByteBuffer byteBuffer, b3.d dVar) {
            return this.f47361a.d(byteBuffer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedImageDecoder.java */
    /* loaded from: classes.dex */
    public static final class c implements b3.e<InputStream, Drawable> {

        /* renamed from: a  reason: collision with root package name */
        private final h f47362a;

        c(h hVar) {
            this.f47362a = hVar;
        }

        @Override // b3.e
        /* renamed from: c */
        public t<Drawable> b(InputStream inputStream, int i10, int i11, b3.d dVar) {
            ImageDecoder.Source createSource;
            createSource = ImageDecoder.createSource(t3.a.b(inputStream));
            return this.f47362a.b(createSource, i10, i11, dVar);
        }

        @Override // b3.e
        /* renamed from: d */
        public boolean a(InputStream inputStream, b3.d dVar) {
            return this.f47362a.c(inputStream);
        }
    }

    private h(List<ImageHeaderParser> list, d3.b bVar) {
        this.f47358a = list;
        this.f47359b = bVar;
    }

    public static b3.e<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, d3.b bVar) {
        return new b(new h(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP && (Build.VERSION.SDK_INT < 31 || imageType != ImageHeaderParser.ImageType.ANIMATED_AVIF)) {
            return false;
        }
        return true;
    }

    public static b3.e<InputStream, Drawable> f(List<ImageHeaderParser> list, d3.b bVar) {
        return new c(new h(list, bVar));
    }

    t<Drawable> b(ImageDecoder.Source source, int i10, int i11, b3.d dVar) {
        Drawable decodeDrawable;
        decodeDrawable = ImageDecoder.decodeDrawable(source, new i3.l(i10, i11, dVar));
        if (k3.b.a(decodeDrawable)) {
            return new a(k3.c.a(decodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + decodeDrawable);
    }

    boolean c(InputStream inputStream) {
        return e(com.bumptech.glide.load.a.f(this.f47358a, inputStream, this.f47359b));
    }

    boolean d(ByteBuffer byteBuffer) {
        return e(com.bumptech.glide.load.a.g(this.f47358a, byteBuffer));
    }
}
