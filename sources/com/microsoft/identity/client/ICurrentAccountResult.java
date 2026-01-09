package com.microsoft.identity.client;
/* loaded from: classes4.dex */
public interface ICurrentAccountResult {
    boolean didAccountChange();

    IAccount getCurrentAccount();

    IAccount getPriorAccount();
}
