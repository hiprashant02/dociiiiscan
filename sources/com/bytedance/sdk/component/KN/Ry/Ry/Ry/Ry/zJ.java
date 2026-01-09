package com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public abstract class zJ {
    private final Context Ry;
    protected final List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> tU = new ArrayList();
    private boolean zJ = false;
    private final Runnable LbE = new Runnable() { // from class: com.bytedance.sdk.component.KN.Ry.Ry.Ry.Ry.zJ.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (zJ.this) {
                if (zJ.this.tU.isEmpty()) {
                    zJ.this.zJ = false;
                    return;
                }
                ArrayList arrayList = new ArrayList(zJ.this.tU);
                zJ.this.tU.clear();
                zJ.this.zJ = false;
                zJ.this.LbE(arrayList);
            }
        }
    };

    public zJ(Context context) {
        this.Ry = context;
    }

    public void LbE(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        com.bytedance.sdk.component.KN.Ry.Ry.Ry.zJ.Ry(QlQ(), tU(), list);
    }

    public Context QlQ() {
        return this.Ry;
    }

    public abstract String tU();

    /* JADX INFO: Access modifiers changed from: protected */
    public void zJ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                Iterator<com.bytedance.sdk.component.KN.Ry.LbE.Ry> it2 = this.tU.iterator();
                while (it2.hasNext()) {
                    com.bytedance.sdk.component.KN.Ry.LbE.Ry next = it2.next();
                    if (next != null) {
                        String zJ = next.zJ();
                        if (!TextUtils.isEmpty(zJ) && list.contains(zJ)) {
                            it2.remove();
                        }
                    }
                }
            } catch (Throwable th2) {
                tU();
                th2.getMessage();
            }
        }
    }

    private void Ry() {
        if (this.zJ) {
            return;
        }
        com.bytedance.sdk.component.KN.Ry.ISU.Ry.Ry().postDelayed(this.LbE, com.bytedance.sdk.component.KN.Ry.ISU.Ry.tU());
        this.zJ = true;
    }

    public synchronized void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        if (ry.ISU() != null && !TextUtils.isEmpty(ry.zJ())) {
            this.tU.add(ry);
            Ry();
        }
    }
}
