package com.vungle.ads.internal.util;

import com.vungle.ads.internal.util.o;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
/* compiled from: UnzipUtility.kt */
/* loaded from: classes5.dex */
public final class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;
    public static final UnzipUtility INSTANCE = new UnzipUtility();
    private static final String TAG = UnzipUtility.class.getCanonicalName();

    /* compiled from: UnzipUtility.kt */
    /* loaded from: classes5.dex */
    public static final class ZipSecurityException extends IOException {
        public ZipSecurityException(String str) {
            super(str);
        }
    }

    /* compiled from: UnzipUtility.kt */
    /* loaded from: classes5.dex */
    public interface a {
        boolean matches(String str);
    }

    private UnzipUtility() {
    }

    public static /* synthetic */ List unzip$default(UnzipUtility unzipUtility, String str, String str2, a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return unzipUtility.unzip(str, str2, aVar);
    }

    private final String validateFilename(String str, String str2) {
        boolean K;
        String canonicalPath = new File(str).getCanonicalPath();
        String canonicalID = new File(str2).getCanonicalPath();
        kotlin.jvm.internal.r.f(canonicalPath, "canonicalPath");
        kotlin.jvm.internal.r.f(canonicalID, "canonicalID");
        K = kotlin.text.u.K(canonicalPath, canonicalID, false, 2, null);
        if (K) {
            return canonicalPath;
        }
        o.a aVar = o.Companion;
        String TAG2 = TAG;
        kotlin.jvm.internal.r.f(TAG2, "TAG");
        aVar.e(TAG2, "File is outside extraction target directory.");
        throw new ZipSecurityException("File is outside extraction target directory.");
    }

    public final void extractFile(InputStream zipIn, String str) {
        FileOutputStream fileOutputStream;
        Throwable th2;
        BufferedOutputStream bufferedOutputStream;
        kotlin.jvm.internal.r.g(zipIn, "zipIn");
        File file = new File(str);
        g.delete(file);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read = zipIn.read(bArr);
                        if (read != -1) {
                            bufferedOutputStream.write(bArr, 0, read);
                        } else {
                            g gVar = g.INSTANCE;
                            gVar.closeQuietly(zipIn);
                            gVar.closeQuietly(bufferedOutputStream);
                            gVar.closeQuietly(fileOutputStream);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    g gVar2 = g.INSTANCE;
                    gVar2.closeQuietly(zipIn);
                    gVar2.closeQuietly(bufferedOutputStream);
                    gVar2.closeQuietly(fileOutputStream);
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                bufferedOutputStream = null;
            }
        } catch (Throwable th5) {
            fileOutputStream = null;
            th2 = th5;
            bufferedOutputStream = null;
        }
    }

    public final List<File> unzip(String str, String destDirectory) {
        kotlin.jvm.internal.r.g(destDirectory, "destDirectory");
        return unzip$default(this, str, destDirectory, null, 4, null);
    }

    public final List<File> unzip(String str, String destDirectory, a aVar) {
        kotlin.jvm.internal.r.g(destDirectory, "destDirectory");
        if (!(str == null || str.length() == 0)) {
            File file = new File(str);
            if (file.exists()) {
                File file2 = new File(destDirectory);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                ArrayList arrayList = new ArrayList();
                ZipFile zipFile = null;
                try {
                    ZipFile zipFile2 = new ZipFile(file);
                    try {
                        Enumeration<? extends ZipEntry> entries = zipFile2.entries();
                        while (entries.hasMoreElements()) {
                            ZipEntry nextElement = entries.nextElement();
                            String str2 = destDirectory + File.separator + nextElement.getName();
                            if (aVar == null || aVar.matches(str2)) {
                                validateFilename(str2, destDirectory);
                                if (nextElement.isDirectory()) {
                                    File file3 = new File(str2);
                                    if (!file3.exists()) {
                                        file3.mkdirs();
                                    }
                                } else {
                                    InputStream inputStream = zipFile2.getInputStream(nextElement);
                                    kotlin.jvm.internal.r.f(inputStream, "zipFile.getInputStream(entry)");
                                    extractFile(inputStream, str2);
                                    arrayList.add(new File(str2));
                                }
                            }
                        }
                        try {
                            zipFile2.close();
                        } catch (IOException unused) {
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                throw new IOException("File does not exist");
            }
        } else {
            throw new IOException("Path is empty");
        }
    }
}
