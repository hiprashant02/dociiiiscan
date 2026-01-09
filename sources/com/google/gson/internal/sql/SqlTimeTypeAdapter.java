package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.b;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
/* loaded from: classes2.dex */
final class SqlTimeTypeAdapter extends TypeAdapter<Time> {

    /* renamed from: b  reason: collision with root package name */
    static final q f20136b = new AnonymousClass1();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f20137a;

    /* renamed from: com.google.gson.internal.sql.SqlTimeTypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements q {
        AnonymousClass1() {
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() != Time.class) {
                return null;
            }
            return new SqlTimeTypeAdapter(null);
        }
    }

    /* synthetic */ SqlTimeTypeAdapter(AnonymousClass1 anonymousClass1) {
        this();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public Time read(com.google.gson.stream.a aVar) {
        Time time;
        if (aVar.peek() == JsonToken.NULL) {
            aVar.nextNull();
            return null;
        }
        String nextString = aVar.nextString();
        try {
            synchronized (this) {
                time = new Time(this.f20137a.parse(nextString).getTime());
            }
            return time;
        } catch (ParseException e10) {
            throw new JsonSyntaxException("Failed parsing '" + nextString + "' as SQL Time; at path " + aVar.getPreviousPath(), e10);
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public void write(b bVar, Time time) {
        String format;
        if (time == null) {
            bVar.x();
            return;
        }
        synchronized (this) {
            format = this.f20137a.format((Date) time);
        }
        bVar.I0(format);
    }

    private SqlTimeTypeAdapter() {
        this.f20137a = new SimpleDateFormat("hh:mm:ss a");
    }
}
