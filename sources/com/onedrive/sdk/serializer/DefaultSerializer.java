package com.onedrive.sdk.serializer;

import com.google.gson.Gson;
import com.google.gson.k;
import com.onedrive.sdk.logger.ILogger;
/* loaded from: classes3.dex */
public class DefaultSerializer implements ISerializer {
    private final Gson mGson;
    private final ILogger mLogger;

    public DefaultSerializer(ILogger iLogger) {
        this.mLogger = iLogger;
        this.mGson = GsonFactory.getGsonInstance(iLogger);
    }

    @Override // com.onedrive.sdk.serializer.ISerializer
    public <T> T deserializeObject(String str, Class<T> cls) {
        T t10 = (T) this.mGson.o(str, cls);
        if (t10 instanceof IJsonBackedObject) {
            ILogger iLogger = this.mLogger;
            iLogger.logDebug("Deserializing type " + cls.getSimpleName());
            ((IJsonBackedObject) t10).setRawObject(this, (k) this.mGson.o(str, k.class));
        } else {
            ILogger iLogger2 = this.mLogger;
            iLogger2.logDebug("Deserializing a non-IJsonBackedObject type " + cls.getSimpleName());
        }
        return t10;
    }

    @Override // com.onedrive.sdk.serializer.ISerializer
    public <T> String serializeObject(T t10) {
        ILogger iLogger = this.mLogger;
        iLogger.logDebug("Serializing type " + t10.getClass().getSimpleName());
        return this.mGson.x(t10);
    }
}
