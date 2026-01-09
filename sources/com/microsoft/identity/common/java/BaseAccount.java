package com.microsoft.identity.common.java;

import com.microsoft.identity.common.java.dto.IAccountRecord;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class BaseAccount implements IAccountRecord {
    public abstract List<String> getCacheIdentifiers();

    public abstract String getUniqueIdentifier();
}
