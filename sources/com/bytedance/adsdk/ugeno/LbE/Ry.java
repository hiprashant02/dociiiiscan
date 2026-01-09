package com.bytedance.adsdk.ugeno.LbE;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Ry implements LbE {
    @Override // com.bytedance.adsdk.ugeno.LbE.LbE
    public List<zJ> Ry() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zJ("slide") { // from class: com.bytedance.adsdk.ugeno.LbE.Ry.1
            @Override // com.bytedance.adsdk.ugeno.LbE.zJ
            public com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry(Context context) {
                return new com.bytedance.adsdk.ugeno.LbE.zJ.zJ(context);
            }
        });
        arrayList.add(new zJ("tap") { // from class: com.bytedance.adsdk.ugeno.LbE.Ry.2
            @Override // com.bytedance.adsdk.ugeno.LbE.zJ
            public com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry(Context context) {
                return new com.bytedance.adsdk.ugeno.LbE.zJ.LbE(context);
            }
        });
        arrayList.add(new zJ("timer") { // from class: com.bytedance.adsdk.ugeno.LbE.Ry.3
            @Override // com.bytedance.adsdk.ugeno.LbE.zJ
            public com.bytedance.adsdk.ugeno.LbE.zJ.Ry Ry(Context context) {
                return new com.bytedance.adsdk.ugeno.LbE.zJ.QlQ(context);
            }
        });
        return arrayList;
    }
}
