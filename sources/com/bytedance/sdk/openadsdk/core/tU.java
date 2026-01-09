package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import c4.b;
import com.box.androidsdk.content.models.BoxError;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxSharedLink;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.AC.Ry.tU;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.AuthenticationConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        public String Ry;
        public int tU;

        public Ry(String str, int i10) {
            this.Ry = str;
            this.tU = i10;
        }
    }

    private static Map<String, Object> AC(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, jSONObject.opt(next));
            }
        }
        return hashMap;
    }

    private static com.bytedance.sdk.openadsdk.core.model.AC BOt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.AC ac2 = new com.bytedance.sdk.openadsdk.core.model.AC();
        ac2.Ry(jSONObject.optInt("if_send_click", 0));
        return ac2;
    }

    private static com.bytedance.sdk.openadsdk.core.model.ACI ISU(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.ACI aci = new com.bytedance.sdk.openadsdk.core.model.ACI();
        if (jSONObject == null) {
            aci.Ry(10L);
            aci.tU(20L);
            aci.zJ(10L);
            aci.LbE(20L);
            aci.Ry("");
            return aci;
        }
        aci.Ry(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        aci.tU(jSONObject.optLong("straight_lp_showtime", 20L));
        aci.zJ(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        aci.LbE(jSONObject.optLong("straight_agg_showtime", 20L));
        aci.Ry(jSONObject.optString("loading_text", ""));
        return aci;
    }

    private static com.bytedance.sdk.openadsdk.core.model.zJ KN(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.zJ zJVar = new com.bytedance.sdk.openadsdk.core.model.zJ();
        zJVar.tU(jSONObject.optString("app_name"));
        zJVar.zJ(jSONObject.optString(b9.h.V));
        zJVar.Ry(jSONObject.optString(BoxSharedLink.FIELD_DOWNLOAD_URL));
        zJVar.Ry(jSONObject.optDouble("score", -1.0d));
        zJVar.Ry(jSONObject.optInt("comment_num", -1));
        zJVar.tU(jSONObject.optInt("app_size", 0));
        zJVar.LbE(jSONObject.optString("app_category"));
        return zJVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.LbE LbE(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("splash_clickarea", 2);
        int optInt2 = jSONObject.optInt("splash_layout_id", 1);
        long optLong = jSONObject.optLong("load_wait_time", 0L);
        long j10 = optLong >= 0 ? optLong : 0L;
        com.bytedance.sdk.openadsdk.core.model.LbE lbE = new com.bytedance.sdk.openadsdk.core.model.LbE();
        lbE.Ry(optInt);
        lbE.tU(optInt2);
        lbE.Ry(j10);
        return lbE;
    }

    private static com.bytedance.sdk.openadsdk.core.model.QlQ QM(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.model.QlQ();
        if (jSONObject == null) {
            qlQ.zJ(0);
            qlQ.LbE(0);
            qlQ.tU(new ArrayList());
            qlQ.QlQ(0);
            qlQ.Ry(new ArrayList());
            qlQ.tU(0);
            qlQ.Ry(0);
            return qlQ;
        }
        qlQ.zJ(jSONObject.optInt("interceptor_x", 0));
        qlQ.LbE(jSONObject.optInt("interceptor_y", 0));
        JSONArray optJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                arrayList.add(Integer.valueOf(optJSONArray.optInt(i10)));
            }
        }
        qlQ.tU(arrayList);
        qlQ.QlQ(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray optJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray2 != null) {
            for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
                arrayList2.add(optJSONArray2.optString(i11));
            }
        }
        qlQ.Ry(arrayList2);
        qlQ.tU(jSONObject.optInt("boc_index", 0));
        qlQ.Ry(jSONObject.optInt("is_act", 0));
        return qlQ;
    }

    private static FilterWord QlQ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray optJSONArray = jSONObject.optJSONArray("options");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    FilterWord QlQ = QlQ(optJSONArray.optJSONObject(i10));
                    if (QlQ != null && QlQ.isValid()) {
                        filterWord.addOption(QlQ);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean Ry(int i10) {
        return i10 == 2 || i10 == 3 || i10 == 8;
    }

    private static com.bytedance.sdk.openadsdk.core.model.pjf jC(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.pjf pjfVar = new com.bytedance.sdk.openadsdk.core.model.pjf();
        if (jSONObject == null) {
            pjfVar.Ry(5);
            pjfVar.tU(30);
            pjfVar.zJ(70);
            pjfVar.LbE(1);
            pjfVar.QlQ(com.bytedance.sdk.openadsdk.core.model.pjf.Ry);
            return pjfVar;
        }
        pjfVar.Ry(jSONObject.optInt("ceiling_time", 5));
        pjfVar.tU(jSONObject.optInt("ceiling_ratio", 30));
        pjfVar.zJ(jSONObject.optInt("expand_ratio", 70));
        pjfVar.LbE(jSONObject.optInt("back_type", 1));
        pjfVar.QlQ(jSONObject.optInt("boc_return_type", com.bytedance.sdk.openadsdk.core.model.pjf.Ry));
        return pjfVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.jOT jOT(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.jOT jot = new com.bytedance.sdk.openadsdk.core.model.jOT();
        jot.Ry(jSONObject.optString("deeplink_url"));
        jot.tU(jSONObject.optString("fallback_url"));
        jot.Ry(jSONObject.optInt("fallback_type"));
        return jot;
    }

    public static AdSlot tU(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("mCodeId", "");
        int optInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int optInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        int optInt3 = jSONObject.optInt("mAdCount", 6);
        boolean optBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String optString2 = jSONObject.optString("mRewardName", "");
        int optInt4 = jSONObject.optInt("mRewardAmount", 0);
        String optString3 = jSONObject.optString("mMediaExtra", "");
        String optString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int optInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean optBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean optBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String optString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(optString).setImageAcceptedSize(optInt, optInt2).setExpressViewAcceptedSize((float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d), (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d)).setAdCount(optInt3).setSupportDeepLink(optBoolean).setRewardName(optString2).setRewardAmount(optInt4).setMediaExtra(optString3).setUserID(optString4).setNativeAdType(optInt5).setIsAutoPlay(optBoolean2).isExpressAd(optBoolean3).withBid(optString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    private static com.bytedance.sdk.openadsdk.core.jOT.KN.Ry zJ(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.jOT.KN.Ry ry = new com.bytedance.sdk.openadsdk.core.jOT.KN.Ry();
        ry.Ry(jSONObject.optString("id"));
        ry.tU(jSONObject.optString("md5"));
        ry.zJ(jSONObject.optString("url"));
        return ry;
    }

    public static Pair<com.bytedance.sdk.openadsdk.core.model.Ry, ArrayList<Integer>> Ry(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.eJ eJVar, com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
        com.bytedance.sdk.openadsdk.core.model.tU tUVar2;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.Ry ry = new com.bytedance.sdk.openadsdk.core.model.Ry();
            ry.Ry(jSONObject.optString(BoxError.FIELD_REQUEST_ID));
            ry.Ry(jSONObject.optInt("ret"));
            int i10 = 0;
            ry.tU(jSONObject.optInt("multi_ad_style", 0));
            ry.tU(jSONObject.optString("message"));
            String optString = jSONObject.optString("gdid_encrypted");
            if (jSONObject.has("choose_ui_data")) {
                ry.tU(jSONObject.optJSONObject("choose_ui_data"));
                ry.Ry(true);
            }
            String optString2 = jSONObject.optString("auction_price");
            if (ry.zJ() != 0) {
                return null;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                ArrayList arrayList2 = ry.AC() ? new ArrayList() : null;
                for (int i11 = 0; i11 < optJSONArray.length(); i11++) {
                    com.bytedance.sdk.openadsdk.core.model.vv Ry2 = Ry(optJSONArray.optJSONObject(i11), adSlot, eJVar);
                    if (Ry2 != null && ry.AC()) {
                        if (Ry2.ACI() == 30) {
                            Ry2.QM(true);
                        } else {
                            ry.tU(0);
                            arrayList2 = null;
                        }
                    }
                    int Ry3 = Ry(Ry2);
                    if (Ry3 != 200) {
                        if (Ry2 != null) {
                            com.bytedance.sdk.openadsdk.LbE.zJ.tU(Ry2, xD.zJ(Ry2.him()), Ry3);
                        } else {
                            com.bytedance.sdk.openadsdk.LbE.zJ.tU((com.bytedance.sdk.openadsdk.core.model.vv) null, "", Ry3);
                        }
                        arrayList.add(Integer.valueOf(Ry3));
                        if (arrayList2 != null && Ry2 != null) {
                            arrayList2.add(new Ry(Ry2.Jg(), Ry3));
                        }
                    } else {
                        Ry2.QM(optString2);
                        if (!TextUtils.isEmpty(optString)) {
                            Ry2.utO(optString);
                        }
                        ry.Ry(Ry2);
                    }
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    Ry((ArrayList<Ry>) arrayList2);
                }
                tUVar2 = tUVar;
                i10 = length;
            } else {
                tUVar2 = tUVar;
            }
            Ry(i10, ry, arrayList, tUVar2);
            return new Pair<>(ry, arrayList);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("TTAD.AdInfoFactory", th2.getMessage());
            return null;
        }
    }

    private static int zJ(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        int i10;
        String zJ = xD.zJ(vvVar.him());
        if (vvVar.zX() == 0) {
            i10 = Ry(vvVar.akK());
            if (i10 != 200) {
                com.bytedance.sdk.openadsdk.LbE.zJ.zJ(vvVar, zJ, i10);
                return i10;
            }
        } else {
            i10 = 200;
        }
        int HVo = vvVar.HVo();
        if (HVo != 2 && HVo != 3) {
            if (HVo == 4) {
                int Ry2 = Ry(vvVar.XXD());
                if (Ry2 != 200) {
                    com.bytedance.sdk.openadsdk.LbE.zJ.zJ(vvVar, zJ, Ry2);
                    return Ry2;
                }
                return Ry2;
            } else if (HVo != 8) {
                return i10;
            }
        }
        if (LbE(vvVar) && TextUtils.isEmpty(vvVar.rn())) {
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(vvVar, zJ, 406);
            return 406;
        }
        return i10;
    }

    private static boolean LbE(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        return (vvVar.OT() || vvVar.JjF()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
        if (r3 != 8) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int tU(com.bytedance.sdk.openadsdk.core.model.vv r8) {
        /*
            int r0 = r8.him()
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.xD.zJ(r0)
            int r1 = r8.zX()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != 0) goto L1c
            com.bytedance.sdk.openadsdk.core.model.jOT r1 = r8.akK()
            int r1 = Ry(r1)
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r8, r0, r1)
            goto L1d
        L1c:
            r1 = r2
        L1d:
            int r3 = r8.HVo()
            r4 = 2
            r5 = 406(0x196, float:5.69E-43)
            r6 = 407(0x197, float:5.7E-43)
            r7 = 417(0x1a1, float:5.84E-43)
            if (r3 == r4) goto L79
            r4 = 3
            if (r3 == r4) goto L79
            r4 = 4
            if (r3 == r4) goto L35
            r4 = 8
            if (r3 == r4) goto L79
            goto L8d
        L35:
            com.bytedance.sdk.openadsdk.core.model.zJ r3 = r8.XXD()
            if (r3 != 0) goto L40
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r8, r0, r6)
            r1 = r6
            goto L8d
        L40:
            java.lang.String r4 = r3.zJ()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            java.lang.String r4 = r3.Ry()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L59
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r8, r0, r7)
            r1 = r7
            goto L8d
        L59:
            java.lang.String r4 = r3.zJ()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L69
            r1 = 416(0x1a0, float:5.83E-43)
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r8, r0, r1)
            goto L8d
        L69:
            java.lang.String r3 = r3.Ry()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            r1 = 408(0x198, float:5.72E-43)
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r8, r0, r1)
            goto L8d
        L79:
            boolean r3 = LbE(r8)
            if (r3 == 0) goto L8d
            java.lang.String r3 = r8.rn()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L8d
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r8, r0, r5)
            r1 = r5
        L8d:
            if (r1 == r7) goto L9a
            if (r1 == r6) goto L9a
            if (r1 != r5) goto L94
            goto L9a
        L94:
            if (r1 == r2) goto L99
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(r8, r0, r1)
        L99:
            return r2
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.tU.tU(com.bytedance.sdk.openadsdk.core.model.vv):int");
    }

    private static void Ry(int i10, final com.bytedance.sdk.openadsdk.core.model.Ry ry, final ArrayList<Integer> arrayList, final com.bytedance.sdk.openadsdk.core.model.tU tUVar) {
        if (ry == null || i10 < 2 || !ry.jC()) {
            return;
        }
        final int size = i10 - (ry.LbE() != null ? ry.LbE().size() : 0);
        final boolean z10 = ry.QM() == null;
        if (size > 0 || z10) {
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry();
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry("choose_ad_parsing_error", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.tU.1
                @Override // com.bytedance.sdk.openadsdk.fzd.tU
                public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", com.bytedance.sdk.openadsdk.core.model.Ry.this.tU());
                    jSONObject.put("material_error", size);
                    jSONObject.put("choose_ui_error", z10 ? 1 : 0);
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) arrayList).toString());
                    }
                    com.bytedance.sdk.openadsdk.core.model.tU tUVar2 = tUVar;
                    if (tUVar2 != null) {
                        jSONObject.put("server_res_str", tUVar2.Ry());
                    }
                    return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("choose_ad_parsing_error").tU(jSONObject.toString());
                }
            });
        }
    }

    public static com.bytedance.sdk.openadsdk.core.model.vv Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return Ry(jSONObject, (AdSlot) null, (com.bytedance.sdk.openadsdk.core.model.eJ) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x05c1, code lost:
        if (r13.optBoolean("is_html", false) != false) goto L140;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.bytedance.sdk.openadsdk.core.model.vv Ry(org.json.JSONObject r13, com.bytedance.sdk.openadsdk.AdSlot r14, com.bytedance.sdk.openadsdk.core.model.eJ r15) {
        /*
            Method dump skipped, instructions count: 1797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.tU.Ry(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.eJ):com.bytedance.sdk.openadsdk.core.model.vv");
    }

    private static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, -1);
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static void Ry(final com.bytedance.sdk.openadsdk.core.model.vv vvVar, final String str, final com.bytedance.sdk.openadsdk.core.AC.Ry ry, final long j10, final tU.Ry ry2) {
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(new com.bytedance.sdk.component.jC.jC("vast_parser") { // from class: com.bytedance.sdk.openadsdk.core.tU.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.sdk.openadsdk.core.AC.Ry ry3 = ry;
                    String str2 = "load_vast_fail";
                    if (ry3 != null) {
                        if (!TextUtils.isEmpty(ry3.QM()) && !TextUtils.isEmpty(ry.KN()) && ry.jC() > 0.0d) {
                            jSONObject.put(IronSourceConstants.EVENTS_DURATION, System.currentTimeMillis() - j10);
                            tU.Ry ry4 = ry2;
                            if (ry4 != null) {
                                jSONObject.put("wrapper_count", ry4.tU);
                                jSONObject.put("impression_links_null", ry2.zJ);
                            }
                            str2 = "load_vast_success";
                        }
                        jSONObject.put("reason_code", -3);
                        jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, -3);
                    } else {
                        jSONObject.put("reason_code", -2);
                        tU.Ry ry5 = ry2;
                        if (ry5 != null) {
                            jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, ry5.Ry);
                        }
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.AC.Ry ry6 = ry;
                    if (ry6 != null && ry6.tU() != null && TextUtils.isEmpty(ry.tU().KN())) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(AuthenticationConstants.OAuth2.ERROR_CODE, 1000);
                            jSONObject2.put(BoxItem.FIELD_DESCRIPTION, "1000:Image url is null");
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, str, "load_vast_icon_fail", jSONObject2);
                        ry.Ry((com.bytedance.sdk.openadsdk.core.AC.tU) null);
                    }
                } catch (Exception unused2) {
                }
            }
        });
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.AC.Ry, tU.Ry> Ry(String str, int i10, int i11) {
        int i12;
        int i13;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i11 == 1 || i11 == 5) {
            i12 = 0;
            i13 = 0;
        } else {
            i12 = uV.zJ(FtF.Ry());
            i13 = uV.LbE(FtF.Ry());
            if (i10 == 2) {
                i13 = i12;
                i12 = i13;
            }
        }
        com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.QlQ(FtF.Ry(), i12, i13);
        return new Pair<>(qlQ.Ry(str, new ArrayList()), qlQ.KN);
    }

    private static void Ry(com.bytedance.sdk.openadsdk.core.AC.Ry ry, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        ry.Ry(vvVar);
        if (!Ry(vvVar.HVo())) {
            vvVar.vv(2);
        }
        vvVar.LbE(1);
        vvVar.Ry(ry);
        if (!TextUtils.isEmpty(ry.LbE())) {
            vvVar.kj(ry.LbE());
        }
        if (!TextUtils.isEmpty(ry.QlQ())) {
            vvVar.pjf(ry.QlQ());
        }
        vvVar.yN(ry.KN());
        vvVar.Ry((com.bytedance.sdk.openadsdk.core.model.zJ) null);
        b Jl = vvVar.Jl();
        if (Jl == null) {
            Jl = new b();
        }
        Jl.N(ry.ISU());
        Jl.t(ry.jC());
        Jl.j(null);
        Jl.I(null);
        Jl.m(null);
        vvVar.Ry(Jl);
        if (ry.tU() != null && !TextUtils.isEmpty(ry.tU().QlQ())) {
            com.bytedance.sdk.openadsdk.core.model.kj kjVar = new com.bytedance.sdk.openadsdk.core.model.kj();
            kjVar.Ry(ry.tU().QlQ());
            kjVar.Ry(ry.tU().tU());
            kjVar.tU(ry.tU().zJ());
            vvVar.Ry(kjVar);
        } else if (vvVar.FBi() == null) {
            com.bytedance.sdk.openadsdk.core.model.kj kjVar2 = new com.bytedance.sdk.openadsdk.core.model.kj();
            kjVar2.Ry("https://sf16-fe-tos-sg.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/2023620white.jpeg");
            kjVar2.Ry(98);
            kjVar2.tU(98);
            vvVar.Ry(kjVar2);
        }
    }

    private static b Ry(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.vv vvVar, boolean z10) {
        int optInt;
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        bVar.H(jSONObject.optInt("cover_height"));
        bVar.M(jSONObject.optInt("cover_width"));
        bVar.w(jSONObject.optString("resolution"));
        bVar.v(jSONObject.optLong("size"));
        double optDouble = jSONObject.optDouble("video_duration", 0.0d);
        bVar.t(optDouble);
        int i10 = 1;
        int optInt2 = jSONObject.optInt("replay_time", 1);
        if (optDouble <= 15.0d && vvVar.qv() != 1 && com.bytedance.sdk.openadsdk.core.model.vv.QlQ(vvVar)) {
            i10 = optInt2;
        }
        bVar.d(i10);
        bVar.I(jSONObject.optString("cover_url"));
        bVar.N(jSONObject.optString("video_url"));
        bVar.m(jSONObject.optString("endcard"));
        bVar.r(jSONObject.optString("playable_download_url"));
        bVar.j(jSONObject.optString("file_hash"));
        bVar.A(jSONObject.optInt("if_playable_loading_show", 0));
        bVar.o(jSONObject.optInt("remove_loading_page_type", 0));
        bVar.u(jSONObject.optInt("fallback_endcard_judge", 0));
        bVar.q(jSONObject.optInt("video_preload_size", 307200));
        bVar.i(jSONObject.optInt("reward_video_cached_type", 0));
        bVar.g(jSONObject.optInt("execute_cached_type", 0));
        if (z10) {
            optInt = jSONObject.optInt("endcard_render", 0);
        } else {
            optInt = jSONObject.optInt("endcard_render", -1);
        }
        bVar.l(optInt);
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
        if (r0 != 50) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int Ry(com.bytedance.sdk.openadsdk.core.model.vv r5) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            r1 = 0
            if (r5 != 0) goto Lb
            java.lang.String r5 = ""
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r1, r5, r0)
            return r0
        Lb:
            int r2 = r5.him()
            java.lang.String r2 = com.bytedance.sdk.openadsdk.utils.xD.zJ(r2)
            java.lang.String r3 = r5.FKK()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Lbd
            java.lang.String r3 = r5.FKK()
            int r3 = r3.length()
            r4 = 1
            if (r3 > r4) goto L2a
            goto Lbd
        L2a:
            boolean r3 = r5.JjF()
            if (r3 == 0) goto L64
            int r3 = r5.him()
            if (r3 >= 0) goto L47
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.MSB()
            if (r3 == 0) goto L44
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.MSB()
            r3.getDurationSlotType()
            goto L47
        L44:
            r5.mKs()
        L47:
            boolean r3 = r5.eB()
            if (r3 == 0) goto L4f
            java.lang.String r2 = "fullscreen_interstitial_ad"
        L4f:
            java.lang.String r3 = r5.vIB()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L5f
            java.lang.String r3 = "load_html_fail"
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(r5, r2, r3, r1)
            return r0
        L5f:
            java.lang.String r0 = "load_html_success"
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(r5, r2, r0, r1)
        L64:
            int r0 = r5.zX()
            if (r0 != 0) goto La9
            int r0 = r5.wJ()
            r1 = 2
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto L9b
            r1 = 3
            if (r0 == r1) goto L9b
            r1 = 4
            if (r0 == r1) goto L9b
            r1 = 5
            if (r0 == r1) goto L89
            r1 = 15
            if (r0 == r1) goto L89
            r1 = 16
            if (r0 == r1) goto L9b
            r1 = 50
            if (r0 == r1) goto L89
            goto La9
        L89:
            c4.b r0 = r5.Jl()
            boolean r1 = r5.OT()
            int r0 = Ry(r0, r1)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r5, r2, r0)
            return r0
        L9b:
            java.util.List r0 = r5.fEc()
            int r0 = Ry(r0)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r5, r2, r0)
            return r0
        La9:
            com.bytedance.sdk.openadsdk.core.settings.KN r0 = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB()
            boolean r0 = r0.np()
            if (r0 == 0) goto Lb8
            int r5 = zJ(r5)
            goto Lbc
        Lb8:
            int r5 = tU(r5)
        Lbc:
            return r5
        Lbd:
            r0 = 402(0x192, float:5.63E-43)
            com.bytedance.sdk.openadsdk.LbE.zJ.zJ(r5, r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.tU.Ry(com.bytedance.sdk.openadsdk.core.model.vv):int");
    }

    private static int Ry(com.bytedance.sdk.openadsdk.core.model.jOT jot) {
        if (jot == null) {
            return 200;
        }
        if (TextUtils.isEmpty(jot.Ry())) {
            return 403;
        }
        if (TextUtils.isEmpty(jot.tU())) {
            return 404;
        }
        return (jot.zJ() == 1 || jot.zJ() == 2) ? 200 : 405;
    }

    private static int Ry(b bVar, boolean z10) {
        if (bVar == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(bVar.B())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z10 || !TextUtils.isEmpty(bVar.c())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    private static int Ry(com.bytedance.sdk.openadsdk.core.model.zJ zJVar) {
        if (zJVar == null) {
            return 407;
        }
        if (TextUtils.isEmpty(zJVar.Ry())) {
            return 408;
        }
        if (TextUtils.isEmpty(zJVar.zJ())) {
            return TTAdConstant.PACKAGE_NAME_CODE;
        }
        return 200;
    }

    private static int Ry(List<com.bytedance.sdk.openadsdk.core.model.kj> list) {
        if (list == null) {
            return 409;
        }
        if (list.size() <= 0) {
            return 410;
        }
        for (com.bytedance.sdk.openadsdk.core.model.kj kjVar : list) {
            if (kjVar == null) {
                return 411;
            }
            if (TextUtils.isEmpty(kjVar.Ry())) {
                return TTAdConstant.IMAGE_URL_CODE;
            }
        }
        return 200;
    }

    private static void Ry(final ArrayList<Ry> arrayList) {
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry("multiple_ads_parsing_error", false, new com.bytedance.sdk.openadsdk.fzd.tU() { // from class: com.bytedance.sdk.openadsdk.core.tU.3
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Ry ry = (Ry) it2.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cid", ry.Ry);
                    jSONObject2.put("error_msg", ry.tU);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry("multiple_ads_parsing_error").tU(jSONObject.toString());
            }
        });
    }
}
