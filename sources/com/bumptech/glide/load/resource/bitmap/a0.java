package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
/* compiled from: ImageReader.java */
/* loaded from: classes.dex */
interface a0 {

    /* compiled from: ImageReader.java */
    /* loaded from: classes.dex */
    public static final class b implements a0 {

        /* renamed from: a  reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f9820a;

        /* renamed from: b  reason: collision with root package name */
        private final d3.b f9821b;

        /* renamed from: c  reason: collision with root package name */
        private final List<ImageHeaderParser> f9822c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(InputStream inputStream, List<ImageHeaderParser> list, d3.b bVar) {
            this.f9821b = (d3.b) t3.k.d(bVar);
            this.f9822c = (List) t3.k.d(list);
            this.f9820a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f9820a.a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public void b() {
            this.f9820a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public int c() {
            return com.bumptech.glide.load.a.b(this.f9822c, this.f9820a.a(), this.f9821b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.f(this.f9822c, this.f9820a.a(), this.f9821b);
        }
    }

    Bitmap a(BitmapFactory.Options options);

    void b();

    int c();

    ImageHeaderParser.ImageType d();

    /* compiled from: ImageReader.java */
    /* loaded from: classes.dex */
    public static final class a implements a0 {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f9817a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ImageHeaderParser> f9818b;

        /* renamed from: c  reason: collision with root package name */
        private final d3.b f9819c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, d3.b bVar) {
            this.f9817a = byteBuffer;
            this.f9818b = list;
            this.f9819c = bVar;
        }

        private InputStream e() {
            return t3.a.g(t3.a.d(this.f9817a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(e(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public int c() {
            return com.bumptech.glide.load.a.c(this.f9818b, t3.a.d(this.f9817a), this.f9819c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.g(this.f9818b, t3.a.d(this.f9817a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public void b() {
        }
    }

    /* compiled from: ImageReader.java */
    /* loaded from: classes.dex */
    public static final class c implements a0 {

        /* renamed from: a  reason: collision with root package name */
        private final d3.b f9823a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ImageHeaderParser> f9824b;

        /* renamed from: c  reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f9825c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, d3.b bVar) {
            this.f9823a = (d3.b) t3.k.d(bVar);
            this.f9824b = (List) t3.k.d(list);
            this.f9825c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f9825c.a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public int c() {
            return com.bumptech.glide.load.a.a(this.f9824b, this.f9825c, this.f9823a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public ImageHeaderParser.ImageType d() {
            return com.bumptech.glide.load.a.e(this.f9824b, this.f9825c, this.f9823a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a0
        public void b() {
        }
    }
}
