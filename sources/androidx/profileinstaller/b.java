package androidx.profileinstaller;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.f;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
/* compiled from: DeviceProfileWriter.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final AssetManager f6000a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f6001b;

    /* renamed from: c  reason: collision with root package name */
    private final f.c f6002c;

    /* renamed from: e  reason: collision with root package name */
    private final File f6004e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6005f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6006g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6007h;

    /* renamed from: j  reason: collision with root package name */
    private c[] f6009j;

    /* renamed from: k  reason: collision with root package name */
    private byte[] f6010k;

    /* renamed from: i  reason: collision with root package name */
    private boolean f6008i = false;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f6003d = c();

    public b(AssetManager assetManager, Executor executor, f.c cVar, String str, String str2, String str3, File file) {
        this.f6000a = assetManager;
        this.f6001b = executor;
        this.f6002c = cVar;
        this.f6005f = str;
        this.f6006g = str2;
        this.f6007h = str3;
        this.f6004e = file;
    }

    private void b() {
        if (this.f6008i) {
            return;
        }
        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
    }

    private static byte[] c() {
        switch (Build.VERSION.SDK_INT) {
            case 24:
            case 25:
                return l.f6036e;
            case 26:
                return l.f6035d;
            case 27:
                return l.f6034c;
            case 28:
            case 29:
            case 30:
                return l.f6033b;
            case 31:
            case 32:
            case 33:
                return l.f6032a;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i10, Object obj) {
        this.f6002c.a(i10, obj);
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 != 24 && i10 != 25) {
            switch (i10) {
                case 31:
                case 32:
                case 33:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    private void h(final int i10, final Object obj) {
        this.f6001b.execute(new Runnable() { // from class: androidx.profileinstaller.a
            @Override // java.lang.Runnable
            public final void run() {
                b.this.e(i10, obj);
            }
        });
    }

    public boolean d() {
        if (this.f6003d == null) {
            h(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        } else if (!this.f6004e.canWrite()) {
            h(4, null);
            return false;
        } else {
            this.f6008i = true;
            return true;
        }
    }

    public b f() {
        b();
        if (this.f6003d == null) {
            return this;
        }
        try {
            AssetFileDescriptor openFd = this.f6000a.openFd(this.f6006g);
            FileInputStream createInputStream = openFd.createInputStream();
            this.f6009j = k.w(createInputStream, k.o(createInputStream, k.f6030a), this.f6005f);
            if (createInputStream != null) {
                createInputStream.close();
            }
            openFd.close();
        } catch (FileNotFoundException e10) {
            this.f6002c.a(6, e10);
        } catch (IOException e11) {
            this.f6002c.a(7, e11);
        } catch (IllegalStateException e12) {
            this.f6002c.a(8, e12);
        }
        c[] cVarArr = this.f6009j;
        if (cVarArr != null && g()) {
            try {
                AssetFileDescriptor openFd2 = this.f6000a.openFd(this.f6007h);
                try {
                    FileInputStream createInputStream2 = openFd2.createInputStream();
                    this.f6009j = k.q(createInputStream2, k.o(createInputStream2, k.f6031b), this.f6003d, cVarArr);
                    if (createInputStream2 != null) {
                        createInputStream2.close();
                    }
                    openFd2.close();
                    return this;
                } catch (Throwable th2) {
                    if (openFd2 != null) {
                        try {
                            openFd2.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e13) {
                this.f6002c.a(9, e13);
            } catch (IOException e14) {
                this.f6002c.a(7, e14);
            } catch (IllegalStateException e15) {
                this.f6009j = null;
                this.f6002c.a(8, e15);
            }
        }
        return this;
    }

    public b i() {
        ByteArrayOutputStream byteArrayOutputStream;
        c[] cVarArr = this.f6009j;
        byte[] bArr = this.f6003d;
        if (cVarArr != null && bArr != null) {
            b();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    k.E(byteArrayOutputStream, bArr);
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                this.f6002c.a(7, e10);
            } catch (IllegalStateException e11) {
                this.f6002c.a(8, e11);
            }
            if (!k.B(byteArrayOutputStream, bArr, cVarArr)) {
                this.f6002c.a(5, null);
                this.f6009j = null;
                byteArrayOutputStream.close();
                return this;
            }
            this.f6010k = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            this.f6009j = null;
        }
        return this;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.profileinstaller.c[], byte[]] */
    public boolean j() {
        byte[] bArr = this.f6010k;
        if (bArr == null) {
            return false;
        }
        b();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.f6004e);
                    d.l(byteArrayInputStream, fileOutputStream);
                    h(1, null);
                    fileOutputStream.close();
                    byteArrayInputStream.close();
                    return true;
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (FileNotFoundException e10) {
                h(6, e10);
                return false;
            } catch (IOException e11) {
                h(7, e11);
                return false;
            }
        } finally {
            this.f6010k = null;
            this.f6009j = null;
        }
    }
}
