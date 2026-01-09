package y2;

import android.os.Build;
import android.os.StrictMode;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: DiskLruCache.java */
/* loaded from: classes.dex */
public final class b implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private final File f54994a;

    /* renamed from: b  reason: collision with root package name */
    private final File f54995b;

    /* renamed from: c  reason: collision with root package name */
    private final File f54996c;

    /* renamed from: d  reason: collision with root package name */
    private final File f54997d;

    /* renamed from: e  reason: collision with root package name */
    private final int f54998e;

    /* renamed from: f  reason: collision with root package name */
    private long f54999f;

    /* renamed from: g  reason: collision with root package name */
    private final int f55000g;

    /* renamed from: i  reason: collision with root package name */
    private Writer f55002i;

    /* renamed from: k  reason: collision with root package name */
    private int f55004k;

    /* renamed from: h  reason: collision with root package name */
    private long f55001h = 0;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashMap<String, d> f55003j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l  reason: collision with root package name */
    private long f55005l = 0;

    /* renamed from: m  reason: collision with root package name */
    final ThreadPoolExecutor f55006m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0749b(null));

    /* renamed from: n  reason: collision with root package name */
    private final Callable<Void> f55007n = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            synchronized (b.this) {
                if (b.this.f55002i != null) {
                    b.this.C0();
                    if (b.this.a0()) {
                        b.this.s0();
                        b.this.f55004k = 0;
                    }
                    return null;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* renamed from: y2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class ThreadFactoryC0749b implements ThreadFactory {
        private ThreadFactoryC0749b() {
        }

        /* synthetic */ ThreadFactoryC0749b(a aVar) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        private final d f55009a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean[] f55010b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f55011c;

        /* synthetic */ c(b bVar, d dVar, a aVar) {
            this(dVar);
        }

        public void a() {
            b.this.u(this, false);
        }

        public void b() {
            if (!this.f55011c) {
                try {
                    a();
                } catch (IOException unused) {
                }
            }
        }

        public void e() {
            b.this.u(this, true);
            this.f55011c = true;
        }

        public File f(int i10) {
            File k10;
            synchronized (b.this) {
                if (this.f55009a.f55018f == this) {
                    if (!this.f55009a.f55017e) {
                        this.f55010b[i10] = true;
                    }
                    k10 = this.f55009a.k(i10);
                    b.this.f54994a.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            }
            return k10;
        }

        private c(d dVar) {
            this.f55009a = dVar;
            this.f55010b = dVar.f55017e ? null : new boolean[b.this.f55000g];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f55013a;

        /* renamed from: b  reason: collision with root package name */
        private final long[] f55014b;

        /* renamed from: c  reason: collision with root package name */
        File[] f55015c;

        /* renamed from: d  reason: collision with root package name */
        File[] f55016d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f55017e;

        /* renamed from: f  reason: collision with root package name */
        private c f55018f;

        /* renamed from: g  reason: collision with root package name */
        private long f55019g;

        /* synthetic */ d(b bVar, String str, a aVar) {
            this(str);
        }

        private IOException m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) {
            if (strArr.length == b.this.f55000g) {
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    try {
                        this.f55014b[i10] = Long.parseLong(strArr[i10]);
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public File j(int i10) {
            return this.f55015c[i10];
        }

        public File k(int i10) {
            return this.f55016d[i10];
        }

        public String l() {
            long[] jArr;
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f55014b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f55013a = str;
            this.f55014b = new long[b.this.f55000g];
            this.f55015c = new File[b.this.f55000g];
            this.f55016d = new File[b.this.f55000g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < b.this.f55000g; i10++) {
                sb2.append(i10);
                this.f55015c[i10] = new File(b.this.f54994a, sb2.toString());
                sb2.append(".tmp");
                this.f55016d[i10] = new File(b.this.f54994a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        private final String f55021a;

        /* renamed from: b  reason: collision with root package name */
        private final long f55022b;

        /* renamed from: c  reason: collision with root package name */
        private final long[] f55023c;

        /* renamed from: d  reason: collision with root package name */
        private final File[] f55024d;

        /* synthetic */ e(b bVar, String str, long j10, File[] fileArr, long[] jArr, a aVar) {
            this(str, j10, fileArr, jArr);
        }

        public File a(int i10) {
            return this.f55024d[i10];
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f55021a = str;
            this.f55022b = j10;
            this.f55024d = fileArr;
            this.f55023c = jArr;
        }
    }

    private b(File file, int i10, int i11, long j10) {
        this.f54994a = file;
        this.f54998e = i10;
        this.f54995b = new File(file, "journal");
        this.f54996c = new File(file, "journal.tmp");
        this.f54997d = new File(file, "journal.bkp");
        this.f55000g = i11;
        this.f54999f = j10;
    }

    private static void B0(File file, File file2, boolean z10) {
        if (z10) {
            w(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        while (this.f55001h > this.f54999f) {
            u0(this.f55003j.entrySet().iterator().next().getKey());
        }
    }

    private static void T(Writer writer) {
        StrictMode.ThreadPolicy.Builder permitUnbufferedIo;
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        permitUnbufferedIo = new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo();
        StrictMode.setThreadPolicy(permitUnbufferedIo.build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a0() {
        int i10 = this.f55004k;
        if (i10 >= 2000 && i10 >= this.f55003j.size()) {
            return true;
        }
        return false;
    }

    public static b c0(File file, int i10, int i11, long j10) {
        if (j10 > 0) {
            if (i11 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        file2.delete();
                    } else {
                        B0(file2, file3, false);
                    }
                }
                b bVar = new b(file, i10, i11, j10);
                if (bVar.f54995b.exists()) {
                    try {
                        bVar.o0();
                        bVar.i0();
                        return bVar;
                    } catch (IOException e10) {
                        PrintStream printStream = System.out;
                        printStream.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                        bVar.v();
                    }
                }
                file.mkdirs();
                b bVar2 = new b(file, i10, i11, j10);
                bVar2.s0();
                return bVar2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private void i0() {
        w(this.f54996c);
        Iterator<d> it2 = this.f55003j.values().iterator();
        while (it2.hasNext()) {
            d next = it2.next();
            int i10 = 0;
            if (next.f55018f != null) {
                next.f55018f = null;
                while (i10 < this.f55000g) {
                    w(next.j(i10));
                    w(next.k(i10));
                    i10++;
                }
                it2.remove();
            } else {
                while (i10 < this.f55000g) {
                    this.f55001h += next.f55014b[i10];
                    i10++;
                }
            }
        }
    }

    private void o0() {
        y2.c cVar = new y2.c(new FileInputStream(this.f54995b), y2.d.f55032a);
        try {
            String f10 = cVar.f();
            String f11 = cVar.f();
            String f12 = cVar.f();
            String f13 = cVar.f();
            String f14 = cVar.f();
            if ("libcore.io.DiskLruCache".equals(f10) && "1".equals(f11) && Integer.toString(this.f54998e).equals(f12) && Integer.toString(this.f55000g).equals(f13) && "".equals(f14)) {
                int i10 = 0;
                while (true) {
                    try {
                        q0(cVar.f());
                        i10++;
                    } catch (EOFException unused) {
                        this.f55004k = i10 - this.f55003j.size();
                        if (cVar.d()) {
                            s0();
                        } else {
                            this.f55002i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f54995b, true), y2.d.f55032a));
                        }
                        y2.d.a(cVar);
                        return;
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + f10 + ", " + f11 + ", " + f13 + ", " + f14 + b9.i.f23668e);
            }
        } catch (Throwable th2) {
            y2.d.a(cVar);
            throw th2;
        }
    }

    private void q0(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            if (indexOf2 == -1) {
                substring = str.substring(i10);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f55003j.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i10, indexOf2);
            }
            d dVar = this.f55003j.get(substring);
            if (dVar == null) {
                dVar = new d(this, substring, null);
                this.f55003j.put(substring, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(TokenAuthenticationScheme.SCHEME_DELIMITER);
                dVar.f55017e = true;
                dVar.f55018f = null;
                dVar.n(split);
                return;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f55018f = new c(this, dVar, null);
                return;
            } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            } else {
                throw new IOException("unexpected journal line: " + str);
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private void s() {
        if (this.f55002i != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void s0() {
        Writer writer = this.f55002i;
        if (writer != null) {
            t(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f54996c), y2.d.f55032a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f54998e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f55000g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (d dVar : this.f55003j.values()) {
            if (dVar.f55018f != null) {
                bufferedWriter.write("DIRTY " + dVar.f55013a + '\n');
            } else {
                bufferedWriter.write("CLEAN " + dVar.f55013a + dVar.l() + '\n');
            }
        }
        t(bufferedWriter);
        if (this.f54995b.exists()) {
            B0(this.f54995b, this.f54997d, true);
        }
        B0(this.f54996c, this.f54995b, false);
        this.f54997d.delete();
        this.f55002i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f54995b, true), y2.d.f55032a));
    }

    private static void t(Writer writer) {
        StrictMode.ThreadPolicy.Builder permitUnbufferedIo;
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        permitUnbufferedIo = new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo();
        StrictMode.setThreadPolicy(permitUnbufferedIo.build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u(c cVar, boolean z10) {
        d dVar = cVar.f55009a;
        if (dVar.f55018f == cVar) {
            if (z10 && !dVar.f55017e) {
                for (int i10 = 0; i10 < this.f55000g; i10++) {
                    if (cVar.f55010b[i10]) {
                        if (!dVar.k(i10).exists()) {
                            cVar.a();
                            return;
                        }
                    } else {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f55000g; i11++) {
                File k10 = dVar.k(i11);
                if (z10) {
                    if (k10.exists()) {
                        File j10 = dVar.j(i11);
                        k10.renameTo(j10);
                        long j11 = dVar.f55014b[i11];
                        long length = j10.length();
                        dVar.f55014b[i11] = length;
                        this.f55001h = (this.f55001h - j11) + length;
                    }
                } else {
                    w(k10);
                }
            }
            this.f55004k++;
            dVar.f55018f = null;
            if (dVar.f55017e | z10) {
                dVar.f55017e = true;
                this.f55002i.append((CharSequence) "CLEAN");
                this.f55002i.append(' ');
                this.f55002i.append((CharSequence) dVar.f55013a);
                this.f55002i.append((CharSequence) dVar.l());
                this.f55002i.append('\n');
                if (z10) {
                    long j12 = this.f55005l;
                    this.f55005l = 1 + j12;
                    dVar.f55019g = j12;
                }
            } else {
                this.f55003j.remove(dVar.f55013a);
                this.f55002i.append((CharSequence) "REMOVE");
                this.f55002i.append(' ');
                this.f55002i.append((CharSequence) dVar.f55013a);
                this.f55002i.append('\n');
            }
            T(this.f55002i);
            if (this.f55001h > this.f54999f || a0()) {
                this.f55006m.submit(this.f55007n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    private static void w(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c y(String str, long j10) {
        s();
        d dVar = this.f55003j.get(str);
        if (j10 != -1 && (dVar == null || dVar.f55019g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, null);
            this.f55003j.put(str, dVar);
        } else if (dVar.f55018f != null) {
            return null;
        }
        c cVar = new c(this, dVar, null);
        dVar.f55018f = cVar;
        this.f55002i.append((CharSequence) "DIRTY");
        this.f55002i.append(' ');
        this.f55002i.append((CharSequence) str);
        this.f55002i.append('\n');
        T(this.f55002i);
        return cVar;
    }

    public synchronized e V(String str) {
        s();
        d dVar = this.f55003j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f55017e) {
            return null;
        }
        for (File file : dVar.f55015c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f55004k++;
        this.f55002i.append((CharSequence) "READ");
        this.f55002i.append(' ');
        this.f55002i.append((CharSequence) str);
        this.f55002i.append('\n');
        if (a0()) {
            this.f55006m.submit(this.f55007n);
        }
        return new e(this, str, dVar.f55019g, dVar.f55015c, dVar.f55014b, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f55002i == null) {
            return;
        }
        Iterator it2 = new ArrayList(this.f55003j.values()).iterator();
        while (it2.hasNext()) {
            d dVar = (d) it2.next();
            if (dVar.f55018f != null) {
                dVar.f55018f.a();
            }
        }
        C0();
        t(this.f55002i);
        this.f55002i = null;
    }

    public synchronized boolean u0(String str) {
        s();
        d dVar = this.f55003j.get(str);
        if (dVar != null && dVar.f55018f == null) {
            for (int i10 = 0; i10 < this.f55000g; i10++) {
                File j10 = dVar.j(i10);
                if (j10.exists() && !j10.delete()) {
                    throw new IOException("failed to delete " + j10);
                }
                this.f55001h -= dVar.f55014b[i10];
                dVar.f55014b[i10] = 0;
            }
            this.f55004k++;
            this.f55002i.append((CharSequence) "REMOVE");
            this.f55002i.append(' ');
            this.f55002i.append((CharSequence) str);
            this.f55002i.append('\n');
            this.f55003j.remove(str);
            if (a0()) {
                this.f55006m.submit(this.f55007n);
            }
            return true;
        }
        return false;
    }

    public void v() {
        close();
        y2.d.b(this.f54994a);
    }

    public c x(String str) {
        return y(str, -1L);
    }
}
