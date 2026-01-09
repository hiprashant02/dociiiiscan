package ff;

import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
/* compiled from: DiskLruCache.java */
/* loaded from: classes4.dex */
public final class a implements Closeable {

    /* renamed from: o  reason: collision with root package name */
    static final Pattern f42559o = Pattern.compile("[a-z0-9_-]{1,64}");

    /* renamed from: p  reason: collision with root package name */
    private static final OutputStream f42560p = new b();

    /* renamed from: a  reason: collision with root package name */
    private final File f42561a;

    /* renamed from: b  reason: collision with root package name */
    private final File f42562b;

    /* renamed from: c  reason: collision with root package name */
    private final File f42563c;

    /* renamed from: d  reason: collision with root package name */
    private final File f42564d;

    /* renamed from: e  reason: collision with root package name */
    private final int f42565e;

    /* renamed from: f  reason: collision with root package name */
    private long f42566f;

    /* renamed from: g  reason: collision with root package name */
    private final int f42567g;

    /* renamed from: i  reason: collision with root package name */
    private Writer f42569i;

    /* renamed from: k  reason: collision with root package name */
    private int f42571k;

    /* renamed from: h  reason: collision with root package name */
    private long f42568h = 0;

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashMap<String, d> f42570j = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: l  reason: collision with root package name */
    private long f42572l = 0;

