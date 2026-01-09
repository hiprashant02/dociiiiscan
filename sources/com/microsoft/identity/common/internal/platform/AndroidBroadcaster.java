package com.microsoft.identity.common.internal.platform;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.microsoft.identity.common.java.util.IBroadcaster;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidBroadcaster implements IBroadcaster {
    @NonNull
    private final Context mContext;

    public AndroidBroadcaster(@NonNull Context context) {
        if (context != null) {
            this.mContext = context;
            return;
        }
        throw new NullPointerException("mContext is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.util.IBroadcaster
    public void sendBroadcast(@NonNull String str, PropertyBag propertyBag) {
        if (str != null) {
            Intent intent = new Intent();
            intent.setAction(str);
            if (propertyBag != null) {
                for (String str2 : propertyBag.keySet()) {
                    intent.putExtra(str2, (Parcelable[]) propertyBag.get(str2));
                }
            }
            this.mContext.sendBroadcast(intent);
            return;
        }
        throw new NullPointerException("broadcastId is marked non-null but is null");
    }
}
