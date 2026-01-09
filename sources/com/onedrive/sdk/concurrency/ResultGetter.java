package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.extensions.IOneDriveClient;
/* loaded from: classes3.dex */
public interface ResultGetter<T> {
    T getResultFrom(String str, IOneDriveClient iOneDriveClient);
}
