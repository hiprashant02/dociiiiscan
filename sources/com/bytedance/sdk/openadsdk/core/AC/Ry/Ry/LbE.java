package com.bytedance.sdk.openadsdk.core.AC.Ry.Ry;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.openadsdk.core.AC.BOt;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
/* loaded from: classes.dex */
public class LbE {
    public static Set<BOt> Ry(XmlPullParser xmlPullParser) {
        BOt Ry;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(QlQ.ISU, "vendor");
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() == 3 && "Verification".equals(xmlPullParser.getName())) {
                            if (!TextUtils.isEmpty(str) && (Ry = BOt.Ry("omid", str, attributeValue, str2, str3)) != null) {
                                hashSet.add(Ry);
                            }
                        } else {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.hashCode();
                                char c10 = 65535;
                                switch (name.hashCode()) {
                                    case 1335132887:
                                        if (name.equals("Tracking")) {
                                            c10 = 0;
                                            break;
                                        }
                                        break;
                                    case 1561251035:
                                        if (name.equals("JavaScriptResource")) {
                                            c10 = 1;
                                            break;
                                        }
                                        break;
                                    case 1749252741:
                                        if (name.equals("VerificationParameters")) {
                                            c10 = 2;
                                            break;
                                        }
                                        break;
                                }
                                switch (c10) {
                                    case 0:
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(QlQ.ISU, BoxEvent.TYPE))) {
                                            break;
                                        } else {
                                            str3 = QlQ.tU(xmlPullParser, "Tracking");
                                            break;
                                        }
                                    case 1:
                                        if (!"omid".equals(xmlPullParser.getAttributeValue(QlQ.ISU, "apiFramework"))) {
                                            break;
                                        } else {
                                            str = QlQ.tU(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                    case 2:
                                        str2 = QlQ.tU(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        }
                    }
                } else {
                    QlQ.Ry(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
