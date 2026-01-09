package com.inmobi.media;

import android.util.Base64;
import com.box.androidsdk.content.models.BoxEvent;
import java.util.BitSet;
/* loaded from: classes4.dex */
public final class Y1 {

    /* renamed from: a  reason: collision with root package name */
    public BitSet f22095a;

    public final void a(String b64String) {
        byte[] value;
        BitSet bitSet;
        kotlin.jvm.internal.r.g(b64String, "b64String");
        try {
            value = Base64.decode(b64String, 0);
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            value = null;
        }
        if (value != null) {
            kotlin.jvm.internal.r.g(value, "value");
            if (E3.f21428a.F()) {
                bitSet = BitSet.valueOf(value);
            } else {
                kotlin.jvm.internal.r.g(value, "<this>");
                BitSet bitSet2 = new BitSet(value.length * 8);
                int i10 = 0;
                for (byte b10 : value) {
                    int i11 = 0;
                    while (i11 < 8) {
                        boolean z10 = true;
                        int i12 = i10 + 1;
                        if (((b10 >> ((byte) i11)) & 1) != 1) {
                            z10 = false;
                        }
                        bitSet2.set(i10, z10);
                        i11++;
                        i10 = i12;
                    }
                }
                bitSet = bitSet2;
            }
            this.f22095a = bitSet;
        }
    }
}
