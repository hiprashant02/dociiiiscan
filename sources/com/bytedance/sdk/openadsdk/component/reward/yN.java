package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class yN implements TTClientBidding {
    private final KN Ry;

    /* JADX INFO: Access modifiers changed from: package-private */
    public yN(Context context, com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        this.Ry = new KN(context, ry);
    }

    public KN Ry() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d10, String str, String str2) {
        this.Ry.loss(d10, str, str2);
    }

    public void tU() {
        this.Ry.Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d10) {
        this.Ry.win(d10);
    }

    public void Ry(boolean z10) {
        this.Ry.Ry(z10);
    }
}
