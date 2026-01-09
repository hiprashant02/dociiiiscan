package com.bytedance.sdk.component.adexpress.Ry.tU;

import com.bytedance.sdk.component.utils.AC;
import com.ironsource.cc;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC {
    private static com.bytedance.sdk.component.adexpress.Ry.zJ.Ry Ry;

    public static void LbE() {
        zJ.tU(QlQ.jC(), tU(), "temp_pkg_info.json");
        Ry = null;
    }

    public static void Ry() {
        FileInputStream fileInputStream;
        Throwable th2;
        FileInputStream fileInputStream2 = null;
        try {
            File file = new File(QlQ.jC(), "temp_pkg_info.json");
            Long valueOf = Long.valueOf(file.length());
            if (valueOf.longValue() > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[valueOf.intValue()];
                fileInputStream = new FileInputStream(file);
                try {
                    fileInputStream.read(bArr);
                    com.bytedance.sdk.component.adexpress.Ry.zJ.Ry Ry2 = com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.Ry(new JSONObject(new String(bArr, cc.N)));
                    if (Ry2 != null) {
                        Ry = Ry2;
                        Ry.zJ();
                    }
                    fileInputStream2 = fileInputStream;
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        AC.Ry("Version", "version init error", th2);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th4) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th4;
                    }
                }
            }
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
        }
    }

    public static synchronized com.bytedance.sdk.component.adexpress.Ry.zJ.Ry tU() {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry;
        synchronized (jC.class) {
            ry = Ry;
        }
        return ry;
    }

    public static void zJ() {
        zJ.Ry(QlQ.jC(), tU(), "temp_pkg_info.json");
    }

    public static boolean tU(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry) {
        return zJ.zJ(tU(), ry);
    }

    public static synchronized void Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry) {
        synchronized (jC.class) {
            if (ry != null) {
                if (ry.ISU()) {
                    Ry = ry;
                }
            }
        }
    }

    public static boolean Ry(String str) {
        return zJ.Ry(tU(), str);
    }
}
