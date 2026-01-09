package com.bytedance.sdk.openadsdk.core.settings;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.QlQ;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class kj implements QlQ {
    private Ry BOt;
    private final String ISU;
    private final ConcurrentHashMap<String, Object> zJ = new ConcurrentHashMap<>();
    private final Object LbE = new Object();
    private final Object QlQ = new Object();
    private final CountDownLatch KN = new CountDownLatch(1);
    private Properties jC = new Properties();
    private volatile boolean QM = false;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();

        void tU();
    }

    public kj(String str, Ry ry) {
        this.ISU = str;
        this.BOt = ry;
        qi.Ry(new com.bytedance.sdk.component.jC.jC("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.kj.1
            @Override // java.lang.Runnable
            public void run() {
                kj.this.Ry(false);
            }
        });
    }

    private File KN() {
        return new File(FtF.Ry().getFilesDir(), this.ISU);
    }

    private void QlQ() {
        int i10;
        if (!this.QM) {
            try {
                SystemClock.elapsedRealtime();
                if (qi.QlQ()) {
                    i10 = 4;
                } else {
                    i10 = 8;
                }
                this.KN.await(i10, TimeUnit.SECONDS);
            } catch (InterruptedException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("SdkSettings.Prop", "awaitLoadedLocked: ", e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void LbE() {
        Ry ry = this.BOt;
        if (ry != null) {
            ry.tU();
        }
    }

    public void zJ() {
        File KN = KN();
        if (KN.exists()) {
            KN.delete();
        }
    }

    public String Ry(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        QlQ();
        return this.jC.getProperty(str, str2);
    }

    public boolean tU() {
        return this.QM;
    }

    public int Ry(String str, int i10) {
        if (str != null && !str.isEmpty()) {
            QlQ();
            try {
                return Integer.parseInt(this.jC.getProperty(str, String.valueOf(i10)));
            } catch (NumberFormatException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("SdkSettings.Prop", "", e10);
            }
        }
        return i10;
    }

    public long Ry(String str, long j10) {
        if (str != null && !str.isEmpty()) {
            QlQ();
            try {
                return Long.parseLong(this.jC.getProperty(str, String.valueOf(j10)));
            } catch (NumberFormatException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("SdkSettings.Prop", "", e10);
            }
        }
        return j10;
    }

    public float Ry(String str, float f10) {
        if (str != null && !str.isEmpty()) {
            QlQ();
            try {
                return Float.parseFloat(this.jC.getProperty(str, String.valueOf(f10)));
            } catch (NumberFormatException e10) {
                com.bytedance.sdk.component.utils.AC.Ry("SdkSettings.Prop", "", e10);
            }
        }
        return f10;
    }

    /* loaded from: classes.dex */
    public class tU implements QlQ.Ry {
        private final Map<String, Object> tU = new HashMap();
        private final Object zJ = new Object();

        public tU() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.Ry
        public void Ry() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.zJ) {
                properties.putAll(kj.this.jC);
                boolean z10 = false;
                for (Map.Entry<String, Object> entry : this.tU.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != this && value != null) {
                        if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(value)) {
                            properties.put(key, String.valueOf(value));
                            z10 = true;
                        }
                    }
                    if (properties.containsKey(key)) {
                        properties.remove(key);
                        z10 = true;
                    }
                }
                this.tU.clear();
                if (z10) {
                    kj.this.Ry(properties);
                    kj.this.jC = properties;
                    kj.this.zJ.clear();
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.Ry
        public QlQ.Ry Ry(String str, String str2) {
            synchronized (this.zJ) {
                this.tU.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.Ry
        public QlQ.Ry Ry(String str, int i10) {
            synchronized (this.zJ) {
                this.tU.put(str, Integer.valueOf(i10));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.Ry
        public QlQ.Ry Ry(String str, long j10) {
            synchronized (this.zJ) {
                this.tU.put(str, Long.valueOf(j10));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.Ry
        public QlQ.Ry Ry(String str) {
            synchronized (this.zJ) {
                this.tU.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.Ry
        public QlQ.Ry Ry(String str, float f10) {
            synchronized (this.zJ) {
                this.tU.put(str, Float.valueOf(f10));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ.Ry
        public QlQ.Ry Ry(String str, boolean z10) {
            synchronized (this.zJ) {
                this.tU.put(str, Boolean.valueOf(z10));
            }
            return this;
        }
    }

    public boolean Ry(String str, boolean z10) {
        if (str != null && !str.isEmpty()) {
            QlQ();
            try {
                return Boolean.parseBoolean(this.jC.getProperty(str, String.valueOf(z10)));
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("SdkSettings.Prop", "", e10);
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00f8 A[Catch: all -> 0x0108, TryCatch #5 {, blocks: (B:4:0x0003, B:7:0x0009, B:9:0x000b, B:11:0x0016, B:17:0x0042, B:18:0x0047, B:60:0x00f4, B:62:0x00f8, B:64:0x00fc, B:65:0x00ff, B:66:0x0106, B:26:0x005b, B:27:0x005e, B:36:0x0071, B:37:0x0074, B:42:0x0082, B:44:0x008c, B:46:0x0096, B:48:0x00ab, B:49:0x00bb, B:51:0x00c1, B:53:0x00d3, B:56:0x00db, B:58:0x00e6, B:59:0x00e9, B:24:0x0052, B:31:0x0063), top: B:79:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(boolean r9) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.kj.Ry(boolean):void");
    }

    public QlQ.Ry Ry() {
        return new tU();
    }

    public <T> T Ry(String str, T t10, QlQ.tU<T> tUVar) {
        T tU2;
        if (str != null && !str.isEmpty()) {
            if (this.zJ.containsKey(str)) {
                try {
                    return (T) this.zJ.get(str);
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("SdkSettings.Prop", "", e10);
                    return t10;
                }
            }
            QlQ();
            String property = this.jC.getProperty(str, null);
            if (property != null && tUVar != null && (tU2 = tUVar.tU(property)) != null) {
                this.zJ.put(str, tU2);
                return tU2;
            }
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(Properties properties) {
        FileOutputStream fileOutputStream;
        synchronized (this.QlQ) {
            File KN = KN();
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(KN);
                } catch (Exception e10) {
                    e = e10;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                properties.store(fileOutputStream, (String) null);
                KN.getAbsolutePath();
                com.bytedance.sdk.openadsdk.utils.jOT.Ry(fileOutputStream);
            } catch (Exception e11) {
                e = e11;
                fileOutputStream2 = fileOutputStream;
                com.bytedance.sdk.component.utils.AC.Ry("SdkSettings.Prop", "saveToLocal: ", e);
                if (fileOutputStream2 != null) {
                    com.bytedance.sdk.openadsdk.utils.jOT.Ry(fileOutputStream2);
                }
                pjf.JjF();
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    com.bytedance.sdk.openadsdk.utils.jOT.Ry(fileOutputStream2);
                }
                throw th;
            }
        }
        pjf.JjF();
    }
}
