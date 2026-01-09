package com.ironsource.sdk.utils;

import android.content.Context;
import android.os.Build;
import com.ironsource.b9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.of;
import com.ironsource.oh;
import com.ironsource.st;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class IronSourceStorageUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final String f27559a = "supersonicads";

    /* renamed from: b  reason: collision with root package name */
    private static st f27560b = null;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f27561c = false;

    private static void a(Context context) {
        st stVar = f27560b;
        if (stVar != null && stVar.b()) {
            deleteCacheDirectories(context);
        }
        st stVar2 = f27560b;
        if (stVar2 == null || !stVar2.c()) {
            return;
        }
        deleteFilesDirectories(context);
    }

    private static File b(Context context) {
        of f10 = nm.S().f();
        st stVar = f27560b;
        return (stVar == null || !stVar.d()) ? f10.u(context) : f10.e(context);
    }

    public static String buildAbsolutePathToDirInCache(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + File.separator + str2;
    }

    public static JSONObject buildFilesMap(String str, String str2) {
        Object c10;
        String name;
        File file = new File(str, str2);
        JSONObject jSONObject = new JSONObject();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                try {
                    c10 = c(file2);
                } catch (JSONException e10) {
                    o9.d().a(e10);
                    IronLog.INTERNAL.error(e10.toString());
                }
                if (c10 instanceof JSONArray) {
                    name = "files";
                } else if (c10 instanceof JSONObject) {
                    name = file2.getName();
                }
                jSONObject.put(name, c(file2));
            }
        }
        return jSONObject;
    }

    public static JSONObject buildFilesMapOfDirectory(oh ohVar, JSONObject jSONObject) {
        String name;
        JSONObject buildFilesMapOfDirectory;
        if (ohVar != null && ohVar.isDirectory()) {
            File[] listFiles = ohVar.listFiles();
            if (listFiles == null) {
                return new JSONObject();
            }
            JSONObject jSONObject2 = new JSONObject();
            for (File file : listFiles) {
                oh ohVar2 = new oh(file.getPath());
                if (ohVar2.isFile()) {
                    name = ohVar2.getName();
                    buildFilesMapOfDirectory = ohVar2.a();
                    if (jSONObject.has(name)) {
                        buildFilesMapOfDirectory = SDKUtils.mergeJSONObjects(buildFilesMapOfDirectory, jSONObject.getJSONObject(name));
                    }
                } else if (ohVar2.isDirectory()) {
                    name = ohVar2.getName();
                    buildFilesMapOfDirectory = buildFilesMapOfDirectory(ohVar2, jSONObject);
                }
                jSONObject2.put(name, buildFilesMapOfDirectory);
            }
            return jSONObject2;
        }
        return new JSONObject();
    }

    private static File c(Context context) {
        of f10 = nm.S().f();
        st stVar = f27560b;
        return (stVar == null || !stVar.d()) ? f10.x(context) : f10.k(context);
    }

    public static void deleteCacheDirectories(Context context) {
        of f10 = nm.S().f();
        a(f10.e(context));
        a(f10.k(context));
    }

    public static synchronized boolean deleteFile(oh ohVar) {
        synchronized (IronSourceStorageUtils.class) {
            if (ohVar.exists()) {
                return ohVar.delete();
            }
            return false;
        }
    }

    public static void deleteFilesDirectories(Context context) {
        of f10 = nm.S().f();
        a(f10.u(context));
        a(f10.x(context));
    }

    public static synchronized boolean deleteFolder(String str) {
        boolean z10;
        synchronized (IronSourceStorageUtils.class) {
            File file = new File(str);
            if (deleteFolderContentRecursive(file)) {
                if (file.delete()) {
                    z10 = true;
                }
            }
            z10 = false;
        }
        return z10;
    }

    public static boolean deleteFolderContentRecursive(File file) {
        File[] listFiles = file.listFiles();
        boolean z10 = true;
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    z10 &= deleteFolderContentRecursive(file2);
                }
                if (!file2.delete()) {
                    z10 = false;
                }
            }
        }
        return z10;
    }

    public static void ensurePathSafety(File file, String str) {
        st stVar = f27560b;
        if (stVar != null && stVar.e()) {
            return;
        }
        String canonicalPath = new File(str).getCanonicalPath();
        String canonicalPath2 = file.getCanonicalPath();
        if (canonicalPath2.startsWith(canonicalPath)) {
            return;
        }
        throw new Exception(b9.c.f23546u + canonicalPath2);
    }

    public static String getCachedFilesMap(String str, String str2) {
        JSONObject buildFilesMap = buildFilesMap(str, str2);
        try {
            buildFilesMap.put("path", str2);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return buildFilesMap.toString();
    }

    public static String getDiskCacheDirPath(Context context) {
        File b10;
        if (a() && SDKUtils.isExternalStorageAvailable() && (b10 = b(context)) != null && b10.canWrite()) {
            f27561c = true;
            return b10.getPath();
        }
        return c(context).getPath();
    }

    public static ArrayList<oh> getFilesInFolderRecursive(oh ohVar) {
        if (ohVar != null && ohVar.isDirectory()) {
            ArrayList<oh> arrayList = new ArrayList<>();
            File[] listFiles = ohVar.listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    oh ohVar2 = new oh(file.getPath());
                    if (ohVar2.isDirectory()) {
                        arrayList.addAll(getFilesInFolderRecursive(ohVar2));
                    }
                    if (ohVar2.isFile()) {
                        arrayList.add(ohVar2);
                    }
                }
            }
            return arrayList;
        }
        return new ArrayList<>();
    }

    public static String getNetworkStorageDir(Context context) {
        File b10 = b(new File(getDiskCacheDirPath(context)));
        if (!b10.exists()) {
            b10.mkdir();
        }
        return b10.getPath();
    }

    public static long getTotalSizeOfDir(oh ohVar) {
        long totalSizeOfDir;
        long j10 = 0;
        if (ohVar != null && ohVar.isDirectory()) {
            File[] listFiles = ohVar.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file : listFiles) {
                oh ohVar2 = new oh(file.getPath());
                if (ohVar2.isFile()) {
                    totalSizeOfDir = ohVar2.length();
                } else if (ohVar2.isDirectory()) {
                    totalSizeOfDir = getTotalSizeOfDir(ohVar2);
                }
                j10 += totalSizeOfDir;
            }
        }
        return j10;
    }

    public static void initializeCacheDirectory(Context context, st stVar) {
        f27560b = stVar;
        a(context);
    }

    public static boolean isPathExist(String str, String str2) {
        return new File(str, str2).exists();
    }

    public static boolean isUxt() {
        return f27561c;
    }

    public static String makeDir(String str) {
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return file.getPath();
    }

    public static String readFile(oh ohVar) {
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(ohVar));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb2.append(readLine);
                sb2.append('\n');
            } else {
                bufferedReader.close();
                return sb2.toString();
            }
        }
    }

    public static boolean renameFile(String str, String str2) {
        return new File(str).renameTo(new File(str2));
    }

    public static int saveFile(byte[] bArr, String str) {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            byte[] bArr2 = new byte[102400];
            int i10 = 0;
            while (true) {
                int read = byteArrayInputStream.read(bArr2);
                if (read != -1) {
                    fileOutputStream.write(bArr2, 0, read);
                    i10 += read;
                } else {
                    return i10;
                }
            }
        } finally {
            fileOutputStream.close();
            byteArrayInputStream.close();
        }
    }

    private static void a(File file) {
        if (file != null) {
            deleteFolder(b(file).getPath());
        }
    }

    private static File b(File file) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append(f27559a);
        sb2.append(str);
        return new File(sb2.toString());
    }

    private static Object c(File file) {
        File[] listFiles;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        if (file.isFile()) {
            jSONArray.put(file.getName());
            return jSONArray;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                jSONObject.put(file2.getName(), c(file2));
            } else {
                jSONArray.put(file2.getName());
                jSONObject.put("files", jSONArray);
            }
        }
        return jSONObject;
    }

    private static boolean a() {
        st stVar;
        return Build.VERSION.SDK_INT > 29 && (stVar = f27560b) != null && stVar.a();
    }
}
