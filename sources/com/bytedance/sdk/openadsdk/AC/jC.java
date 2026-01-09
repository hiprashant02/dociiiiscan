package com.bytedance.sdk.openadsdk.AC;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
/* loaded from: classes.dex */
public class jC {
    private final AudioManager Ry;
    private int tU = -1;
    private boolean zJ = false;

    public jC(Context context) {
        this.Ry = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public int Ry() {
        return this.tU;
    }

    public boolean tU() {
        if (!this.zJ) {
            return false;
        }
        this.zJ = false;
        return true;
    }

    public void Ry(int i10) {
        this.tU = i10;
    }

    public void Ry(boolean z10) {
        Ry(z10, false);
    }

    public void Ry(boolean z10, boolean z11) {
        if (this.Ry == null) {
            return;
        }
        int i10 = 0;
        if (z10) {
            int ISU = DeviceUtils.ISU();
            if (ISU != 0) {
                this.tU = ISU;
            } else if (!z11) {
                return;
            }
            Ry(3, 0, 0);
            this.zJ = true;
            return;
        }
        int i11 = this.tU;
        if (i11 == 0) {
            i11 = DeviceUtils.QM() / 15;
        } else {
            if (i11 == -1) {
                if (!z11) {
                    return;
                }
                i11 = DeviceUtils.QM() / 15;
            }
            this.tU = -1;
            Ry(3, i11, i10);
            this.zJ = true;
        }
        i10 = 1;
        this.tU = -1;
        Ry(3, i11, i10);
        this.zJ = true;
    }

    private void Ry(int i10, int i11, int i12) {
        try {
            this.Ry.setStreamVolume(i10, i11, i12);
        } catch (Throwable unused) {
        }
    }
}
