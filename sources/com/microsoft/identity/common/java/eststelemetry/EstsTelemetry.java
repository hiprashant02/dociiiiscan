package com.microsoft.identity.common.java.eststelemetry;

import com.microsoft.identity.common.java.commands.ICommand;
import com.microsoft.identity.common.java.commands.ICommandResult;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.DiagnosticContext;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.result.ILocalAuthenticationResult;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.InMemoryStorage;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class EstsTelemetry {
    private static final String LAST_REQUEST_TELEMETRY_STORAGE_FILE = "com.microsoft.identity.client.last_request_telemetry";
    private static final String SUPPLEMENTAL_TELEMETRY_DATA_CACHE_FILE_NAME = "com.microsoft.identity.client.supplemental_telemetry_data_cache";
    private static final String TAG = "EstsTelemetry";
    private static volatile EstsTelemetry sEstsTelemetryInstance;
    private LastRequestTelemetryCache mLastRequestTelemetryCache;
    private final INameValueStorage<Set<FailedRequest>> mSentFailedRequests;
    private INameValueStorage<String> mSupplementalTelemetryDataCache;
    private final INameValueStorage<CurrentRequestTelemetry> mTelemetryMap;

    EstsTelemetry() {
        this(new InMemoryStorage(), new InMemoryStorage());
    }

    private synchronized void addFromSupplementalTelemetryToCurrentTelemetry() {
        if (this.mSupplementalTelemetryDataCache != null) {
            getInstance().emit(this.mSupplementalTelemetryDataCache.getAll());
        }
    }

    private synchronized void emitToSupplementalTelemetryCache(@NonNull String str, String str2) {
        if (str != null) {
            if (this.mSupplementalTelemetryDataCache != null && SchemaConstants.isOfflineEmitAllowedForThisField(str)) {
                this.mSupplementalTelemetryDataCache.put(str, str2);
            }
        } else {
            throw new NullPointerException("key is marked non-null but is null");
        }
    }

    private String getCurrentTelemetryHeaderString() {
        String str = DiagnosticContext.INSTANCE.getRequestContext().get("correlation_id");
        if (str == null) {
            Logger.warn(TAG + ":getCurrentTelemetryHeaderString", "correlation ID is null.");
            return null;
        }
        CurrentRequestTelemetry currentRequestTelemetry = this.mTelemetryMap.get(str);
        if (currentRequestTelemetry == null) {
            Logger.warn(TAG + ":getCurrentTelemetryHeaderString", "currentTelemetry for correlation ID:" + str + " is null.");
            return null;
        }
        addFromSupplementalTelemetryToCurrentTelemetry();
        return currentRequestTelemetry.getCompleteHeaderString();
    }

    private CurrentRequestTelemetry getCurrentTelemetryInstance(String str) {
        if (this.mTelemetryMap != null && str != null && !str.equals(TelemetryEventStrings.Value.UNSET)) {
            return this.mTelemetryMap.get(str);
        }
        return null;
    }

    private String getErrorCodeFromCommandResult(@NonNull ICommandResult iCommandResult) {
        if (iCommandResult != null) {
            if (iCommandResult.getStatus() == ICommandResult.ResultStatus.ERROR) {
                return ((BaseException) iCommandResult.getResult()).getErrorCode();
            }
            if (iCommandResult.getStatus() == ICommandResult.ResultStatus.CANCEL) {
                return "user_cancel";
            }
            return null;
        }
        throw new NullPointerException("commandResult is marked non-null but is null");
    }

    public static synchronized EstsTelemetry getInstance() {
        EstsTelemetry estsTelemetry;
        synchronized (EstsTelemetry.class) {
            if (sEstsTelemetryInstance == null) {
                sEstsTelemetryInstance = new EstsTelemetry();
            }
            estsTelemetry = sEstsTelemetryInstance;
        }
        return estsTelemetry;
    }

    private synchronized String getLastTelemetryHeaderString() {
        if (this.mLastRequestTelemetryCache == null) {
            Logger.warn(TAG + ":getLastTelemetryHeaderString", "mLastRequestTelemetryCache is null.");
            return null;
        }
        String str = DiagnosticContext.INSTANCE.getRequestContext().get("correlation_id");
        if (str == null) {
            Logger.warn(TAG + ":getLastTelemetryHeaderString", "correlation ID is null.");
            return null;
        }
        LastRequestTelemetry requestTelemetryFromCache = this.mLastRequestTelemetryCache.getRequestTelemetryFromCache();
        if (requestTelemetryFromCache == null) {
            CurrentRequestTelemetry currentRequestTelemetry = this.mTelemetryMap.get(str);
            if (currentRequestTelemetry == null) {
                Logger.warn(TAG + ":getLastTelemetryHeaderString", "currentTelemetry for correlation ID:" + str + " is null.");
                return null;
            }
            LastRequestTelemetry lastRequestTelemetry = new LastRequestTelemetry(currentRequestTelemetry.getSchemaVersion());
            lastRequestTelemetry.copySharedValues(currentRequestTelemetry);
            lastRequestTelemetry.putInPlatformTelemetry(SchemaConstants.Key.ALL_TELEMETRY_DATA_SENT, "1");
            return lastRequestTelemetry.getCompleteHeaderString();
        }
        LastRequestTelemetry lastRequestTelemetry2 = new LastRequestTelemetry(requestTelemetryFromCache.getSchemaVersion());
        lastRequestTelemetry2.copySharedValues(requestTelemetryFromCache);
        List<FailedRequest> failedRequests = requestTelemetryFromCache.getFailedRequests();
        Set<FailedRequest> set = this.mSentFailedRequests.get(str);
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < failedRequests.size()) {
                if (lastRequestTelemetry2.getCompleteHeaderString().length() >= 3800) {
                    break;
                }
                FailedRequest failedRequest = failedRequests.get(i10);
                lastRequestTelemetry2.appendFailedRequest(failedRequest);
                if (set != null) {
                    set.add(failedRequest);
                }
                i10++;
            } else {
                z10 = true;
                break;
            }
        }
        lastRequestTelemetry2.putInPlatformTelemetry(SchemaConstants.Key.ALL_TELEMETRY_DATA_SENT, TelemetryUtils.getSchemaCompliantStringFromBoolean(z10));
        return lastRequestTelemetry2.getCompleteHeaderString();
    }

    private boolean isCurrentTelemetryAvailable() {
        if (getCurrentTelemetryInstance(DiagnosticContext.INSTANCE.getRequestContext().get("correlation_id")) != null) {
            return true;
        }
        return false;
    }

    private boolean isTelemetryLoggedByServer(@NonNull ICommand<?> iCommand, @NonNull ICommandResult iCommandResult) {
        int httpStatusCode;
        if (iCommand != null) {
            if (iCommandResult != null) {
                if (!iCommand.willReachTokenEndpoint()) {
                    return false;
                }
                if (iCommandResult.getStatus() == ICommandResult.ResultStatus.ERROR) {
                    BaseException baseException = (BaseException) iCommandResult.getResult();
                    if (!(baseException instanceof ServiceException) || (httpStatusCode = ((ServiceException) baseException).getHttpStatusCode()) == 0 || httpStatusCode == 429 || httpStatusCode >= 500) {
                        return false;
                    }
                    return true;
                } else if (iCommandResult.getStatus() == ICommandResult.ResultStatus.CANCEL) {
                    return false;
                } else {
                    if (iCommandResult.getStatus() == ICommandResult.ResultStatus.COMPLETED && (!(iCommandResult.getResult() instanceof ILocalAuthenticationResult) || ((ILocalAuthenticationResult) iCommandResult.getResult()).isServicedFromCache())) {
                        return false;
                    }
                    return true;
                }
            }
            throw new NullPointerException("commandResult is marked non-null but is null");
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    private LastRequestTelemetry loadLastRequestTelemetryFromCache() {
        LastRequestTelemetryCache lastRequestTelemetryCache = this.mLastRequestTelemetryCache;
        if (lastRequestTelemetryCache == null) {
            Logger.verbose(TAG + ":loadLastRequestTelemetry", "Last Request Telemetry Cache has not been initialized. Cannot load Last Request Telemetry data from cache.");
            return null;
        }
        return lastRequestTelemetryCache.getRequestTelemetryFromCache();
    }

    public synchronized void clear() {
        this.mTelemetryMap.clear();
        this.mSentFailedRequests.clear();
        LastRequestTelemetryCache lastRequestTelemetryCache = this.mLastRequestTelemetryCache;
        if (lastRequestTelemetryCache != null) {
            lastRequestTelemetryCache.clear();
        }
    }

    public void emit(Map<String, String> map) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            emit(entry.getKey(), entry.getValue());
        }
    }

    public void emitApiId(String str) {
        emit("Microsoft.MSAL.api_id", str);
    }

    public void emitForceRefresh(boolean z10) {
        emit("Microsoft.MSAL.force_refresh", TelemetryUtils.getSchemaCompliantStringFromBoolean(z10));
    }

    public synchronized void flush(@NonNull ICommand<?> iCommand, @NonNull ICommandResult iCommandResult) {
        if (iCommand != null) {
            if (iCommandResult != null) {
                String correlationId = iCommand.getCorrelationId();
                if (correlationId == null) {
                    Logger.info(TAG + ":flush", "correlation ID is null. Nothing to flush.");
                    return;
                }
                CurrentRequestTelemetry currentRequestTelemetry = this.mTelemetryMap.get(correlationId);
                if (currentRequestTelemetry == null) {
                    Logger.info(TAG + ":flush", "currentTelemetry is null. Nothing to flush.");
                    return;
                }
                LastRequestTelemetry loadLastRequestTelemetryFromCache = loadLastRequestTelemetryFromCache();
                if (loadLastRequestTelemetryFromCache == null) {
                    loadLastRequestTelemetryFromCache = (LastRequestTelemetry) new LastRequestTelemetry(currentRequestTelemetry.getSchemaVersion()).copySharedValues(currentRequestTelemetry);
                }
                if (isTelemetryLoggedByServer(iCommand, iCommandResult)) {
                    loadLastRequestTelemetryFromCache.resetSilentSuccessCount();
                    loadLastRequestTelemetryFromCache.wipeFailedRequestAndErrorForSubList(this.mSentFailedRequests.get(correlationId));
                    INameValueStorage<String> iNameValueStorage = this.mSupplementalTelemetryDataCache;
                    if (iNameValueStorage != null) {
                        iNameValueStorage.clear();
                    }
                }
                String errorCodeFromCommandResult = getErrorCodeFromCommandResult(iCommandResult);
                if (errorCodeFromCommandResult != null) {
                    loadLastRequestTelemetryFromCache.appendFailedRequest(currentRequestTelemetry.getApiId(), correlationId, errorCodeFromCommandResult);
                } else if (iCommandResult.getResult() != null && (iCommandResult.getResult() instanceof ILocalAuthenticationResult) && ((ILocalAuthenticationResult) iCommandResult.getResult()).isServicedFromCache()) {
                    loadLastRequestTelemetryFromCache.incrementSilentSuccessCount();
                }
                this.mTelemetryMap.remove(correlationId);
                this.mSentFailedRequests.remove(correlationId);
                LastRequestTelemetryCache lastRequestTelemetryCache = this.mLastRequestTelemetryCache;
                if (lastRequestTelemetryCache != null) {
                    lastRequestTelemetryCache.saveRequestTelemetryToCache(loadLastRequestTelemetryFromCache);
                } else {
                    Logger.warn(TAG + ":flush", "Last Request Telemetry Cache object was null. Unable to save request telemetry to cache.");
                }
                return;
            }
            throw new NullPointerException("commandResult is marked non-null but is null");
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    @NonNull
    public Map<String, String> getTelemetryHeaders() {
        HashMap hashMap = new HashMap();
        if (!isCurrentTelemetryAvailable()) {
            return hashMap;
        }
        String currentTelemetryHeaderString = getCurrentTelemetryHeaderString();
        String lastTelemetryHeaderString = getLastTelemetryHeaderString();
        if (currentTelemetryHeaderString != null) {
            hashMap.put(SchemaConstants.CURRENT_REQUEST_HEADER_NAME, currentTelemetryHeaderString);
        } else {
            Logger.verbose(TAG + ":getTelemetryHeaders", "Current Request Telemetry Header is null");
        }
        if (lastTelemetryHeaderString != null) {
            hashMap.put(SchemaConstants.LAST_REQUEST_HEADER_NAME, lastTelemetryHeaderString);
        } else {
            Logger.verbose(TAG + ":getTelemetryHeaders", "Last Request Telemetry Header is null");
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public void initTelemetryForCommand(@NonNull ICommand<?> iCommand) {
        if (iCommand != null) {
            if (iCommand.isEligibleForEstsTelemetry()) {
                this.mTelemetryMap.put(iCommand.getCorrelationId(), new CurrentRequestTelemetry());
                this.mSentFailedRequests.put(iCommand.getCorrelationId(), new HashSet());
                return;
            }
            return;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    public synchronized void setUp(@NonNull LastRequestTelemetryCache lastRequestTelemetryCache) {
        if (lastRequestTelemetryCache != null) {
            if (this.mLastRequestTelemetryCache == null) {
                this.mLastRequestTelemetryCache = lastRequestTelemetryCache;
            }
        } else {
            throw new NullPointerException("lastRequestTelemetryCache is marked non-null but is null");
        }
    }

    EstsTelemetry(@NonNull INameValueStorage<CurrentRequestTelemetry> iNameValueStorage, @NonNull INameValueStorage<Set<FailedRequest>> iNameValueStorage2) {
        if (iNameValueStorage == null) {
            throw new NullPointerException("telemetryMap is marked non-null but is null");
        }
        if (iNameValueStorage2 != null) {
            this.mTelemetryMap = iNameValueStorage;
            this.mSentFailedRequests = iNameValueStorage2;
            return;
        }
        throw new NullPointerException("sentFailedRequestsMap is marked non-null but is null");
    }

    public void emit(String str, String str2) {
        if (StringUtil.isNullOrEmpty(str)) {
            return;
        }
        String schemaCompliantString = TelemetryUtils.getSchemaCompliantString(str2);
        CurrentRequestTelemetry currentTelemetryInstance = getCurrentTelemetryInstance(DiagnosticContext.INSTANCE.getRequestContext().get("correlation_id"));
        if (currentTelemetryInstance != null) {
            currentTelemetryInstance.put(str, schemaCompliantString);
        } else {
            emitToSupplementalTelemetryCache(str, schemaCompliantString);
        }
    }

    public synchronized void setUp(@NonNull IPlatformComponents iPlatformComponents) {
        if (iPlatformComponents != null) {
            if (this.mLastRequestTelemetryCache == null) {
                this.mLastRequestTelemetryCache = new LastRequestTelemetryCache(iPlatformComponents.getNameValueStore(LAST_REQUEST_TELEMETRY_STORAGE_FILE, String.class));
            }
            if (this.mSupplementalTelemetryDataCache == null) {
                this.mSupplementalTelemetryDataCache = iPlatformComponents.getNameValueStore(SUPPLEMENTAL_TELEMETRY_DATA_CACHE_FILE_NAME, String.class);
            }
        } else {
            throw new NullPointerException("platformComponents is marked non-null but is null");
        }
    }

    public void emit(String str, int i10) {
        emit(str, String.valueOf(i10));
    }

    public void emit(String str, long j10) {
        emit(str, String.valueOf(j10));
    }

    public void emit(String str, boolean z10) {
        emit(str, TelemetryUtils.getSchemaCompliantStringFromBoolean(z10));
    }
}
