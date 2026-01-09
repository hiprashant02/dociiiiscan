package com.microsoft.identity.common.java.util;

import java.util.Date;
/* loaded from: classes4.dex */
public interface IClockSkewManager {
    Date getAdjustedReferenceTime();

    Date getCurrentClientTime();

    long getSkewMillis();

    void onTimestampReceived(long j10);

    Date toClientTime(long j10);

    Date toReferenceTime(long j10);
}
