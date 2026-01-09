package com.bytedance.sdk.openadsdk.core.yN.zJ;

import com.bytedance.sdk.component.utils.KN;
import java.io.File;
import java.util.List;
/* loaded from: classes.dex */
public class zJ extends com.bytedance.sdk.openadsdk.tU.tU {
    public zJ(int i10, int i11) {
        super(i10, i11);
    }

    @Override // com.bytedance.sdk.openadsdk.tU.tU, com.bytedance.sdk.openadsdk.tU.Ry
    protected void Ry(List<File> list) {
        int size = list.size();
        if (!Ry(0L, size)) {
            for (File file : list) {
                KN.zJ(file);
                size--;
                if (Ry(file, 0L, size)) {
                    return;
                }
            }
        }
    }

    public zJ(int i10, int i11, boolean z10) {
        super(i10, i11);
        this.Ry = z10;
    }
}
