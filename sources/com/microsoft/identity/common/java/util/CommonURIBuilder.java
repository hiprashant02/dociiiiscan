package com.microsoft.identity.common.java.util;

import dj.b;
import ej.a;
import java.net.URI;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class CommonURIBuilder extends a {
    public CommonURIBuilder() {
    }

    private boolean containsParam(@NonNull String str) {
        if (str != null) {
            for (b bVar : getQueryParams()) {
                if (bVar.getName().equalsIgnoreCase(str)) {
                    return true;
                }
            }
            return false;
        }
        throw new NullPointerException("param is marked non-null but is null");
    }

    public CommonURIBuilder addParameterIfAbsent(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                if (containsParam(str)) {
                    return this;
                }
                super.addParameter(str, str2);
                return this;
            }
            throw new NullPointerException("value is marked non-null but is null");
        }
        throw new NullPointerException("param is marked non-null but is null");
    }

    @Override // ej.a
    public /* bridge */ /* synthetic */ a addParameters(@NonNull List list) {
        return addParameters((List<b>) list);
    }

    public CommonURIBuilder addParametersIfAbsent(Map<String, ?> map) {
        if (map == null) {
            return this;
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            addParameterIfAbsent(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return this;
    }

    public String getLastPathSegment() {
        List<String> pathSegments = getPathSegments();
        if (pathSegments.isEmpty()) {
            return "";
        }
        return pathSegments.get(pathSegments.size() - 1);
    }

    @Override // ej.a
    public /* bridge */ /* synthetic */ a setParameters(List list) {
        return setParameters((List<b>) list);
    }

    public CommonURIBuilder(String str) {
        super(str);
    }

    @Override // ej.a
    public CommonURIBuilder addParameter(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 == null) {
                throw new NullPointerException("value is marked non-null but is null");
            }
            throw new UnsupportedOperationException("This should never be used. Either use setParameter or addParametersIfAbsent");
        }
        throw new NullPointerException("param is marked non-null but is null");
    }

    @Override // ej.a
    public CommonURIBuilder addParameters(@NonNull List<b> list) {
        if (list == null) {
            throw new NullPointerException("nvps is marked non-null but is null");
        }
        throw new UnsupportedOperationException("This should never be used. Either use setParameter or addParametersIfAbsent");
    }

    @Override // ej.a
    public CommonURIBuilder setParameter(String str, String str2) {
        super.setParameter(str, str2);
        return this;
    }

    public CommonURIBuilder(URI uri) {
        super(uri);
    }

    public CommonURIBuilder addParametersIfAbsent(List<Map.Entry<String, String>> list) {
        if (list == null) {
            return this;
        }
        for (Map.Entry<String, String> entry : list) {
            addParameterIfAbsent(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // ej.a
    public CommonURIBuilder setParameters(List<b> list) {
        super.setParameters(list);
        return this;
    }

    @Override // ej.a
    public CommonURIBuilder setParameters(b... bVarArr) {
        super.setParameters(bVarArr);
        return this;
    }
}
