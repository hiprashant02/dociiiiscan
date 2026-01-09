package com.bytedance.sdk.openadsdk.multipro.aidl.Ry;

import android.os.RemoteCallbackList;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.ironsource.ou;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class tU extends Ry {
    private static final Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> Ry = Collections.synchronizedMap(new HashMap());
    private static volatile tU tU;

    public static tU Ry() {
        if (tU == null) {
            synchronized (tU.class) {
                if (tU == null) {
                    tU = new tU();
                }
            }
        }
        return tU;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeAppOpenAdCallback(String str, String str2) {
        Ry(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerAppOpenAdListener(String str, IAppOpenAdInteractionListener iAppOpenAdInteractionListener) {
        RemoteCallbackList<IAppOpenAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iAppOpenAdInteractionListener);
        Ry.put(str, remoteCallbackList);
    }

    private synchronized void Ry(String str, String str2) {
        RemoteCallbackList<IAppOpenAdInteractionListener> remoteCallbackList;
        try {
            Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> map = Ry;
            if (map != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackList = map.remove(str);
                } else {
                    remoteCallbackList = map.get(str);
                }
                if (remoteCallbackList != null) {
                    int beginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i10 = 0; i10 < beginBroadcast; i10++) {
                        IAppOpenAdInteractionListener broadcastItem = remoteCallbackList.getBroadcastItem(i10);
                        if (broadcastItem != null) {
                            if ("onAdShow".equals(str2)) {
                                broadcastItem.onAdShow();
                            } else if (ou.f26553f.equals(str2)) {
                                broadcastItem.onAdClicked();
                            } else if ("onAdSkip".equals(str2)) {
                                broadcastItem.onAdSkip();
                            } else if ("onAdTimeOver".equals(str2)) {
                                broadcastItem.onAdTimeOver();
                            } else if ("recycleRes".equals(str2)) {
                                broadcastItem.onDestroy();
                            }
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            AC.Ry("MultiProcess", "appOpenAd1 method " + str2 + " throws Exception :", th2);
        }
    }
}
