package com.bytedance.adsdk.tU;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.tU.QlQ.pIU;
import com.bytedance.component.sdk.annotation.RawRes;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
/* loaded from: classes.dex */
public class jC {
    private static final Map<String, yN<ISU>> Ry = new HashMap();
    private static final Set<Object> tU = new HashSet();
    private static final byte[] zJ = {80, 75, 3, 4};

    public static yN<ISU> tU(Context context, String str) {
        return tU(context, str, "asset_".concat(String.valueOf(str)));
    }

    @WorkerThread
    public static AC<ISU> zJ(Context context, String str) {
        return zJ(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static yN<ISU> Ry(Context context, String str) {
        return Ry(context, str, "url_".concat(String.valueOf(str)));
    }

    public static yN<ISU> tU(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return Ry(str2, new Callable<AC<ISU>>() { // from class: com.bytedance.adsdk.tU.jC.4
            @Override // java.util.concurrent.Callable
            /* renamed from: Ry */
            public AC<ISU> call() {
                return jC.zJ(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    public static AC<ISU> zJ(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return tU(context.getAssets().open(str), str2);
            }
            return Ry(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e10) {
            return new AC<>(e10);
        }
    }

    public static yN<ISU> Ry(final Context context, final String str, final String str2) {
        return Ry(str2, new Callable<AC<ISU>>() { // from class: com.bytedance.adsdk.tU.jC.1
            @Override // java.util.concurrent.Callable
            /* renamed from: Ry */
            public AC<ISU> call() {
                AC<ISU> Ry2 = QlQ.Ry(context).Ry(context, str, str2);
                if (str2 != null && Ry2.Ry() != null) {
                    com.bytedance.adsdk.tU.zJ.QlQ.Ry().Ry(str2, Ry2.Ry());
                }
                return Ry2;
            }
        });
    }

    public static yN<ISU> Ry(Context context, @RawRes int i10) {
        return Ry(context, i10, zJ(context, i10));
    }

    @WorkerThread
    public static AC<ISU> tU(Context context, @RawRes int i10) {
        return tU(context, i10, zJ(context, i10));
    }

    public static yN<ISU> Ry(Context context, @RawRes final int i10, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return Ry(str, new Callable<AC<ISU>>() { // from class: com.bytedance.adsdk.tU.jC.5
            @Override // java.util.concurrent.Callable
            /* renamed from: Ry */
            public AC<ISU> call() {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return jC.tU(context2, i10, str);
            }
        });
    }

    @WorkerThread
    public static AC<ISU> tU(Context context, @RawRes int i10, String str) {
        try {
            return tU(context.getResources().openRawResource(i10), zJ(context, i10));
        } catch (Resources.NotFoundException e10) {
            return new AC<>(e10);
        }
    }

    private static String zJ(Context context, @RawRes int i10) {
        StringBuilder sb2 = new StringBuilder("rawRes");
        sb2.append(Ry(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    @WorkerThread
    public static AC<ISU> tU(InputStream inputStream, String str) {
        return Ry(inputStream, str, true);
    }

    private static boolean Ry(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    @WorkerThread
    private static AC<ISU> tU(Context context, ZipInputStream zipInputStream, String str) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            ISU isu = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    isu = Ry(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).Ry();
                } else {
                    if (!name.endsWith(".png") && !name.endsWith(".webp") && !name.endsWith(".jpg") && !name.endsWith(".jpeg")) {
                        if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                            zipInputStream.closeEntry();
                        }
                        if (name.contains("../")) {
                            zipInputStream.closeEntry();
                            nextEntry = zipInputStream.getNextEntry();
                        } else {
                            String[] split = name.split("/");
                            String str2 = split[split.length - 1];
                            String str3 = str2.split("\\.")[0];
                            File file = new File(context.getCacheDir(), str2);
                            new FileOutputStream(file);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int read = zipInputStream.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                }
                                fileOutputStream.flush();
                                fileOutputStream.close();
                            } catch (Throwable unused) {
                            }
                            Typeface createFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                file.getAbsolutePath();
                            }
                            hashMap2.put(str3, createFromFile);
                        }
                    }
                    if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] split2 = name.split("/");
                        hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (isu == null) {
                return new AC<>(new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                BOt Ry2 = Ry(isu, (String) entry.getKey());
                if (Ry2 != null) {
                    Ry2.Ry(com.bytedance.adsdk.tU.KN.KN.Ry((Bitmap) entry.getValue(), Ry2.Ry(), Ry2.tU()));
                }
            }
            for (Map.Entry entry2 : hashMap2.entrySet()) {
                boolean z10 = false;
                for (com.bytedance.adsdk.tU.zJ.zJ zJVar : isu.kj().values()) {
                    if (zJVar.Ry().equals(entry2.getKey())) {
                        zJVar.Ry((Typeface) entry2.getValue());
                        z10 = true;
                    }
                }
                if (!z10) {
                    String str4 = (String) entry2.getKey();
                }
            }
            if (hashMap.isEmpty()) {
                for (Map.Entry<String, BOt> entry3 : isu.pjf().entrySet()) {
                    BOt value = entry3.getValue();
                    if (value == null) {
                        return null;
                    }
                    String QM = value.QM();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (QM.startsWith("data:") && QM.indexOf("base64,") > 0) {
                        try {
                            byte[] decode = Base64.decode(QM.substring(QM.indexOf(44) + 1), 0);
                            value.Ry(BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
                        } catch (IllegalArgumentException unused2) {
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, BOt> entry4 : isu.pjf().entrySet()) {
                if (entry4.getValue().jOT() == null) {
                    return new AC<>(new IllegalStateException("There is no image for " + entry4.getValue().QM()));
                }
            }
            if (str != null) {
                com.bytedance.adsdk.tU.zJ.QlQ.Ry().Ry(str, isu);
            }
            return new AC<>(isu);
        } catch (IOException e10) {
            return new AC<>(e10);
        }
    }

    public static yN<ISU> Ry(final InputStream inputStream, final String str) {
        return Ry(str, new Callable<AC<ISU>>() { // from class: com.bytedance.adsdk.tU.jC.6
            @Override // java.util.concurrent.Callable
            /* renamed from: Ry */
            public AC<ISU> call() {
                return jC.tU(inputStream, str);
            }
        });
    }

    @WorkerThread
    private static AC<ISU> Ry(InputStream inputStream, String str, boolean z10) {
        try {
            return Ry(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z10) {
                com.bytedance.adsdk.tU.KN.KN.Ry(inputStream);
            }
        }
    }

    @WorkerThread
    public static AC<ISU> Ry(JsonReader jsonReader, String str) {
        return Ry(jsonReader, str, true);
    }

    private static AC<ISU> Ry(JsonReader jsonReader, String str, boolean z10) {
        try {
            try {
                ISU Ry2 = pIU.Ry(jsonReader);
                com.bytedance.adsdk.tU.zJ.QlQ.Ry().Ry(str, Ry2);
                AC<ISU> ac2 = new AC<>(Ry2);
                if (z10) {
                    Ry(jsonReader);
                }
                return ac2;
            } catch (Exception e10) {
                AC<ISU> ac3 = new AC<>(e10);
                if (z10) {
                    Ry(jsonReader);
                }
                return ac3;
            }
        } catch (Throwable th2) {
            if (z10) {
                Ry(jsonReader);
            }
            throw th2;
        }
    }

    public static void Ry(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    @WorkerThread
    public static AC<ISU> Ry(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return tU(context, zipInputStream, str);
        } finally {
            com.bytedance.adsdk.tU.KN.KN.Ry(zipInputStream);
        }
    }

    private static BOt Ry(ISU isu, String str) {
        for (BOt bOt : isu.pjf().values()) {
            if (bOt.QM().equals(str)) {
                return bOt;
            }
        }
        return null;
    }

    private static yN<ISU> Ry(final String str, Callable<AC<ISU>> callable) {
        final ISU Ry2 = str == null ? null : com.bytedance.adsdk.tU.zJ.QlQ.Ry().Ry(str);
        if (Ry2 != null) {
            return new yN<>(new Callable<AC<ISU>>() { // from class: com.bytedance.adsdk.tU.jC.7
                @Override // java.util.concurrent.Callable
                /* renamed from: Ry */
                public AC<ISU> call() {
                    return new AC<>(ISU.this);
                }
            });
        }
        if (str != null) {
            Map<String, yN<ISU>> map = Ry;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        yN<ISU> yNVar = new yN<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            yNVar.Ry(new jOT<ISU>() { // from class: com.bytedance.adsdk.tU.jC.2
                @Override // com.bytedance.adsdk.tU.jOT
                public void Ry(ISU isu) {
                    jC.Ry.remove(str);
                    atomicBoolean.set(true);
                    if (jC.Ry.size() == 0) {
                        jC.tU(true);
                    }
                }
            });
            yNVar.zJ(new jOT<Throwable>() { // from class: com.bytedance.adsdk.tU.jC.3
                @Override // com.bytedance.adsdk.tU.jOT
                public void Ry(Throwable th2) {
                    jC.Ry.remove(str);
                    atomicBoolean.set(true);
                    if (jC.Ry.size() == 0) {
                        jC.tU(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, yN<ISU>> map2 = Ry;
                map2.put(str, yNVar);
                if (map2.size() == 1) {
                    tU(false);
                }
            }
        }
        return yNVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tU(boolean z10) {
        ArrayList arrayList = new ArrayList(tU);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList.get(i10);
        }
    }
}
