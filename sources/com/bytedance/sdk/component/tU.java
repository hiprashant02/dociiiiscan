package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class tU {
    private static ArrayMap<File, tU> AC = null;
    private static boolean Ry = false;
    private static ArrayMap<String, File> jOT;
    private static Ry yN;
    private final File BOt;
    private long ISU;
    private int KN;
    private Properties LbE;
    private final File QM;
    private volatile boolean QlQ;
    private long jC;
    private final Object tU;
    private final Object zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        ExecutorService getExecutorService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bytedance.sdk.component.tU$tU  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0211tU {
        volatile boolean LbE;
        boolean QlQ;
        final long Ry;
        final Properties tU;
        final CountDownLatch zJ;

        void Ry(boolean z10, boolean z11) {
            this.QlQ = z10;
            this.LbE = z11;
            this.zJ.countDown();
        }

        private C0211tU(long j10, Properties properties) {
            this.zJ = new CountDownLatch(1);
            this.LbE = false;
            this.QlQ = false;
            this.Ry = j10;
            this.tU = properties;
        }
    }

    private tU(File file) {
        Object obj = new Object();
        this.tU = obj;
        this.zJ = new Object();
        this.LbE = new Properties();
        this.QlQ = false;
        this.KN = 0;
        this.QM = file;
        this.BOt = Ry(file);
        synchronized (obj) {
            this.QlQ = false;
        }
        Ry ry = yN;
        if (ry != null && ry.getExecutorService() != null) {
            yN.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.tU.2
                @Override // java.lang.Runnable
                public void run() {
                    tU.this.Ry();
                }
            });
        } else {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.tU.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    tU.this.Ry();
                }
            }.start();
        }
    }

    static /* synthetic */ long KN(tU tUVar) {
        long j10 = tUVar.ISU;
        tUVar.ISU = 1 + j10;
        return j10;
    }

    static /* synthetic */ int QM(tU tUVar) {
        int i10 = tUVar.KN;
        tUVar.KN = i10 - 1;
        return i10;
    }

    static /* synthetic */ int QlQ(tU tUVar) {
        int i10 = tUVar.KN;
        tUVar.KN = i10 + 1;
        return i10;
    }

    private void LbE() {
        while (!this.QlQ) {
            try {
                this.tU.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public zJ tU() {
        return new zJ();
    }

    /* loaded from: classes.dex */
    public class zJ implements SharedPreferences.Editor {
        private final Object tU = new Object();
        private final Map<String, Object> zJ = new HashMap();
        private boolean LbE = false;

        public zJ() {
        }

        private C0211tU tU() {
            Properties properties;
            long j10;
            Object obj;
            boolean z10;
            synchronized (tU.this.tU) {
                if (tU.this.KN > 0) {
                    Properties properties2 = new Properties();
                    properties2.putAll(tU.this.LbE);
                    tU.this.LbE = properties2;
                }
                properties = tU.this.LbE;
                tU.QlQ(tU.this);
                synchronized (this.tU) {
                    boolean z11 = false;
                    if (this.LbE) {
                        if (!properties.isEmpty()) {
                            properties.clear();
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.LbE = false;
                        z11 = z10;
                    }
                    for (Map.Entry<String, Object> entry : this.zJ.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != this && value != null) {
                            if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                properties.put(key, String.valueOf(value));
                                z11 = true;
                            }
                        }
                        if (properties.containsKey(key)) {
                            properties.remove(key);
                            z11 = true;
                        }
                    }
                    this.zJ.clear();
                    if (z11) {
                        tU.KN(tU.this);
                    }
                    j10 = tU.this.ISU;
                }
            }
            return new C0211tU(j10, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ putStringSet(String str, Set<String> set) {
            synchronized (this.tU) {
                this.zJ.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            tU.this.Ry(tU(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long j10;
            if (tU.Ry) {
                j10 = System.currentTimeMillis();
            } else {
                j10 = 0;
            }
            C0211tU tU = tU();
            tU.this.Ry(tU, true);
            try {
                tU.zJ.await();
                if (tU.Ry) {
                    Log.d("TTPropHelper", tU.this.QM.getName() + ":" + tU.Ry + " committed after " + (System.currentTimeMillis() - j10) + " ms");
                }
                return tU.LbE;
            } catch (InterruptedException unused) {
                if (tU.Ry) {
                    Log.d("TTPropHelper", tU.this.QM.getName() + ":" + tU.Ry + " committed after " + (System.currentTimeMillis() - j10) + " ms");
                    return false;
                }
                return false;
            } catch (Throwable th2) {
                if (tU.Ry) {
                    Log.d("TTPropHelper", tU.this.QM.getName() + ":" + tU.Ry + " committed after " + (System.currentTimeMillis() - j10) + " ms");
                }
                throw th2;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ putInt(String str, int i10) {
            synchronized (this.tU) {
                this.zJ.put(str, Integer.valueOf(i10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ putLong(String str, long j10) {
            synchronized (this.tU) {
                this.zJ.put(str, Long.valueOf(j10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ putFloat(String str, float f10) {
            synchronized (this.tU) {
                this.zJ.put(str, Float.valueOf(f10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ putString(String str, String str2) {
            synchronized (this.tU) {
                this.zJ.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ putBoolean(String str, boolean z10) {
            synchronized (this.tU) {
                this.zJ.put(str, Boolean.valueOf(z10));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ remove(String str) {
            synchronized (this.tU) {
                this.zJ.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: Ry */
        public zJ clear() {
            synchronized (this.tU) {
                this.LbE = true;
            }
            return this;
        }
    }

    public static void Ry(Ry ry) {
        yN = ry;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:56:0x00ee
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    /* JADX INFO: Access modifiers changed from: private */
    public void tU(com.bytedance.sdk.component.tU.C0211tU r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.tU.tU(com.bytedance.sdk.component.tU$tU, boolean):void");
    }

    public static tU Ry(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (tU.class) {
            if (jOT == null) {
                jOT = new ArrayMap<>();
            }
            File file = jOT.get(str);
            if (file == null) {
                file = new File(context.getFilesDir(), str);
                jOT.put(str, file);
            }
            if (AC == null) {
                AC = new ArrayMap<>();
            }
            tU tUVar = AC.get(file);
            if (tUVar == null) {
                tU tUVar2 = new tU(file);
                AC.put(file, tUVar2);
                return tUVar2;
            }
            return tUVar;
        }
    }

    static File Ry(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ad -> B:69:0x00b6). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry() {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.tU.Ry():void");
    }

    public String Ry(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.tU) {
            LbE();
            property = this.LbE.getProperty(str, str2);
        }
        return property;
    }

    public int Ry(String str, int i10) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return i10;
        }
        synchronized (this.tU) {
            try {
                try {
                    LbE();
                    parseInt = Integer.parseInt(this.LbE.getProperty(str, String.valueOf(i10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return i10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return parseInt;
    }

    public long Ry(String str, long j10) {
        long parseLong;
        if (TextUtils.isEmpty(str)) {
            return j10;
        }
        synchronized (this.tU) {
            try {
                try {
                    LbE();
                    parseLong = Long.parseLong(this.LbE.getProperty(str, String.valueOf(j10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return j10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return parseLong;
    }

    public float Ry(String str, float f10) {
        float parseFloat;
        if (TextUtils.isEmpty(str)) {
            return f10;
        }
        synchronized (this.tU) {
            try {
                try {
                    LbE();
                    parseFloat = Float.parseFloat(this.LbE.getProperty(str, String.valueOf(f10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return f10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return parseFloat;
    }

    public boolean Ry(String str, boolean z10) {
        boolean parseBoolean;
        if (TextUtils.isEmpty(str)) {
            return z10;
        }
        synchronized (this.tU) {
            try {
                try {
                    LbE();
                    parseBoolean = Boolean.parseBoolean(this.LbE.getProperty(str, String.valueOf(z10)));
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return z10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return parseBoolean;
    }

    public boolean Ry(String str) {
        boolean containsKey;
        synchronized (this.tU) {
            try {
                try {
                    LbE();
                    containsKey = this.LbE.containsKey(str);
                } catch (NumberFormatException e10) {
                    Log.e("TTPropHelper", e10.getMessage());
                    return false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return containsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final C0211tU c0211tU, final boolean z10) {
        boolean z11;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.tU.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (tU.this.zJ) {
                    try {
                        tU.this.tU(c0211tU, z10);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (tU.this.tU) {
                    tU.QM(tU.this);
                }
            }
        };
        if (z10) {
            synchronized (this.tU) {
                z11 = this.KN == 1;
            }
            if (z11) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.zJ.Ry(runnable, true ^ z10);
    }
}
