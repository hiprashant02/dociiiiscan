package com.microsoft.identity.common.java.commands;
/* loaded from: classes4.dex */
public interface ICommand<T> {
    T execute();

    String getCorrelationId();

    boolean isEligibleForCaching();

    boolean isEligibleForEstsTelemetry();

    boolean willReachTokenEndpoint();
}
