package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.inmobi.media.C1126w4;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
/* renamed from: com.inmobi.media.w4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1126w4 implements InterfaceC1112v4 {

    /* renamed from: a  reason: collision with root package name */
    public final Movie f23070a;

    /* renamed from: b  reason: collision with root package name */
    public int f23071b;

    /* renamed from: c  reason: collision with root package name */
    public long f23072c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f23073d;

    /* renamed from: e  reason: collision with root package name */
    public C1140x4 f23074e;

    public C1126w4(String filePath) {
        kotlin.jvm.internal.r.g(filePath, "filePath");
        File file = new File(filePath);
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read(bArr);
            C1033p9.a((Closeable) fileInputStream);
            Movie decodeByteArray = Movie.decodeByteArray(bArr, 0, read);
            this.f23070a = decodeByteArray;
            if (decodeByteArray != null) {
                return;
            }
            throw new IllegalStateException("Cannot decode gif byte array");
        } catch (Throwable th2) {
            C1033p9.a((Closeable) fileInputStream);
            throw th2;
        }
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void a(boolean z10) {
        this.f23073d = z10;
        if (!this.f23073d) {
            this.f23072c = SystemClock.uptimeMillis() - this.f23071b;
        }
        C1140x4 c1140x4 = this.f23074e;
        if (c1140x4 != null) {
            kotlin.jvm.internal.r.d(c1140x4);
            c1140x4.invalidate();
        }
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void b() {
        int i10;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f23072c == 0) {
            this.f23072c = uptimeMillis;
        }
        Movie movie = this.f23070a;
        if (movie != null) {
            i10 = movie.duration();
        } else {
            i10 = 0;
        }
        if (i10 == 0) {
            i10 = 1000;
        }
        int i11 = (int) ((uptimeMillis - this.f23072c) % i10);
        this.f23071b = i11;
        Movie movie2 = this.f23070a;
        if (movie2 != null) {
            movie2.setTime(i11);
        }
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final boolean c() {
        return !this.f23073d;
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final int d() {
        Movie movie = this.f23070a;
        if (movie != null) {
            return movie.width();
        }
        return 0;
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: af.n7
            @Override // java.lang.Runnable
            public final void run() {
                C1126w4.a(C1126w4.this);
            }
        });
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final int a() {
        Movie movie = this.f23070a;
        if (movie != null) {
            return movie.height();
        }
        return 0;
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void a(Canvas canvas, float f10, float f11) {
        Movie movie = this.f23070a;
        if (movie != null) {
            movie.draw(canvas, f10, f11);
        }
        Movie movie2 = this.f23070a;
        if (this.f23071b + 20 >= (movie2 != null ? movie2.duration() : 0)) {
            e();
        }
    }

    public static final void a(C1126w4 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f23071b = 0;
        this$0.a(false);
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void a(C1140x4 c1140x4) {
        this.f23074e = c1140x4;
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void start() {
    }
}
