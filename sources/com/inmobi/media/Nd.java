package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Nd {

    /* renamed from: a  reason: collision with root package name */
    public final int f21773a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21774b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21775c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21776d;

    public Nd(int i10, int i11, int i12, int i13) {
        this.f21773a = i10;
        this.f21774b = i11;
        this.f21775c = i12;
        this.f21776d = i13;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("left", AbstractC1152y2.a(this.f21773a));
            jSONObject.put("top", AbstractC1152y2.a(this.f21774b));
            jSONObject.put("right", AbstractC1152y2.a(this.f21775c));
            jSONObject.put("bottom", AbstractC1152y2.a(this.f21776d));
            return jSONObject;
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return new JSONObject();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Nd)) {
            return false;
        }
        Nd nd2 = (Nd) obj;
        if (this.f21773a == nd2.f21773a && this.f21774b == nd2.f21774b && this.f21775c == nd2.f21775c && this.f21776d == nd2.f21776d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f21774b);
        int hashCode2 = Integer.hashCode(this.f21775c);
        return Integer.hashCode(this.f21776d) + ((hashCode2 + ((hashCode + (Integer.hashCode(this.f21773a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Insets(left=" + this.f21773a + ", top=" + this.f21774b + ", right=" + this.f21775c + ", bottom=" + this.f21776d + ')';
    }
}
