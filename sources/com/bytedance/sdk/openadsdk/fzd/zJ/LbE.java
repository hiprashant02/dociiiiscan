package com.bytedance.sdk.openadsdk.fzd.zJ;
/* loaded from: classes.dex */
class LbE implements tU {
    private static volatile LbE Ry;

    private LbE() {
    }

    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.tU
    public void Ry(com.bytedance.sdk.openadsdk.fzd.tU tUVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.fzd.zJ.tU
    public void Ry(com.bytedance.sdk.openadsdk.fzd.tU tUVar, boolean z10) {
    }

    public static LbE Ry() {
        if (Ry == null) {
            synchronized (LbE.class) {
                if (Ry == null) {
                    Ry = new LbE();
                }
            }
        }
        return Ry;
    }
}
