package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdService;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.o5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC1014o5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JSONObject f22790a;

    public RunnableC1014o5(JSONObject jSONObject) {
        this.f22790a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        Boolean c10 = Jc.f21599a.c();
        if (c10 != null) {
            z10 = c10.booleanValue();
        } else {
            z10 = true;
        }
        if (z10) {
            InMobiUnifiedIdService.reset();
        }
        if (z10) {
            return;
        }
        AbstractC1099u5.a(this.f22790a);
    }
}