    /* renamed from: m  reason: collision with root package name */
    final ThreadPoolExecutor f42573m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: n  reason: collision with root package name */
    private final Callable<Void> f42574n = new CallableC0536a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskLruCache.java */
    /* renamed from: ff.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class CallableC0536a implements Callable<Void> {
        CallableC0536a() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            synchronized (a.this) {
                if (a.this.f42569i != null) {
                    a.this.C0();
                    if (a.this.a0()) {
                        a.this.s0();
                        a.this.f42571k = 0;
                    }
                    return null;
                }
                return null;
            }
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes4.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        private final d f42576a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean[] f42577b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f42578c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f42579d;

        /* compiled from: DiskLruCache.java */
        /* renamed from: ff.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        private class C0537a extends FilterOutputStream {
            /* synthetic */ C0537a(c cVar, OutputStream outputStream, CallableC0536a callableC0536a) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f42578c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f42578c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i10) {
                try {
                    ((FilterOutputStream) this).out.write(i10);
                } catch (IOException unused) {
                    c.this.f42578c = true;
                }
            }

            private C0537a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i10, int i11) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i10, i11);
                } catch (IOException unused) {
                    c.this.f42578c = true;
                }
            }
        }

        /* synthetic */ c(a aVar, d dVar, CallableC0536a callableC0536a) {
            this(dVar);
        }

        public void a() {
            a.this.u(this, false);
        }

        public void e() {
            if (this.f42578c) {
                a.this.u(this, false);
                a.this.u0(this.f42576a.f42582a);
            } else {
                a.this.u(this, true);
            }
            this.f42579d = true;
        }

        public OutputStream f(int i10) {
            FileOutputStream fileOutputStream;
            C0537a c0537a;
            synchronized (a.this) {
                if (this.f42576a.f42585d == this) {
                    if (!this.f42576a.f42584c) {
                        this.f42577b[i10] = true;
                    }
                    File k10 = this.f42576a.k(i10);
                    try {
                        fileOutputStream = new FileOutputStream(k10);
                    } catch (FileNotFoundException unused) {
                        a.this.f42561a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(k10);
                        } catch (FileNotFoundException unused2) {
                            return a.f42560p;
                        }
                    }
                    c0537a = new C0537a(this, fileOutputStream, null);
                } else {
                    throw new IllegalStateException();
                }
            }
            return c0537a;
        }

        private c(d dVar) {
            this.f42576a = dVar;
            this.f42577b = dVar.f42584c ? null : new boolean[a.this.f42567g];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskLruCache.java */
    /* loaded from: classes4.dex */
    public final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f42582a;

        /* renamed from: b  reason: collision with root package name */
        private final long[] f42583b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f42584c;

        /* renamed from: d  reason: collision with root package name */
        private c f42585d;

        /* renamed from: e  reason: collision with root package name */
        private long f42586e;

        /* synthetic */ d(a aVar, String str, CallableC0536a callableC0536a) {
            this(str);
        }

        private IOException m(String[] strArr) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) {
            if (strArr.length == a.this.f42567g) {
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    try {
                        this.f42583b[i10] = Long.parseLong(strArr[i10]);
                    } catch (NumberFormatException unused) {
                        throw m(strArr);
                    }
                }
                return;
            }
            throw m(strArr);
        }

        public File j(int i10) {
            File file = a.this.f42561a;
            return new File(file, this.f42582a + "." + i10);
        }

        public File k(int i10) {
            File file = a.this.f42561a;
            return new File(file, this.f42582a + "." + i10 + ".tmp");
        }

        public String l() {
            long[] jArr;
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f42583b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f42582a = str;
            this.f42583b = new long[a.this.f42567g];
        }
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes4.dex */
    public final class e implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        private final String f42588a;

        /* renamed from: b  reason: collision with root package name */
        private final long f42589b;

        /* renamed from: c  reason: collision with root package name */
        private final InputStream[] f42590c;

        /* renamed from: d  reason: collision with root package name */
        private final long[] f42591d;

        /* synthetic */ e(a aVar, String str, long j10, InputStream[] inputStreamArr, long[] jArr, CallableC0536a callableC0536a) {
            this(str, j10, inputStreamArr, jArr);
        }

        public InputStream b(int i10) {
            return this.f42590c[i10];
        }

        public long c(int i10) {
            return this.f42591d[i10];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f42590c) {
                ff.c.a(inputStream);
            }
        }

        private e(String str, long j10, InputStream[] inputStreamArr, long[] jArr) {
            this.f42588a = str;
            this.f42589b = j10;
            this.f42590c = inputStreamArr;
            this.f42591d = jArr;
        }
    }

    private a(File file, int i10, int i11, long j10) {
        this.f42561a = file;
        this.f42565e = i10;
        this.f42562b = new File(file, "journal");
        this.f42563c = new File(file, "journal.tmp");
        this.f42564d = new File(file, "journal.bkp");
        this.f42567g = i11;
        this.f42566f = j10;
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
        while (this.f42568h > this.f42566f) {
            u0(this.f42570j.entrySet().iterator().next().getKey());
        }
    }

    private void G0(String str) {
        if (f42559o.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a0() {
        int i10 = this.f42571k;
        if (i10 >= 2000 && i10 >= this.f42570j.size()) {
            return true;
        }
        return false;
    }

    public static a c0(File file, int i10, int i11, long j10) {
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
                a aVar = new a(file, i10, i11, j10);
                if (aVar.f42562b.exists()) {
                    try {
                        aVar.o0();
                        aVar.i0();
                        aVar.f42569i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(aVar.f42562b, true), ff.c.f42599a));
                        return aVar;
                    } catch (IOException e10) {
                        PrintStream printStream = System.out;
                        printStream.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                        aVar.v();
                    }
                }
                file.mkdirs();
                a aVar2 = new a(file, i10, i11, j10);
                aVar2.s0();
                return aVar2;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private void i0() {
        w(this.f42563c);
        Iterator<d> it2 = this.f42570j.values().iterator();
        while (it2.hasNext()) {
            d next = it2.next();
            int i10 = 0;
            if (next.f42585d != null) {
                next.f42585d = null;
                while (i10 < this.f42567g) {
                    w(next.j(i10));
                    w(next.k(i10));
                    i10++;
                }
                it2.remove();
            } else {
                while (i10 < this.f42567g) {
                    this.f42568h += next.f42583b[i10];
                    i10++;
                }
            }
        }
    }

    private void o0() {
        ff.b bVar = new ff.b(new FileInputStream(this.f42562b), ff.c.f42599a);
        try {
            String d10 = bVar.d();
            String d11 = bVar.d();
            String d12 = bVar.d();
            String d13 = bVar.d();
            String d14 = bVar.d();
            if ("libcore.io.DiskLruCache".equals(d10) && "1".equals(d11) && Integer.toString(this.f42565e).equals(d12) && Integer.toString(this.f42567g).equals(d13) && "".equals(d14)) {
                int i10 = 0;
                while (true) {
                    try {
                        q0(bVar.d());
                        i10++;
                    } catch (EOFException unused) {
                        this.f42571k = i10 - this.f42570j.size();
                        ff.c.a(bVar);
                        return;
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + d10 + ", " + d11 + ", " + d13 + ", " + d14 + b9.i.f23668e);
            }
        } catch (Throwable th2) {
            ff.c.a(bVar);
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
                    this.f42570j.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i10, indexOf2);
            }
            d dVar = this.f42570j.get(substring);
            if (dVar == null) {
                dVar = new d(this, substring, null);
                this.f42570j.put(substring, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(TokenAuthenticationScheme.SCHEME_DELIMITER);
                dVar.f42584c = true;
                dVar.f42585d = null;
                dVar.n(split);
                return;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f42585d = new c(this, dVar, null);
                return;
            } else if (indexOf2 == -1 && indexOf == 4 && str.startsWith("READ")) {
                return;
            } else {
                throw new IOException("unexpected journal line: " + str);
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void s0() {
        Writer writer = this.f42569i;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f42563c), ff.c.f42599a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f42565e));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString(this.f42567g));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        for (d dVar : this.f42570j.values()) {
            if (dVar.f42585d != null) {
                bufferedWriter.write("DIRTY " + dVar.f42582a + '\n');
            } else {
                bufferedWriter.write("CLEAN " + dVar.f42582a + dVar.l() + '\n');
            }
        }
        bufferedWriter.close();
        if (this.f42562b.exists()) {
            B0(this.f42562b, this.f42564d, true);
        }
        B0(this.f42563c, this.f42562b, false);
        this.f42564d.delete();
        this.f42569i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f42562b, true), ff.c.f42599a));
    }

    private void t() {
        if (this.f42569i != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u(c cVar, boolean z10) {
        d dVar = cVar.f42576a;
        if (dVar.f42585d == cVar) {
            if (z10 && !dVar.f42584c) {
                for (int i10 = 0; i10 < this.f42567g; i10++) {
                    if (cVar.f42577b[i10]) {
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
            for (int i11 = 0; i11 < this.f42567g; i11++) {
                File k10 = dVar.k(i11);
                if (z10) {
                    if (k10.exists()) {
                        File j10 = dVar.j(i11);
                        k10.renameTo(j10);
                        long j11 = dVar.f42583b[i11];
                        long length = j10.length();
                        dVar.f42583b[i11] = length;
                        this.f42568h = (this.f42568h - j11) + length;
                    }
                } else {
                    w(k10);
                }
            }
            this.f42571k++;
            dVar.f42585d = null;
            if (dVar.f42584c | z10) {
                dVar.f42584c = true;
                this.f42569i.write("CLEAN " + dVar.f42582a + dVar.l() + '\n');
                if (z10) {
                    long j12 = this.f42572l;
                    this.f42572l = 1 + j12;
                    dVar.f42586e = j12;
                }
            } else {
                this.f42570j.remove(dVar.f42582a);
                this.f42569i.write("REMOVE " + dVar.f42582a + '\n');
            }
            this.f42569i.flush();
            if (this.f42568h > this.f42566f || a0()) {
                this.f42573m.submit(this.f42574n);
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
        t();
        G0(str);
        d dVar = this.f42570j.get(str);
        if (j10 != -1 && (dVar == null || dVar.f42586e != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, null);
            this.f42570j.put(str, dVar);
        } else if (dVar.f42585d != null) {
            return null;
        }
        c cVar = new c(this, dVar, null);
        dVar.f42585d = cVar;
        Writer writer = this.f42569i;
        writer.write("DIRTY " + str + '\n');
        this.f42569i.flush();
        return cVar;
    }

    public synchronized e T(String str) {
        InputStream inputStream;
        t();
        G0(str);
        d dVar = this.f42570j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f42584c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f42567g];
        for (int i10 = 0; i10 < this.f42567g; i10++) {
            try {
                inputStreamArr[i10] = new FileInputStream(dVar.j(i10));
            } catch (FileNotFoundException unused) {
                for (int i11 = 0; i11 < this.f42567g && (inputStream = inputStreamArr[i11]) != null; i11++) {
                    ff.c.a(inputStream);
                }
                return null;
            }
        }
        this.f42571k++;
        this.f42569i.append((CharSequence) ("READ " + str + '\n'));
        if (a0()) {
            this.f42573m.submit(this.f42574n);
        }
        return new e(this, str, dVar.f42586e, inputStreamArr, dVar.f42583b, null);
    }

    public File V() {
        return this.f42561a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f42569i == null) {
            return;
        }
        Iterator it2 = new ArrayList(this.f42570j.values()).iterator();
        while (it2.hasNext()) {
            d dVar = (d) it2.next();
            if (dVar.f42585d != null) {
                dVar.f42585d.a();
            }
        }
        C0();
        this.f42569i.close();
        this.f42569i = null;
    }

    public synchronized boolean u0(String str) {
        t();
        G0(str);
        d dVar = this.f42570j.get(str);
        if (dVar != null && dVar.f42585d == null) {
            for (int i10 = 0; i10 < this.f42567g; i10++) {
                File j10 = dVar.j(i10);
                if (j10.exists() && !j10.delete()) {
                    throw new IOException("failed to delete " + j10);
                }
                this.f42568h -= dVar.f42583b[i10];
                dVar.f42583b[i10] = 0;
            }
            this.f42571k++;
            this.f42569i.append((CharSequence) ("REMOVE " + str + '\n'));
            this.f42570j.remove(str);
            if (a0()) {
                this.f42573m.submit(this.f42574n);
            }
            return true;
        }
        return false;
    }

    public void v() {
        close();
        ff.c.b(this.f42561a);
    }

    public c x(String str) {
        return y(str, -1L);
    }

    /* compiled from: DiskLruCache.java */
    /* loaded from: classes4.dex */
    static class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
        }
    }
}
