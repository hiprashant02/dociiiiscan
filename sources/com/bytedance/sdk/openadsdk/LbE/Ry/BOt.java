package com.bytedance.sdk.openadsdk.LbE.Ry;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.core.vv;
import com.bytedance.sdk.openadsdk.fzd.zJ.zJ;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt implements com.bytedance.sdk.component.KN.Ry.tU.zJ {
    public vv<com.bytedance.sdk.openadsdk.LbE.Ry> Ry;
    private final zJ tU = zJ.Ry();

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry>> LbE(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        HashMap<String, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry>> hashMap = new HashMap<>();
        new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            com.bytedance.sdk.component.KN.Ry.LbE.Ry ry = list.get(i10);
            JSONObject ISU = ry.ISU();
            if (ISU != null) {
                String optString = ISU.optString("app_log_url");
                List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list2 = hashMap.get(optString);
                if (list2 == null) {
                    list2 = new ArrayList<>();
                    hashMap.put(optString, list2);
                }
                list2.add(ry);
            }
        }
        return hashMap;
    }

    private boolean zJ(List<com.bytedance.sdk.openadsdk.LbE.Ry> list) {
        JSONObject zJ;
        if (list == null || list.size() == 0 || (zJ = list.get(0).zJ()) == null) {
            return true;
        }
        return TextUtils.isEmpty(zJ.optString("app_log_url"));
    }

    public com.bytedance.sdk.openadsdk.LbE.QlQ tU(List<zJ.Ry> list) {
        if (this.Ry == null) {
            this.Ry = FtF.zJ();
        }
        if (list != null && list.size() != 0 && com.bytedance.sdk.openadsdk.core.settings.AC.Ry()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (zJ.Ry ry : list) {
                    jSONArray.put(ry.tU);
                }
                jSONObject.put("stats_list", jSONArray);
                long currentTimeMillis = System.currentTimeMillis();
                long j10 = currentTimeMillis / 1000;
                jSONObject.put("ts", j10);
                jSONObject.put("ts_ms", currentTimeMillis);
                String LbE = com.bytedance.sdk.openadsdk.core.QM.tU().LbE();
                if (LbE == null) {
                    LbE = "";
                }
                String Ry = pIU.Ry();
                StringBuilder sb2 = new StringBuilder(Ry);
                sb2.append(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
                sb2.append(currentTimeMillis);
                jSONObject.put("req_sign", com.bytedance.sdk.component.utils.QlQ.Ry(LbE + j10 + BuildConfig.VERSION_NAME));
                jSONObject.put("req_uniq", com.bytedance.sdk.component.utils.QlQ.Ry(sb2.toString()));
                return this.Ry.tU(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.KN.Ry.tU.zJ
    public void Ry(final List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, final com.bytedance.sdk.component.KN.Ry.tU.tU tUVar) {
        com.bytedance.sdk.component.KN.Ry.LbE.Ry ry;
        if (list == null || list.isEmpty() || !FtF.LbE().Sp() || (ry = list.get(0)) == null) {
            return;
        }
        byte LbE = ry.LbE();
        final ArrayList arrayList = new ArrayList();
        if (LbE == 0) {
            com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.1
                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry2 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                    ry2.tU("applog");
                    return ry2;
                }
            });
            qi.Ry(new com.bytedance.sdk.component.jC.zJ.tU(7, "upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2;
                    try {
                        it2 = BOt.this.LbE(list).entrySet().iterator();
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.AC.Ry("OverSeaEventUploadImp", th2.getMessage());
                        it2 = null;
                    }
                    if (it2 == null) {
                        com.bytedance.sdk.component.KN.Ry.tU.tU tUVar2 = tUVar;
                        if (tUVar2 != null) {
                            tUVar2.Ry(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it2.hasNext()) {
                        try {
                            Ry.Ry(Ry.LbE);
                            List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list2 = (List) ((Map.Entry) it2.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.LbE.Ry(ry2.zJ(), ry2.ISU()));
                            }
                            com.bytedance.sdk.openadsdk.LbE.QlQ Ry = BOt.this.Ry(arrayList2);
                            if (tUVar != null && Ry != null) {
                                boolean z10 = Ry.LbE;
                                if (BOt.this.Ry(arrayList2, Ry)) {
                                    z10 = true;
                                }
                                arrayList.add(new com.bytedance.sdk.component.KN.Ry.tU.zJ.Ry(new com.bytedance.sdk.component.KN.Ry.tU.zJ.tU(Ry.Ry, Ry.tU, Ry.zJ, z10, ""), list2));
                                if (Ry.tU == 200) {
                                    Ry.Ry(Ry.LbE, true);
                                    com.bytedance.sdk.openadsdk.pjf.zJ.tU(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.2.1
                                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                            ry3.tU("applog");
                                            return ry3;
                                        }
                                    });
                                } else if (z10) {
                                    Ry.Ry(Ry.LbE, false);
                                    com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.2.2
                                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                            ry3.tU("applog");
                                            return ry3;
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.2.3
                                        @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                        public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                            com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                            ry3.tU("applog");
                                            return ry3;
                                        }
                                    });
                                }
                            }
                            if (tUVar != null && Ry == null) {
                                com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.2.4
                                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                        ry3.tU("applog");
                                        return ry3;
                                    }
                                });
                            }
                        } catch (Throwable th3) {
                            com.bytedance.sdk.component.utils.AC.Ry("OverSeaEventUploadImp", th3.getMessage());
                        }
                    }
                    com.bytedance.sdk.component.KN.Ry.tU.tU tUVar3 = tUVar;
                    if (tUVar3 != null) {
                        tUVar3.Ry(arrayList);
                    }
                }
            });
        } else if (LbE == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry2 : list) {
                arrayList2.add(new zJ.Ry(ry2.zJ(), ry2.ISU()));
            }
            Ry.Ry(Ry.QlQ);
            if (arrayList2.size() > 0) {
                com.bytedance.sdk.openadsdk.pjf.zJ.Ry(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.3
                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                        ry3.tU("stats");
                        return ry3;
                    }
                });
                qi.Ry(new com.bytedance.sdk.component.jC.zJ.tU(6, "upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.LbE.QlQ tU = BOt.this.tU(arrayList2);
                        if (tUVar != null && tU != null) {
                            arrayList.add(new com.bytedance.sdk.component.KN.Ry.tU.zJ.Ry(new com.bytedance.sdk.component.KN.Ry.tU.zJ.tU(tU.Ry, tU.tU, tU.zJ, tU.LbE, ""), list));
                            tUVar.Ry(arrayList);
                            if (tU.tU == 200) {
                                Ry.Ry(Ry.QlQ, true);
                                com.bytedance.sdk.openadsdk.pjf.zJ.tU(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.4.1
                                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                        ry3.tU("stats");
                                        return ry3;
                                    }
                                });
                            } else if (tU.LbE) {
                                Ry.Ry(Ry.QlQ, false);
                                com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.4.2
                                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                        ry3.tU("stats");
                                        return ry3;
                                    }
                                });
                            } else {
                                com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.4.3
                                    @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                    public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                        com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                        ry3.tU("stats");
                                        return ry3;
                                    }
                                });
                            }
                        }
                        if (tUVar != null && tU == null) {
                            com.bytedance.sdk.openadsdk.pjf.zJ.zJ(new com.bytedance.sdk.openadsdk.pjf.LbE() { // from class: com.bytedance.sdk.openadsdk.LbE.Ry.BOt.4.4
                                @Override // com.bytedance.sdk.openadsdk.pjf.LbE
                                public com.bytedance.sdk.openadsdk.pjf.tU.Ry generatorModel() {
                                    com.bytedance.sdk.openadsdk.pjf.tU.Ry ry3 = new com.bytedance.sdk.openadsdk.pjf.tU.Ry();
                                    ry3.tU("stats");
                                    return ry3;
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(List<com.bytedance.sdk.openadsdk.LbE.Ry> list, com.bytedance.sdk.openadsdk.LbE.QlQ qlQ) {
        int i10;
        return !zJ(list) && (i10 = qlQ.tU) >= 400 && i10 < 500;
    }

    public com.bytedance.sdk.openadsdk.LbE.QlQ Ry(List<com.bytedance.sdk.openadsdk.LbE.Ry> list) {
        if (this.Ry == null) {
            this.Ry = FtF.zJ();
        }
        if (this.Ry == null) {
            return null;
        }
        int ka2 = pjf.vIB().ka();
        if (3 == ka2) {
            return this.Ry.Ry(this.tU.Ry(this.tU.Ry(list, false), System.currentTimeMillis(), this.tU.tU(), true), this.tU.Ry(list), true);
        } else if (2 == ka2) {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject tU = this.tU.tU();
            this.Ry.Ry(this.tU.Ry(this.tU.Ry(list, true), currentTimeMillis, tU, true), this.tU.Ry(list), true);
            return this.Ry.Ry(this.tU.Ry(this.tU.tU(list), currentTimeMillis, tU, false), this.tU.Ry(list), false);
        } else {
            return this.Ry.Ry(this.tU.Ry(list, System.currentTimeMillis(), this.tU.tU(), false), this.tU.Ry(list), false);
        }
    }
}
