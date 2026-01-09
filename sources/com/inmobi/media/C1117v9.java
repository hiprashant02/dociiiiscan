package com.inmobi.media;

import com.google.ads.mediation.AbstractAdViewAdapter;
import java.util.HashMap;
/* renamed from: com.inmobi.media.v9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1117v9 extends C0973l9 {

    /* renamed from: y  reason: collision with root package name */
    public final C1103u9 f23054y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1117v9(C1103u9 novatiqData, InterfaceC0879f5 interfaceC0879f5) {
        super(novatiqData.f23034c.getBeaconUrl(), interfaceC0879f5);
        kotlin.jvm.internal.r.g(novatiqData, "novatiqData");
        this.f23054y = novatiqData;
        this.f22680t = false;
        this.f22681u = false;
        this.f22684x = false;
    }

    @Override // com.inmobi.media.C0973l9
    public final void f() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22665e;
        if (interfaceC0879f5 != null) {
            this.f23054y.getClass();
            ((C0894g5) interfaceC0879f5).a("Novatiq", "preparing Novatiq request with data - hyperId - " + this.f23054y.f23032a + " - sspHost - " + this.f23054y.f23033b + " - pubId - inmobi");
        }
        super.f();
        HashMap hashMap = this.f22670j;
        if (hashMap != null) {
            hashMap.put("sptoken", this.f23054y.f23032a);
        }
        HashMap hashMap2 = this.f22670j;
        if (hashMap2 != null) {
            this.f23054y.getClass();
            hashMap2.put("sspid", "i6i");
        }
        HashMap hashMap3 = this.f22670j;
        if (hashMap3 != null) {
            hashMap3.put("ssphost", this.f23054y.f23033b);
        }
        HashMap hashMap4 = this.f22670j;
        if (hashMap4 != null) {
            this.f23054y.getClass();
            hashMap4.put(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "inmobi");
        }
    }
}
