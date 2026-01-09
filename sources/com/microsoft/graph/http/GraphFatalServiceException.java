package com.microsoft.graph.http;

import java.util.List;
/* loaded from: classes4.dex */
public class GraphFatalServiceException extends GraphServiceException {
    /* JADX INFO: Access modifiers changed from: protected */
    public GraphFatalServiceException(String str, String str2, List<String> list, String str3, int i10, String str4, List<String> list2, GraphErrorResponse graphErrorResponse, boolean z10) {
        super(str, str2, list, str3, i10, str4, list2, graphErrorResponse, z10);
    }

    @Override // com.microsoft.graph.http.GraphServiceException
    public String c(boolean z10) {
        return "Unexpected exception returned from the service." + super.c(z10);
    }
}
