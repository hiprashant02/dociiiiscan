package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler;

import android.content.ContentResolver;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.MemoryFile;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.DrawableBitmapState;
import com.microsoft.identity.common.java.AuthenticationConstants;
import g7.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.internal.http2.Http2;
/* loaded from: classes2.dex */
public abstract class MainAbstractDecoder {

    /* renamed from: h  reason: collision with root package name */
    private static b f14550h = new b();

    /* renamed from: a  reason: collision with root package name */
    protected final SOURCE f14551a;

    /* renamed from: b  reason: collision with root package name */
    protected int f14552b;

    /* renamed from: c  reason: collision with root package name */
    private Uri f14553c;

    /* renamed from: d  reason: collision with root package name */
    private Resources f14554d;

    /* renamed from: e  reason: collision with root package name */
    private f7.a f14555e;

    /* renamed from: f  reason: collision with root package name */
    private MemoryFile f14556f;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f14557g;

    /* loaded from: classes2.dex */
    protected enum SOURCE {
        RESOURCE,
        URI,
        NON
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class b extends HashMap<String, MemoryFile> {

        /* renamed from: a  reason: collision with root package name */
        private Lock f14558a;

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            this.f14558a.lock();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            this.f14558a.unlock();
        }

        private b() {
            this.f14558a = new ReentrantLock();
        }
    }

    public MainAbstractDecoder(Resources resources, int i10) {
        this.f14552b = 0;
        this.f14553c = null;
        this.f14555e = null;
        this.f14556f = null;
        this.f14557g = false;
        this.f14551a = i10 == 0 ? SOURCE.NON : SOURCE.RESOURCE;
        this.f14552b = i10;
        this.f14554d = resources;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Bitmap c(Bitmap bitmap, RectF rectF, int i10) {
        if (rectF != null && bitmap != null) {
            c K = c.K(rectF);
            Rect A = K.P(i10).A();
            K.N();
            if (A.left != 0 || A.top != 0 || A.width() != bitmap.getWidth() || A.height() != bitmap.getHeight()) {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (A.right > width) {
                    A.right = width;
                }
                if (A.bottom > height) {
                    A.bottom = height;
                }
                if (A.left < 0) {
                    A.left = 0;
                }
                if (A.top < 0) {
                    A.top = 0;
                }
                int i11 = A.left;
                int i12 = A.top;
                int width2 = A.width();
                int height2 = A.height();
                if (width2 > 0 && height2 > 0) {
                    bitmap = Bitmap.createBitmap(bitmap, i11, i12, width2, height2);
                } else {
                    bitmap = q1.f13564a;
                }
            }
            f7.b.d(A);
        }
        return bitmap;
    }

    public static ContentResolver f() {
        return com.cv.lufick.common.helper.c.d().getContentResolver();
    }

    public static InputStream i(Uri uri) {
        if (!uri.getScheme().equals("http") && !uri.getScheme().equals(AuthenticationConstants.HTTPS_PROTOCOL_STRING)) {
            return f().openInputStream(uri);
        }
        try {
            return new URI(uri.toString()).toURL().openStream();
        } catch (Exception e10) {
            o6.a.h(e10);
            return f().openInputStream(uri);
        }
    }

    public static Uri q(Resources resources, int i10) {
        return Uri.parse("android.resource://" + resources.getResourcePackageName(i10) + '/' + resources.getResourceTypeName(i10) + '/' + resources.getResourceEntryName(i10));
    }

    public synchronized void a() {
        if (this.f14551a == SOURCE.URI) {
            this.f14557g = true;
            f14550h.c();
            this.f14556f = f14550h.get(j());
            f14550h.d();
            if (this.f14556f == null) {
                return;
            }
            try {
                InputStream h10 = h();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
                while (true) {
                    int read = h10.read(bArr, 0, Http2.INITIAL_MAX_FRAME_SIZE);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                MemoryFile memoryFile = new MemoryFile(j(), byteArray.length);
                memoryFile.allowPurging(false);
                memoryFile.writeBytes(byteArray, 0, 0, byteArray.length);
                this.f14556f = memoryFile;
            } catch (IOException e10) {
                o6.a.h(e10);
            }
            this.f14557g = false;
        }
    }

    protected abstract f7.a b();

    public abstract Bitmap d(int i10, int i11, boolean z10, DrawableBitmapState drawableBitmapState);

    public abstract Bitmap e(RectF rectF, RectF rectF2);

    protected void finalize() {
        super.finalize();
    }

    public abstract Drawable g();

    public InputStream h() {
        if (this.f14556f == null) {
            f14550h.c();
            this.f14556f = f14550h.get(j());
            f14550h.d();
        }
        if (this.f14556f != null) {
            while (this.f14557g) {
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException e10) {
                    o6.a.h(e10);
                }
            }
            return this.f14556f.getInputStream();
        }
        return i(m());
    }

    public String j() {
        return m().getPath();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Resources k() {
        return this.f14554d;
    }

    public final f7.a l() {
        if (this.f14555e == null) {
            this.f14555e = b();
        }
        return this.f14555e;
    }

    public Uri m() {
        Uri uri = this.f14553c;
        if (uri == null) {
            Uri q10 = q(k(), this.f14552b);
            this.f14553c = q10;
            return q10;
        }
        return uri;
    }

    public boolean n() {
        return false;
    }

    public abstract boolean o();

    public MainAbstractDecoder(Resources resources, Uri uri) {
        this.f14552b = 0;
        this.f14553c = null;
        this.f14555e = null;
        this.f14556f = null;
        this.f14557g = false;
        this.f14553c = uri;
        this.f14554d = resources;
        this.f14551a = SOURCE.URI;
    }

    public void p() {
    }
}
