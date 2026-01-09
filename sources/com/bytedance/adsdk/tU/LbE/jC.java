package com.bytedance.adsdk.tU.LbE;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.tU.AC;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class jC {
    private final ISU Ry;
    private final KN tU;

    public jC(ISU isu, KN kn2) {
        this.Ry = isu;
        this.tU = kn2;
    }

    @WorkerThread
    private com.bytedance.adsdk.tU.ISU tU(Context context, String str, String str2) {
        ISU isu;
        Pair<zJ, InputStream> Ry;
        AC<com.bytedance.adsdk.tU.ISU> tU;
        if (str2 == null || (isu = this.Ry) == null || (Ry = isu.Ry(str)) == null) {
            return null;
        }
        zJ zJVar = (zJ) Ry.first;
        InputStream inputStream = (InputStream) Ry.second;
        if (zJVar == zJ.ZIP) {
            tU = com.bytedance.adsdk.tU.jC.Ry(context, new ZipInputStream(inputStream), str2);
        } else {
            tU = com.bytedance.adsdk.tU.jC.tU(inputStream, str2);
        }
        if (tU.Ry() != null) {
            return tU.Ry();
        }
        return null;
    }

    @WorkerThread
    private AC<com.bytedance.adsdk.tU.ISU> zJ(Context context, String str, String str2) {
        Closeable closeable = null;
        try {
            try {
                LbE Ry = this.tU.Ry(str);
                if (Ry.Ry()) {
                    AC<com.bytedance.adsdk.tU.ISU> Ry2 = Ry(context, str, Ry.tU(), Ry.zJ(), str2);
                    Ry2.Ry();
                    try {
                        Ry.close();
                    } catch (IOException unused) {
                    }
                    return Ry2;
                }
                AC<com.bytedance.adsdk.tU.ISU> ac2 = new AC<>(new IllegalArgumentException(Ry.LbE()));
                try {
                    Ry.close();
                } catch (IOException unused2) {
                }
                return ac2;
            } catch (Exception e10) {
                AC<com.bytedance.adsdk.tU.ISU> ac3 = new AC<>(e10);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException unused3) {
                    }
                }
                return ac3;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException unused4) {
                }
            }
            throw th2;
        }
    }

    @WorkerThread
    public AC<com.bytedance.adsdk.tU.ISU> Ry(Context context, String str, String str2) {
        com.bytedance.adsdk.tU.ISU tU = tU(context, str, str2);
        if (tU != null) {
            return new AC<>(tU);
        }
        return zJ(context, str, str2);
    }

    private AC<com.bytedance.adsdk.tU.ISU> Ry(Context context, String str, InputStream inputStream, String str2, String str3) {
        AC<com.bytedance.adsdk.tU.ISU> Ry;
        zJ zJVar;
        ISU isu;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            zJVar = zJ.JSON;
            Ry = Ry(str, inputStream, str3);
        } else {
            zJ zJVar2 = zJ.ZIP;
            Ry = Ry(context, str, inputStream, str3);
            zJVar = zJVar2;
        }
        if (str3 != null && Ry.Ry() != null && (isu = this.Ry) != null) {
            isu.Ry(str, zJVar);
        }
        return Ry;
    }

    private AC<com.bytedance.adsdk.tU.ISU> Ry(Context context, String str, InputStream inputStream, String str2) {
        ISU isu;
        if (str2 != null && (isu = this.Ry) != null) {
            return com.bytedance.adsdk.tU.jC.Ry(context, new ZipInputStream(new FileInputStream(isu.Ry(str, inputStream, zJ.ZIP))), str);
        }
        return com.bytedance.adsdk.tU.jC.Ry(context, new ZipInputStream(inputStream), (String) null);
    }

    private AC<com.bytedance.adsdk.tU.ISU> Ry(String str, InputStream inputStream, String str2) {
        ISU isu;
        if (str2 != null && (isu = this.Ry) != null) {
            return com.bytedance.adsdk.tU.jC.tU(new FileInputStream(isu.Ry(str, inputStream, zJ.JSON).getAbsolutePath()), str);
        }
        return com.bytedance.adsdk.tU.jC.tU(inputStream, (String) null);
    }
}
