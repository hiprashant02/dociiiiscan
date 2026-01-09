package com.google.firestore.v1;

import com.google.firestore.v1.a;
import com.google.firestore.v1.i;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.NullValue;
import com.google.protobuf.d1;
import com.google.protobuf.r1;
import com.google.protobuf.u0;
import de.a;
/* loaded from: classes2.dex */
public final class Value extends GeneratedMessageLite<Value, b> implements u0 {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final Value DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile d1<Value> PARSER = null;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    private int valueTypeCase_ = 0;
    private Object valueType_;

    /* loaded from: classes2.dex */
    public enum ValueTypeCase {
        NULL_VALUE(11),
        BOOLEAN_VALUE(1),
        INTEGER_VALUE(2),
        DOUBLE_VALUE(3),
        TIMESTAMP_VALUE(10),
        STRING_VALUE(17),
        BYTES_VALUE(18),
        REFERENCE_VALUE(5),
        GEO_POINT_VALUE(8),
        ARRAY_VALUE(9),
        MAP_VALUE(6),
        VALUETYPE_NOT_SET(0);
        
        private final int value;

        ValueTypeCase(int i10) {
            this.value = i10;
        }

        public static ValueTypeCase forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 5) {
                                if (i10 != 6) {
                                    if (i10 != 17) {
                                        if (i10 != 18) {
                                            switch (i10) {
                                                case 8:
                                                    return GEO_POINT_VALUE;
                                                case 9:
                                                    return ARRAY_VALUE;
                                                case 10:
                                                    return TIMESTAMP_VALUE;
                                                case 11:
                                                    return NULL_VALUE;
                                                default:
                                                    return null;
                                            }
                                        }
                                        return BYTES_VALUE;
                                    }
                                    return STRING_VALUE;
                                }
                                return MAP_VALUE;
                            }
                            return REFERENCE_VALUE;
                        }
                        return DOUBLE_VALUE;
                    }
                    return INTEGER_VALUE;
                }
                return BOOLEAN_VALUE;
            }
            return VALUETYPE_NOT_SET;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ValueTypeCase valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19852a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f19852a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19852a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19852a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19852a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19852a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19852a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19852a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GeneratedMessageLite.b<Value, b> implements u0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b b(a.b bVar) {
            copyOnWrite();
            ((Value) this.instance).A(bVar.build());
            return this;
        }

        public b c(com.google.firestore.v1.a aVar) {
            copyOnWrite();
            ((Value) this.instance).A(aVar);
            return this;
        }

        public b d(boolean z10) {
            copyOnWrite();
            ((Value) this.instance).B(z10);
            return this;
        }

        public b e(com.google.protobuf.k kVar) {
            copyOnWrite();
            ((Value) this.instance).C(kVar);
            return this;
        }

        public b g(double d10) {
            copyOnWrite();
            ((Value) this.instance).D(d10);
            return this;
        }

        public b h(a.b bVar) {
            copyOnWrite();
            ((Value) this.instance).E(bVar.build());
            return this;
        }

        public b i(long j10) {
            copyOnWrite();
            ((Value) this.instance).F(j10);
            return this;
        }

        public b j(i.b bVar) {
            copyOnWrite();
            ((Value) this.instance).G(bVar.build());
            return this;
        }

        public b k(i iVar) {
            copyOnWrite();
            ((Value) this.instance).G(iVar);
            return this;
        }

        public b l(NullValue nullValue) {
            copyOnWrite();
            ((Value) this.instance).H(nullValue);
            return this;
        }

        public b m(String str) {
            copyOnWrite();
            ((Value) this.instance).I(str);
            return this;
        }

        public b o(String str) {
            copyOnWrite();
            ((Value) this.instance).J(str);
            return this;
        }

        public b p(r1.b bVar) {
            copyOnWrite();
            ((Value) this.instance).K(bVar.build());
            return this;
        }

        private b() {
            super(Value.DEFAULT_INSTANCE);
        }
    }

    static {
        Value value = new Value();
        DEFAULT_INSTANCE = value;
        GeneratedMessageLite.registerDefaultInstance(Value.class, value);
    }

    private Value() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(com.google.firestore.v1.a aVar) {
        aVar.getClass();
        this.valueType_ = aVar;
        this.valueTypeCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(boolean z10) {
        this.valueTypeCase_ = 1;
        this.valueType_ = Boolean.valueOf(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(com.google.protobuf.k kVar) {
        kVar.getClass();
        this.valueTypeCase_ = 18;
        this.valueType_ = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(double d10) {
        this.valueTypeCase_ = 3;
        this.valueType_ = Double.valueOf(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(de.a aVar) {
        aVar.getClass();
        this.valueType_ = aVar;
        this.valueTypeCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(long j10) {
        this.valueTypeCase_ = 2;
        this.valueType_ = Long.valueOf(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(i iVar) {
        iVar.getClass();
        this.valueType_ = iVar;
        this.valueTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(NullValue nullValue) {
        this.valueType_ = Integer.valueOf(nullValue.getNumber());
        this.valueTypeCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(String str) {
        str.getClass();
        this.valueTypeCase_ = 5;
        this.valueType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(String str) {
        str.getClass();
        this.valueTypeCase_ = 17;
        this.valueType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(r1 r1Var) {
        r1Var.getClass();
        this.valueType_ = r1Var;
        this.valueTypeCase_ = 10;
    }

    public static Value q() {
        return DEFAULT_INSTANCE;
    }

    public static b z() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f19852a[methodToInvoke.ordinal()]) {
            case 1:
                return new Value();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\u0012\u000b\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000", new Object[]{"valueType_", "valueTypeCase_", i.class, de.a.class, com.google.firestore.v1.a.class, r1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d1<Value> d1Var = PARSER;
                if (d1Var == null) {
                    synchronized (Value.class) {
                        d1Var = PARSER;
                        if (d1Var == null) {
                            d1Var = new GeneratedMessageLite.c<>(DEFAULT_INSTANCE);
                            PARSER = d1Var;
                        }
                    }
                }
                return d1Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public com.google.firestore.v1.a n() {
        if (this.valueTypeCase_ == 9) {
            return (com.google.firestore.v1.a) this.valueType_;
        }
        return com.google.firestore.v1.a.i();
    }

    public boolean o() {
        if (this.valueTypeCase_ == 1) {
            return ((Boolean) this.valueType_).booleanValue();
        }
        return false;
    }

    public com.google.protobuf.k p() {
        if (this.valueTypeCase_ == 18) {
            return (com.google.protobuf.k) this.valueType_;
        }
        return com.google.protobuf.k.EMPTY;
    }

    public double r() {
        if (this.valueTypeCase_ == 3) {
            return ((Double) this.valueType_).doubleValue();
        }
        return 0.0d;
    }

    public de.a s() {
        if (this.valueTypeCase_ == 8) {
            return (de.a) this.valueType_;
        }
        return de.a.e();
    }

    public long t() {
        if (this.valueTypeCase_ == 2) {
            return ((Long) this.valueType_).longValue();
        }
        return 0L;
    }

    public i u() {
        if (this.valueTypeCase_ == 6) {
            return (i) this.valueType_;
        }
        return i.d();
    }

    public String v() {
        if (this.valueTypeCase_ == 5) {
            return (String) this.valueType_;
        }
        return "";
    }

    public String w() {
        if (this.valueTypeCase_ == 17) {
            return (String) this.valueType_;
        }
        return "";
    }

    public r1 x() {
        if (this.valueTypeCase_ == 10) {
            return (r1) this.valueType_;
        }
        return r1.getDefaultInstance();
    }

    public ValueTypeCase y() {
        return ValueTypeCase.forNumber(this.valueTypeCase_);
    }
}
