package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import com.box.androidsdk.content.models.BoxError;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.MSB;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.b9;
import com.ironsource.cc;
import com.ironsource.da;
import com.ironsource.ge;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.t;
import com.ironsource.zk;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w3.b;
import zendesk.core.Constants;
/* loaded from: classes.dex */
public class ri implements vv<com.bytedance.sdk.openadsdk.LbE.Ry> {
    private final Context Ry;

    /* loaded from: classes.dex */
    public static class tU {
        public final int Ry;
        public final boolean tU;
        public final com.bytedance.sdk.openadsdk.core.model.VgX zJ;

        private tU(int i10, boolean z10, com.bytedance.sdk.openadsdk.core.model.VgX vgX) {
            this.Ry = i10;
            this.tU = z10;
            this.zJ = vgX;
        }

        public static tU Ry(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt("code");
            boolean optBoolean = jSONObject.optBoolean("verify");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.VgX vgX = new com.bytedance.sdk.openadsdk.core.model.VgX();
            if (optJSONObject != null) {
                try {
                    vgX.Ry(optJSONObject.optInt("reason"));
                    vgX.tU(optJSONObject.optInt("corp_type"));
                    vgX.zJ(optJSONObject.optInt("reward_amount"));
                    vgX.Ry(optJSONObject.optString("reward_name"));
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", th2.getMessage());
                }
            }
            return new tU(optInt, optBoolean, vgX);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ri(Context context) {
        this.Ry = context;
    }

    @DungeonFlag
    private void KN(JSONObject jSONObject) {
        try {
            jSONObject.put(b9.h.V, xD.QlQ());
            jSONObject.put("version_code", xD.KN());
            jSONObject.put("version", xD.ISU());
        } catch (Exception unused) {
        }
    }

    private boolean LbE(String str) {
        if (com.bytedance.sdk.openadsdk.core.ISU.tU.Ry()) {
            return true;
        }
        if (com.bytedance.sdk.openadsdk.core.ISU.tU.Ry(str)) {
            String tU2 = com.bytedance.sdk.openadsdk.core.ISU.tU.tU();
            if (!TextUtils.isEmpty(tU2)) {
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(tU2, System.currentTimeMillis());
            }
            return true;
        }
        return false;
    }

    private boolean QlQ(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optString("message").equalsIgnoreCase("success");
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v5 */
    public void tU(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.eJ eJVar, final int i10, final vv.Ry ry) {
        com.bytedance.sdk.component.ISU.tU tUVar;
        String str;
        ?? r20;
        if (!FtF.LbE().Sp()) {
            ry.Ry(40060, jC.Ry(40060));
            return;
        }
        boolean zJ = com.bytedance.sdk.openadsdk.ri.Ry.zJ();
        if (!zJ) {
            fzd.KN();
        }
        final com.bytedance.sdk.openadsdk.core.model.tU tUVar2 = new com.bytedance.sdk.openadsdk.core.model.tU();
        tUVar2.Ry(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.AC.Ry()) {
            if (ry != null) {
                ry.Ry(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
                tUVar2.Ry(1000);
                com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar2);
            }
        } else if (!FtF.LbE().cD()) {
            if (ry != null) {
                ry.Ry(-16, jC.Ry(-16));
                tUVar2.Ry(1001);
                com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar2);
            }
        } else if (ry != null) {
            if (LbE(adSlot.getCodeId())) {
                ry.Ry(-8, jC.Ry(-8));
            } else if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !eJVar.KN) {
                tUVar2.tU(2);
                tUVar2.Ry(adSlot.getBidAdm());
                if (com.bytedance.sdk.component.utils.AC.LbE()) {
                    b.a(adSlot.getBidAdm());
                }
                if (FtF.LbE().nvZ() && VgX.Ry().ISU() == 1) {
                    xD.Ry("Pangle_Debug_Mode", adSlot.getBidAdm(), this.Ry);
                }
                try {
                    JSONObject Ry2 = Ry(new JSONObject(adSlot.getBidAdm()));
                    if (Ry2 == null) {
                        Ry(ry, tUVar2);
                        return;
                    }
                    Ry Ry3 = Ry.Ry(Ry2, adSlot, eJVar, tUVar2);
                    tUVar2.Ry(Ry3.BOt);
                    AC.Ry(this.Ry, Ry3.QM);
                    int i11 = Ry3.LbE;
                    if (i11 != 20000) {
                        ry.Ry(i11, Ry3.QlQ);
                        tUVar2.Ry(Ry3.LbE);
                        com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar2);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.model.Ry ry2 = Ry3.jC;
                    if (ry2 == null) {
                        Ry(ry, tUVar2);
                        return;
                    }
                    if (ry2.LbE() != null && Ry3.jC.LbE().size() > 0) {
                        com.bytedance.sdk.openadsdk.fzd.zJ.Ry(Ry3.jC.LbE().get(0));
                    }
                    Ry3.jC.zJ(Ry2.toString());
                    ry.Ry(Ry3.jC, tUVar2);
                    Map<String, com.bytedance.sdk.openadsdk.core.model.vv> Ry4 = com.bytedance.sdk.openadsdk.core.model.Ry.Ry(Ry3.jC);
                    if (Ry4 != null) {
                        com.bytedance.sdk.openadsdk.ISU.tU.Ry().Ry(Ry4);
                    }
                    Ry(Ry3.jC);
                    com.bytedance.sdk.openadsdk.core.LbE.Ry.Ry().Ry(Ry3.jC);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "get ad error: ", th2);
                    Ry(ry, tUVar2);
                }
            } else {
                JSONObject Ry5 = Ry(adSlot, eJVar, i10);
                if (Ry5 == null) {
                    ry.Ry(-9, jC.Ry(-9));
                    tUVar2.Ry(-9);
                    com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar2);
                    return;
                }
                if (FtF.LbE().nvZ() && VgX.Ry().ISU() == 1) {
                    xD.Ry("Pangle_Debug_Mode", Ry5.toString(), this.Ry);
                }
                final String Ry6 = xD.Ry(adSlot.getBiddingTokens() != null ? "/api/ad/union/mediation/get_ads/" : "/api/ad/union/sdk/get_ads/", true);
                com.bytedance.sdk.component.ISU.tU.LbE tU2 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
                final com.bytedance.sdk.openadsdk.fzd.Ry.KN kn2 = new com.bytedance.sdk.openadsdk.fzd.Ry.KN(2);
                try {
                    String Ry7 = com.bytedance.sdk.openadsdk.jC.LbE.Ry(tU2, Ry6);
                    tU2.tU(Ry7);
                    kn2.Ry(Ry7);
                } catch (Exception unused) {
                }
                tU2.Ry(Ry5.toString(), FtF.LbE().FtF());
                kn2.Ry(tU2.LbE()).Ry();
                Map<String, String> Ry8 = com.bytedance.sdk.openadsdk.core.QM.zJ.Ry(Ry6, Ry5.toString());
                if (Ry8 != null && Ry8.size() > 0) {
                    for (String str2 : Ry8.keySet()) {
                        try {
                            tU2.tU(str2, Ry8.get(str2));
                        } catch (Exception e10) {
                            com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e10.getMessage());
                        }
                    }
                }
                try {
                    tU2.tU(Constants.USER_AGENT_HEADER_KEY, xD.zJ());
                    Ry(tU2, Ry5);
                } catch (Exception unused2) {
                }
                final MSB tU3 = MSB.tU();
                final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
                boolean z10 = QM.tU().FtF() && requestExtraMap != 0;
                if (z10) {
                    requestExtraMap.put("pgad_start", tU3);
                }
                if (adSlot.getBiddingTokens() != null) {
                    Ry(adSlot, eJVar, tU2, requestExtraMap, z10, tU3, ry);
                    return;
                }
                tU2.Ry(10);
                tU2.Ry("get_ad");
                com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.8
                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                        ry3.tU("get_ad");
                        ry3.zJ(adSlot.getCodeId());
                        ry3.LbE(xD.zJ(adSlot.getDurationSlotType()));
                        return ry3;
                    }
                });
                if (com.bytedance.sdk.component.utils.AC.LbE()) {
                    Thread.currentThread().getName();
                }
                if (!zJ) {
                    final boolean z11 = z10;
                    tU2.Ry(new com.bytedance.sdk.component.ISU.Ry.tU() { // from class: com.bytedance.sdk.openadsdk.core.ri.9
                        @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                        public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar3) {
                            ri.this.Ry(Ry6, tUVar3, kn2, z11, requestExtraMap, tU3, adSlot, tUVar2, ry, eJVar, i10);
                        }

                        @Override // com.bytedance.sdk.component.ISU.Ry.tU
                        public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException, com.bytedance.sdk.component.ISU.tU tUVar3) {
                            ri.this.Ry(Ry6, iOException, tUVar3, adSlot, kn2, z11, requestExtraMap, ry, tUVar2);
                        }
                    });
                    return;
                }
                try {
                    tUVar = tU2.Ry();
                    if (tUVar == null) {
                        str = null;
                        r20 = 5001;
                        tUVar = new com.bytedance.sdk.component.ISU.tU(false, IronSourceConstants.errorCode_biddingDataException, "RequestBody is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L);
                    }
                    com.bytedance.sdk.component.ISU.tU tUVar3 = tUVar;
                    try {
                        if (tUVar3.KN()) {
                            Ry(Ry6, tUVar3, kn2, z10, requestExtraMap, tU3, adSlot, tUVar2, ry, eJVar, i10);
                        } else {
                            Ry(Ry6, new IOException(tUVar3.tU()), tUVar3, adSlot, kn2, z10, requestExtraMap, ry, tUVar2);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Ry(str, new IOException(th.getMessage()), new com.bytedance.sdk.component.ISU.tU(false, IronSourceConstants.errorCode_isReadyException, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot, (com.bytedance.sdk.openadsdk.fzd.Ry.KN) tUVar, z10, requestExtraMap, ry, (com.bytedance.sdk.openadsdk.core.model.tU) r20);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    tUVar = kn2;
                    str = Ry6;
                    r20 = tUVar2;
                }
            }
        }
    }

    private boolean zJ(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private byte[] QlQ(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e10) {
                        e = e10;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e11) {
                com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e11.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes(cc.N));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e12) {
                    com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e12.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e13) {
                e = e13;
                gZIPOutputStream2 = gZIPOutputStream;
                com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e14) {
                        com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e14.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    bArr = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                gZIPOutputStream2 = gZIPOutputStream;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e15) {
                        com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e15.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e16) {
                        com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e16.toString());
                    }
                }
                throw th;
            }
        } catch (IOException e17) {
            e = e17;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
        return bArr;
    }

    @DungeonFlag
    private JSONObject zJ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", QM.tU().LbE());
            jSONObject.put("name", QM.tU().KN());
            KN(jSONObject);
            Context Ry2 = FtF.Ry();
            jSONObject.put("package_install_path", Ry2 != null ? Ry2.getPackageResourcePath() : "");
            jSONObject.put("is_paid_app", QM.tU().jOT());
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.tU.ISU());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - fzd.Ry()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.QM(this.Ry));
            int i10 = 0;
            jSONObject.put("is_init", fzd.QlQ() ? 1 : 0);
            if (Ry2 != null) {
                int rotation = ((WindowManager) Ry2.getSystemService("window")).getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    i10 = 1;
                } else if (rotation == 1) {
                    i10 = 3;
                } else if (rotation == 2) {
                    i10 = 2;
                } else if (rotation == 3) {
                    i10 = 4;
                }
                jSONObject.put("orientation_support", new JSONArray().put(i10));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private Map<String, String> LbE(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=utf-8");
        if (zJ(jSONObject)) {
            hashMap.put("Content-Encoding", "union_sdk_encode");
        }
        return hashMap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:1|(2:2|3)|(16:8|9|(1:(1:14))(2:43|(1:(1:48))(2:49|(1:54)))|15|16|(1:19)|(1:24)|25|(1:27)(1:41)|28|(1:31)|32|(1:34)|35|(1:37)|39)|55|9|(0)(0)|15|16|(1:19)|(2:22|24)|25|(0)(0)|28|(1:31)|32|(0)|35|(0)|39) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0151 A[Catch: all -> 0x0176, TryCatch #1 {all -> 0x0176, blocks: (B:3:0x000d, B:5:0x0014, B:8:0x001d, B:13:0x002b, B:15:0x002f, B:33:0x0077, B:35:0x007d, B:36:0x00a9, B:40:0x00c3, B:43:0x0132, B:44:0x0142, B:46:0x0151, B:47:0x015e, B:49:0x016d, B:19:0x0039, B:21:0x003d, B:25:0x0046, B:27:0x004a, B:9:0x0020), top: B:57:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d A[Catch: all -> 0x0176, TRY_LEAVE, TryCatch #1 {all -> 0x0176, blocks: (B:3:0x000d, B:5:0x0014, B:8:0x001d, B:13:0x002b, B:15:0x002f, B:33:0x0077, B:35:0x007d, B:36:0x00a9, B:40:0x00c3, B:43:0x0132, B:44:0x0142, B:46:0x0151, B:47:0x015e, B:49:0x016d, B:19:0x0039, B:21:0x003d, B:25:0x0046, B:27:0x004a, B:9:0x0020), top: B:57:0x000d }] */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject Ry(com.bytedance.sdk.openadsdk.AdSlot r13, com.bytedance.sdk.openadsdk.core.model.eJ r14, int r15) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ri.Ry(com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.eJ, int):org.json.JSONObject");
    }

    /* loaded from: classes.dex */
    public static class Ry {
        final ArrayList<Integer> BOt;
        final String ISU;
        final int KN;
        final int LbE;
        final String QM;
        final String QlQ;
        final int Ry;
        public final com.bytedance.sdk.openadsdk.core.model.Ry jC;
        final long tU;
        final long zJ;

        private Ry(String str, int i10, int i11, String str2, int i12, String str3, com.bytedance.sdk.openadsdk.core.model.Ry ry, long j10, long j11, ArrayList<Integer> arrayList) {
            this.Ry = i10;
            this.LbE = i11;
            this.QlQ = str2;
            this.ISU = str3;
            this.jC = ry;
            this.QM = str;
            this.KN = i12;
            this.tU = j10;
            this.zJ = j11;
            this.BOt = arrayList;
        }

        public static Ry Ry(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.eJ eJVar, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
            Object obj;
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString("desc");
            String optString3 = jSONObject.optString(BoxError.FIELD_REQUEST_ID);
            int optInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.Ry, ArrayList<Integer>> Ry = com.bytedance.sdk.openadsdk.core.tU.Ry(jSONObject, adSlot, eJVar, tUVar);
            if (Ry != null && (obj = Ry.first) != null) {
                ((com.bytedance.sdk.openadsdk.core.model.Ry) obj).Ry(jSONObject.optLong("request_after"));
            }
            if (Ry == null) {
                return new Ry(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
            }
            return new Ry(optString, optInt, optInt2, optString2, optInt3, optString3, (com.bytedance.sdk.openadsdk.core.model.Ry) Ry.first, optLong, optLong2, (ArrayList) Ry.second);
        }

        public static Ry Ry(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.eJ eJVar) {
            JSONArray jSONArray;
            int i10;
            String str;
            long j10;
            long j11;
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString("desc");
            String optString3 = jSONObject.optString(BoxError.FIELD_REQUEST_ID);
            int optInt3 = jSONObject.optInt("reason");
            if (adSlot != null && adSlot.getBiddingTokens() != null) {
                JSONArray optJSONArray = jSONObject.optJSONArray("adn_bid_result");
                com.bytedance.sdk.openadsdk.core.model.Ry ry = new com.bytedance.sdk.openadsdk.core.model.Ry();
                if (optJSONArray != null) {
                    int i11 = 0;
                    while (i11 < optJSONArray.length()) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i11);
                        if (optJSONObject != null) {
                            String optString4 = optJSONObject.optString("name");
                            String optString5 = optJSONObject.optString("render_data");
                            jSONArray = optJSONArray;
                            String optString6 = optJSONObject.optString("price");
                            j11 = optLong2;
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("win_notice");
                            JSONArray optJSONArray3 = optJSONObject.optJSONArray("loss_notice");
                            j10 = optLong;
                            String optString7 = optJSONObject.optString("cid");
                            String optString8 = optJSONObject.optString("crid");
                            str = optString3;
                            JSONArray optJSONArray4 = optJSONObject.optJSONArray("adomain");
                            i10 = optInt3;
                            String optString9 = optJSONObject.optString("adn_response_id");
                            com.bytedance.sdk.openadsdk.core.model.jC jCVar = new com.bytedance.sdk.openadsdk.core.model.jC();
                            jCVar.Ry(optString4);
                            jCVar.tU(optString5);
                            jCVar.zJ(optString6);
                            jCVar.LbE(optString7);
                            jCVar.QlQ(optString8);
                            jCVar.KN(optString9);
                            if (optJSONArray4 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i12 = 0; i12 < optJSONArray4.length(); i12++) {
                                    arrayList.add(optJSONArray4.optString(i12));
                                }
                                jCVar.zJ(arrayList);
                            }
                            if (optJSONArray2 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (int i13 = 0; i13 < optJSONArray2.length(); i13++) {
                                    arrayList2.add(optJSONArray2.optString(i13));
                                }
                                jCVar.Ry(arrayList2);
                            }
                            if (optJSONArray3 != null) {
                                ArrayList arrayList3 = new ArrayList();
                                for (int i14 = 0; i14 < optJSONArray3.length(); i14++) {
                                    arrayList3.add(optJSONArray3.optString(i14));
                                }
                                jCVar.tU(arrayList3);
                            }
                            ry.Ry(jCVar);
                        } else {
                            jSONArray = optJSONArray;
                            i10 = optInt3;
                            str = optString3;
                            j10 = optLong;
                            j11 = optLong2;
                        }
                        i11++;
                        optJSONArray = jSONArray;
                        optString3 = str;
                        optLong2 = j11;
                        optLong = j10;
                        optInt3 = i10;
                    }
                }
                return new Ry(optString, optInt, optInt2, optString2, optInt3, optString3, ry, optLong, optLong2, null);
            }
            return new Ry(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
        }
    }

    public static JSONArray zJ(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry> Ry2 = com.bytedance.sdk.openadsdk.core.jOT.Ry.tU.Ry().Ry(str);
            if (Ry2 != null && Ry2.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.jOT.Ry.Ry ry : Ry2) {
                    if (ry != null && !TextUtils.isEmpty(ry.QlQ())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] split = ry.Ry().split("_");
                        if (split.length == 2) {
                            jSONObject.put("id", split[1]);
                            jSONObject.put("md5", ry.tU());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "getUgenParentTplIds: ", e10);
            return null;
        }
    }

    private void Ry(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.eJ eJVar) {
        JSONArray jSONArray;
        if (eJVar != null && (jSONArray = eJVar.QlQ) != null) {
            try {
                jSONObject.put("source_temai_product_ids", jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public void Ry(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.eJ eJVar, final int i10, vv.Ry ry) {
        final com.bytedance.sdk.openadsdk.core.Ry.Ry ry2 = new com.bytedance.sdk.openadsdk.core.Ry.Ry(ry, adSlot);
        if (eJVar != null && (eJVar.tU == 2 || eJVar.zJ == 2 || eJVar.LbE == 2)) {
            adSlot.setPreload(true);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            fzd.tU().post(new com.bytedance.sdk.component.jC.jC("getAd") { // from class: com.bytedance.sdk.openadsdk.core.ri.1
                @Override // java.lang.Runnable
                public void run() {
                    ri.this.tU(adSlot, eJVar, i10, ry2);
                }
            });
        } else {
            tU(adSlot, eJVar, i10, ry2);
        }
        if (com.bytedance.sdk.openadsdk.ri.Ry.zJ()) {
            fzd.ISU();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(String str, IOException iOException, com.bytedance.sdk.component.ISU.tU tUVar, final AdSlot adSlot, com.bytedance.sdk.openadsdk.fzd.Ry.KN kn2, boolean z10, Map<String, Object> map, vv.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar2) {
        String message;
        int i10;
        com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.10
            @Override // com.bytedance.sdk.openadsdk.pjf.LbE
            public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                com.bytedance.sdk.openadsdk.pjf.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                ry2.tU("get_ad");
                ry2.zJ(adSlot.getCodeId());
                ry2.LbE(xD.zJ(adSlot.getDurationSlotType()));
                ry2.Ry(BuildConfig.VERSION_NAME);
                return ry2;
            }
        });
        kn2.tU();
        if (tUVar != null) {
            message = tUVar.tU();
        } else {
            message = iOException != null ? iOException.getMessage() : "";
        }
        MSB tU2 = MSB.tU();
        if (z10) {
            map.put("pgad_end", Long.valueOf(tU2.Ry));
        }
        if (FtF.LbE().nvZ() && VgX.Ry().ISU() == 1) {
            xD.Ry("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.Ry);
        }
        if (tUVar != null) {
            i10 = tUVar.Ry();
        } else {
            i10 = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION : IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD;
        }
        if (ry != null) {
            ry.Ry(i10, message);
        }
        tUVar2.Ry(i10);
        com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar2);
        com.bytedance.sdk.openadsdk.LbE.Ry.KN.zJ.incrementAndGet();
        com.bytedance.sdk.openadsdk.LbE.Ry.KN.Ry.incrementAndGet();
        com.bytedance.sdk.openadsdk.LbE.Ry.KN.ISU.incrementAndGet();
        com.bytedance.sdk.openadsdk.LbE.Ry.KN.QlQ();
        com.bytedance.sdk.openadsdk.LbE.Ry.KN.Ry(i10, message);
        com.bytedance.sdk.openadsdk.LbE.Ry.KN.zJ();
        kn2.LbE(message).Ry(false);
        com.bytedance.sdk.openadsdk.fzd.Ry.QlQ.Ry("get_ad", str, i10, message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0211 A[Catch: all -> 0x0284, TryCatch #2 {all -> 0x0284, blocks: (B:54:0x016e, B:56:0x0174, B:62:0x0188, B:66:0x0195, B:68:0x019c, B:70:0x01ad, B:72:0x01b3, B:74:0x01ce, B:77:0x01f6, B:79:0x0211, B:80:0x0218, B:82:0x0220, B:85:0x022e, B:69:0x01a5), top: B:109:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0220 A[Catch: all -> 0x0284, TryCatch #2 {all -> 0x0284, blocks: (B:54:0x016e, B:56:0x0174, B:62:0x0188, B:66:0x0195, B:68:0x019c, B:70:0x01ad, B:72:0x01b3, B:74:0x01ce, B:77:0x01f6, B:79:0x0211, B:80:0x0218, B:82:0x0220, B:85:0x022e, B:69:0x01a5), top: B:109:0x016e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(java.lang.String r29, com.bytedance.sdk.component.ISU.tU r30, com.bytedance.sdk.openadsdk.fzd.Ry.KN r31, boolean r32, java.util.Map<java.lang.String, java.lang.Object> r33, com.bytedance.sdk.openadsdk.utils.MSB r34, final com.bytedance.sdk.openadsdk.AdSlot r35, com.bytedance.sdk.openadsdk.core.model.tU r36, com.bytedance.sdk.openadsdk.core.vv.Ry r37, com.bytedance.sdk.openadsdk.core.model.eJ r38, int r39) {
        /*
            Method dump skipped, instructions count: 800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ri.Ry(java.lang.String, com.bytedance.sdk.component.ISU.tU, com.bytedance.sdk.openadsdk.fzd.Ry.KN, boolean, java.util.Map, com.bytedance.sdk.openadsdk.utils.MSB, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.tU, com.bytedance.sdk.openadsdk.core.vv$Ry, com.bytedance.sdk.openadsdk.core.model.eJ, int):void");
    }

    @DungeonFlag
    private JSONObject tU(String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(da.a.f23979d, System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("extra", str);
            jSONObject2.put("filter_words", Ry(list));
            jSONObject2.put("dislike_source", str4);
            if (com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().HVo() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                jSONObject2.put("creative_info", com.bytedance.sdk.component.utils.Ry.Ry(new JSONObject(str2)).toString());
                jSONObject2.put("feedback_type", 1);
                jSONObject2.put("user_description", str3);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private Map<String, String> tU() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
        return hashMap;
    }

    private static String tU(AdSlot adSlot) {
        String yN = QM.tU().yN();
        if (adSlot == null) {
            return TextUtils.isEmpty(yN) ? "" : yN;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(yN)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return yN;
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(userData);
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                if (jSONObject != null) {
                    hashSet.add(jSONObject.optString("name", null));
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(yN);
                int length2 = jSONArray2.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                    if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                        jSONArray.put(jSONObject2);
                    }
                }
                return jSONArray.toString();
            } catch (Throwable unused) {
                return userData;
            }
        } catch (Throwable unused2) {
            return yN;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String tU(int i10, String str) {
        Object obj;
        if (i10 == 3) {
            return com.bytedance.sdk.component.utils.Ry.zJ(str);
        }
        if (i10 == 4) {
            Pair<Integer, String> decryptType4 = PangleEncryptManager.decryptType4(str);
            if (decryptType4 != null && (obj = decryptType4.second) != null) {
                String str2 = (String) obj;
                kp.Ry(true);
                return str2;
            }
            kp.Ry(false);
            kp.Ry(2, PangleEncryptConstant.CryptDataScene.GET_ADS, decryptType4 != null ? ((Integer) decryptType4.first).intValue() : 0);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public com.bytedance.sdk.openadsdk.LbE.QlQ tU(JSONObject jSONObject) {
        boolean z10;
        boolean z11;
        int i10;
        String str = "error unknown";
        long currentTimeMillis = System.currentTimeMillis();
        if (!com.bytedance.sdk.openadsdk.core.settings.AC.Ry() || !FtF.LbE().Sp() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.openadsdk.fzd.Ry.KN kn2 = new com.bytedance.sdk.openadsdk.fzd.Ry.KN(4);
        com.bytedance.sdk.component.ISU.tU.LbE tU2 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
        boolean z12 = false;
        try {
            JSONObject Ry2 = Ry(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
            tU2.Ry(Ry2.toString(), FtF.LbE().FtF());
            String LbE = xD.LbE("/api/ad/union/sdk/stats/batch/");
            kn2.Ry(LbE).Ry(tU2.LbE()).Ry();
            tU2.tU(LbE);
            Ry(tU2, Ry2);
            tU2.tU(Constants.USER_AGENT_HEADER_KEY, xD.zJ());
            if (com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().akK()) {
                tU2.tU("_disable_retry", "1");
            }
            com.bytedance.sdk.component.ISU.tU Ry3 = tU2.Ry();
            try {
            } catch (Throwable unused) {
                z10 = false;
                z11 = false;
                i10 = 0;
            }
            if (Ry3 == null) {
                return new com.bytedance.sdk.openadsdk.LbE.QlQ(false, 0, "error unknown", false);
            }
            if (!Ry3.KN() || TextUtils.isEmpty(Ry3.LbE())) {
                z10 = false;
                z11 = false;
            } else {
                JSONObject jSONObject2 = new JSONObject(Ry3.LbE());
                int optInt = jSONObject2.optInt("code", -1);
                str = jSONObject2.optString("data", "");
                z10 = optInt == 20000;
                z11 = optInt == 60005;
            }
            try {
                i10 = Ry3.Ry();
                try {
                    if (!Ry3.KN()) {
                        str = Ry3.tU();
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                i10 = 0;
            }
            boolean z13 = Ry3 == null;
            if (!z13 && Ry3.KN()) {
                z12 = true;
            }
            kn2.Ry(z12).zJ(z13 ? null : Ry3.LbE()).Ry(z13 ? com.bytedance.sdk.openadsdk.fzd.Ry.KN.Ry : i10).LbE(z13 ? null : Ry3.tU());
            com.bytedance.sdk.openadsdk.LbE.Ry.Ry.Ry(com.bytedance.sdk.openadsdk.LbE.Ry.Ry.tU, z10, i10, System.currentTimeMillis() - currentTimeMillis);
            return new com.bytedance.sdk.openadsdk.LbE.QlQ(z10, i10, str, z11);
        } catch (Throwable unused4) {
            com.bytedance.sdk.openadsdk.LbE.Ry.Ry.Ry(com.bytedance.sdk.openadsdk.LbE.Ry.Ry.tU, false, 0, System.currentTimeMillis() - currentTimeMillis);
            return new com.bytedance.sdk.openadsdk.LbE.QlQ(false, 0, "error unknown", false);
        }
    }

    public static JSONArray tU(String str) {
        try {
            Set<String> tU2 = com.bytedance.sdk.component.adexpress.Ry.tU.tU.tU(str);
            if (tU2 != null && tU2.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (String str2 : tU2) {
                    com.bytedance.sdk.component.adexpress.Ry.zJ.tU Ry2 = com.bytedance.sdk.component.adexpress.Ry.tU.tU.Ry(str2);
                    if (Ry2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", Ry2.tU());
                        jSONObject.put("md5", Ry2.zJ());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "getParentTplIds: ", e10);
            return null;
        }
    }

    private void Ry(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.eJ eJVar, com.bytedance.sdk.component.ISU.tU.LbE lbE, final Map<String, Object> map, final boolean z10, final MSB msb, final vv.Ry ry) {
        lbE.Ry(new com.bytedance.sdk.component.ISU.Ry.tU() { // from class: com.bytedance.sdk.openadsdk.core.ri.13
            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                if (z10) {
                    map.put("pgad_end", msb);
                }
                if (tUVar == null || !tUVar.KN()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(tUVar.LbE());
                    if (FtF.LbE().nvZ() && VgX.Ry().ISU() == 1) {
                        xD.Ry("Pangle_Debug_Mode", jSONObject.toString(), ri.this.Ry);
                    }
                    JSONObject Ry2 = ri.this.Ry(jSONObject);
                    if (Ry2 == null) {
                        ry.Ry(-1, jC.Ry(-1));
                        return;
                    }
                    Ry Ry3 = Ry.Ry(Ry2, adSlot, eJVar);
                    if (Ry3.LbE != 20000) {
                        if (!FtF.LbE().gM() && Ry3.LbE == 40029) {
                            ry.Ry(-100, jC.Ry(-100));
                            return;
                        } else {
                            ry.Ry(Ry3.LbE, Ry3.QlQ);
                            return;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.model.Ry ry2 = Ry3.jC;
                    if (ry2 == null) {
                        ry.Ry(-1, jC.Ry(-1));
                        return;
                    }
                    ry2.zJ(Ry2.toString());
                    ry.Ry(Ry3.jC, new com.bytedance.sdk.openadsdk.core.model.tU());
                    ri.this.Ry(Ry3.jC);
                    com.bytedance.sdk.openadsdk.core.LbE.Ry.Ry().Ry(Ry3.jC);
                } catch (Throwable th2) {
                    com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "get ad error: ", th2);
                    ry.Ry(-1, jC.Ry(-1));
                }
            }

            @Override // com.bytedance.sdk.component.ISU.Ry.tU
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException, com.bytedance.sdk.component.ISU.tU tUVar) {
                MSB tU2 = MSB.tU();
                if (z10) {
                    map.put("pgad_end", Long.valueOf(tU2.Ry));
                }
                if (FtF.LbE().nvZ() && VgX.Ry().ISU() == 1) {
                    xD.Ry("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, ri.this.Ry);
                }
                if (tUVar != null) {
                    ry.Ry(tUVar.Ry(), tUVar.tU());
                } else {
                    ry.Ry(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, iOException != null ? iOException.getMessage() : "");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        List<com.bytedance.sdk.openadsdk.core.model.vv> LbE = ry.LbE();
        if (LbE == null || LbE.size() == 0) {
            return;
        }
        for (int i10 = 0; i10 < LbE.size(); i10++) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = LbE.get(i10);
            if (vvVar != null && vvVar.yN() == null) {
                Ry("", 0, 0, vvVar.FBi(), vvVar);
                Ry("", 0, 0, vvVar.pNK(), vvVar);
                List<com.bytedance.sdk.openadsdk.core.model.kj> fEc = vvVar.fEc();
                if (fEc != null && fEc.size() > 0) {
                    for (int i11 = 0; i11 < fEc.size(); i11++) {
                        Ry(vvVar, fEc.get(i11));
                    }
                }
                if (vvVar.Jl() != null) {
                    Ry(vvVar.Jl().c(), vvVar.Jl().L(), vvVar.Jl().G(), (com.bytedance.sdk.openadsdk.core.model.kj) null, vvVar);
                }
            }
        }
    }

    private void Ry(String str, int i10, int i11, com.bytedance.sdk.openadsdk.core.model.kj kjVar, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.QM.LbE.Ry(str).Ry(i10).tU(i11).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())).zJ(2).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, str, null), 4);
        } else if (kjVar == null) {
        } else {
            com.bytedance.sdk.openadsdk.QM.LbE.Ry(kjVar).zJ(2).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, kjVar.Ry(), null), 4);
        }
    }

    private void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, com.bytedance.sdk.openadsdk.core.model.kj kjVar) {
        if (kjVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.QM.LbE.Ry(kjVar).zJ(2).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, kjVar.Ry(), new com.bytedance.sdk.component.QlQ.pjf() { // from class: com.bytedance.sdk.openadsdk.core.ri.14
            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(int i10, String str, Throwable th2) {
            }

            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(com.bytedance.sdk.component.QlQ.jOT jot) {
            }
        }), 4);
    }

    private void Ry(com.bytedance.sdk.component.tU.Ry.BOt bOt, com.bytedance.sdk.openadsdk.core.model.eJ eJVar, MSB msb, MSB msb2, int i10, MSB msb3, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, boolean z10) {
        if (FtF.LbE().qH()) {
            JSONObject jSONObject = new JSONObject();
            long j10 = 0;
            if (eJVar != null) {
                try {
                    MSB msb4 = eJVar.QM;
                    if (msb4.Ry > 0) {
                        j10 = msb3.Ry(msb4);
                        Ry(bOt, eJVar, msb, msb2, i10, msb3, vvVar, str, z10, jSONObject, false);
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "load_ad_time", j10, jSONObject);
                    }
                } catch (Exception unused) {
                    return;
                }
            }
            Ry(bOt, eJVar, msb, msb2, i10, msb3, vvVar, str, z10, jSONObject, false);
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, str, "load_ad_time", j10, jSONObject);
        }
    }

    private static void Ry(com.bytedance.sdk.component.tU.Ry.BOt bOt, com.bytedance.sdk.openadsdk.core.model.eJ eJVar, MSB msb, MSB msb2, int i10, MSB msb3, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, boolean z10, JSONObject jSONObject, boolean z11) {
        if (eJVar != null) {
            MSB msb4 = eJVar.QM;
            if (msb4.Ry > 0) {
                jSONObject.put("client_start_time", msb.Ry(msb4));
            }
        }
        jSONObject.put("network_time", msb2.Ry(msb));
        jSONObject.put("sever_time", i10);
        jSONObject.put("client_end_time", msb3.Ry(msb2));
        if (z10) {
            jSONObject.put("is_choose_ad", true);
        }
        if (str.equals("open_ad")) {
            jSONObject.put("is_icon_only", vvVar.AK() ? 1 : 0);
        }
        if (vvVar != null) {
            jSONObject.put("render_control_type", vvVar.qv());
        }
        jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().zJ());
        jSONObject.put("sync_barrier_open", z11 ? 1 : 0);
        long j10 = bOt.tU;
        if (j10 > 0) {
            jSONObject.put("enqueue_2_run_ts", bOt.zJ - j10);
            jSONObject.put("run_2_connect_end_ts", bOt.QlQ - bOt.tU);
            jSONObject.put("connect_end_2_response_end_ts", bOt.KN - bOt.QlQ);
            jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - bOt.KN);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c A[Catch: all -> 0x0198, TRY_ENTER, TryCatch #1 {all -> 0x0198, blocks: (B:3:0x000c, B:6:0x0018, B:8:0x0031, B:11:0x003b, B:13:0x004f, B:15:0x0055, B:17:0x0059, B:19:0x005f, B:27:0x007c, B:35:0x00a8, B:36:0x00ac, B:39:0x00b4, B:43:0x00dd, B:45:0x00f8, B:47:0x00fe, B:49:0x0108, B:53:0x011b, B:68:0x0141, B:72:0x0149, B:76:0x0155, B:78:0x015b, B:80:0x015f, B:84:0x016b, B:86:0x0170, B:90:0x0183, B:87:0x0176, B:89:0x017c, B:83:0x0167, B:75:0x0151, B:60:0x012d, B:62:0x0133, B:41:0x00cc, B:28:0x008e, B:30:0x0094, B:31:0x009f, B:21:0x0067, B:23:0x0071), top: B:97:0x000c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[Catch: all -> 0x0198, TryCatch #1 {all -> 0x0198, blocks: (B:3:0x000c, B:6:0x0018, B:8:0x0031, B:11:0x003b, B:13:0x004f, B:15:0x0055, B:17:0x0059, B:19:0x005f, B:27:0x007c, B:35:0x00a8, B:36:0x00ac, B:39:0x00b4, B:43:0x00dd, B:45:0x00f8, B:47:0x00fe, B:49:0x0108, B:53:0x011b, B:68:0x0141, B:72:0x0149, B:76:0x0155, B:78:0x015b, B:80:0x015f, B:84:0x016b, B:86:0x0170, B:90:0x0183, B:87:0x0176, B:89:0x017c, B:83:0x0167, B:75:0x0151, B:60:0x012d, B:62:0x0133, B:41:0x00cc, B:28:0x008e, B:30:0x0094, B:31:0x009f, B:21:0x0067, B:23:0x0071), top: B:97:0x000c, inners: #0 }] */
    @Override // com.bytedance.sdk.openadsdk.core.vv
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.LbE.QlQ Ry(org.json.JSONObject r19, java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ri.Ry(org.json.JSONObject, java.lang.String, boolean):com.bytedance.sdk.openadsdk.LbE.QlQ");
    }

    private void Ry(Map<String, String> map, com.bytedance.sdk.component.ISU.tU.LbE lbE) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    lbE.tU(entry.getKey(), entry.getValue());
                } catch (Exception e10) {
                    com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "ADD header exceptopn", e10.getMessage());
                }
            }
        }
        try {
            lbE.tU(Constants.USER_AGENT_HEADER_KEY, xD.zJ());
        } catch (Exception e11) {
            com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "ADD header exceptopn", e11.getMessage());
        }
    }

    private void Ry(JSONObject jSONObject, boolean z10) {
        Object obj;
        if (QM.tU().FtF()) {
            try {
                jSONObject.getJSONObject("header").put(zk.f28659b, "4562");
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "reportETEvent error", e10.getMessage());
            }
            com.bytedance.sdk.component.ISU.tU.LbE tU2 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
            tU2.tU(xD.yN());
            byte[] bArr = null;
            if (z10) {
                com.bytedance.sdk.openadsdk.core.settings.KN vIB = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean Ry2 = vIB.Ry(cryptDataScene);
                byte[] QlQ = QlQ(jSONObject.toString());
                if (Ry2) {
                    Pair<Integer, byte[]> encryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(QlQ);
                    if (encryptType4WithoutBase64 != null && (obj = encryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        kp.tU(true);
                        bArr = (byte[]) obj;
                    } else {
                        int intValue = encryptType4WithoutBase64 != null ? ((Integer) encryptType4WithoutBase64.first).intValue() : 0;
                        kp.tU(false);
                        kp.Ry(1, cryptDataScene, intValue);
                    }
                }
                if (bArr != null) {
                    tU2.tU("Content-Encoding", "union_sdk_encode");
                    tU2.tU("x-pgli18n", "4");
                    tU2.Ry("application/octet-stream;tt-data=a", bArr);
                } else {
                    bArr = PangleEncryptManager.encryptV3(QlQ);
                    if (bArr != null) {
                        Ry(tU(), tU2);
                        tU2.Ry("application/octet-stream;tt-data=a", bArr);
                    } else {
                        com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", "V3 encrypt failed");
                    }
                }
            }
            if (bArr == null) {
                JSONObject Ry3 = com.bytedance.sdk.component.utils.Ry.Ry(jSONObject);
                if (zJ(Ry3)) {
                    jSONObject = Ry3;
                }
                Ry(LbE(jSONObject), tU2);
                tU2.Ry(jSONObject.toString(), FtF.LbE().FtF());
            }
            tU2.Ry(7);
            tU2.Ry("et_applog");
            tU2.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.ri.15
                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                    if (tUVar == null || !tUVar.KN()) {
                        return;
                    }
                    tUVar.LbE();
                }

                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public void Ry(String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject tU2;
        if (com.bytedance.sdk.openadsdk.core.settings.AC.Ry() && (tU2 = tU(str, list, str2, str3, str4)) != null) {
            com.bytedance.sdk.component.ISU.tU.LbE tU3 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
            String LbE = xD.LbE("/api/ad/union/dislike_event/");
            JSONObject Ry2 = Ry(PangleEncryptConstant.CryptDataScene.DISLIKE, tU2);
            String jSONObject = Ry2 != null ? Ry2.toString() : null;
            Ry(tU3, Ry2);
            tU3.tU(LbE);
            tU3.LbE(jSONObject);
            final com.bytedance.sdk.openadsdk.fzd.Ry.KN kn2 = new com.bytedance.sdk.openadsdk.fzd.Ry.KN(6);
            kn2.Ry(LbE).tU(jSONObject).Ry();
            tU3.Ry(7);
            tU3.Ry("dislike");
            com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.2
                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                    ry.tU("dislike");
                    return ry;
                }
            });
            tU3.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.ri.3
                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                    if (tUVar != null) {
                        boolean KN = tUVar.KN();
                        kn2.Ry(KN).Ry(tUVar.Ry()).LbE(tUVar.tU()).zJ(tUVar.LbE());
                        if (KN) {
                            com.bytedance.sdk.openadsdk.pjf.zJ.tU(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.3.1
                                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    ry.tU("dislike");
                                    return ry;
                                }
                            });
                            return;
                        } else {
                            com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.3.2
                                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    ry.tU("dislike");
                                    return ry;
                                }
                            });
                            return;
                        }
                    }
                    kn2.Ry(false).Ry(com.bytedance.sdk.openadsdk.fzd.Ry.KN.Ry);
                    com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.3.3
                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                            ry.tU("dislike");
                            return ry;
                        }
                    });
                }

                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                    kn2.Ry(false).LbE(iOException != null ? iOException.getMessage() : null);
                    com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.3.4
                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                            ry.tU("dislike");
                            return ry;
                        }
                    });
                }
            });
            try {
                String optString = new JSONObject(str).optString("cid", "");
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("dislike", optString, (String) null, (String) null);
            } catch (JSONException e10) {
                com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
            }
        }
    }

    private static JSONObject Ry(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().Ry(cryptDataScene)) {
            JSONObject encryptType4 = PangleEncryptManager.encryptType4(jSONObject, new eJ(cryptDataScene));
            kp.Ry(encryptType4);
            return encryptType4;
        }
        return com.bytedance.sdk.component.utils.Ry.Ry(jSONObject);
    }

    private JSONArray Ry(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (FilterWord filterWord : list) {
            jSONArray.put(filterWord.getId());
        }
        return jSONArray;
    }

    private void Ry(vv.Ry ry, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
        ry.Ry(-1, jC.Ry(-1));
        tUVar.Ry(-1);
        com.bytedance.sdk.openadsdk.core.model.tU.Ry(tUVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(vv.tU tUVar) {
        tUVar.Ry(-1, jC.Ry(-1));
    }

    public static JSONObject Ry(AdSlot adSlot) {
        pIU piu;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", FtF.LbE().YrO());
            jSONObject.put("lmt", DeviceUtils.zJ());
            jSONObject.put("coppa", QM.tU().BOt());
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, QM.tU().QM());
            jSONObject.put("is_gdpr_user", FtF.LbE().cm());
            jSONObject.put("ccpa", QM.tU().ri());
            if (adSlot != null && pIU.Ry.containsKey(Integer.valueOf(adSlot.getCodeId())) && (piu = pIU.Ry.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", piu.tU());
                jSONObject.put("lastbundle", piu.zJ());
                jSONObject.put("lastclick", piu.LbE());
                jSONObject.put("lastskip", piu.QlQ());
            }
            Ry(jSONObject, "keywords", QM.tU().AC());
            Ry(jSONObject, "data", tU(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void Ry(JSONObject jSONObject, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject Ry(AdSlot adSlot, int i10, com.bytedance.sdk.openadsdk.core.model.eJ eJVar) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i10);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put("creative_id", adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put("ext", adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (eJVar != null) {
                jSONObject.put("render_method", eJVar.jC);
                int i11 = eJVar.jC;
                if (i11 == 1) {
                    Ry(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i11 == 2) {
                    Ry(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                Ry(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", tU(adSlot.getCodeId()));
            jSONObject.put("ugen_ptpl_ids", zJ(adSlot.getCodeId()));
            jSONObject.put("ptpl_ids_v3", zJ(adSlot.getCodeId() + "_v3"));
            jSONObject.put("pos", AdSlot.getPosition(i10));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i10 == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            if (eJVar != null && (obj = eJVar.ISU) != null) {
                jSONObject.put("session_params", obj);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            if (i10 == 7 || i10 == 8) {
                adCount = 1;
            }
            if (eJVar != null && eJVar.QlQ != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i10 == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void Ry(JSONObject jSONObject, String str, int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i10);
            jSONObject2.put("height", i11);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void Ry(JSONObject jSONObject, String str, float f10, float f11) {
        if (f10 < 0.0f || f11 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f10);
            jSONObject2.put("height", (int) f11);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public void Ry(JSONObject jSONObject, final vv.tU tUVar) {
        if (!com.bytedance.sdk.openadsdk.core.settings.AC.Ry()) {
            if (tUVar != null) {
                tUVar.Ry(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
            }
        } else if (jSONObject == null || tUVar == null) {
        } else {
            JSONObject Ry2 = Ry(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
            final com.bytedance.sdk.openadsdk.fzd.Ry.KN kn2 = new com.bytedance.sdk.openadsdk.fzd.Ry.KN(5);
            com.bytedance.sdk.component.ISU.tU.LbE tU2 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
            try {
                String Ry3 = com.bytedance.sdk.openadsdk.jC.LbE.Ry(tU2, xD.LbE("/api/ad/union/sdk/reward_video/reward/"));
                tU2.tU(Ry3);
                kn2.Ry(Ry3);
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e10.getMessage());
            }
            Ry(tU2, Ry2);
            tU2.LbE(Ry2 != null ? Ry2.toString() : "");
            kn2.Ry(tU2.LbE()).Ry();
            tU2.Ry(10);
            tU2.Ry(t.f27677j);
            com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.4
                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                    ry.tU(t.f27677j);
                    return ry;
                }
            });
            tU2.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.ri.5
                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar2) {
                    tU Ry4;
                    int i10;
                    if (tUVar2 != null) {
                        if (tUVar2.KN() && !TextUtils.isEmpty(tUVar2.LbE())) {
                            kn2.Ry(true).Ry(tUVar2.Ry()).zJ(tUVar2.LbE());
                            try {
                                JSONObject jSONObject2 = new JSONObject(tUVar2.LbE());
                                String tU3 = ri.tU(jSONObject2.optInt("cypher", -1), jSONObject2.optString("message"));
                                if (!TextUtils.isEmpty(tU3)) {
                                    try {
                                        jSONObject2 = new JSONObject(tU3);
                                    } catch (Throwable unused) {
                                    }
                                }
                                Ry4 = tU.Ry(jSONObject2);
                                i10 = Ry4.Ry;
                            } catch (JSONException e11) {
                                com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e11.getMessage());
                                ri.this.Ry(tUVar);
                            }
                            if (i10 != 20000) {
                                tUVar.Ry(i10, jC.Ry(i10));
                                return;
                            } else if (Ry4.zJ == null) {
                                ri.this.Ry(tUVar);
                                return;
                            } else {
                                tUVar.Ry(Ry4);
                                com.bytedance.sdk.openadsdk.pjf.zJ.tU(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.5.1
                                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                        ry.tU(t.f27677j);
                                        return ry;
                                    }
                                });
                                return;
                            }
                        }
                        kn2.Ry(tUVar2.KN()).zJ(tUVar2.LbE()).Ry(tUVar2.Ry()).LbE(tUVar2.tU());
                        String Ry5 = jC.Ry(-2);
                        int Ry6 = tUVar2.Ry();
                        if (!tUVar2.KN() && !TextUtils.isEmpty(tUVar2.tU())) {
                            Ry5 = tUVar2.tU();
                        }
                        tUVar.Ry(Ry6, Ry5);
                        com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.5.2
                            @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                            public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                ry.tU(t.f27677j);
                                return ry;
                            }
                        });
                        return;
                    }
                    com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.5.3
                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                            ry.tU(t.f27677j);
                            return ry;
                        }
                    });
                    kn2.Ry(false).Ry(com.bytedance.sdk.openadsdk.fzd.Ry.KN.Ry);
                    ri.this.Ry(tUVar);
                }

                @Override // com.bytedance.sdk.component.ISU.Ry.Ry
                public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
                    String message = iOException != null ? iOException.getMessage() : "";
                    kn2.Ry(false).LbE(message);
                    tUVar.Ry(-2, message);
                    com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.core.ri.5.4
                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                            ry.tU(t.f27677j);
                            return ry;
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public JSONObject Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int optInt = jSONObject.optInt("cypher", -1);
            String optString = jSONObject.optString("message");
            String optString2 = jSONObject.optString("auction_price", "");
            String tU2 = tU(optInt, optString);
            if (TextUtils.isEmpty(tU2)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(tU2);
            try {
                jSONObject2.put("auction_price", optString2);
            } catch (Throwable unused) {
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private void Ry(com.bytedance.sdk.component.ISU.tU.LbE lbE, JSONObject jSONObject) {
        try {
            if (zJ(jSONObject) && jSONObject.optInt("cypher") == 4) {
                lbE.tU("x-pgli18n", "4");
                lbE.tU("Content-Type", "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public com.bytedance.sdk.component.adexpress.Ry.zJ.Ry Ry() {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry = null;
        if (com.bytedance.sdk.openadsdk.core.settings.AC.Ry()) {
            long currentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tpl_fetch_model", "date", 0L);
            String NpP = FtF.LbE().NpP();
            String tU2 = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("tpl_fetch_model", "last_url", "");
            if (currentTimeMillis <= FtF.LbE().bi() && currentTimeMillis >= 0 && TextUtils.equals(NpP, tU2)) {
                String tU3 = com.bytedance.sdk.openadsdk.multipro.LbE.LbE.tU("tpl_fetch_model", ge.B, "");
                try {
                    if (!TextUtils.isEmpty(tU3)) {
                        return com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.LbE(tU3);
                    }
                } catch (Exception unused) {
                }
            }
            com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
            try {
                zJ.tU(com.bytedance.sdk.openadsdk.jC.LbE.Ry(zJ, NpP));
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("NetApiImpl", e10.getMessage());
            }
            com.bytedance.sdk.component.ISU.tU Ry2 = zJ.Ry();
            if (Ry2 != null) {
                try {
                    if (Ry2.KN()) {
                        String LbE = Ry2.LbE();
                        ry = com.bytedance.sdk.component.adexpress.Ry.zJ.Ry.LbE(LbE);
                        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
                        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tpl_fetch_model", ge.B, LbE);
                        com.bytedance.sdk.openadsdk.multipro.LbE.LbE.Ry("tpl_fetch_model", "last_url", NpP);
                        return ry;
                    }
                    return null;
                } catch (Exception unused2) {
                    return ry;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public void Ry(String str) {
        com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
        zJ.tU(str);
        zJ.Ry("upload_bidding");
        zJ.Ry(7);
        zJ.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.ri.6
            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                tUVar.LbE();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.vv
    public void Ry(JSONObject jSONObject, String str) {
        com.bytedance.sdk.component.ISU.tU.LbE tU2 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().tU();
        tU2.tU(str);
        tU2.Ry(jSONObject);
        tU2.Ry(5);
        tU2.Ry("apm_pv");
        tU2.Ry(new com.bytedance.sdk.component.ISU.Ry.Ry() { // from class: com.bytedance.sdk.openadsdk.core.ri.7
            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.ISU.Ry.Ry
            public void Ry(com.bytedance.sdk.component.ISU.tU.zJ zJVar, com.bytedance.sdk.component.ISU.tU tUVar) {
                tUVar.LbE();
            }
        });
    }
}
