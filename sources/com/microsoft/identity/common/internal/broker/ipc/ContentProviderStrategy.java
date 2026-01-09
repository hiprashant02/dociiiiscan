package com.microsoft.identity.common.internal.broker.ipc;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.exception.BrokerCommunicationException;
import com.microsoft.identity.common.internal.broker.ipc.IIpcStrategy;
import com.microsoft.identity.common.internal.util.ParcelableUtil;
import com.microsoft.identity.common.logging.Logger;
import java.util.List;
/* loaded from: classes4.dex */
public class ContentProviderStrategy implements IIpcStrategy {
    private static final String TAG = "com.microsoft.identity.common.internal.broker.ipc.ContentProviderStrategy";
    private final Context mContext;

    public ContentProviderStrategy(Context context) {
        this.mContext = context;
    }

    private String getContentProviderAuthority(String str) {
        return str + "." + AuthenticationConstants.BrokerContentProvider.AUTHORITY;
    }

    private Uri getContentProviderURI(String str, String str2) {
        String contentProviderAuthority = getContentProviderAuthority(str);
        return Uri.parse(AuthenticationConstants.BrokerContentProvider.CONTENT_SCHEME + contentProviderAuthority + str2);
    }

    @Override // com.microsoft.identity.common.internal.broker.ipc.IIpcStrategy
    public Bundle communicateToBroker(BrokerOperationBundle brokerOperationBundle) {
        String str;
        String str2 = TAG + ":communicateToBroker";
        Logger.info(str2, "Broker operation name: " + brokerOperationBundle.getOperation().name() + " brokerPackage: " + brokerOperationBundle.getTargetBrokerAppPackageName());
        Uri contentProviderURI = getContentProviderURI(brokerOperationBundle.getTargetBrokerAppPackageName(), brokerOperationBundle.getContentProviderPath());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request to BrokerContentProvider for uri path ");
        sb2.append(brokerOperationBundle.getContentProviderPath());
        Logger.info(str2, sb2.toString());
        Bundle bundle = brokerOperationBundle.getBundle();
        if (bundle != null) {
            str = Base64.encodeToString(ParcelableUtil.marshall(bundle), 0);
        } else {
            str = null;
        }
        Cursor query = this.mContext.getContentResolver().query(contentProviderURI, null, str, null, null);
        try {
            if (query != null) {
                try {
                    Bundle extras = query.getExtras();
                    if (extras != null) {
                        Logger.info(str2, "Received successful result from Broker Content Provider.");
                        return extras;
                    }
                    Logger.error(str2, "Received an empty bundle. This means the operation is not supported on the other side. If you're using a newer feature, please bump the minimum protocol version.", null);
                    throw new BrokerCommunicationException(BrokerCommunicationException.Category.OPERATION_NOT_SUPPORTED_ON_SERVER_SIDE, getType(), "Received an empty bundle. This means the operation is not supported on the other side. If you're using a newer feature, please bump the minimum protocol version.", null);
                } catch (RuntimeException e10) {
                    Logger.error(str2, "Failed to get result from Broker Content Provider", e10);
                    throw new BrokerCommunicationException(BrokerCommunicationException.Category.CONNECTION_ERROR, getType(), "Failed to get result from Broker Content Provider", null);
                }
            }
            Logger.error(str2, "Failed to get result from Broker Content Provider, cursor is null", null);
            throw new BrokerCommunicationException(BrokerCommunicationException.Category.CONNECTION_ERROR, getType(), "Failed to get result from Broker Content Provider, cursor is null", null);
        } finally {
            query.close();
        }
    }

    @Override // com.microsoft.identity.common.internal.broker.ipc.IIpcStrategy
    public IIpcStrategy.Type getType() {
        return IIpcStrategy.Type.CONTENT_PROVIDER;
    }

    public boolean isBrokerContentProviderAvailable(String str) {
        String str2 = TAG + ":isBrokerContentProviderAvailable";
        String contentProviderAuthority = getContentProviderAuthority(str);
        List<ProviderInfo> queryContentProviders = this.mContext.getPackageManager().queryContentProviders(null, 0, 0);
        if (queryContentProviders == null) {
            Logger.error(str2, "Content Provider not found.", null);
            return false;
        }
        for (ProviderInfo providerInfo : queryContentProviders) {
            String str3 = providerInfo.authority;
            if (str3 != null && str3.equals(contentProviderAuthority)) {
                return true;
            }
        }
        return false;
    }
}
