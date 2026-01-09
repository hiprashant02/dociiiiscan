package com.bytedance.sdk.openadsdk.multipro.aidl.Ry;

import android.os.RemoteCallbackList;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class LbE extends Ry {
    public static ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> Ry = new ConcurrentHashMap<>();
    private static volatile LbE tU;

    public static LbE Ry() {
        if (tU == null) {
            synchronized (LbE.class) {
                if (tU == null) {
                    tU = new LbE();
                }
            }
        }
        return tU;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeDisLikeClosedCallback(String str, String str2) {
        Ry(str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerDisLikeClosedListener(String str, IDislikeClosedListener iDislikeClosedListener) {
        RemoteCallbackList<IDislikeClosedListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iDislikeClosedListener);
        Ry.put(str, remoteCallbackList);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public void unregisterDisLikeClosedListener(String str) {
        if (!TextUtils.isEmpty(str)) {
            Ry.remove(str);
        }
    }

    private synchronized void Ry(String str, String str2) {
        RemoteCallbackList<IDislikeClosedListener> remoteCallbackList;
        try {
            ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> concurrentHashMap = Ry;
            if (concurrentHashMap != null && (remoteCallbackList = concurrentHashMap.get(str)) != null) {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i10 = 0; i10 < beginBroadcast; i10++) {
                    IDislikeClosedListener broadcastItem = remoteCallbackList.getBroadcastItem(i10);
                    if (broadcastItem != null && "onItemClickClosed".equals(str2)) {
                        broadcastItem.onItemClickClosed();
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th2) {
            AC.Ry("MultiProcess", "dislike '" + str2 + "'  throws Exception :", th2);
        }
    }
}
