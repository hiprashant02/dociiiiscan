package u2;

import android.os.SystemClock;
import android.text.TextUtils;
import com.android.volley.a;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: DiskBasedCache.java */
/* loaded from: classes.dex */
public class d implements com.android.volley.a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f53288a;

    /* renamed from: b  reason: collision with root package name */
    private long f53289b;

    /* renamed from: c  reason: collision with root package name */
    private final c f53290c;

    /* renamed from: d  reason: collision with root package name */
    private final int f53291d;

    /* compiled from: DiskBasedCache.java */
    /* loaded from: classes.dex */
    public interface c {
        File get();
    }

    public d(c cVar, int i10) {
        this.f53288a = new LinkedHashMap(16, 0.75f, true);
        this.f53289b = 0L;
        this.f53290c = cVar;
        this.f53291d = i10;
    }

    private String g(String str) {
        int length = str.length() / 2;
        String valueOf = String.valueOf(str.substring(0, length).hashCode());
        return valueOf + String.valueOf(str.substring(length).hashCode());
    }

    private void h() {
        if (!this.f53290c.get().exists()) {
            com.android.volley.g.b("Re-initializing cache after external clearing.", new Object[0]);
            this.f53288a.clear();
            this.f53289b = 0L;
            a();
        }
    }

    private void i() {
        if (this.f53289b < this.f53291d) {
            return;
        }
        if (com.android.volley.g.f8728b) {
            com.android.volley.g.e("Pruning old cache entries.", new Object[0]);
        }
        long j10 = this.f53289b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> it2 = this.f53288a.entrySet().iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            a value = it2.next().getValue();
            if (f(value.f53293b).delete()) {
                this.f53289b -= value.f53292a;
            } else {
                String str = value.f53293b;
                com.android.volley.g.b("Could not delete cache entry for key=%s, filename=%s", str, g(str));
            }
            it2.remove();
            i10++;
            if (((float) this.f53289b) < this.f53291d * 0.9f) {
                break;
            }
        }
        if (com.android.volley.g.f8728b) {
            com.android.volley.g.e("pruned %d files, %d bytes, %d ms", Integer.valueOf(i10), Long.valueOf(this.f53289b - j10), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        }
    }

    private void j(String str, a aVar) {
        if (!this.f53288a.containsKey(str)) {
            this.f53289b += aVar.f53292a;
        } else {
            this.f53289b += aVar.f53292a - this.f53288a.get(str).f53292a;
        }
        this.f53288a.put(str, aVar);
    }

    private static int k(InputStream inputStream) {
        int read = inputStream.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    static List<t2.b> l(b bVar) {
        List<t2.b> arrayList;
        int m10 = m(bVar);
        if (m10 >= 0) {
            if (m10 == 0) {
                arrayList = Collections.emptyList();
            } else {
                arrayList = new ArrayList<>();
            }
            for (int i10 = 0; i10 < m10; i10++) {
                arrayList.add(new t2.b(o(bVar).intern(), o(bVar).intern()));
            }
            return arrayList;
        }
        throw new IOException("readHeaderList size=" + m10);
    }

    static int m(InputStream inputStream) {
        return (k(inputStream) << 24) | (k(inputStream) << 0) | 0 | (k(inputStream) << 8) | (k(inputStream) << 16);
    }

    static long n(InputStream inputStream) {
        return ((k(inputStream) & 255) << 0) | 0 | ((k(inputStream) & 255) << 8) | ((k(inputStream) & 255) << 16) | ((k(inputStream) & 255) << 24) | ((k(inputStream) & 255) << 32) | ((k(inputStream) & 255) << 40) | ((k(inputStream) & 255) << 48) | ((255 & k(inputStream)) << 56);
    }

    static String o(b bVar) {
        return new String(r(bVar, n(bVar)), "UTF-8");
    }

    private void q(String str) {
        a remove = this.f53288a.remove(str);
        if (remove != null) {
            this.f53289b -= remove.f53292a;
        }
    }

    static byte[] r(b bVar, long j10) {
        long b10 = bVar.b();
        if (j10 >= 0 && j10 <= b10) {
            int i10 = (int) j10;
            if (i10 == j10) {
                byte[] bArr = new byte[i10];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j10 + ", maxLength=" + b10);
    }

    static void s(List<t2.b> list, OutputStream outputStream) {
        if (list != null) {
            t(outputStream, list.size());
            for (t2.b bVar : list) {
                v(outputStream, bVar.a());
                v(outputStream, bVar.b());
            }
            return;
        }
        t(outputStream, 0);
    }

    static void t(OutputStream outputStream, int i10) {
        outputStream.write((i10 >> 0) & LoaderCallbackInterface.INIT_FAILED);
        outputStream.write((i10 >> 8) & LoaderCallbackInterface.INIT_FAILED);
        outputStream.write((i10 >> 16) & LoaderCallbackInterface.INIT_FAILED);
        outputStream.write((i10 >> 24) & LoaderCallbackInterface.INIT_FAILED);
    }

    static void u(OutputStream outputStream, long j10) {
        outputStream.write((byte) (j10 >>> 0));
        outputStream.write((byte) (j10 >>> 8));
        outputStream.write((byte) (j10 >>> 16));
        outputStream.write((byte) (j10 >>> 24));
        outputStream.write((byte) (j10 >>> 32));
        outputStream.write((byte) (j10 >>> 40));
        outputStream.write((byte) (j10 >>> 48));
        outputStream.write((byte) (j10 >>> 56));
    }

    static void v(OutputStream outputStream, String str) {
        byte[] bytes = str.getBytes("UTF-8");
        u(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    @Override // com.android.volley.a
    public synchronized void a() {
        File file = this.f53290c.get();
        if (!file.exists()) {
            if (!file.mkdirs()) {
                com.android.volley.g.c("Unable to create cache dir %s", file.getAbsolutePath());
            }
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file2 : listFiles) {
            try {
                long length = file2.length();
                b bVar = new b(new BufferedInputStream(d(file2)), length);
                try {
                    a b10 = a.b(bVar);
                    b10.f53292a = length;
                    j(b10.f53293b, b10);
                    bVar.close();
                } catch (Throwable th2) {
                    bVar.close();
                    throw th2;
                    break;
                }
            } catch (IOException unused) {
                file2.delete();
            }
        }
    }

    @Override // com.android.volley.a
    public synchronized void b(String str, boolean z10) {
        a.C0146a c0146a = get(str);
        if (c0146a != null) {
            c0146a.f8689f = 0L;
            if (z10) {
                c0146a.f8688e = 0L;
            }
            c(str, c0146a);
        }
    }

    @Override // com.android.volley.a
    public synchronized void c(String str, a.C0146a c0146a) {
        BufferedOutputStream bufferedOutputStream;
        a aVar;
        long j10 = this.f53289b;
        byte[] bArr = c0146a.f8684a;
        long length = j10 + bArr.length;
        int i10 = this.f53291d;
        if (length > i10 && bArr.length > i10 * 0.9f) {
            return;
        }
        File f10 = f(str);
        try {
            bufferedOutputStream = new BufferedOutputStream(e(f10));
            aVar = new a(str, c0146a);
        } catch (IOException unused) {
            if (!f10.delete()) {
                com.android.volley.g.b("Could not clean up file %s", f10.getAbsolutePath());
            }
            h();
        }
        if (aVar.d(bufferedOutputStream)) {
            bufferedOutputStream.write(c0146a.f8684a);
            bufferedOutputStream.close();
            aVar.f53292a = f10.length();
            j(str, aVar);
            i();
            return;
        }
        bufferedOutputStream.close();
        com.android.volley.g.b("Failed to write header for %s", f10.getAbsolutePath());
        throw new IOException();
    }

    @Override // com.android.volley.a
    public synchronized void clear() {
        File[] listFiles = this.f53290c.get().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        this.f53288a.clear();
        this.f53289b = 0L;
        com.android.volley.g.b("Cache cleared.", new Object[0]);
    }

    InputStream d(File file) {
        return new FileInputStream(file);
    }

    OutputStream e(File file) {
        return new FileOutputStream(file);
    }

    public File f(String str) {
        return new File(this.f53290c.get(), g(str));
    }

    @Override // com.android.volley.a
    public synchronized a.C0146a get(String str) {
        a aVar = this.f53288a.get(str);
        if (aVar == null) {
            return null;
        }
        File f10 = f(str);
        try {
            b bVar = new b(new BufferedInputStream(d(f10)), f10.length());
            try {
                a b10 = a.b(bVar);
                if (!TextUtils.equals(str, b10.f53293b)) {
                    com.android.volley.g.b("%s: key=%s, found=%s", f10.getAbsolutePath(), str, b10.f53293b);
                    q(str);
                    return null;
                }
                return aVar.c(r(bVar, bVar.b()));
            } finally {
                bVar.close();
            }
        } catch (IOException e10) {
            com.android.volley.g.b("%s: %s", f10.getAbsolutePath(), e10.toString());
            p(str);
            return null;
        }
    }

    public synchronized void p(String str) {
        boolean delete = f(str).delete();
        q(str);
        if (!delete) {
            com.android.volley.g.b("Could not delete cache entry for key=%s, filename=%s", str, g(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskBasedCache.java */
    /* loaded from: classes.dex */
    public static class b extends FilterInputStream {

        /* renamed from: a  reason: collision with root package name */
        private final long f53300a;

        /* renamed from: b  reason: collision with root package name */
        private long f53301b;

        b(InputStream inputStream, long j10) {
            super(inputStream);
            this.f53300a = j10;
        }

        long b() {
            return this.f53300a - this.f53301b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() {
            int read = super.read();
            if (read != -1) {
                this.f53301b++;
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            int read = super.read(bArr, i10, i11);
            if (read != -1) {
                this.f53301b += read;
            }
            return read;
        }
    }

    public d(c cVar) {
        this(cVar, 5242880);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskBasedCache.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        long f53292a;

        /* renamed from: b  reason: collision with root package name */
        final String f53293b;

        /* renamed from: c  reason: collision with root package name */
        final String f53294c;

        /* renamed from: d  reason: collision with root package name */
        final long f53295d;

        /* renamed from: e  reason: collision with root package name */
        final long f53296e;

        /* renamed from: f  reason: collision with root package name */
        final long f53297f;

        /* renamed from: g  reason: collision with root package name */
        final long f53298g;

        /* renamed from: h  reason: collision with root package name */
        final List<t2.b> f53299h;

        private a(String str, String str2, long j10, long j11, long j12, long j13, List<t2.b> list) {
            this.f53293b = str;
            this.f53294c = "".equals(str2) ? null : str2;
            this.f53295d = j10;
            this.f53296e = j11;
            this.f53297f = j12;
            this.f53298g = j13;
            this.f53299h = list;
        }

        private static List<t2.b> a(a.C0146a c0146a) {
            List<t2.b> list = c0146a.f8691h;
            if (list != null) {
                return list;
            }
            return e.i(c0146a.f8690g);
        }

        static a b(b bVar) {
            if (d.m(bVar) == 538247942) {
                return new a(d.o(bVar), d.o(bVar), d.n(bVar), d.n(bVar), d.n(bVar), d.n(bVar), d.l(bVar));
            }
            throw new IOException();
        }

        a.C0146a c(byte[] bArr) {
            a.C0146a c0146a = new a.C0146a();
            c0146a.f8684a = bArr;
            c0146a.f8685b = this.f53294c;
            c0146a.f8686c = this.f53295d;
            c0146a.f8687d = this.f53296e;
            c0146a.f8688e = this.f53297f;
            c0146a.f8689f = this.f53298g;
            c0146a.f8690g = e.j(this.f53299h);
            c0146a.f8691h = Collections.unmodifiableList(this.f53299h);
            return c0146a;
        }

        boolean d(OutputStream outputStream) {
            try {
                d.t(outputStream, 538247942);
                d.v(outputStream, this.f53293b);
                String str = this.f53294c;
                if (str == null) {
                    str = "";
                }
                d.v(outputStream, str);
                d.u(outputStream, this.f53295d);
                d.u(outputStream, this.f53296e);
                d.u(outputStream, this.f53297f);
                d.u(outputStream, this.f53298g);
                d.s(this.f53299h, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e10) {
                com.android.volley.g.b("%s", e10.toString());
                return false;
            }
        }

        a(String str, a.C0146a c0146a) {
            this(str, c0146a.f8685b, c0146a.f8686c, c0146a.f8687d, c0146a.f8688e, c0146a.f8689f, a(c0146a));
        }
    }
}
