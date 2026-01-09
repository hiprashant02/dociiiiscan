package com.pgl.ssdk;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
/* loaded from: classes3.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    private static AccessibilityManager f40560a;

    private static AccessibilityManager a(Context context) {
        if (f40560a == null) {
            f40560a = (AccessibilityManager) context.getSystemService("accessibility");
        }
        return f40560a;
    }

    public static String b(Context context) {
        AccessibilityManager a10;
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        if (context == null || (a10 = a(context)) == null || (enabledAccessibilityServiceList = a10.getEnabledAccessibilityServiceList(-1)) == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < enabledAccessibilityServiceList.size(); i10++) {
            AccessibilityServiceInfo accessibilityServiceInfo = enabledAccessibilityServiceList.get(i10);
            if (accessibilityServiceInfo != null) {
                sb2.append(String.format("%s#%s", accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName, accessibilityServiceInfo.getResolveInfo().serviceInfo.name));
                if (i10 != enabledAccessibilityServiceList.size() - 1) {
                    sb2.append(SchemaConstants.SEPARATOR_COMMA);
                }
            }
        }
        return sb2.toString();
    }
}
