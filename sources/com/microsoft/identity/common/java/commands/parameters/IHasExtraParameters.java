package com.microsoft.identity.common.java.commands.parameters;

import java.util.Map;
/* loaded from: classes4.dex */
public interface IHasExtraParameters {
    Iterable<Map.Entry<String, String>> getExtraParameters();

    void setExtraParameters(Iterable<Map.Entry<String, String>> iterable);
}
