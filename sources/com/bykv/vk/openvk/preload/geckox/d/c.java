package com.bykv.vk.openvk.preload.geckox.d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.File;
import java.io.FileFilter;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: GetServerChannelVersionInterceptorMulti.java */
/* loaded from: classes.dex */
public class c extends com.bykv.vk.openvk.preload.b.d<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {

    /* renamed from: d  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.b f10470d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, Map<String, Object>> f10471e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, List<CheckRequestBodyModel.TargetChannel>> f10472f;

    /* renamed from: g  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.e.a.a f10473g;

    /* renamed from: h  reason: collision with root package name */
    private String f10474h;

    /* renamed from: i  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.a.a f10475i = new com.bykv.vk.openvk.preload.geckox.a.a();

    /* compiled from: GetServerChannelVersionInterceptorMulti.java */
    /* loaded from: classes.dex */
    public static class a extends RuntimeException {
        a(String str) {
            super(str);
        }
    }

    /* compiled from: GetServerChannelVersionInterceptorMulti.java */
    /* loaded from: classes.dex */
    public static class b extends RuntimeException {
        b(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* compiled from: GetServerChannelVersionInterceptorMulti.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.d.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0168c extends RuntimeException {
        C0168c(String str, Throwable th2) {
            super(str, th2);
        }
    }

    private static void b(List<Pair<String, com.bykv.vk.openvk.preload.geckox.f.a>> list) {
        if (list == null) {
            return;
        }
        for (Pair<String, com.bykv.vk.openvk.preload.geckox.f.a> pair : list) {
            try {
                ((com.bykv.vk.openvk.preload.geckox.f.a) pair.second).a();
            } catch (Exception e10) {
                GeckoLogger.e("gecko-debug-tag", "releaseLock:", e10);
            }
        }
    }

    private List<Pair<String, com.bykv.vk.openvk.preload.geckox.f.a>> c(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (UpdatePackage updatePackage : list) {
            try {
                File file = new File(new File(this.f10470d.l(), updatePackage.getAccessKey()), updatePackage.getChannel());
                if (file.isFile()) {
                    com.bykv.vk.openvk.preload.geckox.utils.b.a(file);
                }
                if (!file.mkdirs() && !file.isDirectory()) {
                    GeckoLogger.d("gecko-debug-tag", "can not create channel dir：", file.getAbsolutePath());
                    throw new RuntimeException("can not create channel dir:" + file.getAbsolutePath());
                    break;
                }
                com.bykv.vk.openvk.preload.geckox.f.a a10 = com.bykv.vk.openvk.preload.geckox.f.a.a(file.getAbsolutePath() + File.separator + "update.lock");
                if (a10 != null) {
                    arrayList.add(new Pair(updatePackage.getChannel(), a10));
                    arrayList2.add(updatePackage);
                } else {
                    com.bykv.vk.openvk.preload.geckox.e.a.a aVar = this.f10473g;
                    updatePackage.getChannel();
                }
            } catch (Exception e10) {
                GeckoLogger.e("gecko-debug-tag", "filterChannel:", e10);
                updatePackage.getChannel();
                com.bykv.vk.openvk.preload.geckox.e.a.a aVar2 = this.f10473g;
            }
        }
        list.clear();
        list.addAll(arrayList2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bykv.vk.openvk.preload.b.d
    public final void a(Object... objArr) {
        super.a(objArr);
        this.f10470d = (com.bykv.vk.openvk.preload.geckox.b) objArr[0];
        this.f10471e = (Map) objArr[1];
        this.f10472f = (Map) objArr[2];
        this.f10473g = (com.bykv.vk.openvk.preload.geckox.e.a.a) objArr[3];
        this.f10474h = (String) objArr[4];
    }

    private String b(Map<String, List<Pair<String, Long>>> map) {
        List<CheckRequestBodyModel.TargetChannel> list;
        CheckRequestBodyModel checkRequestBodyModel = new CheckRequestBodyModel();
        Context a10 = this.f10470d.a();
        checkRequestBodyModel.setCommon(new Common(this.f10470d.k(), this.f10470d.m(), this.f10470d.o(), com.bykv.vk.openvk.preload.geckox.utils.a.b(a10), com.bykv.vk.openvk.preload.geckox.utils.e.a(a10), null, null));
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<Pair<String, Long>>> entry : map.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Pair<String, Long> pair : entry.getValue()) {
                CheckRequestBodyModel.LocalChannel localChannel = new CheckRequestBodyModel.LocalChannel();
                localChannel.localVersion = (Long) pair.second;
                hashMap2.put(pair.first, localChannel);
            }
            hashMap.put(entry.getKey(), hashMap2);
        }
        try {
            com.bykv.vk.openvk.preload.a.d b10 = com.bykv.vk.openvk.preload.geckox.c.b.a().b();
            this.f10475i.f10383a = b10.a(hashMap);
            checkRequestBodyModel.setLocal(hashMap);
            HashMap hashMap3 = new HashMap();
            for (String str : this.f10470d.e()) {
                CheckRequestBodyModel.Group group = new CheckRequestBodyModel.Group();
                group.groupName = this.f10474h;
                Map<String, List<CheckRequestBodyModel.TargetChannel>> map2 = this.f10472f;
                if (map2 != null && !map2.isEmpty() && (list = this.f10472f.get(str)) != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    group.targetChannels = arrayList;
                    arrayList.addAll(list);
                }
                hashMap3.put(str, group);
            }
            this.f10475i.f10384b = b10.a(hashMap3);
            checkRequestBodyModel.setDeployments(hashMap3);
            Map<String, Map<String, Object>> map3 = this.f10471e;
            if (map3 != null) {
                this.f10475i.f10385c = b10.a(map3);
                checkRequestBodyModel.setCustom(this.f10471e);
            }
            return b10.a(checkRequestBodyModel);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.vk.openvk.preload.b.d
    public Object a(com.bykv.vk.openvk.preload.b.b<List<UpdatePackage>> bVar, Map<String, List<Pair<String, Long>>> map) {
        List<Pair<String, com.bykv.vk.openvk.preload.geckox.f.a>> list;
        char c10 = 2;
        int i10 = 0;
        char c11 = 1;
        GeckoLogger.d("gecko-debug-tag", "start get server channel version[v3]... local channel version:", map);
        Map<String, List<UpdatePackage>> a10 = a(map);
        com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.f10470d, this.f10475i);
        for (Map.Entry<String, List<UpdatePackage>> entry : a10.entrySet()) {
            Iterator<UpdatePackage> it2 = entry.getValue().iterator();
            while (it2.hasNext()) {
                UpdatePackage next = it2.next();
                long localVersion = next.getLocalVersion();
                long version = next.getVersion();
                if (version < localVersion) {
                    Object[] objArr = new Object[5];
                    objArr[i10] = next.getChannel();
                    objArr[c11] = "rollback：";
                    objArr[c10] = Long.valueOf(localVersion);
                    objArr[3] = "->";
                    objArr[4] = Long.valueOf(version);
                    GeckoLogger.d("gecko-debug-tag", objArr);
                    File[] listFiles = new File(this.f10470d.l(), next.getAccessKey() + File.separator + next.getChannel()).listFiles(new FileFilter() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.1
                        @Override // java.io.FileFilter
                        public final boolean accept(File file) {
                            return file.isDirectory();
                        }
                    });
                    if (listFiles == null || listFiles.length == 0) {
                        c10 = 2;
                        c11 = 1;
                        i10 = 0;
                    } else {
                        int length = listFiles.length;
                        int i11 = i10;
                        while (i11 < length) {
                            File file = listFiles[i11];
                            try {
                                int i12 = (Long.parseLong(file.getName()) > version ? 1 : (Long.parseLong(file.getName()) == version ? 0 : -1));
                                if (i12 > 0) {
                                    final File file2 = new File(file.getParent(), file.getName() + "--pending-delete");
                                    file.renameTo(file2);
                                    com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            com.bykv.vk.openvk.preload.geckox.utils.b.a(file2);
                                        }
                                    });
                                } else if (i12 == 0) {
                                    it2.remove();
                                }
                            } catch (Exception unused) {
                            }
                            i11++;
                            c10 = 2;
                            c11 = 1;
                            i10 = 0;
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<UpdatePackage>> entry2 : a10.entrySet()) {
            arrayList.addAll(entry2.getValue());
        }
        Object obj = null;
        try {
            list = c(arrayList);
            try {
                obj = bVar.a((com.bykv.vk.openvk.preload.b.b<List<UpdatePackage>>) arrayList);
                b(list);
                GeckoLogger.d("gecko-debug-tag", "all channel update finished");
            } catch (Throwable th2) {
                th = th2;
                try {
                    GeckoLogger.e("gecko-debug-tag", "filterChannel:", th);
                    b(list);
                    GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                    a(arrayList);
                    return obj;
                } catch (Throwable th3) {
                    b(list);
                    GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            list = null;
        }
        a(arrayList);
        return obj;
    }

    private void a(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return;
        }
        for (UpdatePackage updatePackage : list) {
            com.bykv.vk.openvk.preload.geckox.a.c.a(new File(new File(this.f10470d.l(), updatePackage.getAccessKey()), updatePackage.getChannel()).getAbsolutePath());
        }
    }

    private Map<String, List<UpdatePackage>> a(Map<String, List<Pair<String, Long>>> map) {
        String b10 = b(map);
        String str = AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX + this.f10470d.j() + "/gecko/server/v3/package";
        try {
            this.f10475i.f10388f = com.bykv.vk.openvk.preload.geckox.utils.e.a(this.f10470d.a());
            Response doPost = this.f10470d.i().doPost(str, b10);
            com.bykv.vk.openvk.preload.geckox.a.a aVar = this.f10475i;
            aVar.f10389g = doPost.code;
            aVar.f10386d = doPost.msg;
            Map<String, String> map2 = doPost.headers;
            String str2 = "";
            if (map2 != null && !map2.isEmpty()) {
                String str3 = map2.get("x-tt-logid");
                if (TextUtils.isEmpty(str3)) {
                    str3 = map2.get("X-Tt-Logid");
                    if (TextUtils.isEmpty(str3)) {
                        String str4 = map2.get("X-TT-LOGID");
                        if (!TextUtils.isEmpty(str4)) {
                            str2 = str4;
                        }
                    }
                }
                str2 = str3;
            }
            aVar.f10387e = str2;
            if (doPost.code == 200) {
                String str5 = doPost.body;
                GeckoLogger.d("gecko-debug-tag", "response:", str5);
                try {
                    com.bykv.vk.openvk.preload.geckox.model.Response response = (com.bykv.vk.openvk.preload.geckox.model.Response) (str5 == null ? null : com.bykv.vk.openvk.preload.geckox.c.b.a().b().a(new StringReader(str5), new com.bykv.vk.openvk.preload.a.c.a<com.bykv.vk.openvk.preload.geckox.model.Response<ComponentModel>>() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.3
                    }.b()));
                    int i10 = response.status;
                    if (i10 == 0) {
                        if (response.data != 0) {
                            com.bykv.vk.openvk.preload.geckox.a.a.a(this.f10470d.a(), ((ComponentModel) response.data).getUniversalStrategies(), this.f10470d.l(), this.f10473g);
                            Map<String, List<UpdatePackage>> packages = ((ComponentModel) response.data).getPackages();
                            if (packages != null && !packages.isEmpty()) {
                                for (String str6 : this.f10470d.e()) {
                                    List<UpdatePackage> list = packages.get(str6);
                                    if (list != null && !list.isEmpty()) {
                                        for (UpdatePackage updatePackage : list) {
                                            updatePackage.setAccessKey(str6);
                                            updatePackage.setLocalVersion(a(map.get(str6), updatePackage.getChannel()));
                                        }
                                    }
                                }
                                return packages;
                            }
                            com.bykv.vk.openvk.preload.geckox.a.a.a(this.f10470d);
                            return new HashMap();
                        } else {
                            com.bykv.vk.openvk.preload.geckox.a.a aVar2 = this.f10475i;
                            aVar2.f10386d = "check update error：response.data==null";
                            com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.f10470d, aVar2);
                            throw new a("check update error：response.data==null");
                        }
                    }
                    if (i10 == 2000) {
                        com.bykv.vk.openvk.preload.geckox.a.a.a(this.f10470d);
                        return new HashMap();
                    }
                    String str7 = "check update error，unknow status code，response.status：" + response.status;
                    com.bykv.vk.openvk.preload.geckox.a.a aVar3 = this.f10475i;
                    aVar3.f10386d = str7;
                    com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.f10470d, aVar3);
                    throw new a(str7);
                } catch (Throwable th2) {
                    this.f10475i.f10386d = "json parse failed：" + th2.getMessage();
                    com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.f10470d, this.f10475i);
                    throw new b("json parse failed：" + str5 + " caused by:" + th2.getMessage(), th2);
                }
            }
            throw new NetworkErrorException("net work get failed, code: " + doPost.code + ", url:" + str);
        } catch (Exception e10) {
            com.bykv.vk.openvk.preload.geckox.statistic.c.a(this.f10470d, this.f10475i);
            throw new C0168c("request failed：url:" + str + ", caused by:" + e10.getMessage(), e10);
        }
    }

    private static long a(List<Pair<String, Long>> list, String str) {
        for (Pair<String, Long> pair : list) {
            if (((String) pair.first).equals(str)) {
                return ((Long) pair.second).longValue();
            }
        }
        return 0L;
    }
}
