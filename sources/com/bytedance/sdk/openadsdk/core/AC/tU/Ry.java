package com.bytedance.sdk.openadsdk.core.AC.tU;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry extends zJ implements Comparable<Ry> {
    public long Ry;

    /* renamed from: com.bytedance.sdk.openadsdk.core.AC.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0228Ry {
        private final String Ry;
        private final long tU;
        private zJ.EnumC0229zJ zJ = zJ.EnumC0229zJ.TRACKING_URL;
        private boolean LbE = false;

        public C0228Ry(String str, long j10) {
            this.Ry = str;
            this.tU = j10;
        }

        public Ry Ry() {
            return new Ry(this.tU, this.Ry, this.zJ, Boolean.valueOf(this.LbE));
        }
    }

    protected Ry(long j10, String str, zJ.EnumC0229zJ enumC0229zJ, Boolean bool) {
        super(str, enumC0229zJ, bool);
        this.Ry = j10;
    }

    public static int Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        String[] split = str.split(":");
        if (split.length == 3) {
            try {
                return (int) ((Integer.parseInt(split[0]) * 60 * 60 * 1000) + (Integer.parseInt(split[1]) * 60 * 1000) + (Float.parseFloat(split[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Integer.MIN_VALUE;
    }

    public boolean Ry(long j10) {
        return this.Ry <= j10 && !QlQ();
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(Ry ry) {
        if (ry != null) {
            long j10 = this.Ry;
            long j11 = ry.Ry;
            if (j10 > j11) {
                return 1;
            }
            return j10 < j11 ? -1 : 0;
        }
        return 1;
    }

    public JSONObject Ry() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", zJ());
        jSONObject.put("trackingMilliseconds", this.Ry);
        return jSONObject;
    }
}
