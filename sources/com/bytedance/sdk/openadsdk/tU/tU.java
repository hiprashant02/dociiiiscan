package com.bytedance.sdk.openadsdk.tU;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes.dex */
public class tU extends Ry {
    private volatile boolean LbE;
    private int tU;
    private int zJ;

    public tU(int i10, int i11) {
        this.tU = 15;
        this.zJ = 3;
        if (i10 > 0) {
            this.tU = i10;
            this.zJ = i11;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    private void LbE(List<File> list) {
        long tU;
        int size;
        boolean Ry;
        if (list != null) {
            try {
                if (list.size() == 0 || (Ry = Ry((tU = tU(list)), (size = list.size())))) {
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !Ry) {
                        ((Long) entry.getKey()).longValue();
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            tU -= length;
                        }
                        if (Ry(file2, tU, size)) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void zJ(List<File> list) {
        long tU = tU(list);
        int size = list.size();
        if (!Ry(tU, size)) {
            for (File file : list) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    tU -= length;
                }
                if (Ry(file, tU, size)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.tU.Ry
    public boolean Ry(long j10, int i10) {
        return i10 <= this.tU;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.tU.Ry
    public boolean Ry(File file, long j10, int i10) {
        return i10 <= this.zJ;
    }

    @Override // com.bytedance.sdk.openadsdk.tU.Ry
    protected void Ry(List<File> list) {
        if (this.LbE) {
            LbE(list);
            this.LbE = false;
            return;
        }
        zJ(list);
    }

    public tU(int i10, int i11, boolean z10) {
        this.tU = 15;
        this.zJ = 3;
        if (i10 > 0) {
            this.tU = i10;
            this.zJ = i11;
            this.LbE = z10;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
