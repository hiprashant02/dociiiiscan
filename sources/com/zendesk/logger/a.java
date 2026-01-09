package com.zendesk.logger;

import bj.g;
import java.util.ArrayList;
import java.util.List;
/* compiled from: LoggerHelper.java */
/* loaded from: classes5.dex */
class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        if (g.d(str)) {
            return "Zendesk";
        }
        if (str.length() > 23) {
            return str.substring(0, 23);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static char b(int i10) {
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 5) {
                    if (i10 != 6) {
                        if (i10 != 7) {
                            return 'I';
                        }
                        return 'A';
                    }
                    return 'E';
                }
                return 'W';
            }
            return 'D';
        }
        return 'V';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<String> c(String str, int i10) {
        int min;
        ArrayList arrayList = new ArrayList();
        if (i10 < 1) {
            if (!g.b(str)) {
                arrayList.add("");
                return arrayList;
            }
            arrayList.add(str);
            return arrayList;
        } else if (!g.b(str)) {
            arrayList.add("");
            return arrayList;
        } else if (str.length() < i10) {
            arrayList.add(str);
            return arrayList;
        } else {
            int length = str.length();
            int i11 = 0;
            while (i11 < length) {
                int indexOf = str.indexOf(g.f7718b, i11);
                if (indexOf == -1) {
                    indexOf = length;
                }
                while (true) {
                    min = Math.min(indexOf, i11 + i10);
                    arrayList.add(str.substring(i11, min));
                    if (min >= indexOf) {
                        break;
                    }
                    i11 = min;
                }
                i11 = min + 1;
            }
            return arrayList;
        }
    }
}
