package com.bytedance.sdk.openadsdk.pjf;

import android.content.Context;
import android.os.Handler;
import java.util.List;
/* loaded from: classes.dex */
public interface tU {
    Context getContext();

    Handler getHandler();

    int getOnceLogCount();

    int getOnceLogInterval();

    int getUploadIntervalTime();

    boolean isMonitorOpen();

    void onMonitorUpload(List<com.bytedance.sdk.openadsdk.pjf.tU.Ry> list);
}
