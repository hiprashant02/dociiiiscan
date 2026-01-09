package com.bykv.vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxSharedLink;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.ironsource.ge;
import com.ironsource.zk;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.marker.PerfConstants;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;
/* compiled from: UploadStatistic.java */
/* loaded from: classes.dex */
public final class c {
    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar, com.bykv.vk.openvk.preload.geckox.a.a aVar) {
        IStatisticMonitor n10 = bVar.n();
        if (n10 != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("params_for_special", "gecko");
                jSONObject.put("device_id", bVar.o());
                jSONObject.put(ge.E, 0);
                jSONObject.put("app_version", bVar.m());
                jSONObject.put("api_version", "v3");
                jSONObject.put(zk.f28659b, bVar.k());
                jSONObject.put("x_tt_logid", aVar.f10387e);
                jSONObject.put("http_status", aVar.f10389g);
                jSONObject.put("err_msg", aVar.f10386d);
                if (TextUtils.isEmpty(aVar.f10387e)) {
                    jSONObject.put("deployments_info", aVar.f10384b);
                    jSONObject.put("local_info", aVar.f10383a);
                    jSONObject.put("custom_info", aVar.f10385c);
                } else {
                    jSONObject.put("deployments_info", "");
                    jSONObject.put("local_info", "");
                    jSONObject.put("custom_info", "");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Build.VERSION.SDK_INT);
                jSONObject.put("os_version", sb2.toString());
                jSONObject.put("device_platform", "android");
                jSONObject.put("device_model", Build.MODEL);
                jSONObject.put("ac", aVar.f10388f);
                n10.upload("geckosdk_query_pkgs", jSONObject);
            } catch (Throwable th2) {
                GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th2);
            }
        }
    }

    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list != null && !list.isEmpty()) {
            return list;
        }
        return null;
    }

    private static Integer a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    private static void a(com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar, List<StatisticModel.PackageStatisticModel> list) {
        if (aVar.B && aVar.C) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel);
            packageStatisticModel.statsType = 0;
            packageStatisticModel.accessKey = aVar.f10530a;
            packageStatisticModel.groupName = aVar.f10531b;
            packageStatisticModel.channel = aVar.f10532c;
            packageStatisticModel.f10528ac = aVar.f10545p;
            packageStatisticModel.f10529id = aVar.f10547r;
            packageStatisticModel.downloadRetryTimes = a(aVar.f10552w);
            packageStatisticModel.downloadUrl = aVar.f10551v;
            packageStatisticModel.downloadFailRecords = b(aVar.f10552w);
            packageStatisticModel.downloadDuration = Long.valueOf(aVar.f10554y - aVar.f10553x);
            if (aVar.D) {
                StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                list.add(packageStatisticModel2);
                packageStatisticModel2.accessKey = aVar.f10530a;
                packageStatisticModel2.groupName = aVar.f10531b;
                packageStatisticModel2.statsType = 2;
                packageStatisticModel2.f10529id = aVar.f10547r;
                packageStatisticModel2.channel = aVar.f10532c;
                packageStatisticModel2.activeCheckDuration = Long.valueOf(aVar.f10555z - aVar.f10554y);
                packageStatisticModel2.applyDuration = Long.valueOf(aVar.A - aVar.f10555z);
                return;
            }
            StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel3);
            packageStatisticModel3.statsType = 3;
            packageStatisticModel3.accessKey = aVar.f10530a;
            packageStatisticModel3.groupName = aVar.f10531b;
            packageStatisticModel3.errCode = "500";
            packageStatisticModel3.f10529id = aVar.f10547r;
            packageStatisticModel3.channel = aVar.f10532c;
            packageStatisticModel3.errMsg = aVar.F;
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
        list.add(packageStatisticModel4);
        packageStatisticModel4.statsType = 1;
        packageStatisticModel4.accessKey = aVar.f10530a;
        packageStatisticModel4.groupName = aVar.f10531b;
        packageStatisticModel4.channel = aVar.f10532c;
        packageStatisticModel4.f10528ac = aVar.f10545p;
        packageStatisticModel4.f10529id = aVar.f10547r;
        packageStatisticModel4.downloadRetryTimes = a(aVar.f10552w);
        packageStatisticModel4.downloadUrl = aVar.f10551v;
        packageStatisticModel4.downloadFailRecords = b(aVar.f10552w);
        if (!aVar.B) {
            packageStatisticModel4.errCode = PerfConstants.ScenarioConstants.SCENARIO_GENERATE_AT_POP_ASYMMETRIC_KEYPAIR;
            List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = aVar.f10552w;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            packageStatisticModel4.errMsg = aVar.f10552w.get(0).reason;
        } else if (aVar.C) {
        } else {
            packageStatisticModel4.errCode = "450";
            packageStatisticModel4.errMsg = aVar.E;
        }
    }

    public static void a(final com.bykv.vk.openvk.preload.geckox.b bVar, a aVar) {
        StatisticModel statisticModel;
        ArrayList<StatisticModel.PackageStatisticModel> arrayList = new ArrayList();
        for (com.bykv.vk.openvk.preload.geckox.statistic.model.a aVar2 : aVar.a()) {
            if (aVar2.f10533d != null || aVar2.f10535f != 0) {
                if (aVar2.f10537h && aVar2.f10538i) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel);
                    packageStatisticModel.statsType = 100;
                    packageStatisticModel.groupName = aVar2.f10531b;
                    packageStatisticModel.accessKey = aVar2.f10530a;
                    packageStatisticModel.channel = aVar2.f10532c;
                    packageStatisticModel.f10528ac = aVar2.f10545p;
                    packageStatisticModel.f10529id = aVar2.f10547r;
                    packageStatisticModel.patchId = aVar2.f10546q;
                    packageStatisticModel.downloadRetryTimes = a(aVar2.f10534e);
                    packageStatisticModel.downloadUrl = aVar2.f10533d;
                    packageStatisticModel.downloadFailRecords = b(aVar2.f10534e);
                    packageStatisticModel.downloadDuration = Long.valueOf(aVar2.f10536g - aVar2.f10535f);
                    if (!aVar2.f10539j) {
                        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel2);
                        packageStatisticModel2.statsType = 100;
                        packageStatisticModel2.channel = aVar2.f10532c;
                        packageStatisticModel2.errCode = "403";
                        packageStatisticModel2.errMsg = aVar2.f10549t;
                        packageStatisticModel2.f10528ac = aVar2.f10545p;
                        packageStatisticModel2.patchId = aVar2.f10546q;
                        packageStatisticModel2.f10529id = aVar2.f10547r;
                        packageStatisticModel2.downloadRetryTimes = a(aVar2.f10534e);
                        packageStatisticModel2.downloadUrl = aVar2.f10533d;
                        packageStatisticModel2.downloadFailRecords = b(aVar2.f10534e);
                    } else if (aVar2.f10540k) {
                        StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel3);
                        packageStatisticModel3.accessKey = aVar2.f10530a;
                        packageStatisticModel3.groupName = aVar2.f10531b;
                        packageStatisticModel3.statsType = 102;
                        packageStatisticModel3.patchId = aVar2.f10546q;
                        packageStatisticModel3.f10529id = aVar2.f10547r;
                        packageStatisticModel3.channel = aVar2.f10532c;
                        packageStatisticModel3.activeCheckDuration = Long.valueOf(aVar2.f10543n - aVar2.f10536g);
                        packageStatisticModel3.applyDuration = Long.valueOf(aVar2.f10544o - aVar2.f10543n);
                    } else {
                        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel4);
                        packageStatisticModel4.accessKey = aVar2.f10530a;
                        packageStatisticModel4.groupName = aVar2.f10531b;
                        packageStatisticModel4.statsType = 103;
                        packageStatisticModel4.errCode = "501";
                        packageStatisticModel4.channel = aVar2.f10532c;
                        packageStatisticModel4.patchId = aVar2.f10546q;
                        packageStatisticModel4.f10529id = aVar2.f10547r;
                        packageStatisticModel4.errMsg = aVar2.f10550u;
                        a(aVar2, arrayList);
                    }
                } else {
                    StatisticModel.PackageStatisticModel packageStatisticModel5 = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel5);
                    packageStatisticModel5.statsType = 101;
                    packageStatisticModel5.accessKey = aVar2.f10530a;
                    packageStatisticModel5.groupName = aVar2.f10531b;
                    packageStatisticModel5.channel = aVar2.f10532c;
                    packageStatisticModel5.f10528ac = aVar2.f10545p;
                    packageStatisticModel5.patchId = aVar2.f10546q;
                    packageStatisticModel5.f10529id = aVar2.f10547r;
                    packageStatisticModel5.downloadRetryTimes = a(aVar2.f10534e);
                    packageStatisticModel5.downloadUrl = aVar2.f10533d;
                    packageStatisticModel5.downloadFailRecords = b(aVar2.f10534e);
                    if (!aVar2.f10537h) {
                        packageStatisticModel5.errCode = TelemetryEventStrings.BrokerApi.ACQUIRE_TOKEN_SILENT;
                        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list = aVar2.f10534e;
                        if (list != null && !list.isEmpty()) {
                            packageStatisticModel5.errMsg = aVar2.f10534e.get(0).reason;
                        }
                    } else if (!aVar2.f10538i) {
                        packageStatisticModel5.errCode = "402";
                        packageStatisticModel5.errMsg = aVar2.f10548s;
                    }
                    a(aVar2, arrayList);
                }
            }
            a(aVar2, arrayList);
        }
        Context a10 = bVar.a();
        arrayList.addAll(com.bykv.vk.openvk.preload.geckox.a.a.a(a10));
        if (arrayList.isEmpty()) {
            statisticModel = null;
        } else {
            Common common = new Common(bVar.k(), bVar.m(), bVar.o(), com.bykv.vk.openvk.preload.geckox.utils.a.b(a10), e.a(a10), null, null);
            StatisticModel statisticModel2 = new StatisticModel();
            statisticModel2.common = common;
            statisticModel2.packages = arrayList;
            String uuid = UUID.randomUUID().toString();
            for (StatisticModel.PackageStatisticModel packageStatisticModel6 : arrayList) {
                packageStatisticModel6.logId = uuid;
            }
            statisticModel = statisticModel2;
        }
        if (statisticModel == null || statisticModel.packages == null) {
            return;
        }
        IStatisticMonitor n10 = bVar.n();
        if (n10 != null) {
            try {
                for (StatisticModel.PackageStatisticModel packageStatisticModel7 : statisticModel.packages) {
                    Common common2 = statisticModel.common;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("params_for_special", "gecko");
                    jSONObject.put("region", common2.region);
                    jSONObject.put("err_code", packageStatisticModel7.errCode);
                    jSONObject.put("err_msg", packageStatisticModel7.errMsg);
                    jSONObject.put("sdk_version", common2.sdkVersion);
                    jSONObject.put("access_key", packageStatisticModel7.accessKey);
                    jSONObject.put("stats_type", packageStatisticModel7.statsType);
                    jSONObject.put("device_id", common2.deviceId);
                    Long l10 = packageStatisticModel7.patchId;
                    jSONObject.put("patch_id", l10 == null ? 0L : l10.longValue());
                    jSONObject.put("group_name", packageStatisticModel7.groupName);
                    jSONObject.put(ge.E, common2.os);
                    jSONObject.put("app_version", common2.appVersion);
                    jSONObject.put("device_model", common2.deviceModel);
                    jSONObject.put("channel", packageStatisticModel7.channel);
                    Long l11 = packageStatisticModel7.f10529id;
                    jSONObject.put("id", l11 == null ? 0L : l11.longValue());
                    jSONObject.put("ac", common2.f10518ac);
                    Integer num = packageStatisticModel7.downloadRetryTimes;
                    jSONObject.put("download_retry_times", num == null ? 0 : num.intValue());
                    String str = packageStatisticModel7.downloadUrl;
                    Object obj = "";
                    if (str == null) {
                        str = "";
                    }
                    jSONObject.put(BoxSharedLink.FIELD_DOWNLOAD_URL, str);
                    jSONObject.put("download_duration", packageStatisticModel7.downloadDuration);
                    List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = packageStatisticModel7.downloadFailRecords;
                    if (list2 != null) {
                        obj = list2;
                    }
                    jSONObject.put("download_fail_records", obj);
                    jSONObject.put("log_id", packageStatisticModel7.logId);
                    Long l12 = packageStatisticModel7.activeCheckDuration;
                    jSONObject.put("active_check_duration", l12 == null ? 0L : l12.longValue());
                    Long l13 = packageStatisticModel7.applyDuration;
                    jSONObject.put("apply_duration", l13 == null ? 0L : l13.longValue());
                    n10.upload("geckosdk_update_stats", jSONObject);
                }
            } catch (Throwable th2) {
                GeckoLogger.w("gecko-debug-tag", "UploadStatistic.upload:", th2);
            }
        }
        if (bVar.c()) {
            try {
                final String a11 = com.bykv.vk.openvk.preload.geckox.c.b.a().b().a(statisticModel);
                if (TextUtils.isEmpty(a11)) {
                    return;
                }
                final String str2 = AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + bVar.j() + "/gecko/server/packages/stats";
                com.bykv.vk.openvk.preload.geckox.b.g().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Response doPost;
                        for (int i10 = 0; i10 < 3; i10++) {
                            try {
                                doPost = com.bykv.vk.openvk.preload.geckox.b.this.i().doPost(str2, a11);
                            } catch (Exception e10) {
                                GeckoLogger.w("gecko-debug-tag", "upload statistic:", e10);
                            }
                            if (doPost.code == 200) {
                                if (new JSONObject(doPost.body).getInt("status") == 0) {
                                    return;
                                }
                            } else {
                                throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str2);
                                break;
                            }
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }
}
