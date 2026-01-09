package m3;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.ironsource.b9;
import i3.n;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import t3.l;
import z2.a;
/* compiled from: ByteBufferGifDecoder.java */
/* loaded from: classes.dex */
public class a implements b3.e<ByteBuffer, c> {

    /* renamed from: f  reason: collision with root package name */
    private static final C0630a f48687f = new C0630a();

    /* renamed from: g  reason: collision with root package name */
    private static final b f48688g = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Context f48689a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ImageHeaderParser> f48690b;

    /* renamed from: c  reason: collision with root package name */
    private final b f48691c;

    /* renamed from: d  reason: collision with root package name */
    private final C0630a f48692d;

    /* renamed from: e  reason: collision with root package name */
    private final m3.b f48693e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: m3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0630a {
        C0630a() {
        }

        z2.a a(a.InterfaceC0762a interfaceC0762a, z2.c cVar, ByteBuffer byteBuffer, int i10) {
            return new z2.e(interfaceC0762a, cVar, byteBuffer, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<z2.d> f48694a = l.g(0);

        b() {
        }

        synchronized z2.d a(ByteBuffer byteBuffer) {
            z2.d poll;
            poll = this.f48694a.poll();
            if (poll == null) {
                poll = new z2.d();
            }
            return poll.p(byteBuffer);
        }

        synchronized void b(z2.d dVar) {
            dVar.a();
            this.f48694a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, d3.d dVar, d3.b bVar) {
        this(context, list, dVar, bVar, f48688g, f48687f);
    }

    private e d(ByteBuffer byteBuffer, int i10, int i11, z2.d dVar, b3.d dVar2) {
        Bitmap.Config config;
        long b10 = t3.g.b();
        try {
            z2.c c10 = dVar.c();
            if (c10.b() > 0 && c10.c() == 0) {
                if (dVar2.c(i.f48734a) == DecodeFormat.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                z2.a a10 = this.f48692d.a(this.f48693e, c10, byteBuffer, e(c10, i10, i11));
                a10.e(config);
                a10.c();
                Bitmap b11 = a10.b();
                if (b11 == null) {
                    return null;
                }
                e eVar = new e(new c(this.f48689a, a10, n.c(), i10, i11, b11));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + t3.g.a(b10));
                }
                return eVar;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + t3.g.a(b10));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + t3.g.a(b10));
            }
        }
    }

    private static int e(z2.c cVar, int i10, int i11) {
        int highestOneBit;
        int min = Math.min(cVar.a() / i11, cVar.d() / i10);
        if (min == 0) {
            highestOneBit = 0;
        } else {
            highestOneBit = Integer.highestOneBit(min);
        }
        int max = Math.max(1, highestOneBit);
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + b9.i.f23668e);
        }
        return max;
    }

    @Override // b3.e
    /* renamed from: c */
    public e b(ByteBuffer byteBuffer, int i10, int i11, b3.d dVar) {
        z2.d a10 = this.f48691c.a(byteBuffer);
        try {
            return d(byteBuffer, i10, i11, a10, dVar);
        } finally {
            this.f48691c.b(a10);
        }
    }

    @Override // b3.e
    /* renamed from: f */
    public boolean a(ByteBuffer byteBuffer, b3.d dVar) {
        if (!((Boolean) dVar.c(i.f48735b)).booleanValue() && com.bumptech.glide.load.a.g(this.f48690b, byteBuffer) == ImageHeaderParser.ImageType.GIF) {
            return true;
        }
        return false;
    }

    a(Context context, List<ImageHeaderParser> list, d3.d dVar, d3.b bVar, b bVar2, C0630a c0630a) {
        this.f48689a = context.getApplicationContext();
        this.f48690b = list;
        this.f48692d = c0630a;
        this.f48693e = new m3.b(dVar, bVar);
        this.f48691c = bVar2;
    }
}
