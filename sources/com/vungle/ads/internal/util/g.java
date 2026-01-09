package com.vungle.ads.internal.util;

import android.os.Build;
import android.webkit.URLUtil;
import com.vungle.ads.AssetFailedToDeleteError;
import com.vungle.ads.internal.util.o;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import okhttp3.HttpUrl;
/* compiled from: FileUtility.kt */
/* loaded from: classes5.dex */
public final class g {
    public static final g INSTANCE = new g();
    private static a objectInputStreamProvider = new f();
    private static final String TAG = g.class.getSimpleName();
    private static final List<Class<?>> allowedClasses = yj.p.m(LinkedHashSet.class, HashSet.class, HashMap.class, ArrayList.class, File.class);

    /* compiled from: FileUtility.kt */
    /* loaded from: classes5.dex */
    public interface a {
        ObjectInputStream provideObjectInputStream(InputStream inputStream);
    }

    private g() {
    }

    public static final void delete(File file) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        deleteContents(file);
                    }
                    if (!file.delete()) {
                        o.a aVar = o.Companion;
                        String TAG2 = TAG;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        aVar.d(TAG2, "Failed to delete file: " + file);
                    }
                }
            } catch (Exception e10) {
                o.a aVar2 = o.Companion;
                String TAG3 = TAG;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                aVar2.e(TAG3, "Failed to delete file: " + e10.getLocalizedMessage());
            }
        }
    }

    public static final void deleteAndLogIfFailed(File file) {
        Path path;
        kotlin.jvm.internal.r.g(file, "file");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                path = file.toPath();
                Files.delete(path);
            } else if (!file.delete()) {
                new AssetFailedToDeleteError("Cannot delete " + file.getName()).logErrorNoReturnValue$vungle_ads_release();
            }
        } catch (Exception e10) {
            new AssetFailedToDeleteError("Failed to delete " + file.getName() + " with error :" + e10.getMessage()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    public static final void deleteContents(File folder) {
        kotlin.jvm.internal.r.g(folder, "folder");
        File[] listFiles = folder.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            delete(file);
        }
    }

    private final String getIndentString(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("|  ");
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "sb.toString()");
        return sb3;
    }

    public static /* synthetic */ String guessFileName$default(g gVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return gVar.guessFileName(str, str2);
    }

    /* renamed from: objectInputStreamProvider$lambda-0 */
    public static final ObjectInputStream m99objectInputStreamProvider$lambda0(InputStream inputStream) {
        return new s(inputStream, allowedClasses);
    }

    public static final void printDirectoryTree(File file) {
    }

    private final void printFile(File file, int i10, StringBuilder sb2) {
        sb2.append(getIndentString(i10));
        sb2.append("+--");
        sb2.append(file.getName());
        sb2.append('\n');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00b2: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:91:0x00b2 */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.vungle.ads.internal.util.g] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.vungle.ads.internal.util.g] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.vungle.ads.internal.util.g$a] */
    public static final <T> T readSerializable(File file) {
        Closeable closeable;
        ObjectInputStream objectInputStream;
        Closeable closeable2;
        kotlin.jvm.internal.r.g(file, "file");
        ?? exists = file.exists();
        Closeable closeable3 = null;
        try {
            if (exists == 0) {
                return null;
            }
            try {
                exists = new FileInputStream(file);
                try {
                    objectInputStream = objectInputStreamProvider.provideObjectInputStream(exists);
                    try {
                        T t10 = (T) objectInputStream.readObject();
                        ?? r02 = INSTANCE;
                        r02.closeQuietly(objectInputStream);
                        r02.closeQuietly(exists);
                        return t10;
                    } catch (IOException e10) {
                        e = e10;
                        o.a aVar = o.Companion;
                        String TAG2 = TAG;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        aVar.e(TAG2, "IOException: " + e.getMessage());
                        closeable2 = exists;
                        g gVar = INSTANCE;
                        gVar.closeQuietly(objectInputStream);
                        gVar.closeQuietly(closeable2);
                        try {
                            delete(file);
                        } catch (IOException unused) {
                        }
                        return null;
                    } catch (ClassNotFoundException e11) {
                        e = e11;
                        o.a aVar2 = o.Companion;
                        String TAG3 = TAG;
                        kotlin.jvm.internal.r.f(TAG3, "TAG");
                        aVar2.e(TAG3, "ClassNotFoundException: " + e.getMessage());
                        closeable2 = exists;
                        g gVar2 = INSTANCE;
                        gVar2.closeQuietly(objectInputStream);
                        gVar2.closeQuietly(closeable2);
                        delete(file);
                        return null;
                    } catch (Exception e12) {
                        e = e12;
                        o.a aVar3 = o.Companion;
                        String TAG4 = TAG;
                        kotlin.jvm.internal.r.f(TAG4, "TAG");
                        aVar3.e(TAG4, "cannot read serializable " + e.getMessage());
                        closeable2 = exists;
                        g gVar22 = INSTANCE;
                        gVar22.closeQuietly(objectInputStream);
                        gVar22.closeQuietly(closeable2);
                        delete(file);
                        return null;
                    }
                } catch (IOException e13) {
                    e = e13;
                    objectInputStream = null;
                } catch (ClassNotFoundException e14) {
                    e = e14;
                    objectInputStream = null;
                } catch (Exception e15) {
                    e = e15;
                    objectInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    ?? r03 = INSTANCE;
                    r03.closeQuietly(closeable3);
                    r03.closeQuietly(exists);
                    throw th;
                }
            } catch (IOException e16) {
                e = e16;
                exists = 0;
                objectInputStream = null;
            } catch (ClassNotFoundException e17) {
                e = e17;
                exists = 0;
                objectInputStream = null;
            } catch (Exception e18) {
                e = e18;
                exists = 0;
                objectInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                exists = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            closeable3 = closeable;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.Closeable, java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.vungle.ads.internal.util.g] */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.vungle.ads.internal.util.g] */
    public static final void writeSerializable(File file, Serializable serializable) {
        FileOutputStream fileOutputStream;
        ?? r42;
        kotlin.jvm.internal.r.g(file, "file");
        if (file.exists()) {
            deleteAndLogIfFailed(file);
        }
        if (serializable == null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (IOException e10) {
            e = e10;
            r42 = 0;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            r42 = new ObjectOutputStream(fileOutputStream);
        } catch (IOException e11) {
            e = e11;
            r42 = 0;
        } catch (Throwable th3) {
            th = th3;
            g gVar = INSTANCE;
            gVar.closeQuietly(fileOutputStream2);
            gVar.closeQuietly(fileOutputStream);
            throw th;
        }
        try {
            r42.writeObject(serializable);
            r42.reset();
            ?? r52 = INSTANCE;
            r52.closeQuietly(r42);
            r52.closeQuietly(fileOutputStream);
        } catch (IOException e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            r42 = r42;
            try {
                o.a aVar = o.Companion;
                String TAG2 = TAG;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                aVar.e(TAG2, String.valueOf(e.getMessage()));
                ?? r53 = INSTANCE;
                r53.closeQuietly(r42);
                r53.closeQuietly(fileOutputStream2);
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = fileOutputStream2;
                fileOutputStream2 = r42;
                g gVar2 = INSTANCE;
                gVar2.closeQuietly(fileOutputStream2);
                gVar2.closeQuietly(fileOutputStream);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream2 = r42;
            g gVar22 = INSTANCE;
            gVar22.closeQuietly(fileOutputStream2);
            gVar22.closeQuietly(fileOutputStream);
            throw th;
        }
    }

    public final void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public final List<Class<?>> getAllowedClasses$vungle_ads_release() {
        return allowedClasses;
    }

    public final a getObjectInputStreamProvider() {
        return objectInputStreamProvider;
    }

    public final String guessFileName(String url, String str) {
        kotlin.jvm.internal.r.g(url, "url");
        String guessFileName = URLUtil.guessFileName(url, null, str);
        kotlin.jvm.internal.r.f(guessFileName, "guessFileName(url, null, ext)");
        return guessFileName;
    }

    public final boolean isValidUrl(String str) {
        boolean z10;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || HttpUrl.Companion.parse(str) == null) {
            return false;
        }
        return true;
    }

    public final String readString(File file) {
        String d10;
        kotlin.jvm.internal.r.g(file, "file");
        if (file.exists()) {
            try {
                d10 = hk.f.d(file, null, 1, null);
                return d10;
            } catch (IOException e10) {
                o.a aVar = o.Companion;
                String TAG2 = TAG;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                aVar.e(TAG2, "IOException: " + e10.getMessage());
                return null;
            } catch (Exception e11) {
                o.a aVar2 = o.Companion;
                String TAG3 = TAG;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                aVar2.e(TAG3, "cannot read string " + e11.getMessage());
                return null;
            }
        }
        return null;
    }

    public final void setObjectInputStreamProvider(a aVar) {
        kotlin.jvm.internal.r.g(aVar, "<set-?>");
        objectInputStreamProvider = aVar;
    }

    public final long size(File file) {
        boolean z10;
        long j10 = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                if (listFiles.length == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    for (File file2 : listFiles) {
                        j10 += size(file2);
                    }
                }
            }
            return j10;
        }
        return file.length();
    }

    public final void writeString(File file, String str) {
        kotlin.jvm.internal.r.g(file, "file");
        if (str != null) {
            try {
                hk.f.e(file, str, kotlin.text.e.f48076b);
            } catch (IOException e10) {
                o.a aVar = o.Companion;
                String TAG2 = TAG;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                aVar.e(TAG2, String.valueOf(e10.getMessage()));
            }
        }
    }

    private final void printDirectoryTree(File file, int i10, StringBuilder sb2) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            sb2.append(getIndentString(i10));
            sb2.append("+--");
            sb2.append(file.getName());
            sb2.append("/\n");
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    printDirectoryTree(file2, i10 + 1, sb2);
                } else {
                    kotlin.jvm.internal.r.f(file2, "file");
                    printFile(file2, i10 + 1, sb2);
                }
            }
            return;
        }
        throw new IllegalArgumentException("folder is not a Directory".toString());
    }

    public static /* synthetic */ void getAllowedClasses$vungle_ads_release$annotations() {
    }
}
