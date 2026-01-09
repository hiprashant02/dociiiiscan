package com.microsoft.identity.common.java.commands;

import com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError;
/* loaded from: classes4.dex */
public interface CommandCallback<T, U> extends TaskCompletedCallbackWithError<T, U> {
    void onCancel();
}
