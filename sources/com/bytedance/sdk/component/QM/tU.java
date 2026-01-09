package com.bytedance.sdk.component.QM;

import com.bytedance.sdk.component.utils.AC;
import java.util.List;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class tU {
    public static boolean Ry(List<String> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (String str2 : list) {
                try {
                } catch (Throwable th2) {
                    AC.tU(th2.toString());
                }
                if (Pattern.matches(str2, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
