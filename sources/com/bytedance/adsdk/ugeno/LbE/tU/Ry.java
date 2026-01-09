package com.bytedance.adsdk.ugeno.LbE.tU;

import com.bytedance.adsdk.ugeno.LbE.tU;
import com.vungle.ads.internal.presenter.i;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class Ry {
    public static final HashSet<String> Ry = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", i.CLOSE, "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    protected String ISU;
    protected Map<String, String> KN;
    protected String LbE;
    protected String QlQ;
    protected tU.Ry tU;
    protected com.bytedance.adsdk.ugeno.tU.zJ zJ;

    /* renamed from: com.bytedance.adsdk.ugeno.LbE.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0174Ry {
        public static Ry Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, tU.Ry ry) {
            if (ry == null) {
                return null;
            }
            String tU = ry.tU();
            if (Ry.Ry.contains(tU)) {
                return new zJ(zJVar, str, ry);
            }
            tU.hashCode();
            if (!tU.equals("update")) {
                if (!tU.equals("emit")) {
                    return null;
                }
                return new tU(zJVar, str, ry);
            }
            return new LbE(zJVar, str, ry);
        }
    }

    public Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, tU.Ry ry) {
        this.zJ = zJVar;
        this.tU = ry;
        this.ISU = str;
        tU();
    }

    private void tU() {
        tU.Ry ry = this.tU;
        if (ry == null) {
            return;
        }
        this.LbE = ry.Ry();
        this.QlQ = this.tU.tU();
        this.KN = this.tU.zJ();
    }

    public abstract void Ry();
}
