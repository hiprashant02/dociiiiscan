package com.pgl.ssdk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.ge;
import com.ironsource.zk;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import okhttp3.internal.ws.RealWebSocket;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private static volatile String f40564a = null;

    /* renamed from: b  reason: collision with root package name */
    private static volatile String f40565b = null;

    /* renamed from: c  reason: collision with root package name */
    private static volatile boolean f40566c = false;

    /* renamed from: d  reason: collision with root package name */
    private static String f40567d = null;

    /* renamed from: e  reason: collision with root package name */
    private static String f40568e = null;

    /* renamed from: f  reason: collision with root package name */
    private static String f40569f = null;

    /* renamed from: g  reason: collision with root package name */
    private static int f40570g = -1;

    /* renamed from: h  reason: collision with root package name */
    private static long f40571h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static long f40572i = 0;

    /* renamed from: j  reason: collision with root package name */
    private static volatile long f40573j = -1;

    public static void a(File file, boolean z10) {
        e a10;
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
                try {
                    if (TextUtils.isEmpty(f40564a) && (a10 = a(file)) != null) {
                        f40564a = a(a10.a());
                        f40567d = a10.b();
                        if (z10) {
                            a();
                            try {
                                randomAccessFile2.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(f40568e)) {
                        f40568e = a(randomAccessFile2);
                    }
                    if (f40571h == 0) {
                        f40571h = randomAccessFile2.length() / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
                    }
                    if (f40572i == 0) {
                        f40572i = b(file);
                    }
                    randomAccessFile2.close();
                } catch (FileNotFoundException unused2) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (IOException unused3) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            }
        } catch (FileNotFoundException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String b() {
        String str;
        String str2;
        String str3;
        String str4;
        int i10;
        long j10;
        long j11;
        if (TextUtils.isEmpty(f40564a) || TextUtils.isEmpty(f40568e) || f40570g == -1) {
            SharedPreferences a10 = u0.a(x.b());
            long j12 = -1;
            if (a10 != null) {
                j12 = a10.getLong(ge.X0, -1L);
                str2 = a10.getString("sa", null);
                str3 = a10.getString("sj", null);
                str4 = a10.getString("md5", null);
                j10 = a10.getLong("as", 0L);
                j11 = a10.getLong("ds", 0L);
                i10 = a10.getInt("cpc", -1);
                str = a10.getString(zk.f28660c, null);
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                i10 = 0;
                j10 = 0;
                j11 = 0;
            }
            String c10 = c();
            if (c10 == null) {
                return null;
            }
            File file = new File(c10);
            Object[] objArr = (Object[]) com.pgl.ssdk.ces.a.meta(158, x.b(), c10);
            Integer num = (Integer) objArr[0];
            String str5 = (String) objArr[1];
            long lastModified = file.lastModified();
            if (lastModified == j12 && str2 != null && i10 != -1) {
                f40564a = str2;
                f40567d = str3;
                f40571h = j10;
                f40572i = j11;
                f40568e = str4;
                f40570g = i10;
                f40569f = str;
            } else {
                f40573j = lastModified;
                if (str5 != null) {
                    f40569f = str5;
                }
                if (num != null) {
                    f40570g = num.intValue();
                }
                a(file, false);
                a();
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(f40564a)) {
                jSONObject.put("sign", f40564a);
            }
            if (!TextUtils.isEmpty(f40567d)) {
                jSONObject.put("subject", f40567d);
            }
            if (!TextUtils.isEmpty(f40568e)) {
                jSONObject.put("md5", f40568e);
            }
            if (!TextUtils.isEmpty(f40569f)) {
                jSONObject.put("path", f40569f);
            }
            long j13 = f40571h;
            if (j13 != 0) {
                jSONObject.put("apkSize", j13);
            }
            long j14 = f40572i;
            if (j14 != 0) {
                jSONObject.put("dexSize", j14);
            }
            int i11 = f40570g;
            if (i11 != -1) {
                jSONObject.put("code", i11);
            }
            f();
            jSONObject.put("signpm", f40565b);
            if (!TextUtils.isEmpty(f40565b) && !TextUtils.isEmpty(f40564a)) {
                if (!f40565b.equals(f40564a)) {
                    f40566c = true;
                }
                jSONObject.put("rebud", f40566c);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String c() {
        if (x.b() == null) {
            return null;
        }
        String packageCodePath = x.b().getPackageCodePath();
        if (TextUtils.isEmpty(packageCodePath)) {
            return null;
        }
        File file = new File(packageCodePath);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        return packageCodePath;
    }

    public static void d() {
        if (TextUtils.isEmpty(f40564a)) {
            SharedPreferences a10 = u0.a(x.b());
            String str = null;
            long j10 = -1;
            if (a10 != null) {
                j10 = a10.getLong(ge.X0, -1L);
                str = a10.getString("sa", null);
            }
            String c10 = c();
            if (TextUtils.isEmpty(c10)) {
                return;
            }
            File file = new File(c10);
            long lastModified = file.lastModified();
            if (lastModified == j10 && str != null) {
                f40564a = str;
            } else {
                f40573j = lastModified;
                a(file, true);
                a();
            }
        }
        f();
        if (!TextUtils.isEmpty(f40565b) && !TextUtils.isEmpty(f40564a) && !f40565b.equals(f40564a)) {
            f40566c = true;
        }
    }

    public static String e() {
        d();
        return f40564a;
    }

    public static String f() {
        if (!TextUtils.isEmpty(f40565b)) {
            return f40565b;
        }
        try {
            String a10 = a(x.b().getPackageManager().getPackageInfo(x.b().getPackageName(), 64).signatures[0].toByteArray());
            f40565b = a10;
            return a10;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean g() {
        d();
        return f40566c;
    }

    public static void a() {
        SharedPreferences a10 = u0.a(x.b());
        if (a10 != null) {
            if (!TextUtils.isEmpty(f40564a)) {
                a10.edit().putString("sa", f40564a).apply();
            }
            if (!TextUtils.isEmpty(f40568e)) {
                a10.edit().putString("md5", f40568e).apply();
            }
            if (!TextUtils.isEmpty(f40567d)) {
                a10.edit().putString("sj", f40567d).apply();
            }
            if (f40571h != 0) {
                a10.edit().putLong("as", f40571h).apply();
            }
            if (f40572i != 0) {
                a10.edit().putLong("ds", f40572i).apply();
            }
            if (f40573j != -1) {
                a10.edit().putLong(ge.X0, f40573j).apply();
            }
            if (f40570g != -1) {
                a10.edit().putInt("cpc", f40570g).apply();
            }
            if (TextUtils.isEmpty(f40569f)) {
                return;
            }
            a10.edit().putString(zk.f28660c, f40569f).apply();
        }
    }

    public static String a(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : digest) {
                sb2.append(Integer.toHexString((b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3).toUpperCase());
                sb2.append(":");
            }
            return sb2.substring(0, sb2.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.pgl.ssdk.e a(java.io.File r6) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L1e com.pgl.ssdk.f.a -> L25
            java.lang.String r2 = "r"
            r1.<init>(r6, r2)     // Catch: java.lang.Throwable -> L1e com.pgl.ssdk.f.a -> L25
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.f.a -> L26
            r4 = 0
            com.pgl.ssdk.o r2 = com.pgl.ssdk.p.a(r1, r4, r2)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.f.a -> L26
            com.pgl.ssdk.c$a r3 = com.pgl.ssdk.c.a(r2)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.f.a -> L26
            java.util.List r2 = com.pgl.ssdk.k.a(r2, r3)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.f.a -> L26
            r1.close()     // Catch: java.io.IOException -> L2c
            goto L2c
        L1e:
            r1 = r0
        L1f:
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.io.IOException -> L2b
            goto L2b
        L25:
            r1 = r0
        L26:
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.io.IOException -> L2b
        L2b:
            r2 = r0
        L2c:
            if (r2 == 0) goto L34
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L38
        L34:
            java.util.List r2 = com.pgl.ssdk.j.a(r6)
        L38:
            if (r2 == 0) goto L48
            boolean r6 = r2.isEmpty()
            if (r6 != 0) goto L48
            r6 = 0
            java.lang.Object r6 = r2.get(r6)
            com.pgl.ssdk.e r6 = (com.pgl.ssdk.e) r6
            return r6
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.t.a(java.io.File):com.pgl.ssdk.e");
    }

    public static long b(File file) {
        String format;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i10 == 0) {
                        format = "classes.dex";
                    } else {
                        format = String.format(Locale.getDefault(), "classes%d.dex", Integer.valueOf(i10));
                    }
                    ZipEntry entry = zipFile2.getEntry(format);
                    if (entry == null) {
                        break;
                    }
                    try {
                        i11 = (int) (i11 + entry.getSize());
                        i10++;
                    } catch (ZipException unused) {
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            zipFile.close();
                            return 0L;
                        }
                        return 0L;
                    } catch (IOException unused2) {
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            zipFile.close();
                            return 0L;
                        }
                        return 0L;
                    } catch (Throwable th2) {
                        th = th2;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                long j10 = i11 / 1000;
                try {
                    zipFile2.close();
                } catch (IOException unused4) {
                }
                return j10;
            } catch (IOException unused5) {
                return 0L;
            }
        } catch (ZipException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String a(RandomAccessFile randomAccessFile) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[1048576];
            while (true) {
                int read = randomAccessFile.read(bArr);
                if (read == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, read);
            }
            String bigInteger = new BigInteger(1, messageDigest.digest()).toString(16);
            while (bigInteger.length() < 32) {
                bigInteger = "0".concat(bigInteger);
            }
            return bigInteger;
        } catch (FileNotFoundException | IOException | NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
