package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.utils.kj;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.utils.qi;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class tU extends com.bytedance.sdk.component.jC.jC {
    private final List<? extends com.bytedance.sdk.component.jC.jC> Ry;

    public tU(String str, List<? extends com.bytedance.sdk.component.jC.jC> list) {
        super(str);
        this.Ry = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<? extends com.bytedance.sdk.component.jC.jC> list;
        if (kj.zJ(FtF.Ry()) != 0 && (list = this.Ry) != null) {
            Iterator<? extends com.bytedance.sdk.component.jC.jC> it2 = list.iterator();
            while (it2.hasNext()) {
                qi.Ry(it2.next(), 1);
                it2.remove();
            }
        }
        try {
            com.bytedance.sdk.component.utils.ISU.Ry().removeCallbacks(this);
        } catch (Exception unused) {
        }
    }
}
