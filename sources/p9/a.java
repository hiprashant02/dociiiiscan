package p9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.getkeepsafe.relinker.MissingLibraryException;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p9.b;
/* compiled from: ApkLibraryInstaller.java */
/* loaded from: classes2.dex */
public class a implements b.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ApkLibraryInstaller.java */
    /* renamed from: p9.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0662a {

        /* renamed from: a  reason: collision with root package name */
        public ZipFile f50086a;

        /* renamed from: b  reason: collision with root package name */
        public ZipEntry f50087b;

        public C0662a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f50086a = zipFile;
            this.f50087b = zipEntry;
        }
    }

    private void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private long c(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                outputStream.flush();
                return j10;
            }
            outputStream.write(bArr, 0, read);
            j10 += read;
        }
    }

    private C0662a d(Context context, String[] strArr, String str, c cVar) {
        String[] f10 = f(context);
        int length = f10.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i11 >= length) {
                return null;
            }
            String str2 = f10[i11];
            int i12 = i10;
            while (true) {
                int i13 = i12 + 1;
                if (i12 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i12 = i13;
                }
            }
            if (zipFile != null) {
                int i14 = i10;
                while (true) {
                    int i15 = i14 + 1;
                    if (i14 < 5) {
                        int length2 = strArr.length;
                        int i16 = i10;
                        while (i16 < length2) {
                            String str3 = "lib" + File.separatorChar + strArr[i16] + File.separatorChar + str;
                            Object[] objArr = new Object[2];
                            objArr[i10] = str3;
                            objArr[1] = str2;
                            cVar.i("Looking for %s in APK %s...", objArr);
                            ZipEntry entry = zipFile.getEntry(str3);
                            if (entry != null) {
                                return new C0662a(zipFile, entry);
                            }
                            i16++;
                            i10 = 0;
                        }
                        i14 = i15;
                        i10 = 0;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i11++;
            i10 = 0;
        }
    }

    private String[] e(Context context, String str) {
        Pattern compile = Pattern.compile("lib" + File.separatorChar + "([^\\" + File.separatorChar + "]*)" + File.separatorChar + str);
        HashSet hashSet = new HashSet();
        for (String str2 : f(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(str2), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(entries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    private String[] f(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // p9.b.a
    public void a(Context context, String[] strArr, String str, File file, c cVar) {
        C0662a d10;
        String[] strArr2;
        Closeable closeable;
        InputStream inputStream;
        long c10;
        C0662a c0662a = null;
        Closeable closeable2 = null;
        try {
            d10 = d(context, strArr, str, cVar);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (d10 != null) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (i10 < 5) {
                        cVar.i("Found %s! Extracting...", str);
                        try {
                            if (file.exists() || file.createNewFile()) {
                                try {
                                    inputStream = d10.f50086a.getInputStream(d10.f50087b);
                                    try {
                                        closeable = new FileOutputStream(file);
                                        try {
                                            c10 = c(inputStream, closeable);
                                            closeable.getFD().sync();
                                        } catch (FileNotFoundException unused) {
                                            b(inputStream);
                                            b(closeable);
                                            i10 = i11;
                                        } catch (IOException unused2) {
                                            b(inputStream);
                                            b(closeable);
                                            i10 = i11;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            closeable2 = inputStream;
                                            b(closeable2);
                                            b(closeable);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException unused3) {
                                        closeable = null;
                                    } catch (IOException unused4) {
                                        closeable = null;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        closeable = null;
                                    }
                                } catch (FileNotFoundException unused5) {
                                    inputStream = null;
                                    closeable = null;
                                } catch (IOException unused6) {
                                    inputStream = null;
                                    closeable = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    closeable = null;
                                }
                                if (c10 != file.length()) {
                                    b(inputStream);
                                    b(closeable);
                                } else {
                                    b(inputStream);
                                    b(closeable);
                                    file.setReadable(true, false);
                                    file.setExecutable(true, false);
                                    file.setWritable(true);
                                    try {
                                        ZipFile zipFile = d10.f50086a;
                                        if (zipFile != null) {
                                            zipFile.close();
                                            return;
                                        }
                                        return;
                                    } catch (IOException unused7) {
                                        return;
                                    }
                                }
                            }
                        } catch (IOException unused8) {
                        }
                        i10 = i11;
                    } else {
                        cVar.h("FATAL! Couldn't extract the library from the APK!");
                        try {
                            ZipFile zipFile2 = d10.f50086a;
                            if (zipFile2 != null) {
                                zipFile2.close();
                                return;
                            }
                            return;
                        } catch (IOException unused9) {
                            return;
                        }
                    }
                }
            } else {
                try {
                    strArr2 = e(context, str);
                } catch (Exception e10) {
                    strArr2 = new String[]{e10.toString()};
                }
                throw new MissingLibraryException(str, strArr, strArr2);
            }
        } catch (Throwable th6) {
            th = th6;
            c0662a = d10;
            if (c0662a != null) {
                try {
                    ZipFile zipFile3 = c0662a.f50086a;
                    if (zipFile3 != null) {
                        zipFile3.close();
                    }
                } catch (IOException unused10) {
                }
            }
            throw th;
        }
    }
}
