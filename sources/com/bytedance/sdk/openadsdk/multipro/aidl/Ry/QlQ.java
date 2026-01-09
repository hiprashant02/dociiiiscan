package com.bytedance.sdk.openadsdk.multipro.aidl.Ry;

import android.os.RemoteCallbackList;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class QlQ extends Ry {
    private static final Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> Ry = Collections.synchronizedMap(new HashMap());
    private static volatile QlQ tU;

    public static QlQ Ry() {
        if (tU == null) {
            synchronized (QlQ.class) {
                if (tU == null) {
                    tU = new QlQ();
                }
            }
        }
        return tU;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeFullVideoCallback(String str, String str2) {
        Ry(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerFullVideoListener(String str, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) {
        RemoteCallbackList<IFullScreenVideoAdInteractionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iFullScreenVideoAdInteractionListener);
        Ry.put(str, remoteCallbackList);
    }

    private synchronized void Ry(String str, String str2) {
        RemoteCallbackList<IFullScreenVideoAdInteractionListener> remoteCallbackList;
        try {
            Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> map = Ry;
            if (map != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackList = map.remove(str);
                } else {
                    remoteCallbackList = map.get(str);
                }
                if (remoteCallbackList != null) {
                    int beginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i10 = 0; i10 < beginBroadcast; i10++) {
                        IFullScreenVideoAdInteractionListener broadcastItem = remoteCallbackList.getBroadcastItem(i10);
                        if (broadcastItem != null) {
                            if ("onAdShow".equals(str2)) {
                                broadcastItem.onAdShow();
                            } else if ("onAdClose".equals(str2)) {
                                broadcastItem.onAdClose();
                            } else if ("onAdVideoBarClick".equals(str2)) {
                                broadcastItem.onAdVideoBarClick();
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
            AC.Ry("MultiProcess", "fullScreen1 method " + str2 + " throws Exception :", th2);
        }
    }
}
