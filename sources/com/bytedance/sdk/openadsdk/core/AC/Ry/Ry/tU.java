package com.bytedance.sdk.openadsdk.core.AC.Ry.Ry;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public class tU {
    public static com.bytedance.sdk.openadsdk.core.AC.Ry Ry(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.AC.tU.zJ> list, int i10, double d10) {
        xmlPullParser.require(2, QlQ.ISU, "InLine");
        com.bytedance.sdk.openadsdk.core.AC.Ry ry = new com.bytedance.sdk.openadsdk.core.AC.Ry();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                ry.Ry().BOt(list);
                return ry;
            } else if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.hashCode();
                char c10 = 65535;
                switch (name.hashCode()) {
                    case -2077435339:
                        if (name.equals("AdVerifications")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case -1692490108:
                        if (name.equals("Creatives")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case -56677412:
                        if (name.equals("Description")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case 67232232:
                        if (name.equals("Error")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case 184043572:
                        if (name.equals("Extensions")) {
                            c10 = 4;
                            break;
                        }
                        break;
                    case 501930965:
                        if (name.equals("AdTitle")) {
                            c10 = 5;
                            break;
                        }
                        break;
                    case 2114088489:
                        if (name.equals("Impression")) {
                            c10 = 6;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        ry.Ry(LbE.Ry(xmlPullParser));
                        break;
                    case 1:
                        if (!TextUtils.isEmpty(ry.ISU()) && ry.zJ() != null) {
                            QlQ.Ry(xmlPullParser);
                            break;
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        Ry(context, xmlPullParser, ry, i10, d10);
                                    } else {
                                        QlQ.Ry(xmlPullParser);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        ry.tU(QlQ.tU(xmlPullParser, name));
                        break;
                    case 3:
                        list.addAll(QlQ.Ry(xmlPullParser, name));
                        break;
                    case 4:
                        while (true) {
                            if (xmlPullParser.getEventType() != 3 || !"Extensions".equals(xmlPullParser.getName())) {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    ry.Ry(LbE.Ry(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case 5:
                        ry.Ry(QlQ.tU(xmlPullParser, name));
                        break;
                    case 6:
                        ry.Ry().Ry(QlQ.Ry(xmlPullParser, name));
                        break;
                    default:
                        QlQ.Ry(xmlPullParser);
                        break;
                }
            }
        }
    }

    public static void Ry(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.AC.Ry ry, int i10, double d10) {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(ry.ISU())) {
                    zJ.Ry(xmlPullParser, ry, i10, d10);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && ry.zJ() == null) {
                    ry.Ry(Ry.Ry(context, xmlPullParser));
                } else {
                    QlQ.Ry(xmlPullParser);
                }
            }
        }
    }
}
