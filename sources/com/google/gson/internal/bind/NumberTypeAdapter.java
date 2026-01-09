package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.stream.JsonToken;
/* loaded from: classes2.dex */
public final class NumberTypeAdapter extends TypeAdapter<Number> {

    /* renamed from: b  reason: collision with root package name */
    private static final q f19962b = b(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* renamed from: a  reason: collision with root package name */
    private final p f19963a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.NumberTypeAdapter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class AnonymousClass1 implements q {
        AnonymousClass1() {
        }

        @Override // com.google.gson.q
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == Number.class) {
                return NumberTypeAdapter.this;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19965a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f19965a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19965a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19965a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private NumberTypeAdapter(p pVar) {
        this.f19963a = pVar;
    }

    public static q a(p pVar) {
        if (pVar == ToNumberPolicy.LAZILY_PARSED_NUMBER) {
            return f19962b;
        }
        return b(pVar);
    }

    private static q b(p pVar) {
        return new AnonymousClass1();
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: c */
    public Number read(com.google.gson.stream.a aVar) {
        JsonToken peek = aVar.peek();
        int i10 = a.f19965a[peek.ordinal()];
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3) {
                throw new JsonSyntaxException("Expecting number, got: " + peek + "; at path " + aVar.getPath());
            }
            return this.f19963a.readNumber(aVar);
        }
        aVar.nextNull();
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: d */
    public void write(com.google.gson.stream.b bVar, Number number) {
        bVar.G0(number);
    }
}
