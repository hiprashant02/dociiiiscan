package com.vungle.ads.internal.network.converters;

import okhttp3.ResponseBody;
import xj.e0;
/* compiled from: EmptyResponseConverter.kt */
/* loaded from: classes5.dex */
public final class b implements a<ResponseBody, Void> {
    @Override // com.vungle.ads.internal.network.converters.a
    public Void convert(ResponseBody responseBody) {
        if (responseBody != null) {
            try {
                responseBody.close();
                e0 e0Var = e0.f54843a;
                hk.b.a(responseBody, null);
            } finally {
            }
        }
        return null;
    }
}
