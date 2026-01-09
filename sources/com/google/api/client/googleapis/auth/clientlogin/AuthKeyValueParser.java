package com.google.api.client.googleapis.auth.clientlogin;

import com.google.api.client.http.HttpResponse;
import com.google.api.client.util.Beta;
import com.google.api.client.util.ObjectParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
@Beta
/* loaded from: classes3.dex */
final class AuthKeyValueParser implements ObjectParser {
    public static final AuthKeyValueParser INSTANCE = new AuthKeyValueParser();

    private AuthKeyValueParser() {
    }

    public String getContentType() {
        return "text/plain";
    }

    public <T> T parse(HttpResponse httpResponse, Class<T> cls) {
        httpResponse.setContentLoggingLimit(0);
        InputStream content = httpResponse.getContent();
        try {
            return (T) parse(content, cls);
        } finally {
            content.close();
        }
    }

    @Override // com.google.api.client.util.ObjectParser
    public <T> T parseAndClose(InputStream inputStream, Charset charset, Class<T> cls) {
        return (T) parseAndClose((Reader) new InputStreamReader(inputStream, charset), (Class<Object>) cls);
    }

    @Override // com.google.api.client.util.ObjectParser
    public Object parseAndClose(InputStream inputStream, Charset charset, Type type) {
        throw new UnsupportedOperationException("Type-based parsing is not yet supported -- use Class<T> instead");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
        if (r5 == java.lang.Boolean.class) goto L29;
     */
    @Override // com.google.api.client.util.ObjectParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T parseAndClose(java.io.Reader r8, java.lang.Class<T> r9) {
        /*
            r7 = this;
            com.google.api.client.util.ClassInfo r0 = com.google.api.client.util.ClassInfo.of(r9)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = com.google.api.client.util.Types.newInstance(r9)     // Catch: java.lang.Throwable -> L60
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L60
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L60
        Ld:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L60
            if (r3 != 0) goto L17
            r8.close()
            return r1
        L17:
            r4 = 61
            int r4 = r3.indexOf(r4)     // Catch: java.lang.Throwable -> L60
            r5 = 0
            java.lang.String r5 = r3.substring(r5, r4)     // Catch: java.lang.Throwable -> L60
            int r4 = r4 + 1
            java.lang.String r3 = r3.substring(r4)     // Catch: java.lang.Throwable -> L60
            java.lang.reflect.Field r4 = r0.getField(r5)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L42
            java.lang.Class r5 = r4.getType()     // Catch: java.lang.Throwable -> L60
            java.lang.Class r6 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L60
            if (r5 == r6) goto L3a
            java.lang.Class<java.lang.Boolean> r6 = java.lang.Boolean.class
            if (r5 != r6) goto L3e
        L3a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L60
        L3e:
            com.google.api.client.util.FieldInfo.setFieldValue(r4, r1, r3)     // Catch: java.lang.Throwable -> L60
            goto Ld
        L42:
            java.lang.Class<com.google.api.client.util.GenericData> r4 = com.google.api.client.util.GenericData.class
            boolean r4 = r4.isAssignableFrom(r9)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L51
            r4 = r1
            com.google.api.client.util.GenericData r4 = (com.google.api.client.util.GenericData) r4     // Catch: java.lang.Throwable -> L60
            r4.set(r5, r3)     // Catch: java.lang.Throwable -> L60
            goto Ld
        L51:
            java.lang.Class<java.util.Map> r4 = java.util.Map.class
            boolean r4 = r4.isAssignableFrom(r9)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto Ld
            r4 = r1
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L60
            r4.put(r5, r3)     // Catch: java.lang.Throwable -> L60
            goto Ld
        L60:
            r9 = move-exception
            r8.close()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.auth.clientlogin.AuthKeyValueParser.parseAndClose(java.io.Reader, java.lang.Class):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
        if (r4 == java.lang.Boolean.class) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T parse(java.io.InputStream r7, java.lang.Class<T> r8) {
        /*
            r6 = this;
            com.google.api.client.util.ClassInfo r0 = com.google.api.client.util.ClassInfo.of(r8)
            java.lang.Object r1 = com.google.api.client.util.Types.newInstance(r8)
            java.io.BufferedReader r2 = new java.io.BufferedReader
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            r3.<init>(r7)
            r2.<init>(r3)
        L12:
            java.lang.String r7 = r2.readLine()
            if (r7 != 0) goto L19
            return r1
        L19:
            r3 = 61
            int r3 = r7.indexOf(r3)
            r4 = 0
            java.lang.String r4 = r7.substring(r4, r3)
            int r3 = r3 + 1
            java.lang.String r7 = r7.substring(r3)
            java.lang.reflect.Field r3 = r0.getField(r4)
            if (r3 == 0) goto L44
            java.lang.Class r4 = r3.getType()
            java.lang.Class r5 = java.lang.Boolean.TYPE
            if (r4 == r5) goto L3c
            java.lang.Class<java.lang.Boolean> r5 = java.lang.Boolean.class
            if (r4 != r5) goto L40
        L3c:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
        L40:
            com.google.api.client.util.FieldInfo.setFieldValue(r3, r1, r7)
            goto L12
        L44:
            java.lang.Class<com.google.api.client.util.GenericData> r3 = com.google.api.client.util.GenericData.class
            boolean r3 = r3.isAssignableFrom(r8)
            if (r3 == 0) goto L53
            r3 = r1
            com.google.api.client.util.GenericData r3 = (com.google.api.client.util.GenericData) r3
            r3.set(r4, r7)
            goto L12
        L53:
            java.lang.Class<java.util.Map> r3 = java.util.Map.class
            boolean r3 = r3.isAssignableFrom(r8)
            if (r3 == 0) goto L12
            r3 = r1
            java.util.Map r3 = (java.util.Map) r3
            r3.put(r4, r7)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.googleapis.auth.clientlogin.AuthKeyValueParser.parse(java.io.InputStream, java.lang.Class):java.lang.Object");
    }

    @Override // com.google.api.client.util.ObjectParser
    public Object parseAndClose(Reader reader, Type type) {
        throw new UnsupportedOperationException("Type-based parsing is not yet supported -- use Class<T> instead");
    }
}
