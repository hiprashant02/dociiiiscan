package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class zJ extends AC {
    public zJ(Context context) {
        super(context);
        this.tU = false;
    }

    @Override // com.bytedance.sdk.openadsdk.common.AC
    public void Ry() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.zJ.1
            @Override // java.lang.Runnable
            public void run() {
                zJ zJVar = zJ.this;
                if (zJVar.Ry != null) {
                    zJVar.setVisibility(0);
                }
            }
        });
    }

    public void Ry(vv vvVar, String str, int i10, String str2, long j10, boolean z10, int i11, long j11) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, i10, str2, SystemClock.elapsedRealtime() - j10, z10, i11, j11);
            super.tU();
        }
    }
}
