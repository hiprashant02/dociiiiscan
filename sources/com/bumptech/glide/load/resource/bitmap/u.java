package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.facebook.spectrum.image.ImageSize;
import com.ironsource.b9;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
/* compiled from: Downsampler.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: f  reason: collision with root package name */
    public static final b3.c<DecodeFormat> f9872f = b3.c.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* renamed from: g  reason: collision with root package name */
    public static final b3.c<PreferredColorSpace> f9873g = b3.c.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    public static final b3.c<DownsampleStrategy> f9874h = DownsampleStrategy.f9813h;

    /* renamed from: i  reason: collision with root package name */
    public static final b3.c<Boolean> f9875i;

    /* renamed from: j  reason: collision with root package name */
    public static final b3.c<Boolean> f9876j;

    /* renamed from: k  reason: collision with root package name */
    private static final Set<String> f9877k;

    /* renamed from: l  reason: collision with root package name */
    private static final b f9878l;

    /* renamed from: m  reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f9879m;

    /* renamed from: n  reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f9880n;

    /* renamed from: a  reason: collision with root package name */
    private final d3.d f9881a;

    /* renamed from: b  reason: collision with root package name */
    private final DisplayMetrics f9882b;

    /* renamed from: c  reason: collision with root package name */
    private final d3.b f9883c;

    /* renamed from: d  reason: collision with root package name */
    private final List<ImageHeaderParser> f9884d;

    /* renamed from: e  reason: collision with root package name */
    private final z f9885e = z.b();

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(d3.d dVar, Bitmap bitmap);

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f9875i = b3.c.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f9876j = b3.c.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f9877k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f9878l = new a();
        f9879m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f9880n = t3.l.g(0);
    }

    public u(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, d3.d dVar, d3.b bVar) {
        this.f9884d = list;
        this.f9882b = (DisplayMetrics) t3.k.d(displayMetrics);
        this.f9881a = (d3.d) t3.k.d(dVar);
        this.f9883c = (d3.b) t3.k.d(bVar);
    }

    private static int a(double d10) {
        int l10 = l(d10);
        int x10 = x(l10 * d10);
        return x((d10 / (x10 / l10)) * x10);
    }

    private void b(a0 a0Var, DecodeFormat decodeFormat, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean z12;
        Bitmap.Config config;
        if (this.f9885e.g(i10, i11, options, z10, z11)) {
            return;
        }
        if (decodeFormat != DecodeFormat.PREFER_ARGB_8888) {
            try {
                z12 = a0Var.d().hasAlpha();
            } catch (IOException e10) {
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + decodeFormat, e10);
                }
                z12 = false;
            }
            if (z12) {
                config = Bitmap.Config.ARGB_8888;
            } else {
                config = Bitmap.Config.RGB_565;
            }
            options.inPreferredConfig = config;
            if (config == Bitmap.Config.RGB_565) {
                options.inDither = true;
                return;
            }
            return;
        }
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
    }

    private static void c(ImageHeaderParser.ImageType imageType, a0 a0Var, b bVar, d3.d dVar, DownsampleStrategy downsampleStrategy, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) {
        int i15;
        int i16;
        int min;
        int floor;
        int floor2;
        if (i11 > 0 && i12 > 0) {
            if (r(i10)) {
                i16 = i11;
                i15 = i12;
            } else {
                i15 = i11;
                i16 = i12;
            }
            float b10 = downsampleStrategy.b(i15, i16, i13, i14);
            if (b10 > 0.0f) {
                DownsampleStrategy.SampleSizeRounding a10 = downsampleStrategy.a(i15, i16, i13, i14);
                if (a10 != null) {
                    float f10 = i15;
                    float f11 = i16;
                    int x10 = i15 / x(b10 * f10);
                    int x11 = i16 / x(b10 * f11);
                    DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
                    if (a10 == sampleSizeRounding) {
                        min = Math.max(x10, x11);
                    } else {
                        min = Math.min(x10, x11);
                    }
                    int max = Math.max(1, Integer.highestOneBit(min));
                    if (a10 == sampleSizeRounding && max < 1.0f / b10) {
                        max <<= 1;
                    }
                    options.inSampleSize = max;
                    if (imageType == ImageHeaderParser.ImageType.JPEG) {
                        float min2 = Math.min(max, 8);
                        floor = (int) Math.ceil(f10 / min2);
                        floor2 = (int) Math.ceil(f11 / min2);
                        int i17 = max / 8;
                        if (i17 > 0) {
                            floor /= i17;
                            floor2 /= i17;
                        }
                    } else if (imageType != ImageHeaderParser.ImageType.PNG && imageType != ImageHeaderParser.ImageType.PNG_A) {
                        if (imageType.isWebp()) {
                            float f12 = max;
                            floor = Math.round(f10 / f12);
                            floor2 = Math.round(f11 / f12);
                        } else if (i15 % max == 0 && i16 % max == 0) {
                            floor = i15 / max;
                            floor2 = i16 / max;
                        } else {
                            int[] m10 = m(a0Var, options, bVar, dVar);
                            floor = m10[0];
                            floor2 = m10[1];
                        }
                    } else {
                        float f13 = max;
                        floor = (int) Math.floor(f10 / f13);
                        floor2 = (int) Math.floor(f11 / f13);
                    }
                    double b11 = downsampleStrategy.b(floor, floor2, i13, i14);
                    options.inTargetDensity = a(b11);
                    options.inDensity = l(b11);
                    if (s(options)) {
                        options.inScaled = true;
                    } else {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    }
                    if (Log.isLoggable("Downsampler", 2)) {
                        Log.v("Downsampler", "Calculate scaling, source: [" + i11 + "x" + i12 + "], degreesToRotate: " + i10 + ", target: [" + i13 + "x" + i14 + "], power of two scaled: [" + floor + "x" + floor2 + "], exact scale factor: " + b10 + ", power of 2 sample size: " + max + ", adjusted scale factor: " + b11 + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            throw new IllegalArgumentException("Cannot scale with factor: " + b10 + " from: " + downsampleStrategy + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + b9.i.f23668e);
        } else if (Log.isLoggable("Downsampler", 3)) {
            Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i13 + "x" + i14 + b9.i.f23668e);
        }
    }

    private com.bumptech.glide.load.engine.t<Bitmap> e(a0 a0Var, int i10, int i11, b3.d dVar, b bVar) {
        boolean z10;
        byte[] bArr = (byte[]) this.f9883c.c(ImageSize.MAX_IMAGE_SIDE_DIMENSION, byte[].class);
        BitmapFactory.Options k10 = k();
        k10.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) dVar.c(f9872f);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) dVar.c(f9873g);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) dVar.c(DownsampleStrategy.f9813h);
        boolean booleanValue = ((Boolean) dVar.c(f9875i)).booleanValue();
        b3.c<Boolean> cVar = f9876j;
        if (dVar.c(cVar) != null && ((Boolean) dVar.c(cVar)).booleanValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        try {
            return g.d(h(a0Var, k10, downsampleStrategy, decodeFormat, preferredColorSpace, z10, i10, i11, booleanValue, bVar), this.f9881a);
        } finally {
            v(k10);
            this.f9883c.e(bArr);
        }
    }

    private Bitmap h(a0 a0Var, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z10, int i10, int i11, boolean z11, b bVar) {
        boolean z12;
        int i12;
        int i13;
        int i14;
        String str;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        ColorSpace colorSpace3;
        ColorSpace colorSpace4;
        boolean isWideGamut;
        float f10;
        int round;
        int round2;
        long b10 = t3.g.b();
        int[] m10 = m(a0Var, options, bVar, this.f9881a);
        boolean z13 = false;
        int i15 = m10[0];
        int i16 = m10[1];
        String str2 = options.outMimeType;
        if (i15 != -1 && i16 != -1) {
            z12 = z10;
        } else {
            z12 = false;
        }
        int c10 = a0Var.c();
        int j10 = h0.j(c10);
        boolean m11 = h0.m(c10);
        if (i10 == Integer.MIN_VALUE) {
            i12 = i11;
            if (r(j10)) {
                i13 = i16;
            } else {
                i13 = i15;
            }
        } else {
            i12 = i11;
            i13 = i10;
        }
        if (i12 == Integer.MIN_VALUE) {
            if (r(j10)) {
                i14 = i15;
            } else {
                i14 = i16;
            }
        } else {
            i14 = i12;
        }
        ImageHeaderParser.ImageType d10 = a0Var.d();
        c(d10, a0Var, bVar, this.f9881a, downsampleStrategy, j10, i15, i16, i13, i14, options);
        b(a0Var, decodeFormat, z12, m11, options, i13, i14);
        int i17 = Build.VERSION.SDK_INT;
        int i18 = options.inSampleSize;
        if (!z(d10)) {
            str = "Downsampler";
        } else {
            if (i15 >= 0 && i16 >= 0 && z11) {
                str = "Downsampler";
                round = i13;
                round2 = i14;
            } else {
                if (s(options)) {
                    f10 = options.inTargetDensity / options.inDensity;
                } else {
                    f10 = 1.0f;
                }
                int i19 = options.inSampleSize;
                float f11 = i19;
                round = Math.round(((int) Math.ceil(i15 / f11)) * f10);
                round2 = Math.round(((int) Math.ceil(i16 / f11)) * f10);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + round + "x" + round2 + "] for source [" + i15 + "x" + i16 + "], sampleSize: " + i19 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f10);
                }
            }
            if (round > 0 && round2 > 0) {
                y(options, this.f9881a, round, round2);
            }
        }
        if (preferredColorSpace != null) {
            if (i17 >= 28) {
                if (preferredColorSpace == PreferredColorSpace.DISPLAY_P3) {
                    colorSpace3 = options.outColorSpace;
                    if (colorSpace3 != null) {
                        colorSpace4 = options.outColorSpace;
                        isWideGamut = colorSpace4.isWideGamut();
                        if (isWideGamut) {
                            z13 = true;
                        }
                    }
                }
                colorSpace2 = ColorSpace.get(z13 ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                options.inPreferredColorSpace = colorSpace2;
            } else if (i17 >= 26) {
                named = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(named);
                options.inPreferredColorSpace = colorSpace;
            }
        }
        Bitmap i20 = i(a0Var, options, bVar, this.f9881a);
        bVar.a(this.f9881a, i20);
        if (Log.isLoggable(str, 2)) {
            t(i15, i16, str2, options, i20, i10, i11, b10);
        }
        if (i20 != null) {
            i20.setDensity(this.f9882b.densityDpi);
            Bitmap n10 = h0.n(this.f9881a, i20, c10);
            if (!i20.equals(n10)) {
                this.f9881a.c(i20);
                return n10;
            }
            return n10;
        }
        return null;
    }

    private static Bitmap i(a0 a0Var, BitmapFactory.Options options, b bVar, d3.d dVar) {
        if (!options.inJustDecodeBounds) {
            bVar.b();
            a0Var.b();
        }
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        String str = options.outMimeType;
        h0.i().lock();
        try {
            try {
                Bitmap a10 = a0Var.a(options);
                h0.i().unlock();
                return a10;
            } catch (IllegalArgumentException e10) {
                IOException u10 = u(e10, i10, i11, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", u10);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap != null) {
                    try {
                        dVar.c(bitmap);
                        options.inBitmap = null;
                        Bitmap i12 = i(a0Var, options, bVar, dVar);
                        h0.i().unlock();
                        return i12;
                    } catch (IOException unused) {
                        throw u10;
                    }
                }
                throw u10;
            }
        } catch (Throwable th2) {
            h0.i().unlock();
            throw th2;
        }
    }

    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return b9.i.f23666d + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options poll;
        synchronized (u.class) {
            Queue<BitmapFactory.Options> queue = f9880n;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new BitmapFactory.Options();
                w(poll);
            }
        }
        return poll;
    }

    private static int l(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    private static int[] m(a0 a0Var, BitmapFactory.Options options, b bVar, d3.d dVar) {
        options.inJustDecodeBounds = true;
        i(a0Var, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i10) {
        if (i10 != 90 && i10 != 270) {
            return false;
        }
        return true;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        if (i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10) {
            return true;
        }
        return false;
    }

    private static void t(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i10 + "x" + i11 + "] " + str + " with inBitmap " + n(options) + " for [" + i12 + "x" + i13 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + t3.g.a(j10));
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = f9880n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d10) {
        return (int) (d10 + 0.5d);
    }

    private static void y(BitmapFactory.Options options, d3.d dVar, int i10, int i11) {
        Bitmap.Config config;
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config3 = options.inPreferredConfig;
            config2 = Bitmap.Config.HARDWARE;
            if (config3 != config2) {
                config = options.outConfig;
            } else {
                return;
            }
        } else {
            config = null;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = dVar.e(i10, i11, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public com.bumptech.glide.load.engine.t<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, b3.d dVar) {
        return e(new a0.c(parcelFileDescriptor, this.f9884d, this.f9883c), i10, i11, dVar, f9878l);
    }

    public com.bumptech.glide.load.engine.t<Bitmap> f(InputStream inputStream, int i10, int i11, b3.d dVar, b bVar) {
        return e(new a0.b(inputStream, this.f9884d, this.f9883c), i10, i11, dVar, bVar);
    }

    public com.bumptech.glide.load.engine.t<Bitmap> g(ByteBuffer byteBuffer, int i10, int i11, b3.d dVar) {
        return e(new a0.a(byteBuffer, this.f9884d, this.f9883c), i10, i11, dVar, f9878l);
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }

    /* compiled from: Downsampler.java */
    /* loaded from: classes.dex */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.u.b
        public void a(d3.d dVar, Bitmap bitmap) {
        }
    }
}
