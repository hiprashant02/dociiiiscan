package com.cv.lufick.common.helper;

import com.google.api.client.util.IOUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
/* compiled from: ZipHelper.java */
/* loaded from: classes2.dex */
public class x4 {

    /* renamed from: a  reason: collision with root package name */
    List<String> f13657a = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    public static void a(ArrayList<File> arrayList, File file, k3 k3Var) {
        FileOutputStream fileOutputStream;
        Closeable closeable;
        ?? r22;
        ZipOutputStream zipOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                ZipOutputStream zipOutputStream2 = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                try {
                    Iterator<File> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        File next = it2.next();
                        r22 = new FileInputStream(next);
                        try {
                            zipOutputStream2.putNextEntry(new ZipEntry(next.getName()));
                            IOUtils.copy(r22, zipOutputStream2);
                            zipOutputStream2.flush();
                            w4.q(r22);
                            zipOutputStream = r22;
                        } catch (Throwable th2) {
                            th = th2;
                            zipOutputStream = zipOutputStream2;
                            closeable = r22;
                            w4.q(zipOutputStream);
                            w4.q(fileOutputStream);
                            w4.q(closeable);
                            throw th;
                        }
                    }
                    w4.q(zipOutputStream2);
                    w4.q(fileOutputStream);
                    w4.q(zipOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    r22 = zipOutputStream;
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = null;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            closeable = null;
        }
    }

    private void b(File file) {
        File[] listFiles;
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                this.f13657a.add(file2.getAbsolutePath());
            } else {
                b(file2);
            }
        }
    }

    public static void c(InputStream inputStream, String str) {
        FileOutputStream fileOutputStream;
        File file = new File(x3.q(c.d()), "zip_cache.zip");
        InputStream inputStream2 = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                IOUtils.copy(inputStream, fileOutputStream2);
                w4.q(fileOutputStream2);
                w4.q(inputStream);
                File file2 = new File(str);
                ZipFile zipFile = new ZipFile(file);
                Enumeration<? extends ZipEntry> entries = zipFile.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry nextElement = entries.nextElement();
                    File file3 = new File(str, nextElement.getName());
                    if (file3.getCanonicalPath().startsWith(file2.getCanonicalPath())) {
                        if (nextElement.isDirectory()) {
                            file3.mkdirs();
                        } else {
                            File parentFile = file3.getParentFile();
                            if (parentFile != null && !parentFile.exists()) {
                                parentFile.mkdirs();
                            }
                            try {
                                InputStream inputStream3 = zipFile.getInputStream(nextElement);
                                try {
                                    fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        IOUtils.copy(inputStream3, fileOutputStream);
                                        w4.q(inputStream3);
                                        w4.q(fileOutputStream);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        inputStream2 = inputStream3;
                                        w4.q(inputStream2);
                                        w4.q(fileOutputStream);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileOutputStream = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileOutputStream = null;
                            }
                        }
                    } else {
                        throw new SecurityException("Invalid zip file");
                    }
                }
                if (file.exists()) {
                    file.delete();
                }
            } catch (Throwable th5) {
                th = th5;
                inputStream2 = fileOutputStream2;
                w4.q(inputStream2);
                w4.q(inputStream);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    public long d(File file, OutputStream outputStream) {
        Closeable closeable;
        FileInputStream fileInputStream;
        ZipOutputStream zipOutputStream = null;
        try {
            this.f13657a.clear();
            b(file);
            ZipOutputStream zipOutputStream2 = new ZipOutputStream(outputStream);
            try {
                long j10 = 0;
                for (String str : this.f13657a) {
                    zipOutputStream2.putNextEntry(new ZipEntry(str.substring(file.getAbsolutePath().length() + 1, str.length())));
                    fileInputStream = new FileInputStream(str);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = fileInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            zipOutputStream2.write(bArr, 0, read);
                            j10 += read;
                        }
                        zipOutputStream2.closeEntry();
                        fileInputStream.close();
                        zipOutputStream = fileInputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        zipOutputStream = zipOutputStream2;
                        closeable = fileInputStream;
                        w4.q(zipOutputStream);
                        w4.q(outputStream);
                        w4.q(closeable);
                        throw th;
                    }
                }
                w4.q(zipOutputStream2);
                w4.q(outputStream);
                w4.q(zipOutputStream);
                return j10;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = zipOutputStream;
            }
        } catch (Throwable th4) {
            th = th4;
            closeable = null;
        }
    }
}
