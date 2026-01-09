package com.bytedance.sdk.openadsdk.core.AC.Ry.Ry;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ;
import com.bytedance.sdk.openadsdk.core.AC.zJ.Ry;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public class Ry {
    public static com.bytedance.sdk.openadsdk.core.AC.zJ Ry(Context context, XmlPullParser xmlPullParser) {
        int i10;
        com.bytedance.sdk.openadsdk.core.AC.zJ zJVar;
        int i11;
        QlQ.Ry ry;
        int i12;
        int i13;
        Ry.EnumC0230Ry enumC0230Ry;
        String tU;
        int i14;
        char c10;
        if (context == null) {
            QlQ.Ry(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i15 = displayMetrics.widthPixels;
        int i16 = displayMetrics.heightPixels;
        float f10 = displayMetrics.density;
        int i17 = (int) (i15 / f10);
        int i18 = (int) (i16 / f10);
        float f11 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.AC.zJ zJVar2 = null;
        while (true) {
            int i19 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("CompanionAds")) {
                return zJVar2;
            }
            xmlPullParser.next();
            int i20 = 2;
            if (xmlPullParser.getEventType() == 2) {
                String str = "Companion";
                if (xmlPullParser.getName().equals("Companion")) {
                    String str2 = QlQ.ISU;
                    int tU2 = QlQ.tU(xmlPullParser.getAttributeValue(str2, "width"));
                    int tU3 = QlQ.tU(xmlPullParser.getAttributeValue(str2, "height"));
                    if (tU2 >= 300 && tU3 >= 250) {
                        QlQ.Ry ry2 = new QlQ.Ry();
                        while (true) {
                            if (xmlPullParser.getEventType() == i19 && xmlPullParser.getName().equals(str)) {
                                if (!TextUtils.isEmpty(ry2.Ry) && ry2.ISU >= f11) {
                                    zJVar2 = new com.bytedance.sdk.openadsdk.core.AC.zJ(tU2, tU3, ry2.tU, ry2.zJ, ry2.Ry, ry2.QlQ, ry2.KN, ry2.LbE);
                                    f11 = ry2.ISU;
                                }
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == i20) {
                                    String name = xmlPullParser.getName();
                                    name.hashCode();
                                    com.bytedance.sdk.openadsdk.core.AC.zJ zJVar3 = zJVar2;
                                    String str3 = str;
                                    char c11 = 65535;
                                    switch (name.hashCode()) {
                                        case -375340334:
                                            if (name.equals("IFrameResource")) {
                                                c10 = 0;
                                                c11 = c10;
                                                break;
                                            }
                                            break;
                                        case -348198615:
                                            if (name.equals("CompanionClickThrough")) {
                                                c10 = 1;
                                                c11 = c10;
                                                break;
                                            }
                                            break;
                                        case 611554000:
                                            if (name.equals("TrackingEvents")) {
                                                c11 = 2;
                                                break;
                                            }
                                            break;
                                        case 676623548:
                                            if (name.equals("StaticResource")) {
                                                c11 = 3;
                                                break;
                                            }
                                            break;
                                        case 1877773523:
                                            if (name.equals("CompanionClickTracking")) {
                                                c10 = 4;
                                                c11 = c10;
                                                break;
                                            }
                                            break;
                                        case 1928285401:
                                            if (name.equals("HTMLResource")) {
                                                c10 = 5;
                                                c11 = c10;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (c11) {
                                        case 0:
                                            i11 = i18;
                                            QlQ.Ry ry3 = ry2;
                                            int i21 = tU3;
                                            int i22 = tU2;
                                            Point Ry = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.Ry(context, i22, i21, Ry.tU.HTML_RESOURCE);
                                            int i23 = Ry.x;
                                            int i24 = Ry.y;
                                            Ry.tU tUVar = Ry.tU.IFRAME_RESOURCE;
                                            Ry.EnumC0230Ry enumC0230Ry2 = Ry.EnumC0230Ry.NONE;
                                            float Ry2 = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry(i17, i11, i23, i24, tUVar, enumC0230Ry2);
                                            String tU4 = QlQ.tU(xmlPullParser, "IFrameResource");
                                            if (!TextUtils.isEmpty(tU4) && Ry2 > ry3.ISU && Ry2 > f11) {
                                                ry3.ISU = Ry2;
                                                ry3.Ry(tU4, enumC0230Ry2, tUVar);
                                                ry2 = ry3;
                                                tU2 = i22;
                                                tU3 = i21;
                                                i20 = 2;
                                                zJVar2 = zJVar3;
                                                str = str3;
                                                i18 = i11;
                                                i19 = 3;
                                                break;
                                            } else {
                                                i14 = 3;
                                                QlQ.Ry(xmlPullParser, "IFrameResource", 3);
                                                ry2 = ry3;
                                                tU2 = i22;
                                                tU3 = i21;
                                                i20 = 2;
                                                zJVar2 = zJVar3;
                                                str = str3;
                                                i19 = i14;
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ry2.LbE = QlQ.tU(xmlPullParser, "CompanionClickThrough");
                                            i20 = 2;
                                            tU2 = tU2;
                                            zJVar2 = zJVar3;
                                            str = str3;
                                            i19 = 3;
                                            break;
                                        case 2:
                                            i11 = i18;
                                            ry = ry2;
                                            i12 = tU3;
                                            i13 = tU2;
                                            while (true) {
                                                if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                    tU2 = i13;
                                                    tU3 = i12;
                                                    ry2 = ry;
                                                    zJVar2 = zJVar3;
                                                    str = str3;
                                                    i18 = i11;
                                                    i19 = 3;
                                                    i20 = 2;
                                                    break;
                                                } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                    ry.tU(QlQ.tU(xmlPullParser, "Tracking"));
                                                }
                                            }
                                            break;
                                        case 3:
                                            ry = ry2;
                                            i12 = tU3;
                                            i13 = tU2;
                                            Ry.EnumC0230Ry enumC0230Ry3 = Ry.EnumC0230Ry.NONE;
                                            String lowerCase = xmlPullParser.getAttributeValue(QlQ.ISU, "creativeType").toLowerCase();
                                            Set<String> set = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.Ry;
                                            if (set.contains(lowerCase)) {
                                                enumC0230Ry = Ry.EnumC0230Ry.IMAGE;
                                            } else {
                                                enumC0230Ry = Ry.EnumC0230Ry.JAVASCRIPT;
                                            }
                                            Ry.EnumC0230Ry enumC0230Ry4 = enumC0230Ry;
                                            Ry.tU tUVar2 = Ry.tU.STATIC_RESOURCE;
                                            Point Ry3 = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.Ry(context, i13, i12, tUVar2);
                                            i11 = i18;
                                            float Ry4 = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry(i17, i18, Ry3.x, Ry3.y, tUVar2, enumC0230Ry4);
                                            if (!set.contains(lowerCase) && !com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.tU.contains(lowerCase)) {
                                                tU = null;
                                            } else {
                                                tU = QlQ.tU(xmlPullParser, "StaticResource");
                                            }
                                            if (Ry4 >= ry.ISU && Ry4 > f11 && !TextUtils.isEmpty(tU)) {
                                                ry.ISU = Ry4;
                                                ry.Ry(tU, enumC0230Ry4, tUVar2);
                                                tU2 = i13;
                                                tU3 = i12;
                                                ry2 = ry;
                                                zJVar2 = zJVar3;
                                                str = str3;
                                                i18 = i11;
                                                i19 = 3;
                                                i20 = 2;
                                                break;
                                            } else {
                                                i14 = 3;
                                                QlQ.Ry(xmlPullParser, "StaticResource", 3);
                                                tU2 = i13;
                                                tU3 = i12;
                                                ry2 = ry;
                                                zJVar2 = zJVar3;
                                                str = str3;
                                                i20 = 2;
                                                i19 = i14;
                                                break;
                                            }
                                            break;
                                        case 4:
                                            ry2.Ry(QlQ.tU(xmlPullParser, "CompanionClickTracking"));
                                            zJVar2 = zJVar3;
                                            str = str3;
                                            i19 = 3;
                                            i20 = 2;
                                            break;
                                        case 5:
                                            Ry.tU tUVar3 = Ry.tU.HTML_RESOURCE;
                                            Point Ry5 = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry.Ry(context, tU2, tU3, tUVar3);
                                            int i25 = Ry5.x;
                                            int i26 = Ry5.y;
                                            Ry.EnumC0230Ry enumC0230Ry5 = Ry.EnumC0230Ry.NONE;
                                            QlQ.Ry ry4 = ry2;
                                            int i27 = tU3;
                                            int i28 = tU2;
                                            float Ry6 = com.bytedance.sdk.openadsdk.core.AC.zJ.Ry(i17, i18, i25, i26, tUVar3, enumC0230Ry5);
                                            String tU5 = QlQ.tU(xmlPullParser, "HTMLResource");
                                            if (!TextUtils.isEmpty(tU5) && Ry6 > ry4.ISU && Ry6 > f11) {
                                                ry4.ISU = Ry6;
                                                ry4.Ry(tU5, enumC0230Ry5, tUVar3);
                                                tU2 = i28;
                                                ry2 = ry4;
                                                zJVar2 = zJVar3;
                                                str = str3;
                                                tU3 = i27;
                                                i19 = 3;
                                                i20 = 2;
                                            } else {
                                                QlQ.Ry(xmlPullParser, "HTMLResource", 3);
                                                i19 = 3;
                                                tU2 = i28;
                                                ry2 = ry4;
                                                zJVar2 = zJVar3;
                                                str = str3;
                                                tU3 = i27;
                                                i20 = 2;
                                                break;
                                            }
                                            break;
                                        default:
                                            QlQ.Ry(xmlPullParser);
                                            i11 = i18;
                                            ry = ry2;
                                            i12 = tU3;
                                            i13 = tU2;
                                            tU2 = i13;
                                            tU3 = i12;
                                            ry2 = ry;
                                            zJVar2 = zJVar3;
                                            str = str3;
                                            i18 = i11;
                                            i19 = 3;
                                            i20 = 2;
                                            break;
                                    }
                                } else {
                                    i11 = i18;
                                }
                                i18 = i11;
                            }
                        }
                    } else {
                        i10 = i18;
                        zJVar = zJVar2;
                        QlQ.Ry(xmlPullParser);
                        zJVar2 = zJVar;
                        i18 = i10;
                    }
                }
            }
            i10 = i18;
            zJVar = zJVar2;
            zJVar2 = zJVar;
            i18 = i10;
        }
    }
}
