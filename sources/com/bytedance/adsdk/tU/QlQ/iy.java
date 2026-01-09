package com.bytedance.adsdk.tU.QlQ;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.tU.zJ.tU.BOt;
import com.ironsource.ge;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class iy {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.bytedance.adsdk.tU.zJ.tU.BOt Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu, int i10) {
        boolean z10;
        if (i10 == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = false;
        boolean z12 = z10;
        String str = null;
        BOt.Ry ry = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar3 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar4 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar5 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar6 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals("d")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 112:
                    if (nextName.equals("p")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals("r")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 3369:
                    if (nextName.equals("ir")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 3370:
                    if (nextName.equals("is")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 3555:
                    if (nextName.equals("or")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 3556:
                    if (nextName.equals(ge.E)) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 3588:
                    if (nextName.equals("pt")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case 3686:
                    if (nextName.equals("sy")) {
                        c10 = '\n';
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    if (jsonReader.nextInt() == 3) {
                        z12 = true;
                        break;
                    } else {
                        z12 = false;
                        break;
                    }
                case 1:
                    yNVar = Ry.tU(jsonReader, isu);
                    break;
                case 2:
                    tUVar2 = LbE.Ry(jsonReader, isu, false);
                    break;
                case 3:
                    z11 = jsonReader.nextBoolean();
                    break;
                case 4:
                    tUVar3 = LbE.Ry(jsonReader, isu);
                    break;
                case 5:
                    tUVar5 = LbE.Ry(jsonReader, isu, false);
                    break;
                case 6:
                    str = jsonReader.nextString();
                    break;
                case 7:
                    tUVar4 = LbE.Ry(jsonReader, isu);
                    break;
                case '\b':
                    tUVar6 = LbE.Ry(jsonReader, isu, false);
                    break;
                case '\t':
                    tUVar = LbE.Ry(jsonReader, isu, false);
                    break;
                case '\n':
                    ry = BOt.Ry.Ry(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.bytedance.adsdk.tU.zJ.tU.BOt(str, ry, tUVar, yNVar, tUVar2, tUVar3, tUVar4, tUVar5, tUVar6, z11, z12);
    }
}
