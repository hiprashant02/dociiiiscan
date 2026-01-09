package com.bykv.vk.openvk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.SystemClock;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* compiled from: AbandonChannelClenUtils.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public String f10383a;

    /* renamed from: b  reason: collision with root package name */
    public String f10384b;

    /* renamed from: c  reason: collision with root package name */
    public String f10385c;

    /* renamed from: d  reason: collision with root package name */
    public String f10386d;

    /* renamed from: e  reason: collision with root package name */
    public String f10387e;

    /* renamed from: f  reason: collision with root package name */
    public String f10388f;

    /* renamed from: g  reason: collision with root package name */
    public int f10389g;

    public static void a(final Context context, Map<String, ComponentModel.a> map, File file, final com.bykv.vk.openvk.preload.geckox.e.a.a aVar) {
        final ArrayList arrayList;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ComponentModel.a> entry : map.entrySet()) {
                if (new File(file, entry.getKey()).isDirectory()) {
                    entry.getValue();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            arrayList = null;
        }
        if (arrayList == null) {
            return;
        }
        com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context2 = context;
                    List list = arrayList;
                    if (list != null && !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                            long uptimeMillis = SystemClock.uptimeMillis();
                            boolean a10 = com.bykv.vk.openvk.preload.geckox.utils.b.a((File) null);
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            if (a10) {
                                b.a(context2).a(200, 0, null, uptimeMillis2 - uptimeMillis);
                            } else {
                                b.a(context2).a(201, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "delete failed", uptimeMillis2 - uptimeMillis);
                            }
                        }
                    }
                } catch (Exception e11) {
                    GeckoLogger.w("clean-channel", "", e11);
                }
            }
        });
    }

    public static List<StatisticModel.PackageStatisticModel> a(Context context) {
        return b.a(context).a();
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b bVar) {
        if (bVar.c()) {
            Common common = new Common(bVar.k(), bVar.m(), bVar.o(), com.bykv.vk.openvk.preload.geckox.utils.a.b(bVar.a()), e.a(bVar.a()), null, null);
            StatisticModel statisticModel = new StatisticModel();
            statisticModel.common = common;
            statisticModel.packages.addAll(b.a(bVar.a()).a());
            if (statisticModel.packages.isEmpty()) {
                return;
            }
            String str = AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + bVar.j() + "/gecko/server/packages/stats";
            try {
                Response doPost = bVar.i().doPost(str, com.bykv.vk.openvk.preload.geckox.c.b.a().b().a(statisticModel));
                if (doPost.code == 200) {
                    if (new JSONObject(doPost.body).getInt("status") != 0) {
                        throw new RuntimeException("upload failed");
                    }
                    return;
                }
                throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }
}
