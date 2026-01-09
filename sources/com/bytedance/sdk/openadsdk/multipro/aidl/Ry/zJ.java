package com.bytedance.sdk.openadsdk.multipro.aidl.Ry;

import android.os.RemoteCallbackList;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import java.util.HashMap;
/* loaded from: classes.dex */
public class zJ extends Ry {
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> Ry = new HashMap<>();
    private static volatile zJ tU;

    public static zJ Ry() {
        if (tU == null) {
            synchronized (zJ.class) {
                if (tU == null) {
                    tU = new zJ();
                }
            }
        }
        return tU;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String str, String str2) {
        RemoteCallbackList<ICommonPermissionListener> remove = Ry.remove(str);
        if (remove == null) {
            return;
        }
        int beginBroadcast = remove.beginBroadcast();
        for (int i10 = 0; i10 < beginBroadcast; i10++) {
            ICommonPermissionListener broadcastItem = remove.getBroadcastItem(i10);
            if (broadcastItem != null) {
                if (str2 == null) {
                    broadcastItem.onGranted();
                } else {
                    broadcastItem.onDenied(str2);
                }
            }
        }
        remove.finishBroadcast();
        remove.kill();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.Ry.Ry, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) {
        if (iCommonPermissionListener == null) {
            return;
        }
        RemoteCallbackList<ICommonPermissionListener> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(iCommonPermissionListener);
        Ry.put(str, remoteCallbackList);
    }
}
