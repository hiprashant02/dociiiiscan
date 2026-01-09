package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* compiled from: DirectApkSoSource.java */
/* loaded from: classes2.dex */
public class d extends z implements q {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Set<String>> f15972a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Set<String>> f15973b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f15974c;

    public d(Context context) {
        this.f15974c = l(context);
    }

    private void f(String str, String str2, String str3) {
        synchronized (this.f15973b) {
            String str4 = str + str2;
            if (!this.f15973b.containsKey(str4)) {
                this.f15973b.put(str4, new HashSet());
            }
            this.f15973b.get(str4).add(str3);
        }
    }

    private void g(String str, String str2) {
        synchronized (this.f15972a) {
            if (!this.f15972a.containsKey(str)) {
                this.f15972a.put(str, new HashSet());
            }
            this.f15972a.get(str).add(str2);
        }
    }

    private void h(String str, String str2) {
        ZipFile zipFile = new ZipFile(j(str));
        try {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                if (nextElement != null) {
                    String name = nextElement.getName();
                    if (name.endsWith("/" + str2)) {
                        i(str, zipFile, nextElement, str2);
                    }
                }
            }
            zipFile.close();
        } catch (Throwable th2) {
            try {
                zipFile.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private void i(String str, ZipFile zipFile, ZipEntry zipEntry, String str2) {
        String[] b10;
        h hVar = new h(zipFile, zipEntry);
        try {
            for (String str3 : o.b(str2, hVar)) {
                if (!str3.startsWith("/")) {
                    f(str, str2, str3);
                }
            }
            hVar.close();
        } catch (Throwable th2) {
            try {
                hVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static String j(String str) {
        return str.substring(0, str.indexOf(33));
    }

    private Set<String> k(String str, String str2) {
        Set<String> set;
        synchronized (this.f15973b) {
            set = this.f15973b.get(str + str2);
        }
        return set;
    }

    static Set<String> l(Context context) {
        HashSet hashSet = new HashSet();
        String m10 = m(context.getApplicationInfo().sourceDir);
        if (m10 != null) {
            hashSet.add(m10);
        }
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String str : context.getApplicationInfo().splitSourceDirs) {
                String m11 = m(str);
                if (m11 != null) {
                    hashSet.add(m11);
                }
            }
        }
        return hashSet;
    }

    private static String m(String str) {
        String[] j10 = SysUtil.j();
        String str2 = "null";
        if (str != null && !str.isEmpty()) {
            if (j10 != null && j10.length != 0) {
                return str + "!/lib/" + j10[0];
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot compute fallback path, supportedAbis is ");
            if (j10 != null) {
                str2 = "empty";
            }
            sb2.append(str2);
            l.g("SoLoader", sb2.toString());
            return null;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Cannot compute fallback path, apk path is ");
        if (str != null) {
            str2 = "empty";
        }
        sb3.append(str2);
        l.g("SoLoader", sb3.toString());
        return null;
    }

    private void o(String str, String str2, int i10, StrictMode.ThreadPolicy threadPolicy) {
        Set<String> k10 = k(str, str2);
        if (k10 == null) {
            h(str, str2);
            k10 = k(str, str2);
        }
        if (k10 != null) {
            for (String str3 : k10) {
                t.s(str3, i10, threadPolicy);
            }
        }
    }

    private void p() {
        int indexOf;
        int i10;
        String str = null;
        for (String str2 : this.f15974c) {
            if (!TextUtils.isEmpty(str2) && (indexOf = str2.indexOf(33)) >= 0 && (i10 = indexOf + 2) < str2.length()) {
                str = str2.substring(i10);
            }
            if (!TextUtils.isEmpty(str)) {
                ZipFile zipFile = new ZipFile(j(str2));
                try {
                    Enumeration<? extends ZipEntry> entries = zipFile.entries();
                    while (entries.hasMoreElements()) {
                        ZipEntry nextElement = entries.nextElement();
                        if (nextElement != null && nextElement.getMethod() == 0 && nextElement.getName().startsWith(str) && nextElement.getName().endsWith(".so")) {
                            g(str2, nextElement.getName().substring(str.length() + 1));
                        }
                    }
                    zipFile.close();
                } catch (Throwable th2) {
                    try {
                        zipFile.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
    }

    @Override // com.facebook.soloader.q
    public z b(Context context) {
        d dVar = new d(context);
        try {
            dVar.p();
            return dVar;
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.facebook.soloader.z
    public String c() {
        return "DirectApkSoSource";
    }

    @Override // com.facebook.soloader.z
    public int d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        if (t.f16014b != null) {
            for (String str2 : this.f15974c) {
                Set<String> set = this.f15972a.get(str2);
                if (!TextUtils.isEmpty(str2) && set != null && set.contains(str)) {
                    o(str2, str, i10, threadPolicy);
                    try {
                        i10 |= 4;
                        t.f16014b.a(str2 + File.separator + str, i10);
                        l.a("SoLoader", str + " found on " + str2);
                        return 1;
                    } catch (UnsatisfiedLinkError e10) {
                        l.h("SoLoader", str + " not found on " + str2 + " flag: " + i10, e10);
                    }
                } else {
                    l.f("SoLoader", str + " not found on " + str2);
                }
            }
            return 0;
        }
        throw new IllegalStateException("SoLoader.init() not yet called");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.soloader.z
    public void e(int i10) {
        p();
    }

    public boolean n() {
        return !this.f15974c.isEmpty();
    }

    @Override // com.facebook.soloader.z
    public String toString() {
        return c() + "[root = " + this.f15974c.toString() + ']';
    }
}
