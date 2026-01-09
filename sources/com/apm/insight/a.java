package com.apm.insight;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.apm.insight.entity.Header;
import com.apm.insight.l.j;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.k;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: AppDataCenter.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private Map<CrashType, List<AttachUserData>> f8741a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private Map<CrashType, List<AttachUserData>> f8742b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private Map<String, String> f8743c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private ICrashFilter f8744d = null;

    private void c(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list;
        if (this.f8741a.get(crashType) == null) {
            list = new ArrayList<>();
            this.f8741a.put(crashType, list);
        } else {
            list = this.f8741a.get(crashType);
        }
        list.add(attachUserData);
    }

    private void d(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list;
        if (this.f8742b.get(crashType) == null) {
            list = new ArrayList<>();
            this.f8742b.put(crashType, list);
        } else {
            list = this.f8742b.get(crashType);
        }
        list.add(attachUserData);
    }

    private void e(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list = this.f8741a.get(crashType);
        if (list != null) {
            list.remove(attachUserData);
        }
    }

    private void f(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list = this.f8742b.get(crashType);
        if (list != null) {
            list.remove(attachUserData);
        }
    }

    private static File g() {
        File file = new File(j.e(e.g()), "maps.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.f(file.getAbsolutePath());
        return file;
    }

    private static File h() {
        File file = new File(j.e(e.g()), "meminfo.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.d(file.getAbsolutePath());
        return file;
    }

    private static File i() {
        File file = new File(j.e(e.g()), "fds.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.e(file.getAbsolutePath());
        return file;
    }

    private static File j() {
        File file = new File(j.e(e.g()), "threads.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.g(file.getAbsolutePath());
        return file;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            c(CrashType.LAUNCH, attachUserData);
            c(CrashType.JAVA, attachUserData);
            c(CrashType.CUSTOM_JAVA, attachUserData);
            c(CrashType.NATIVE, attachUserData);
            c(CrashType.ANR, attachUserData);
            c(CrashType.DART, attachUserData);
            return;
        }
        c(crashType, attachUserData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            d(CrashType.LAUNCH, attachUserData);
            d(CrashType.JAVA, attachUserData);
            d(CrashType.CUSTOM_JAVA, attachUserData);
            d(CrashType.NATIVE, attachUserData);
            d(CrashType.ANR, attachUserData);
            d(CrashType.DART, attachUserData);
            return;
        }
        d(crashType, attachUserData);
    }

    public static File e() {
        BufferedWriter bufferedWriter;
        File file = new File(j.e(e.g()), "anr_trace.txt");
        if (!file.exists() && com.apm.insight.runtime.a.e()) {
            File file2 = new File("/data/anr/traces.txt");
            if (file2.exists()) {
                BufferedReader bufferedReader = null;
                try {
                    file.getParentFile().mkdirs();
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file2));
                    try {
                        bufferedWriter = new BufferedWriter(new FileWriter(file));
                        int i10 = 0;
                        do {
                            try {
                                String readLine = bufferedReader2.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                bufferedWriter.write(readLine);
                                bufferedWriter.write(10);
                                i10 += readLine.length();
                            } catch (IOException unused) {
                                bufferedReader = bufferedReader2;
                                a((Closeable) bufferedReader);
                                a((Closeable) bufferedWriter);
                                return file;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = bufferedReader2;
                                a((Closeable) bufferedReader);
                                a((Closeable) bufferedWriter);
                                throw th;
                            }
                        } while (i10 < 1048576);
                        a((Closeable) bufferedReader2);
                    } catch (IOException unused2) {
                        bufferedWriter = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedWriter = null;
                    }
                } catch (IOException unused3) {
                    bufferedWriter = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedWriter = null;
                }
                a((Closeable) bufferedWriter);
                return file;
            }
            return file;
        }
        return file;
    }

    public static int f() {
        int myPid = Process.myPid();
        try {
            return new File("/proc/" + myPid + "/fd").listFiles().length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void c() {
        File[] listFiles;
        File file = new File(e.g().getFilesDir(), "apminsight/crashCommand");
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                try {
                    file2.getName().split("_")[0].equals("0");
                    file2.delete();
                } catch (Throwable th2) {
                    c.a();
                    k.a(th2, "NPTH_CATCH");
                    try {
                        file2.delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static void d() {
        try {
            a(e.f(), e.i().getLogcatDumpCount(), e.i().getLogcatLevel());
            if (e.v()) {
                g();
                i();
                h();
                j();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            e(CrashType.LAUNCH, attachUserData);
            e(CrashType.JAVA, attachUserData);
            e(CrashType.CUSTOM_JAVA, attachUserData);
            e(CrashType.NATIVE, attachUserData);
            e(CrashType.ANR, attachUserData);
            e(CrashType.DART, attachUserData);
            return;
        }
        e(crashType, attachUserData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            f(CrashType.LAUNCH, attachUserData);
            f(CrashType.JAVA, attachUserData);
            f(CrashType.CUSTOM_JAVA, attachUserData);
            f(CrashType.NATIVE, attachUserData);
            f(CrashType.ANR, attachUserData);
            f(CrashType.DART, attachUserData);
            return;
        }
        f(crashType, attachUserData);
    }

    public final List<AttachUserData> a(CrashType crashType) {
        return this.f8741a.get(crashType);
    }

    public final List<AttachUserData> b(CrashType crashType) {
        return this.f8742b.get(crashType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Map<? extends String, ? extends String> map) {
        this.f8743c.putAll(map);
    }

    public final ICrashFilter b() {
        return this.f8744d;
    }

    public static JSONArray b(JSONArray jSONArray) {
        int i10;
        if (jSONArray.length() <= 384) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        int i11 = 0;
        while (true) {
            if (i11 >= 256) {
                break;
            }
            jSONArray2.put(jSONArray.opt(i11));
            i11++;
        }
        for (i10 = 256; i10 < 384; i10++) {
            jSONArray2.put(jSONArray.opt(jSONArray.length() - (384 - i10)));
        }
        return jSONArray2;
    }

    public final Map<String, String> a() {
        return this.f8743c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(ICrashFilter iCrashFilter) {
        this.f8744d = iCrashFilter;
    }

    public static File a(String str, int i10, int i11) {
        File file = new File(j.a(e.g(), str), "logcat.txt");
        if (!file.exists() || file.length() <= 0) {
            file.getParentFile().mkdirs();
            try {
                file.createNewFile();
            } catch (IOException unused) {
            }
            NativeImpl.a(file.getAbsolutePath(), String.valueOf(i10), String.valueOf(i11));
            return file;
        }
        return file;
    }

    public static JSONObject b(JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            a("JSONUtil", "err get JsonFromParent: null json", new RuntimeException());
            return null;
        }
        for (int i10 = 0; i10 < strArr.length - 1; i10++) {
            jSONObject = jSONObject.optJSONObject(strArr[i10]);
            if (jSONObject == null) {
                a("JSONUtil", "err get json: not found node:" + strArr[i10]);
                return null;
            }
        }
        return jSONObject;
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException unused) {
        }
    }

    public static void b(Object obj) {
        if (e.i().isDebugMode()) {
            Log.d("npth", String.valueOf(obj));
        }
    }

    public static void a(String str) {
        com.apm.insight.h.a.a("android.os.FileUtils", "setPermissions", str, 493, -1, -1);
    }

    public static boolean a(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    public static void b(Throwable th2) {
        if (e.i().isDebugMode()) {
            Log.w("npth", "NPTH Catch Error", th2);
        }
    }

    public static boolean a(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    public static String a(JSONObject jSONObject, String... strArr) {
        JSONObject b10 = b(jSONObject, strArr);
        if (b10 == null) {
            return null;
        }
        String optString = b10.optString(strArr[1]);
        a("ApmConfig", "normal get configArray: " + strArr[1] + " : " + optString);
        return optString;
    }

    public static boolean b(String str) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int a(JSONObject jSONObject, int i10, String... strArr) {
        JSONObject b10 = b(jSONObject, strArr);
        if (b10 == null) {
            return i10;
        }
        int optInt = b10.optInt(strArr[strArr.length - 1], i10);
        a("JSONUtil", "normal get jsonInt: " + strArr[strArr.length - 1] + " : " + optInt);
        return optInt;
    }

    public static boolean a(JSONObject jSONObject, String str) {
        return a(jSONObject) || a(jSONObject.optJSONArray(str));
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            try {
                String next = keys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    public static JSONArray a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : strArr) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    public static void a(Object obj) {
        if (e.i().isDebugMode()) {
            Log.i("npth", String.valueOf(obj));
        }
    }

    public static void a(Throwable th2) {
        if (e.i().isDebugMode()) {
            Log.e("npth", "NPTH Catch Error", th2);
        }
    }

    private static void a(String str, Object obj, Throwable th2) {
        if (e.i().isDebugMode()) {
            Log.e("npth", str + TokenAuthenticationScheme.SCHEME_DELIMITER + obj, th2);
        }
    }

    public static void a(String str, Object obj) {
        if (e.i().isDebugMode()) {
            Log.i("npth", str + TokenAuthenticationScheme.SCHEME_DELIMITER + obj);
        }
    }

    public static void a(com.apm.insight.entity.a aVar, Header header, CrashType crashType) {
        JSONObject c10;
        if (aVar == null || (c10 = aVar.c()) == null || crashType == null) {
            return;
        }
        long optLong = c10.optLong("crash_time");
        String a10 = e.c().a();
        if (optLong <= 0 || TextUtils.isEmpty(crashType.getName())) {
            return;
        }
        try {
            String str = "android__" + a10 + "_" + optLong + "_" + crashType;
            if (header != null) {
                JSONObject f10 = header.f();
                if (f10 != null) {
                    f10.put("unique_key", str);
                    return;
                }
                return;
            }
            c10.put("unique_key", str);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
