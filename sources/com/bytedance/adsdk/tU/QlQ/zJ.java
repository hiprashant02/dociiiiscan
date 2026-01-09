package com.bytedance.adsdk.tU.QlQ;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import dh.a;
/* loaded from: classes.dex */
public class zJ {
    public static com.bytedance.adsdk.tU.zJ.Ry.AC Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        boolean z10 = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z10) {
            jsonReader.beginObject();
        }
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.QlQ qlQ = null;
        com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar = null;
        com.bytedance.adsdk.tU.zJ.Ry.ISU isu2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar3 = null;
        com.bytedance.adsdk.tU.zJ.Ry.LbE lbE = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar4 = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar5 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 97:
                    if (nextName.equals(a.f41463a)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 112:
                    if (nextName.equals("p")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals("r")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 3242:
                    if (nextName.equals("eo")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 3656:
                    if (nextName.equals("rz")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 3662:
                    if (nextName.equals("sa")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 3672:
                    if (nextName.equals("sk")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 3676:
                    if (nextName.equals("so")) {
                        c10 = '\t';
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (!nextName2.equals("k")) {
                            jsonReader.skipValue();
                        } else {
                            qlQ = Ry.Ry(jsonReader, isu);
                        }
                    }
                    jsonReader.endObject();
                    continue;
                case 1:
                    lbE = LbE.tU(jsonReader, isu);
                    continue;
                case 2:
                    yNVar = Ry.tU(jsonReader, isu);
                    continue;
                case 3:
                    break;
                case 4:
                    isu2 = LbE.LbE(jsonReader, isu);
                    continue;
                case 5:
                    tUVar5 = LbE.Ry(jsonReader, isu, false);
                    continue;
                case 6:
                    isu.Ry("Lottie doesn't support 3D layers.");
                    break;
                case 7:
                    tUVar3 = LbE.Ry(jsonReader, isu, false);
                    continue;
                case '\b':
                    tUVar2 = LbE.Ry(jsonReader, isu, false);
                    continue;
                case '\t':
                    tUVar4 = LbE.Ry(jsonReader, isu, false);
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            com.bytedance.adsdk.tU.zJ.Ry.tU Ry = LbE.Ry(jsonReader, isu, false);
            if (Ry.zJ().isEmpty()) {
                Ry.zJ().add(new com.bytedance.adsdk.tU.ISU.Ry(isu, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(isu.ISU())));
            } else if (((com.bytedance.adsdk.tU.ISU.Ry) Ry.zJ().get(0)).Ry == 0) {
                Ry.zJ().set(0, new com.bytedance.adsdk.tU.ISU.Ry(isu, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(isu.ISU())));
            }
            tUVar = Ry;
        }
        if (z10) {
            jsonReader.endObject();
        }
        if (Ry(qlQ)) {
            qlQ = null;
        }
        return new com.bytedance.adsdk.tU.zJ.Ry.AC(qlQ, Ry(yNVar) ? null : yNVar, Ry(isu2) ? null : isu2, Ry(tUVar) ? null : tUVar, lbE, tUVar4, tUVar5, tU(tUVar2) ? null : tUVar2, zJ(tUVar3) ? null : tUVar3);
    }

    private static boolean tU(com.bytedance.adsdk.tU.zJ.Ry.tU tUVar) {
        if (tUVar != null) {
            if (!tUVar.tU() || ((Float) ((com.bytedance.adsdk.tU.ISU.Ry) tUVar.zJ().get(0)).Ry).floatValue() != 0.0f) {
                return false;
            }
            return true;
        }
        return true;
    }

    private static boolean zJ(com.bytedance.adsdk.tU.zJ.Ry.tU tUVar) {
        if (tUVar != null) {
            if (!tUVar.tU() || ((Float) ((com.bytedance.adsdk.tU.ISU.Ry) tUVar.zJ().get(0)).Ry).floatValue() != 0.0f) {
                return false;
            }
            return true;
        }
        return true;
    }

    private static boolean Ry(com.bytedance.adsdk.tU.zJ.Ry.QlQ qlQ) {
        if (qlQ != null) {
            return qlQ.tU() && qlQ.zJ().get(0).Ry.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean Ry(com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar) {
        if (yNVar != null) {
            return !(yNVar instanceof com.bytedance.adsdk.tU.zJ.Ry.QM) && yNVar.tU() && yNVar.zJ().get(0).Ry.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean Ry(com.bytedance.adsdk.tU.zJ.Ry.tU tUVar) {
        if (tUVar != null) {
            return tUVar.tU() && ((Float) ((com.bytedance.adsdk.tU.ISU.Ry) tUVar.zJ().get(0)).Ry).floatValue() == 0.0f;
        }
        return true;
    }

    private static boolean Ry(com.bytedance.adsdk.tU.zJ.Ry.ISU isu) {
        if (isu != null) {
            return isu.tU() && ((com.bytedance.adsdk.tU.ISU.zJ) ((com.bytedance.adsdk.tU.ISU.Ry) isu.zJ().get(0)).Ry).tU(1.0f, 1.0f);
        }
        return true;
    }
}
