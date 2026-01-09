package com.bytedance.sdk.component.QlQ.zJ;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.QlQ.BOt;
import com.bytedance.sdk.component.QlQ.kj;
import com.bytedance.sdk.component.QlQ.vv;
import com.bytedance.sdk.component.QlQ.yN;
import com.bytedance.sdk.component.QlQ.zJ.zJ;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
/* loaded from: classes.dex */
public class tU implements kj {
    private volatile KN Ry;

    private tU() {
    }

    public static kj Ry(Context context, yN yNVar) {
        tU tUVar = new tU();
        tUVar.tU(context, yNVar);
        return tUVar;
    }

    private void tU(Context context, yN yNVar) {
        if (this.Ry != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (yNVar == null) {
            yNVar = QlQ.Ry(context);
        }
        this.Ry = new KN(context, yNVar);
    }

    @Override // com.bytedance.sdk.component.QlQ.kj
    public BOt Ry(String str) {
        return new zJ.tU(this.Ry).zJ(str);
    }

    @Override // com.bytedance.sdk.component.QlQ.kj
    public InputStream Ry(String str, String str2) {
        if (this.Ry != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = com.bytedance.sdk.component.QlQ.zJ.zJ.zJ.Ry(str);
            }
            Collection<vv> tU = this.Ry.tU();
            if (tU != null) {
                for (vv vvVar : tU) {
                    byte[] Ry = vvVar.Ry(str2);
                    if (Ry != null) {
                        return new ByteArrayInputStream(Ry);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.QlQ.zJ> zJ = this.Ry.zJ();
            if (zJ != null) {
                for (com.bytedance.sdk.component.QlQ.zJ zJVar : zJ) {
                    InputStream Ry2 = zJVar.Ry(str2);
                    if (Ry2 != null) {
                        return Ry2;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.QlQ.kj
    public boolean Ry(String str, String str2, String str3) {
        if (this.Ry == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = com.bytedance.sdk.component.QlQ.zJ.zJ.zJ.Ry(str);
        }
        com.bytedance.sdk.component.QlQ.zJ Ry = this.Ry.Ry(str3);
        if (Ry != null) {
            return Ry.tU(str2);
        }
        return false;
    }
}
