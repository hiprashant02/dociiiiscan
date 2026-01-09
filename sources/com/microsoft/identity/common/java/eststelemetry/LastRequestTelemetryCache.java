package com.microsoft.identity.common.java.eststelemetry;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.logging.Logger;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class LastRequestTelemetryCache implements IRequestTelemetryCache<LastRequestTelemetry> {
    static final String LAST_TELEMETRY_HEADER_STRING_CACHE_KEY = "last_telemetry_header_string";
    static final String LAST_TELEMETRY_OBJECT_CACHE_KEY = "last_telemetry_object";
    static final String LAST_TELEMETRY_SCHEMA_VERSION_CACHE_KEY = "last_telemetry_schema_version";
    private static final String TAG = "LastRequestTelemetryCache";
    private static final Gson mGson = new Gson();
    private final INameValueStorage<String> mStorage;

    public LastRequestTelemetryCache(@NonNull INameValueStorage<String> iNameValueStorage) {
        if (iNameValueStorage != null) {
            String str = TAG;
            Logger.verbose(str, "Init: " + str);
            this.mStorage = iNameValueStorage;
            return;
        }
        throw new NullPointerException("keyPairStorage is marked non-null but is null");
    }

    private String generateCacheValue(LastRequestTelemetry lastRequestTelemetry) {
        Gson gson = mGson;
        return gson.w(gson.E(lastRequestTelemetry).g());
    }

    private void saveRequestTelemetryObjectToCache(@NonNull LastRequestTelemetry lastRequestTelemetry) {
        if (lastRequestTelemetry != null) {
            saveToTelemetryCache(LAST_TELEMETRY_OBJECT_CACHE_KEY, generateCacheValue(lastRequestTelemetry));
            return;
        }
        throw new NullPointerException("requestTelemetry is marked non-null but is null");
    }

    private void saveTelemetryHeaderStringToCache(@NonNull LastRequestTelemetry lastRequestTelemetry) {
        if (lastRequestTelemetry != null) {
            saveToTelemetryCache(LAST_TELEMETRY_HEADER_STRING_CACHE_KEY, lastRequestTelemetry.getCompleteHeaderString());
            return;
        }
        throw new NullPointerException("requestTelemetry is marked non-null but is null");
    }

    private void saveTelemetrySchemaVersionToCache(@NonNull LastRequestTelemetry lastRequestTelemetry) {
        if (lastRequestTelemetry != null) {
            saveToTelemetryCache(LAST_TELEMETRY_SCHEMA_VERSION_CACHE_KEY, lastRequestTelemetry.getSchemaVersion());
            return;
        }
        throw new NullPointerException("requestTelemetry is marked non-null but is null");
    }

    private void saveToTelemetryCache(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                this.mStorage.put(str, str2);
                return;
            }
            throw new NullPointerException("cacheValue is marked non-null but is null");
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetryCache
    public void clear() {
        this.mStorage.clear();
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetryCache
    public synchronized LastRequestTelemetry getRequestTelemetryFromCache() {
        try {
            String str = this.mStorage.get(LAST_TELEMETRY_OBJECT_CACHE_KEY);
            if (str == null) {
                Logger.info(TAG + ":getRequestTelemetryFromCache", "There is no last request telemetry saved in the cache. Returning NULL");
                return null;
            }
            LastRequestTelemetry lastRequestTelemetry = (LastRequestTelemetry) mGson.o(str, LastRequestTelemetry.class);
            if (lastRequestTelemetry == null) {
                Logger.warn(TAG + ":getRequestTelemetryFromCache", "Last Request Telemetry deserialization failed");
            }
            return lastRequestTelemetry;
        } catch (JsonSyntaxException e10) {
            Logger.error(TAG + ":getRequestTelemetryFromCache", "Last Request Telemetry deserialization failed", e10);
            return null;
        } catch (OutOfMemoryError e11) {
            this.mStorage.clear();
            throw e11;
        }
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetryCache
    public synchronized void saveRequestTelemetryToCache(@NonNull LastRequestTelemetry lastRequestTelemetry) {
        if (lastRequestTelemetry != null) {
            Logger.verbose(TAG, "Saving Last Request Telemetry to cache...");
            saveRequestTelemetryObjectToCache(lastRequestTelemetry);
            saveTelemetryHeaderStringToCache(lastRequestTelemetry);
            saveTelemetrySchemaVersionToCache(lastRequestTelemetry);
        } else {
            throw new NullPointerException("requestTelemetry is marked non-null but is null");
        }
    }
}
