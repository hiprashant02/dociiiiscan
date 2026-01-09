package com.facebook.soloader;

import android.content.Context;
import com.facebook.soloader.b0;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* compiled from: ExtractFromZipSoSource.java */
/* loaded from: classes2.dex */
public class j extends b0 {

    /* renamed from: f  reason: collision with root package name */
    protected final File f15990f;

    /* renamed from: g  reason: collision with root package name */
    protected final String f15991g;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ExtractFromZipSoSource.java */
    /* loaded from: classes2.dex */
    public static final class a extends b0.c implements Comparable<a> {

        /* renamed from: c  reason: collision with root package name */
        final ZipEntry f15992c;

        /* renamed from: d  reason: collision with root package name */
        final int f15993d;

        a(String str, ZipEntry zipEntry, int i10) {
            super(str, String.valueOf(zipEntry.getCrc()));
            this.f15992c = zipEntry;
            this.f15993d = i10;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(a aVar) {
            return this.f15963a.compareTo(aVar.f15963a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15992c.equals(aVar.f15992c) && this.f15993d == aVar.f15993d) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f15993d * 31) + this.f15992c.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ExtractFromZipSoSource.java */
    /* loaded from: classes2.dex */
    public class b extends b0.e {

        /* renamed from: a  reason: collision with root package name */
        protected a[] f15994a;

        /* renamed from: b  reason: collision with root package name */
        private final ZipFile f15995b;

        /* renamed from: c  reason: collision with root package name */
        private final b0 f15996c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(b0 b0Var) {
            this.f15995b = new ZipFile(j.this.f15990f);
            this.f15996c = b0Var;
        }

        @Override // com.facebook.soloader.b0.e
        public final b0.c[] c() {
            return k();
        }

        @Override // com.facebook.soloader.b0.e, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f15995b.close();
        }

        @Override // com.facebook.soloader.b0.e
        public void d(File file) {
            a[] k10;
            byte[] bArr = new byte[32768];
            for (a aVar : k()) {
                InputStream inputStream = this.f15995b.getInputStream(aVar.f15992c);
                try {
                    b0.d dVar = new b0.d(aVar, inputStream);
                    b(dVar, bArr, file);
                    dVar.close();
                } catch (Throwable th2) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a[] f() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashMap hashMap = new HashMap();
            Pattern compile = Pattern.compile(j.this.f15991g);
            String[] j10 = SysUtil.j();
            Enumeration<? extends ZipEntry> entries = this.f15995b.entries();
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                Matcher matcher = compile.matcher(nextElement.getName());
                if (matcher.matches()) {
                    String group = matcher.group(1);
                    String group2 = matcher.group(2);
                    int e10 = SysUtil.e(j10, group);
                    if (e10 >= 0) {
                        linkedHashSet.add(group);
                        a aVar = (a) hashMap.get(group2);
                        if (aVar == null || e10 < aVar.f15993d) {
                            hashMap.put(group2, new a(group2, nextElement, e10));
                        }
                    }
                }
            }
            this.f15996c.s((String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]));
            a[] aVarArr = (a[]) hashMap.values().toArray(new a[hashMap.size()]);
            Arrays.sort(aVarArr);
            return aVarArr;
        }

        a[] k() {
            throw null;
        }
    }

    public j(Context context, String str, File file, String str2) {
        super(context, str);
        this.f15990f = file;
        this.f15991g = str2;
    }
}
