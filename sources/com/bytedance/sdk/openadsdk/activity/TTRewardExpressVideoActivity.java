package com.bytedance.sdk.openadsdk.activity;

import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.Ry.FtF;
import com.bytedance.sdk.openadsdk.component.reward.view.jC;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.yN;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import y3.c;
/* loaded from: classes.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ACI() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public boolean Ry(long j10, boolean z10) {
        ISU isu;
        jC jCVar = this.tU.utO;
        if (jCVar != null && jCVar.Ry() != null) {
            isu = this.tU.utO.Ry().getAdShowTime();
        } else {
            isu = new ISU();
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        ry.pIU.Ry(ry.utO.tU(), isu);
        HashMap hashMap = new HashMap();
        jC jCVar2 = this.tU.utO;
        if (jCVar2 != null) {
            hashMap.put("dynamic_show_type", Integer.valueOf(jCVar2.QM()));
            JSONObject Ry = this.tU.utO.Ry((JSONObject) null);
            if (Ry != null) {
                Iterator<String> keys = Ry.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        hashMap.put(next, Ry.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        this.tU.pIU.Ry(new c.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity.1
            boolean Ry;

            @Override // y3.c.b
            public void Ry(long j11, int i10) {
                if (this.Ry) {
                    return;
                }
                this.Ry = true;
                TTRewardExpressVideoActivity.this.LbE.removeMessages(300);
                TTRewardExpressVideoActivity.this.kj();
                TTRewardExpressVideoActivity.this.tU.pIU.Ry(j11, j11);
                TTRewardExpressVideoActivity.this.tU.utO.tU(true);
                if (TTRewardExpressVideoActivity.this.tU.tU.ACI() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTRewardExpressVideoActivity.this.tU;
                    if (ry2.zJ) {
                        ry2.qv.zJ().LbE();
                        yN.tU();
                    }
                }
                if (TTRewardExpressVideoActivity.this.tU.tU.ACI() == 21 && !TTRewardExpressVideoActivity.this.tU.tU.QlQ()) {
                    TTRewardExpressVideoActivity.this.tU.tU.tU(true);
                    TTRewardExpressVideoActivity.this.tU.NpP.FtF();
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = TTRewardExpressVideoActivity.this.tU;
                if (ry3.zJ) {
                    if (ry3.tU.Pcd()) {
                        if (TTRewardExpressVideoActivity.this.tU.utO.QM() == 1) {
                            TTRewardExpressVideoActivity.this.tU.xD.zJ();
                        }
                    } else {
                        TTRewardExpressVideoActivity.this.Ry(false, 5);
                        if (!vv.QlQ(TTRewardExpressVideoActivity.this.tU.tU)) {
                            TTRewardExpressVideoActivity.this.tU.pIU.Ry("skip", true);
                        }
                    }
                } else if (ry3.tU.Pcd()) {
                    if (TTRewardExpressVideoActivity.this.tU.utO.QM() == 1) {
                        TTRewardExpressVideoActivity.this.tU.xD.zJ();
                    }
                } else {
                    if (!vv.QlQ(TTRewardExpressVideoActivity.this.tU.tU)) {
                        TTRewardExpressVideoActivity.this.tU.pIU.Ry("skip", true);
                    }
                    TTRewardExpressVideoActivity.this.finish();
                }
                ((TTRewardVideoActivity) TTRewardExpressVideoActivity.this).AC = (int) (System.currentTimeMillis() / 1000);
                TTRewardExpressVideoActivity.this.vv();
            }

            @Override // y3.c.b
            public void tU(long j11, int i10) {
                TTRewardExpressVideoActivity.this.LbE.removeMessages(300);
                if (TTRewardExpressVideoActivity.this.tU.pIU.tU()) {
                    TTRewardExpressVideoActivity.this.yN();
                    return;
                }
                TTRewardExpressVideoActivity.this.vv();
                TTRewardExpressVideoActivity.this.tU.pIU.yN();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.tU.zJ) {
                    tTRewardExpressVideoActivity.Ry(false, 3);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                TTRewardExpressVideoActivity.this.tU.utO.Ry(true);
                FtF ftF = TTRewardExpressVideoActivity.this.tU.pIU;
                ftF.Ry(1 ^ ftF.VgX(), 2);
            }

            @Override // y3.c.b
            public void Ry() {
                TTRewardExpressVideoActivity.this.LbE.removeMessages(300);
                TTRewardExpressVideoActivity.this.kj();
                TTRewardExpressVideoActivity.this.vv();
                TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                if (tTRewardExpressVideoActivity.tU.zJ) {
                    tTRewardExpressVideoActivity.Ry(false, 6);
                } else {
                    tTRewardExpressVideoActivity.finish();
                }
                FtF ftF = TTRewardExpressVideoActivity.this.tU.pIU;
                ftF.Ry(!ftF.VgX(), !TTRewardExpressVideoActivity.this.tU.pIU.VgX());
                TTRewardExpressVideoActivity.this.tU.pIU.yN();
            }

            @Override // y3.c.b
            public void Ry(long j11, long j12) {
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTRewardExpressVideoActivity.this.tU;
                if (!ry2.nvZ && ry2.pIU.tU()) {
                    TTRewardExpressVideoActivity.this.tU.pIU.kj();
                }
                if (TTRewardExpressVideoActivity.this.tU.BOt.get()) {
                    return;
                }
                TTRewardExpressVideoActivity.this.LbE.removeMessages(300);
                if (j11 != TTRewardExpressVideoActivity.this.tU.pIU.jC()) {
                    TTRewardExpressVideoActivity.this.kj();
                }
                if (TTRewardExpressVideoActivity.this.tU.pIU.tU()) {
                    TTRewardExpressVideoActivity.this.tU.pIU.Ry(j11, j12);
                    int BOt = com.bytedance.sdk.openadsdk.core.FtF.LbE().BOt(String.valueOf(TTRewardExpressVideoActivity.this.tU.KN));
                    boolean z11 = TTRewardExpressVideoActivity.this.tU.utO.jC() && BOt >= 0;
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity = TTRewardExpressVideoActivity.this;
                    long j13 = j11 / 1000;
                    tTRewardExpressVideoActivity.KN = (int) (tTRewardExpressVideoActivity.tU.pIU.bi() - j13);
                    int i10 = (int) j13;
                    if ((TTRewardExpressVideoActivity.this.tU.f10828ri.get() || TTRewardExpressVideoActivity.this.tU.jOT.get()) && TTRewardExpressVideoActivity.this.tU.pIU.tU()) {
                        TTRewardExpressVideoActivity.this.tU.pIU.kj();
                    }
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity2 = TTRewardExpressVideoActivity.this;
                    int i11 = tTRewardExpressVideoActivity2.KN;
                    if (i11 >= 0) {
                        tTRewardExpressVideoActivity2.tU.xD.Ry(String.valueOf(i11), null);
                    }
                    TTRewardExpressVideoActivity.this.tU.NpP.LbE(i10);
                    TTRewardExpressVideoActivity.this.Ry(j11, j12);
                    jC jCVar3 = TTRewardExpressVideoActivity.this.tU.utO;
                    if (jCVar3 != null && jCVar3.Ry() != null) {
                        TTRewardExpressVideoActivity.this.tU.utO.Ry().setTime(String.valueOf(TTRewardExpressVideoActivity.this.KN), i10, 0, false);
                    }
                    TTRewardExpressVideoActivity tTRewardExpressVideoActivity3 = TTRewardExpressVideoActivity.this;
                    if (tTRewardExpressVideoActivity3.KN > 0) {
                        if (z11 && i10 >= BOt && tTRewardExpressVideoActivity3.tU.tU.ACI() != 5 && TTRewardExpressVideoActivity.this.tU.tU.ACI() != 33) {
                            TTRewardExpressVideoActivity.this.tU.Ry(true);
                            TTRewardExpressVideoActivity tTRewardExpressVideoActivity4 = TTRewardExpressVideoActivity.this;
                            tTRewardExpressVideoActivity4.tU.xD.Ry(String.valueOf(tTRewardExpressVideoActivity4.KN), TTAdDislikeToast.getSkipText());
                            TTRewardExpressVideoActivity.this.tU.xD.QlQ(true);
                            return;
                        }
                        TTRewardExpressVideoActivity tTRewardExpressVideoActivity5 = TTRewardExpressVideoActivity.this;
                        tTRewardExpressVideoActivity5.tU.xD.Ry(String.valueOf(tTRewardExpressVideoActivity5.KN), null);
                    }
                }
            }
        });
        boolean Ry2 = this.tU.pIU.Ry(j10, z10, hashMap, this.zJ);
        if (Ry2 && !z10) {
            ((TTRewardVideoActivity) this).jOT = (int) (System.currentTimeMillis() / 1000);
        }
        return Ry2;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void zJ() {
    }
}
