package com.microsoft.graph.http;

import com.microsoft.graph.serializer.f0;
import java.util.List;
/* loaded from: classes4.dex */
public interface ICollectionResponse<T> extends f0 {
    String g();

    List<T> values();
}
