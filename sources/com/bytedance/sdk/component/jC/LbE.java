package com.bytedance.sdk.component.jC;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.AC;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class LbE {
    private static AtomicInteger zJ = new AtomicInteger(0);
    public static final String[] Ry = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] tU = {"tt_pangle", "bd_tracker"};
    private static int LbE = 0;
    private static int QlQ = 0;

    /* loaded from: classes.dex */
    public static class Ry {
        public String LbE;
        public int Ry;
        public String tU;
        public String zJ;

        public Ry(String str, int i10, String str2, String str3) {
            this.zJ = str;
            this.Ry = i10;
            this.LbE = str2;
            this.tU = str3;
        }

        public void Ry(int i10) {
            this.Ry = i10;
        }

        public String toString() {
            return "ThreadModel{times=" + this.Ry + ", name='" + this.tU + "', lastStackStack='" + this.zJ + "'}";
        }

        public int Ry() {
            return this.Ry;
        }
    }

    public static void Ry() {
        try {
            tU();
        } catch (Throwable unused) {
        }
    }

    private static void tU() {
        int i10;
        String str;
        zJ QM = KN.QM();
        if (QM == null) {
            return;
        }
        int i11 = 1;
        int addAndGet = zJ.addAndGet(1);
        int i12 = KN.zJ;
        if (i12 >= 0 && addAndGet % i12 == 0 && Looper.getMainLooper() != Looper.myLooper()) {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            HashMap hashMap = new HashMap();
            if (allStackTraces == null) {
                return;
            }
            boolean Ry2 = AC.Ry();
            int size = allStackTraces.size();
            if (size > QlQ) {
                QlQ = size;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = allStackTraces.entrySet().iterator();
            int i13 = 0;
            int i14 = 0;
            while (it2.hasNext()) {
                Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                i14 += i11;
                Thread key = next.getKey();
                StackTraceElement[] value = next.getValue();
                StringBuilder sb2 = new StringBuilder("\n");
                if (Ry2) {
                    sb2.append("Thread Name is : " + key.getName());
                    sb2.append("\n");
                }
                int length = value.length;
                String str2 = null;
                int i15 = 0;
                while (i15 < length) {
                    String stackTraceElement = value[i15].toString();
                    Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it2;
                    if (Ry2) {
                        sb2.append(stackTraceElement + "\n");
                    }
                    if (TextUtils.isEmpty(str2)) {
                        if (!Ry(stackTraceElement, Ry)) {
                            str = stackTraceElement;
                            if (!Ry(key.getName(), tU)) {
                            }
                        } else {
                            str = stackTraceElement;
                        }
                        i13++;
                        str2 = str;
                    }
                    i15++;
                    it2 = it3;
                }
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it4 = it2;
                if (Ry2) {
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = str2 + "&" + key.getName();
                        Ry ry = (Ry) hashMap.get(str3);
                        if (ry != null) {
                            i10 = 1;
                            ry.Ry(ry.Ry() + 1);
                        } else {
                            i10 = 1;
                            ry = new Ry(str3, 1, sb2.toString(), key.getName());
                        }
                        hashMap.put(str3, ry);
                    } else {
                        i10 = 1;
                    }
                    if (!TextUtils.isEmpty(sb2.toString())) {
                        Log.e("PoolTaskStatistics", "Thread index = " + i14 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                        Log.w("PoolTaskStatistics", sb2.toString());
                    }
                } else {
                    i10 = 1;
                }
                i11 = i10;
                it2 = it4;
            }
            if (i13 > LbE) {
                LbE = i13;
            }
            if (Ry2) {
                Log.e("PoolTaskStatistics", "SDK current threads=" + i13 + ", SDK Max threads=" + LbE + ", Application threads = " + size + ", Application max threads = " + QlQ);
                for (Map.Entry entry : hashMap.entrySet()) {
                    Log.i("PoolTaskStatistics", ((Ry) entry.getValue()).toString());
                }
            }
            QM.Ry(new com.bytedance.sdk.component.jC.tU.Ry(i13, LbE, size, QlQ));
        }
    }

    private static boolean Ry(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
