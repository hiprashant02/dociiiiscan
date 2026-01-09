package com.bytedance.adsdk.tU.QlQ;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.bytedance.adsdk.tU.zJ.zJ.QlQ;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import dh.a;
import java.util.ArrayList;
import java.util.Collections;
/* loaded from: classes.dex */
public class kp {

    /* renamed from: com.bytedance.adsdk.tU.QlQ.kp$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[QlQ.tU.values().length];
            Ry = iArr;
            try {
                iArr[QlQ.tU.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[QlQ.tU.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.tU.zJ.zJ.QlQ Ry(com.bytedance.adsdk.tU.ISU isu) {
        Rect LbE = isu.LbE();
        return new com.bytedance.adsdk.tU.zJ.zJ.QlQ(Collections.emptyList(), isu, "__container", -1L, QlQ.Ry.PRE_COMP, -1L, null, Collections.emptyList(), new com.bytedance.adsdk.tU.zJ.Ry.AC(), 0, 0, 0, 0.0f, 0.0f, LbE.width(), LbE.height(), null, null, Collections.emptyList(), QlQ.tU.NONE, null, false, null, null);
    }

    public static com.bytedance.adsdk.tU.zJ.zJ.QlQ Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu) {
        ArrayList arrayList;
        QlQ.tU tUVar = QlQ.tU.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        Float valueOf = Float.valueOf(0.0f);
        Float valueOf2 = Float.valueOf(1.0f);
        QlQ.tU tUVar2 = tUVar;
        QlQ.Ry ry = null;
        String str = null;
        com.bytedance.adsdk.tU.zJ.Ry.AC ac2 = null;
        com.bytedance.adsdk.tU.zJ.Ry.BOt bOt = null;
        com.bytedance.adsdk.tU.zJ.Ry.jOT jot = null;
        com.bytedance.adsdk.tU.zJ.Ry.tU tUVar3 = null;
        com.bytedance.adsdk.tU.zJ.tU.Ry ry2 = null;
        BOt bOt2 = null;
        long j10 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z10 = false;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        long j11 = -1;
        float f14 = 1.0f;
        String str2 = TelemetryEventStrings.Value.UNSET;
        String str3 = null;
        float f15 = 0.0f;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case -995424086:
                    if (nextName.equals("parent")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -903568142:
                    if (nextName.equals("shapes")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals("h")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 119:
                    if (nextName.equals("w")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 3177:
                    if (nextName.equals("cl")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 3233:
                    if (nextName.equals("ef")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 3367:
                    if (nextName.equals("ip")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 3432:
                    if (nextName.equals("ks")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c10 = '\n';
                        break;
                    }
                    break;
                case 3553:
                    if (nextName.equals("op")) {
                        c10 = 11;
                        break;
                    }
                    break;
                case 3664:
                    if (nextName.equals("sc")) {
                        c10 = '\f';
                        break;
                    }
                    break;
                case 3669:
                    if (nextName.equals("sh")) {
                        c10 = '\r';
                        break;
                    }
                    break;
                case 3679:
                    if (nextName.equals("sr")) {
                        c10 = 14;
                        break;
                    }
                    break;
                case 3681:
                    if (nextName.equals("st")) {
                        c10 = 15;
                        break;
                    }
                    break;
                case 3684:
                    if (nextName.equals("sw")) {
                        c10 = 16;
                        break;
                    }
                    break;
                case 3705:
                    if (nextName.equals("tm")) {
                        c10 = 17;
                        break;
                    }
                    break;
                case 3712:
                    if (nextName.equals("tt")) {
                        c10 = 18;
                        break;
                    }
                    break;
                case 3717:
                    if (nextName.equals("ty")) {
                        c10 = 19;
                        break;
                    }
                    break;
                case 104415:
                    if (nextName.equals("ind")) {
                        c10 = 20;
                        break;
                    }
                    break;
                case 108390670:
                    if (nextName.equals("refId")) {
                        c10 = 21;
                        break;
                    }
                    break;
                case 1441620890:
                    if (nextName.equals("masksProperties")) {
                        c10 = 22;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    j11 = jsonReader.nextInt();
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.tU.zJ.tU.zJ Ry = jC.Ry(jsonReader, isu);
                        if (Ry != null) {
                            arrayList3.add(Ry);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case 2:
                    f12 = (float) (jsonReader.nextDouble() * com.bytedance.adsdk.tU.KN.KN.Ry());
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals(a.f41463a)) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                jot = tU.Ry(jsonReader, isu);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!nextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            bOt = LbE.KN(jsonReader, isu);
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 4:
                    f11 = (float) (jsonReader.nextDouble() * com.bytedance.adsdk.tU.KN.KN.Ry());
                    break;
                case 5:
                    str3 = jsonReader.nextString();
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String nextName3 = jsonReader.nextName();
                            nextName3.hashCode();
                            if (nextName3.equals("nm")) {
                                arrayList4.add(jsonReader.nextString());
                            } else if (!nextName3.equals("ty")) {
                                jsonReader.skipValue();
                            } else {
                                int nextInt = jsonReader.nextInt();
                                if (nextInt == 29) {
                                    ry2 = QlQ.Ry(jsonReader, isu);
                                } else if (nextInt == 25) {
                                    bOt2 = new jOT().Ry(jsonReader, isu);
                                }
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    isu.Ry("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList4)));
                    break;
                case 7:
                    z10 = jsonReader.nextBoolean();
                    break;
                case '\b':
                    f15 = (float) jsonReader.nextDouble();
                    break;
                case '\t':
                    ac2 = zJ.Ry(jsonReader, isu);
                    break;
                case '\n':
                    str2 = jsonReader.nextString();
                    break;
                case 11:
                    f13 = (float) jsonReader.nextDouble();
                    break;
                case '\f':
                    i12 = Color.parseColor(jsonReader.nextString());
                    break;
                case '\r':
                    i11 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.tU.KN.KN.Ry());
                    break;
                case 14:
                    f14 = (float) jsonReader.nextDouble();
                    break;
                case 15:
                    f10 = (float) jsonReader.nextDouble();
                    break;
                case 16:
                    i10 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.tU.KN.KN.Ry());
                    break;
                case 17:
                    tUVar3 = LbE.Ry(jsonReader, isu, false);
                    break;
                case 18:
                    int nextInt2 = jsonReader.nextInt();
                    if (nextInt2 >= QlQ.tU.values().length) {
                        isu.Ry("Unsupported matte type: ".concat(String.valueOf(nextInt2)));
                        break;
                    } else {
                        tUVar2 = QlQ.tU.values()[nextInt2];
                        int i13 = AnonymousClass1.Ry[tUVar2.ordinal()];
                        if (i13 == 1) {
                            isu.Ry("Unsupported matte type: Luma");
                        } else if (i13 == 2) {
                            isu.Ry("Unsupported matte type: Luma Inverted");
                        }
                        isu.Ry(1);
                        break;
                    }
                case 19:
                    int nextInt3 = jsonReader.nextInt();
                    ry = QlQ.Ry.UNKNOWN;
                    if (nextInt3 >= ry.ordinal()) {
                        break;
                    } else {
                        ry = QlQ.Ry.values()[nextInt3];
                        break;
                    }
                case 20:
                    j10 = jsonReader.nextInt();
                    break;
                case 21:
                    str = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(qv.Ry(jsonReader, isu));
                    }
                    isu.Ry(arrayList2.size());
                    jsonReader.endArray();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (f15 > 0.0f) {
            arrayList = arrayList2;
            arrayList5.add(new com.bytedance.adsdk.tU.ISU.Ry(isu, valueOf, valueOf, null, 0.0f, Float.valueOf(f15)));
        } else {
            arrayList = arrayList2;
        }
        if (f13 <= 0.0f) {
            f13 = isu.ISU();
        }
        arrayList5.add(new com.bytedance.adsdk.tU.ISU.Ry(isu, valueOf2, valueOf2, null, f15, Float.valueOf(f13)));
        arrayList5.add(new com.bytedance.adsdk.tU.ISU.Ry(isu, valueOf, valueOf, null, f13, Float.valueOf(Float.MAX_VALUE)));
        if (str2.endsWith(".ai") || "ai".equals(str3)) {
            isu.Ry("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.tU.zJ.zJ.QlQ(arrayList3, isu, str2, j10, ry, j11, str, arrayList, ac2, i10, i11, i12, f14, f10, f11, f12, bOt, jot, arrayList5, tUVar2, tUVar3, z10, ry2, bOt2);
    }
}
