package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.q;
import com.google.gson.stream.b;
import java.sql.Timestamp;
import java.util.Date;
/* loaded from: classes2.dex */
class SqlTimestampTypeAdapter extends TypeAdapter<Timestamp> {

    /* renamed from: b  reason: collision with root package name */
    static final q f20138b = new AnonymousClass1();

    /* renamed from: a  reason: collision with root package name */
    private final TypeAdapter<Date> f20139a;

    /* renamed from: com.google.gson.internal.sql.SqlTimestampTypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements q {
        AnonymousClass1() {
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() != Timestamp.class) {
                return null;
            }
            return new SqlTimestampTypeAdapter(gson.r(Date.class), null);
        }
    }

    /* synthetic */ SqlTimestampTypeAdapter(TypeAdapter typeAdapter, AnonymousClass1 anonymousClass1) {
        this(typeAdapter);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: a */
    public Timestamp read(com.google.gson.stream.a aVar) {
        Date read = this.f20139a.read(aVar);
        if (read != null) {
            return new Timestamp(read.getTime());
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: b */
    public void write(b bVar, Timestamp timestamp) {
        this.f20139a.write(bVar, timestamp);
    }

    private SqlTimestampTypeAdapter(TypeAdapter<Date> typeAdapter) {
        this.f20139a = typeAdapter;
    }
}
