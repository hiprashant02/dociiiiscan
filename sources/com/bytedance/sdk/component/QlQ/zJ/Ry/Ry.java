package com.bytedance.sdk.component.QlQ.zJ.Ry;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
/* loaded from: classes.dex */
public class Ry implements com.bytedance.sdk.component.QlQ.tU, Cloneable {
    private static volatile com.bytedance.sdk.component.QlQ.tU KN;
    private boolean LbE;
    private File QlQ;
    private long Ry;
    private int tU;
    private boolean zJ;

    public Ry(int i10, long j10, File file) {
        this(i10, j10, i10 != 0, j10 != 0, file);
    }

    public static com.bytedance.sdk.component.QlQ.tU ISU() {
        return KN;
    }

    private static long jC() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    @Override // com.bytedance.sdk.component.QlQ.tU
    public boolean KN() {
        return true;
    }

    @Override // com.bytedance.sdk.component.QlQ.tU
    public boolean LbE() {
        return this.LbE;
    }

    @Override // com.bytedance.sdk.component.QlQ.tU
    public File QlQ() {
        return this.QlQ;
    }

    @Override // com.bytedance.sdk.component.QlQ.tU
    public long Ry() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.QlQ.tU
    public int tU() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.QlQ.tU
    public boolean zJ() {
        return this.zJ;
    }

    public Ry(int i10, long j10, boolean z10, boolean z11, File file) {
        this.Ry = j10;
        this.tU = i10;
        this.zJ = z10;
        this.LbE = z11;
        this.QlQ = file;
    }

    public static void Ry(Context context, com.bytedance.sdk.component.QlQ.tU tUVar) {
        if (tUVar != null) {
            KN = tUVar;
        } else {
            KN = Ry(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.QlQ.tU Ry(File file) {
        int min;
        long min2;
        file.mkdirs();
        if (KN == null) {
            min = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            min2 = Math.min(jC() / 16, 41943040L);
        } else {
            min = Math.min(KN.tU() / 2, 31457280);
            min2 = Math.min(KN.Ry() / 2, 41943040L);
        }
        return new Ry(Math.max(min, 26214400), Math.max(min2, 20971520L), file);
    }
}
