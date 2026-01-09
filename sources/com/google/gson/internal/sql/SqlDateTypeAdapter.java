package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.b;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
/* loaded from: classes2.dex */
final class SqlDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: b  reason: collision with root package name */
    static final q f20134b = new AnonymousClass1();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f20135a;

    /* renamed from: com.google.gson.internal.sql.SqlDateTypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements q {
        AnonymousClass1() {
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() != Date.class) {
                return null;
            }
            return new SqlDateTypeAdapter(null);
        }
    }

    /* synthetic */ SqlDateTypeAdapter(AnonymousClass1 anonymousClass1) {
        this();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public Date read(com.google.gson.stream.a aVar) {
        java.util.Date parse;
        if (aVar.peek() == JsonToken.NULL) {
            aVar.nextNull();
            return null;
        }
        String nextString = aVar.nextString();
        try {
            synchronized (this) {
                parse = this.f20135a.parse(nextString);
            }
            return new Date(parse.getTime());
        } catch (ParseException e10) {
            throw new JsonSyntaxException("Failed parsing '" + nextString + "' as SQL Date; at path " + aVar.getPreviousPath(), e10);
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public void write(b bVar, Date date) {
        String format;
        if (date == null) {
            bVar.x();
            return;
        }
        synchronized (this) {
            format = this.f20135a.format((java.util.Date) date);
        }
        bVar.I0(format);
    }

    private SqlDateTypeAdapter() {
        this.f20135a = new SimpleDateFormat("MMM d, yyyy");
    }
}
