package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;
/* compiled from: UnpackingSoSource.java */
/* loaded from: classes2.dex */
public abstract class b0 extends com.facebook.soloader.e implements com.facebook.soloader.b {

    /* renamed from: d  reason: collision with root package name */
    protected final Context f15956d;

    /* renamed from: e  reason: collision with root package name */
    private String[] f15957e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UnpackingSoSource.java */
    /* loaded from: classes2.dex */
    public class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (!str.equals("dso_state") && !str.equals("dso_lock") && !str.equals("dso_deps")) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UnpackingSoSource.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f15959a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f15960b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f15961c;

        b(boolean z10, File file, k kVar) {
            this.f15959a = z10;
            this.f15960b = file;
            this.f15961c = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.f("fb-UnpackingSoSource", "starting syncer worker");
            try {
                if (this.f15959a) {
                    SysUtil.f(b0.this.f15975a);
                }
                b0.t(this.f15960b, (byte) 1, this.f15959a);
                l.f("fb-UnpackingSoSource", "releasing dso store lock for " + b0.this.f15975a + " (from syncer thread)");
                this.f15961c.close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* compiled from: UnpackingSoSource.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f15963a;

        /* renamed from: b  reason: collision with root package name */
        public final String f15964b;

        public c(String str, String str2) {
            this.f15963a = str;
            this.f15964b = str2;
        }
    }

    /* compiled from: UnpackingSoSource.java */
    /* loaded from: classes2.dex */
    protected static final class d implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        private final c f15965a;

        /* renamed from: b  reason: collision with root package name */
        private final InputStream f15966b;

        public d(c cVar, InputStream inputStream) {
            this.f15965a = cVar;
            this.f15966b = inputStream;
        }

        public int available() {
            return this.f15966b.available();
        }

        public c c() {
            return this.f15965a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f15966b.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b0(Context context, String str) {
        super(n(context, str), 1);
        this.f15956d = context;
    }

    private void i() {
        File[] listFiles = this.f15975a.listFiles(new a());
        if (listFiles != null) {
            for (File file : listFiles) {
                l.f("fb-UnpackingSoSource", "Deleting " + file);
                SysUtil.c(file);
            }
            return;
        }
        throw new IOException("unable to list directory " + this.f15975a);
    }

    private static boolean l(int i10) {
        if ((i10 & 2) != 0) {
            return true;
        }
        return false;
    }

    public static File n(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + "/" + str);
    }

    private boolean q(k kVar, int i10) {
        byte b10;
        boolean z10;
        RandomAccessFile randomAccessFile;
        File file = new File(this.f15975a, "dso_state");
        byte[] m10 = m();
        boolean l10 = l(i10);
        if (!l10 && !j(m10)) {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                if (randomAccessFile.length() == 1) {
                    try {
                        b10 = randomAccessFile.readByte();
                    } catch (IOException e10) {
                        l.f("fb-UnpackingSoSource", "dso store " + this.f15975a + " regeneration interrupted: " + e10.getMessage());
                    }
                    if (b10 == 1) {
                        l.f("fb-UnpackingSoSource", "dso store " + this.f15975a + " regeneration not needed: state file clean");
                        randomAccessFile.close();
                    }
                }
                b10 = 0;
                randomAccessFile.close();
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            b10 = 0;
        }
        if (b10 == 1) {
            return false;
        }
        if ((i10 & 4) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        l.f("fb-UnpackingSoSource", "so store dirty: regenerating");
        t(file, (byte) 0, z10);
        i();
        e o10 = o(l10);
        try {
            o10.d(this.f15975a);
            o10.close();
            randomAccessFile = new RandomAccessFile(new File(this.f15975a, "dso_deps"), "rw");
            try {
                randomAccessFile.write(m10);
                randomAccessFile.setLength(randomAccessFile.getFilePointer());
                randomAccessFile.close();
                b bVar = new b(z10, file, kVar);
                if (r(i10)) {
                    new Thread(bVar, "SoSync:" + this.f15975a.getName()).start();
                } else {
                    bVar.run();
                }
                return true;
            } finally {
                try {
                    randomAccessFile.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
        } catch (Throwable th4) {
            if (o10 != null) {
                try {
                    o10.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    private static boolean r(int i10) {
        if ((i10 & 1) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(File file, byte b10, boolean z10) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0L);
            randomAccessFile.write(b10);
            randomAccessFile.setLength(randomAccessFile.getFilePointer());
            if (z10) {
                randomAccessFile.getFD().sync();
            }
            randomAccessFile.close();
        } catch (SyncFailedException e10) {
            l.h("fb-UnpackingSoSource", "state file sync failed", e10);
        }
    }

    @Override // com.facebook.soloader.b
    public void a() {
        try {
            k i10 = SysUtil.i(this.f15975a, new File(this.f15975a, "dso_lock"));
            if (i10 != null) {
                i10.close();
            }
        } catch (Exception e10) {
            l.c("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + getClass().getName() + " (" + this.f15975a + "): ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.soloader.z
    public void e(int i10) {
        SysUtil.n(this.f15975a);
        if (!this.f15975a.canWrite() && !this.f15975a.setWritable(true)) {
            throw new IOException("error adding " + this.f15975a.getCanonicalPath() + " write permission");
        }
        k kVar = null;
        try {
            try {
                k i11 = SysUtil.i(this.f15975a, new File(this.f15975a, "dso_lock"));
                try {
                    l.f("fb-UnpackingSoSource", "locked dso store " + this.f15975a);
                    if (!this.f15975a.canWrite() && !this.f15975a.setWritable(true)) {
                        throw new IOException("error adding " + this.f15975a.getCanonicalPath() + " write permission");
                    }
                    if (!q(i11, i10)) {
                        l.d("fb-UnpackingSoSource", "dso store is up-to-date: " + this.f15975a);
                        kVar = i11;
                    }
                    if (kVar != null) {
                        l.f("fb-UnpackingSoSource", "releasing dso store lock for " + this.f15975a);
                        kVar.close();
                    } else {
                        l.f("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f15975a + " (syncer thread started)");
                    }
                    if (this.f15975a.canWrite() && !this.f15975a.setWritable(false)) {
                        throw new IOException("error removing " + this.f15975a.getCanonicalPath() + " write permission");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    kVar = i11;
                    if (kVar != null) {
                        l.f("fb-UnpackingSoSource", "releasing dso store lock for " + this.f15975a);
                        kVar.close();
                    } else {
                        l.f("fb-UnpackingSoSource", "not releasing dso store lock for " + this.f15975a + " (syncer thread started)");
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            if (this.f15975a.canWrite() && !this.f15975a.setWritable(false)) {
                throw new IOException("error removing " + this.f15975a.getCanonicalPath() + " write permission");
            }
            throw th4;
        }
    }

    protected boolean j(byte[] bArr) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(this.f15975a, "dso_deps"), "rw");
            if (randomAccessFile.length() == 0) {
                randomAccessFile.close();
                return true;
            }
            int length = (int) randomAccessFile.length();
            byte[] bArr2 = new byte[length];
            if (randomAccessFile.read(bArr2) != length) {
                l.f("fb-UnpackingSoSource", "short read of so store deps file: marking unclean");
                randomAccessFile.close();
                return true;
            }
            boolean k10 = k(bArr2, bArr);
            randomAccessFile.close();
            return k10;
        } catch (IOException e10) {
            l.h("fb-UnpackingSoSource", "failed to compare whether deps changed", e10);
            return true;
        }
    }

    protected boolean k(byte[] bArr, byte[] bArr2) {
        return !Arrays.equals(bArr, bArr2);
    }

    protected byte[] m() {
        Parcel obtain = Parcel.obtain();
        e o10 = o(false);
        try {
            c[] c10 = o10.c();
            obtain.writeInt(c10.length);
            for (c cVar : c10) {
                obtain.writeString(cVar.f15963a);
                obtain.writeString(cVar.f15964b);
            }
            o10.close();
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            return marshall;
        } catch (Throwable th2) {
            if (o10 != null) {
                try {
                    o10.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    protected abstract e o(boolean z10);

    public void p() {
        e(2);
    }

    public void s(String[] strArr) {
        this.f15957e = strArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: UnpackingSoSource.java */
    /* loaded from: classes2.dex */
    public static abstract class e implements Closeable {
        public void b(d dVar, byte[] bArr, File file) {
            boolean exists;
            boolean writable;
            l.d("fb-UnpackingSoSource", "extracting DSO " + dVar.c().f15963a);
            File file2 = new File(file, dVar.c().f15963a);
            try {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        int available = dVar.available();
                        if (available > 1) {
                            SysUtil.d(randomAccessFile.getFD(), available);
                        }
                        SysUtil.a(randomAccessFile, dVar.f15966b, Integer.MAX_VALUE, bArr);
                        randomAccessFile.setLength(randomAccessFile.getFilePointer());
                        if (file2.setExecutable(true, false)) {
                            randomAccessFile.close();
                            if (exists) {
                                if (!writable) {
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        throw new IOException("cannot make file executable: " + file2);
                    } catch (Throwable th2) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e10) {
                    l.b("fb-UnpackingSoSource", "error extracting dso  " + file2 + " due to: " + e10);
                    SysUtil.c(file2);
                    throw e10;
                }
            } finally {
                if (file2.exists() && !file2.setWritable(false)) {
                    l.b("SoLoader", "Error removing " + file2 + " write permission from directory " + file + " (writable: " + file.canWrite() + ")");
                }
            }
        }

        public abstract c[] c();

        public abstract void d(File file);

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
