package com.microsoft.identity.common.internal.commands;

import com.microsoft.identity.common.java.controllers.BaseController;
/* loaded from: classes4.dex */
public interface Command<T> {
    T execute();

    BaseController getDefaultController();

    boolean isEligibleForCaching();

    boolean isEligibleForEstsTelemetry();
}
