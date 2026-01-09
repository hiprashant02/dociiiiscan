package com.microsoft.identity.common.java.eststelemetry;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public class LastRequestTelemetry extends RequestTelemetry {
    static final int FAILED_REQUEST_CAP = 100;
    @c("failed_requests")
    private List<FailedRequest> failedRequests;
    @c("silent_successful_count")
    private int silentSuccessfulCount;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LastRequestTelemetry(@NonNull String str) {
        super(str);
        if (str != null) {
            this.silentSuccessfulCount = 0;
            this.failedRequests = new ArrayList();
            return;
        }
        throw new NullPointerException("schemaVersion is marked non-null but is null");
    }

    private Map.Entry<String, String> getHeaderStringForFailedRequests() {
        List<FailedRequest> list = this.failedRequests;
        if (list == null) {
            return new AbstractMap.SimpleEntry("", "");
        }
        FailedRequest[] failedRequestArr = (FailedRequest[]) list.toArray(new FailedRequest[0]);
        if (failedRequestArr == null) {
            return new AbstractMap.SimpleEntry("", "");
        }
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (int i10 = 0; i10 < failedRequestArr.length; i10++) {
            FailedRequest failedRequest = failedRequestArr[i10];
            sb2.append(failedRequest.toApiIdCorrelationString());
            sb3.append(failedRequest.toErrorCodeString());
            if (i10 != failedRequestArr.length - 1) {
                sb2.append(',');
                sb3.append(',');
            }
        }
        return new AbstractMap.SimpleEntry(sb2.toString(), sb3.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appendFailedRequest(String str, String str2, String str3) {
        appendFailedRequest(new FailedRequest(str, str2, str3));
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.RequestTelemetry, com.microsoft.identity.common.java.eststelemetry.IRequestTelemetry
    public IRequestTelemetry copySharedValues(@NonNull IRequestTelemetry iRequestTelemetry) {
        if (iRequestTelemetry != null) {
            if (iRequestTelemetry instanceof LastRequestTelemetry) {
                this.silentSuccessfulCount = ((LastRequestTelemetry) iRequestTelemetry).silentSuccessfulCount;
            }
            return super.copySharedValues(iRequestTelemetry);
        }
        throw new NullPointerException("requestTelemetry is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<FailedRequest> getFailedRequests() {
        return Collections.unmodifiableList(this.failedRequests);
    }

    @Override // com.microsoft.identity.common.java.eststelemetry.IRequestTelemetry
    public String getHeaderStringForFields() {
        Map.Entry<String, String> headerStringForFailedRequests = getHeaderStringForFailedRequests();
        return this.silentSuccessfulCount + "|" + headerStringForFailedRequests.getKey() + "|" + headerStringForFailedRequests.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void incrementSilentSuccessCount() {
        this.silentSuccessfulCount++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resetSilentSuccessCount() {
        this.silentSuccessfulCount = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void wipeFailedRequestAndErrorForSubList(Collection<FailedRequest> collection) {
        if (collection != null) {
            this.failedRequests.removeAll(collection);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appendFailedRequest(FailedRequest failedRequest) {
        if (this.failedRequests.size() >= 100) {
            int size = this.failedRequests.size();
            this.failedRequests = this.failedRequests.subList((this.failedRequests.size() - 100) + 1, size);
        }
        this.failedRequests.add(failedRequest);
    }
}
