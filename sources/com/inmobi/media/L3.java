package com.inmobi.media;

import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public final class L3 implements Closeable {

    /* renamed from: p  reason: collision with root package name */
    public static final Pattern f21641p = Pattern.compile("[a-z0-9_-]{1,64}");

    /* renamed from: q  reason: collision with root package name */
    public static final G3 f21642q = new G3();

    /* renamed from: a  reason: collision with root package name */
    public final File f21643a;

    /* renamed from: b  reason: collision with root package name */
    public final File f21644b;

    /* renamed from: c  reason: collision with root package name */
    public final File f21645c;

    /* renamed from: d  reason: collision with root package name */
    public final File f21646d;

    /* renamed from: f  reason: collision with root package name */
    public final long f21648f;

    /* renamed from: g  reason: collision with root package name */
    public final Bd f21649g;

    /* renamed from: j  reason: collision with root package name */
    public BufferedWriter f21652j;

    /* renamed from: l  reason: collision with root package name */
    public int f21654l;

    /* renamed from: i  reason: collision with root package name */
    public long f21651i = 0;

    /* renamed from: k  reason: collision with root package name */
    public final LinkedHashMap f21653k = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: m  reason: collision with root package name */
    public long f21655m = 0;

    /* renamed from: n  reason: collision with root package name */
    public final ThreadPoolExecutor f21656n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: o  reason: collision with root package name */
    public final F3 f21657o = new F3(this);

    /* renamed from: e  reason: collision with root package name */
    public final int f21647e = 1;

    /* renamed from: h  reason: collision with root package name */
    public final int f21650h = 2;

    public L3(File file, long j10, Bd bd2) {
        this.f21643a = file;
        this.f21644b = new File(file, "journal");
        this.f21645c = new File(file, "journal.tmp");
        this.f21646d = new File(file, "journal.bkp");
        this.f21648f = j10;
        this.f21649g = bd2;
    }

    public static void a(L3 l32, I3 i32, boolean z10) {
        long[] jArr;
        synchronized (l32) {
            J3 j32 = i32.f21562a;
            if (j32.f21591d == i32) {
                if (z10 && !j32.f21590c) {
                    for (int i10 = 0; i10 < l32.f21650h; i10++) {
                        if (i32.f21563b[i10]) {
                            if (!j32.b(i10).exists()) {
                                a(i32.f21565d, i32, false);
                                return;
                            }
                        } else {
                            a(i32.f21565d, i32, false);
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                        }
                    }
                }
                for (int i11 = 0; i11 < l32.f21650h; i11++) {
                    File b10 = j32.b(i11);
                    if (z10) {
                        if (b10.exists()) {
                            File a10 = j32.a(i11);
                            b10.renameTo(a10);
                            long j10 = j32.f21589b[i11];
                            long length = a10.length();
                            j32.f21589b[i11] = length;
                            l32.f21651i = (l32.f21651i - j10) + length;
                        }
                    } else if (b10.exists() && !b10.delete()) {
                        throw new IOException();
                    }
                }
                l32.f21654l++;
                j32.f21591d = null;
                if (j32.f21590c | z10) {
                    j32.f21590c = true;
                    BufferedWriter bufferedWriter = l32.f21652j;
                    StringBuilder sb2 = new StringBuilder("CLEAN ");
                    sb2.append(j32.f21588a);
                    StringBuilder sb3 = new StringBuilder();
                    for (long j11 : j32.f21589b) {
                        sb3.append(' ');
                        sb3.append(j11);
                    }
                    sb2.append(sb3.toString());
                    sb2.append('\n');
                    bufferedWriter.write(sb2.toString());
                    if (z10) {
                        l32.f21655m++;
                    }
                } else {
                    l32.f21653k.remove(j32.f21588a);
                    l32.f21652j.write("REMOVE " + j32.f21588a + '\n');
                }
                l32.f21652j.flush();
                if (l32.f21651i > l32.f21648f || l32.a()) {
                    l32.f21656n.submit(l32.f21657o);
                }
                return;
            }
            throw new IllegalStateException("CurrentEditor of Entry didn't match with CurrentEditor instance.");
        }
    }

    public final void b() {
        File file = this.f21645c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it2 = this.f21653k.values().iterator();
        while (it2.hasNext()) {
            J3 j32 = (J3) it2.next();
            int i10 = 0;
            if (j32.f21591d == null) {
                while (i10 < this.f21650h) {
                    this.f21651i += j32.f21589b[i10];
                    i10++;
                }
            } else {
                j32.f21591d = null;
                while (i10 < this.f21650h) {
                    File a10 = j32.a(i10);
                    if (a10.exists() && !a10.delete()) {
                        throw new IOException();
                    }
                    File b10 = j32.b(i10);
                    if (b10.exists() && !b10.delete()) {
                        throw new IOException();
                    }
                    i10++;
                }
                it2.remove();
            }
        }
    }

    public final void c() {
        Yb yb2 = new Yb(new FileInputStream(this.f21644b), Wc.f22060a);
        try {
            String a10 = yb2.a();
            String a11 = yb2.a();
            String a12 = yb2.a();
            String a13 = yb2.a();
            String a14 = yb2.a();
            if (!"libcore.io.DiskLruCache".equals(a10) || !"1".equals(a11) || !Integer.toString(this.f21647e).equals(a12) || !Integer.toString(this.f21650h).equals(a13) || !"".equals(a14)) {
                throw new IOException("unexpected journal header: [" + a10 + ", " + a11 + ", " + a13 + ", " + a14 + b9.i.f23668e);
            }
            int i10 = 0;
            while (true) {
                try {
                    c(yb2.a());
                    i10++;
                } catch (EOFException unused) {
                    this.f21654l = i10 - this.f21653k.size();
                    Wc.a(yb2);
                    return;
                }
            }
        } catch (Throwable th2) {
            Wc.a(yb2);
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f21652j == null) {
            return;
        }
        Iterator it2 = new ArrayList(this.f21653k.values()).iterator();
        while (it2.hasNext()) {
            I3 i32 = ((J3) it2.next()).f21591d;
            if (i32 != null) {
                a(i32.f21565d, i32, false);
            }
        }
        while (this.f21651i > this.f21648f) {
            d((String) ((Map.Entry) this.f21653k.entrySet().iterator().next()).getKey());
        }
        this.f21652j.close();
        this.f21652j = null;
    }

    public final synchronized void d() {
        long[] jArr;
        BufferedWriter bufferedWriter = this.f21652j;
        if (bufferedWriter != null) {
            bufferedWriter.close();
        }
        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f21645c), Wc.f22060a));
        bufferedWriter2.write("libcore.io.DiskLruCache");
        bufferedWriter2.write("\n");
        bufferedWriter2.write("1");
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.f21647e));
        bufferedWriter2.write("\n");
        bufferedWriter2.write(Integer.toString(this.f21650h));
        bufferedWriter2.write("\n");
        bufferedWriter2.write("\n");
        for (J3 j32 : this.f21653k.values()) {
            if (j32.f21591d != null) {
                bufferedWriter2.write("DIRTY " + j32.f21588a + '\n');
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CLEAN ");
                sb2.append(j32.f21588a);
                StringBuilder sb3 = new StringBuilder();
                for (long j10 : j32.f21589b) {
                    sb3.append(' ');
                    sb3.append(j10);
                }
                sb2.append(sb3.toString());
                sb2.append('\n');
                bufferedWriter2.write(sb2.toString());
            }
        }
        bufferedWriter2.close();
        if (this.f21644b.exists()) {
            File file = this.f21644b;
            File file2 = this.f21646d;
            if (file2.exists() && !file2.delete()) {
                throw new IOException();
            }
            if (!file.renameTo(file2)) {
                throw new IOException();
            }
        }
        if (this.f21645c.renameTo(this.f21644b)) {
            this.f21646d.delete();
            this.f21652j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f21644b, true), Wc.f22060a));
        } else {
            throw new IOException();
        }
    }

    public final void c(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            if (indexOf2 == -1) {
                substring = str.substring(i10);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f21653k.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i10, indexOf2);
            }
            J3 j32 = (J3) this.f21653k.get(substring);
            if (j32 == null) {
                j32 = new J3(this, substring);
                this.f21653k.put(substring, j32);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(TokenAuthenticationScheme.SCHEME_DELIMITER);
                j32.f21590c = true;
                j32.f21591d = null;
                if (split.length == j32.f21592e.f21650h) {
                    for (int i11 = 0; i11 < split.length; i11++) {
                        try {
                            j32.f21589b[i11] = Long.parseLong(split[i11]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                j32.f21591d = new I3(this, j32);
                return;
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            } else {
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized K3 b(String key) {
        InputStream inputStream;
        if (this.f21652j != null) {
            if (f21641p.matcher(key).matches()) {
                J3 j32 = (J3) this.f21653k.get(key);
                if (j32 == null) {
                    return null;
                }
                if (j32.f21590c) {
                    InputStream[] inputStreamArr = new InputStream[this.f21650h];
                    for (int i10 = 0; i10 < this.f21650h; i10++) {
                        try {
                            inputStreamArr[i10] = new FileInputStream(j32.a(i10));
                        } catch (FileNotFoundException unused) {
                            if (this.f21649g != null) {
                                kotlin.jvm.internal.r.g(key, "key");
                                Map k10 = yj.j0.k(xj.u.a("urlKey", key));
                                C0931ic c0931ic = C0931ic.f22580a;
                                C0931ic.b("ResourceDiskCacheFileMissing", k10, EnumC0991mc.f22736a);
                            }
                            for (int i11 = 0; i11 < this.f21650h && (inputStream = inputStreamArr[i11]) != null; i11++) {
                                Wc.a(inputStream);
                            }
                            return null;
                        }
                    }
                    this.f21654l++;
                    this.f21652j.append((CharSequence) ("READ " + key + '\n'));
                    if (a()) {
                        this.f21656n.submit(this.f21657o);
                    }
                    return new K3(inputStreamArr);
                }
                return null;
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + key + "\"");
        }
        throw new IllegalStateException("cache is closed");
    }

    public final synchronized void d(String str) {
        if (this.f21652j != null) {
            if (f21641p.matcher(str).matches()) {
                J3 j32 = (J3) this.f21653k.get(str);
                if (j32 != null && j32.f21591d == null) {
                    for (int i10 = 0; i10 < this.f21650h; i10++) {
                        File file = j32.a(i10);
                        if (this.f21649g != null) {
                            kotlin.jvm.internal.r.g(file, "file");
                            if (str != null && i10 == 0) {
                                String str2 = "";
                                try {
                                    String a10 = Wc.a(new InputStreamReader(new FileInputStream(file), Wc.f22061b));
                                    kotlin.jvm.internal.r.f(a10, "readFully(...)");
                                    str2 = a10;
                                } catch (Exception unused) {
                                }
                                Map k10 = yj.j0.k(xj.u.a("urlKey", str), xj.u.a("url", str2));
                                C0931ic c0931ic = C0931ic.f22580a;
                                C0931ic.b("ResourceDiskCacheFileEvicted", k10, EnumC0991mc.f22736a);
                            }
                        }
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j10 = this.f21651i;
                        long[] jArr = j32.f21589b;
                        this.f21651i = j10 - jArr[i10];
                        jArr[i10] = 0;
                    }
                    this.f21654l++;
                    this.f21652j.append((CharSequence) ("REMOVE " + str + '\n'));
                    this.f21653k.remove(str);
                    if (a()) {
                        this.f21656n.submit(this.f21657o);
                    }
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
        }
        throw new IllegalStateException("cache is closed");
    }

    public final I3 a(String str) {
        synchronized (this) {
            if (this.f21652j != null) {
                if (f21641p.matcher(str).matches()) {
                    J3 j32 = (J3) this.f21653k.get(str);
                    if (j32 == null) {
                        j32 = new J3(this, str);
                        this.f21653k.put(str, j32);
                    } else if (j32.f21591d != null) {
                        return null;
                    }
                    I3 i32 = new I3(this, j32);
                    j32.f21591d = i32;
                    BufferedWriter bufferedWriter = this.f21652j;
                    bufferedWriter.write("DIRTY " + str + '\n');
                    this.f21652j.flush();
                    return i32;
                }
                throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    public final boolean a() {
        int i10 = this.f21654l;
        return i10 >= 2000 && i10 >= this.f21653k.size();
    }
}
