package com.dropbox.core.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.c;
import java.io.File;
/* loaded from: classes2.dex */
public final class JsonReadException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final String f15533a;

    /* renamed from: b  reason: collision with root package name */
    public final c f15534b;

    /* renamed from: c  reason: collision with root package name */
    private a f15535c = null;

    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f15536a;

        /* renamed from: b  reason: collision with root package name */
        public final a f15537b;

        public a(String str, a aVar) {
            this.f15536a = str;
            this.f15537b = aVar;
        }
    }

    public JsonReadException(String str, c cVar) {
        this.f15533a = str;
        this.f15534b = cVar;
    }

    public static JsonReadException b(JsonProcessingException jsonProcessingException) {
        String message = jsonProcessingException.getMessage();
        int lastIndexOf = message.lastIndexOf(" at [Source");
        if (lastIndexOf >= 0) {
            message = message.substring(0, lastIndexOf);
        }
        return new JsonReadException(message, jsonProcessingException.a());
    }

    public static void c(StringBuilder sb2, c cVar) {
        Object d10 = cVar.d();
        if (d10 instanceof File) {
            sb2.append(((File) d10).getPath());
            sb2.append(": ");
        }
        sb2.append(cVar.c());
        sb2.append(".");
        sb2.append(cVar.b());
    }

    public JsonReadException a(String str) {
        this.f15535c = new a('\"' + str + '\"', this.f15535c);
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder();
        c(sb2, this.f15534b);
        sb2.append(": ");
        a aVar = this.f15535c;
        if (aVar != null) {
            sb2.append(aVar.f15536a);
            while (true) {
                aVar = aVar.f15537b;
                if (aVar == null) {
                    break;
                }
                sb2.append(".");
                sb2.append(aVar.f15536a);
            }
            sb2.append(": ");
        }
        sb2.append(this.f15533a);
        return sb2.toString();
    }
}
