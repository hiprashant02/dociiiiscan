package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.g;
import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public final class ObjectTypeAdapter extends TypeAdapter<Object> {

    /* renamed from: c  reason: collision with root package name */
    private static final q f19966c = b(ToNumberPolicy.DOUBLE);

    /* renamed from: a  reason: collision with root package name */
    private final Gson f19967a;

    /* renamed from: b  reason: collision with root package name */
    private final p f19968b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements q {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ p f19969a;

        AnonymousClass1(p pVar) {
            this.f19969a = pVar;
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() != Object.class) {
                return null;
            }
            return new ObjectTypeAdapter(gson, this.f19969a, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19970a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f19970a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19970a[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19970a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19970a[JsonToken.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19970a[JsonToken.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19970a[JsonToken.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ ObjectTypeAdapter(Gson gson, p pVar, AnonymousClass1 anonymousClass1) {
        this(gson, pVar);
    }

    public static q a(p pVar) {
        if (pVar == ToNumberPolicy.DOUBLE) {
            return f19966c;
        }
        return b(pVar);
    }

    private static q b(p pVar) {
        return new AnonymousClass1(pVar);
    }

    private Object c(com.google.gson.stream.a aVar, JsonToken jsonToken) {
        int i10 = a.f19970a[jsonToken.ordinal()];
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 == 6) {
                        aVar.nextNull();
                        return null;
                    }
                    throw new IllegalStateException("Unexpected token: " + jsonToken);
                }
                return Boolean.valueOf(aVar.nextBoolean());
            }
            return this.f19968b.readNumber(aVar);
        }
        return aVar.nextString();
    }

    private Object d(com.google.gson.stream.a aVar, JsonToken jsonToken) {
        int i10 = a.f19970a[jsonToken.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            aVar.beginObject();
            return new g();
        }
        aVar.beginArray();
        return new ArrayList();
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(com.google.gson.stream.a aVar) {
        String str;
        boolean z10;
        JsonToken peek = aVar.peek();
        Object d10 = d(aVar, peek);
        if (d10 == null) {
            return c(aVar, peek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.hasNext()) {
                if (d10 instanceof Map) {
                    str = aVar.nextName();
                } else {
                    str = null;
                }
                JsonToken peek2 = aVar.peek();
                Object d11 = d(aVar, peek2);
                if (d11 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (d11 == null) {
                    d11 = c(aVar, peek2);
                }
                if (d10 instanceof List) {
                    ((List) d10).add(d11);
                } else {
                    ((Map) d10).put(str, d11);
                }
                if (z10) {
                    arrayDeque.addLast(d10);
                    d10 = d11;
                }
            } else {
                if (d10 instanceof List) {
                    aVar.endArray();
                } else {
                    aVar.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return d10;
                }
                d10 = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(com.google.gson.stream.b bVar, Object obj) {
        if (obj == null) {
            bVar.x();
            return;
        }
        TypeAdapter r10 = this.f19967a.r(obj.getClass());
        if (r10 instanceof ObjectTypeAdapter) {
            bVar.f();
            bVar.q();
            return;
        }
        r10.write(bVar, obj);
    }

    private ObjectTypeAdapter(Gson gson, p pVar) {
        this.f19967a = gson;
        this.f19968b = pVar;
    }
}
