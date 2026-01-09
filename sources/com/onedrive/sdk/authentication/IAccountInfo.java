package com.onedrive.sdk.authentication;
/* loaded from: classes3.dex */
public interface IAccountInfo {
    String getAccessToken();

    AccountType getAccountType();

    String getServiceRoot();

    boolean isExpired();

    void refresh();
}
