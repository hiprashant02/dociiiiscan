package com.google.firestore.admin.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.c0;
import com.google.protobuf.d1;
import com.google.protobuf.u0;
import java.util.List;
/* loaded from: classes2.dex */
public final class Index extends GeneratedMessageLite<Index, b> implements u0 {
    private static final Index DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile d1<Index> PARSER = null;
    public static final int QUERY_SCOPE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 4;
    private int queryScope_;
    private int state_;
    private String name_ = "";
    private c0.i<IndexField> fields_ = GeneratedMessageLite.emptyProtobufList();

    /* loaded from: classes2.dex */
    public static final class IndexField extends GeneratedMessageLite<IndexField, a> implements u0 {
        public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
        private static final IndexField DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 1;
        public static final int ORDER_FIELD_NUMBER = 2;
        private static volatile d1<IndexField> PARSER;
        private Object valueMode_;
        private int valueModeCase_ = 0;
        private String fieldPath_ = "";

        /* loaded from: classes2.dex */
        public enum ArrayConfig implements c0.c {
            ARRAY_CONFIG_UNSPECIFIED(0),
            CONTAINS(1),
            UNRECOGNIZED(-1);
            
            public static final int ARRAY_CONFIG_UNSPECIFIED_VALUE = 0;
            public static final int CONTAINS_VALUE = 1;
            private static final c0.d<ArrayConfig> internalValueMap = new a();
            private final int value;

            /* loaded from: classes2.dex */
            class a implements c0.d<ArrayConfig> {
                a() {
                }

                @Override // com.google.protobuf.c0.d
                /* renamed from: a */
                public ArrayConfig findValueByNumber(int i10) {
                    return ArrayConfig.forNumber(i10);
                }
            }

            /* loaded from: classes2.dex */
            private static final class b implements c0.e {

                /* renamed from: a  reason: collision with root package name */
                static final c0.e f19832a = new b();

                private b() {
                }

                @Override // com.google.protobuf.c0.e
                public boolean isInRange(int i10) {
                    if (ArrayConfig.forNumber(i10) != null) {
                        return true;
                    }
                    return false;
                }
            }

            ArrayConfig(int i10) {
                this.value = i10;
            }

            public static ArrayConfig forNumber(int i10) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        return null;
                    }
                    return CONTAINS;
                }
                return ARRAY_CONFIG_UNSPECIFIED;
            }

            public static c0.d<ArrayConfig> internalGetValueMap() {
                return internalValueMap;
            }

            public static c0.e internalGetVerifier() {
                return b.f19832a;
            }

            @Override // com.google.protobuf.c0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static ArrayConfig valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public enum Order implements c0.c {
            ORDER_UNSPECIFIED(0),
            ASCENDING(1),
            DESCENDING(2),
            UNRECOGNIZED(-1);
            
            public static final int ASCENDING_VALUE = 1;
            public static final int DESCENDING_VALUE = 2;
            public static final int ORDER_UNSPECIFIED_VALUE = 0;
            private static final c0.d<Order> internalValueMap = new a();
            private final int value;

            /* loaded from: classes2.dex */
            class a implements c0.d<Order> {
                a() {
                }

                @Override // com.google.protobuf.c0.d
                /* renamed from: a */
                public Order findValueByNumber(int i10) {
                    return Order.forNumber(i10);
                }
            }

            /* loaded from: classes2.dex */
            private static final class b implements c0.e {

                /* renamed from: a  reason: collision with root package name */
                static final c0.e f19833a = new b();

                private b() {
                }

                @Override // com.google.protobuf.c0.e
                public boolean isInRange(int i10) {
                    if (Order.forNumber(i10) != null) {
                        return true;
                    }
                    return false;
                }
            }

            Order(int i10) {
                this.value = i10;
            }

            public static Order forNumber(int i10) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            return null;
                        }
                        return DESCENDING;
                    }
                    return ASCENDING;
                }
                return ORDER_UNSPECIFIED;
            }

            public static c0.d<Order> internalGetValueMap() {
                return internalValueMap;
            }

            public static c0.e internalGetVerifier() {
                return b.f19833a;
            }

            @Override // com.google.protobuf.c0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Order valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public enum ValueModeCase {
            ORDER(2),
            ARRAY_CONFIG(3),
            VALUEMODE_NOT_SET(0);
            
            private final int value;

            ValueModeCase(int i10) {
                this.value = i10;
            }

            public static ValueModeCase forNumber(int i10) {
                if (i10 != 0) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            return null;
                        }
                        return ARRAY_CONFIG;
                    }
                    return ORDER;
                }
                return VALUEMODE_NOT_SET;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ValueModeCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<IndexField, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            private a() {
                super(IndexField.DEFAULT_INSTANCE);
            }
        }

        static {
            IndexField indexField = new IndexField();
            DEFAULT_INSTANCE = indexField;
            GeneratedMessageLite.registerDefaultInstance(IndexField.class, indexField);
        }

        private IndexField() {
        }

        public String c() {
            return this.fieldPath_;
        }

        public Order d() {
            if (this.valueModeCase_ == 2) {
                Order forNumber = Order.forNumber(((Integer) this.valueMode_).intValue());
                if (forNumber == null) {
                    return Order.UNRECOGNIZED;
                }
                return forNumber;
            }
            return Order.ORDER_UNSPECIFIED;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19836a[methodToInvoke.ordinal()]) {
                case 1:
                    return new IndexField();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<IndexField> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (IndexField.class) {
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

        public ValueModeCase e() {
            return ValueModeCase.forNumber(this.valueModeCase_);
        }
    }

    /* loaded from: classes2.dex */
    public enum QueryScope implements c0.c {
        QUERY_SCOPE_UNSPECIFIED(0),
        COLLECTION(1),
        COLLECTION_GROUP(2),
        UNRECOGNIZED(-1);
        
        public static final int COLLECTION_GROUP_VALUE = 2;
        public static final int COLLECTION_VALUE = 1;
        public static final int QUERY_SCOPE_UNSPECIFIED_VALUE = 0;
        private static final c0.d<QueryScope> internalValueMap = new a();
        private final int value;

        /* loaded from: classes2.dex */
        class a implements c0.d<QueryScope> {
            a() {
            }

            @Override // com.google.protobuf.c0.d
            /* renamed from: a */
            public QueryScope findValueByNumber(int i10) {
                return QueryScope.forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        private static final class b implements c0.e {

            /* renamed from: a  reason: collision with root package name */
            static final c0.e f19834a = new b();

            private b() {
            }

            @Override // com.google.protobuf.c0.e
            public boolean isInRange(int i10) {
                if (QueryScope.forNumber(i10) != null) {
                    return true;
                }
                return false;
            }
        }

        QueryScope(int i10) {
            this.value = i10;
        }

        public static QueryScope forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return null;
                    }
                    return COLLECTION_GROUP;
                }
                return COLLECTION;
            }
            return QUERY_SCOPE_UNSPECIFIED;
        }

        public static c0.d<QueryScope> internalGetValueMap() {
            return internalValueMap;
        }

        public static c0.e internalGetVerifier() {
            return b.f19834a;
        }

        @Override // com.google.protobuf.c0.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static QueryScope valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    public enum State implements c0.c {
        STATE_UNSPECIFIED(0),
        CREATING(1),
        READY(2),
        NEEDS_REPAIR(3),
        UNRECOGNIZED(-1);
        
        public static final int CREATING_VALUE = 1;
        public static final int NEEDS_REPAIR_VALUE = 3;
        public static final int READY_VALUE = 2;
        public static final int STATE_UNSPECIFIED_VALUE = 0;
        private static final c0.d<State> internalValueMap = new a();
        private final int value;

        /* loaded from: classes2.dex */
        class a implements c0.d<State> {
            a() {
            }

            @Override // com.google.protobuf.c0.d
            /* renamed from: a */
            public State findValueByNumber(int i10) {
                return State.forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        private static final class b implements c0.e {

            /* renamed from: a  reason: collision with root package name */
            static final c0.e f19835a = new b();

            private b() {
            }

            @Override // com.google.protobuf.c0.e
            public boolean isInRange(int i10) {
                if (State.forNumber(i10) != null) {
                    return true;
                }
                return false;
            }
        }

        State(int i10) {
            this.value = i10;
        }

        public static State forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            return null;
                        }
                        return NEEDS_REPAIR;
                    }
                    return READY;
                }
                return CREATING;
            }
            return STATE_UNSPECIFIED;
        }

        public static c0.d<State> internalGetValueMap() {
            return internalValueMap;
        }

        public static c0.e internalGetVerifier() {
            return b.f19835a;
        }

        @Override // com.google.protobuf.c0.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static State valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19836a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f19836a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19836a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19836a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19836a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19836a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19836a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19836a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GeneratedMessageLite.b<Index, b> implements u0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            super(Index.DEFAULT_INSTANCE);
        }
    }

    static {
        Index index = new Index();
        DEFAULT_INSTANCE = index;
        GeneratedMessageLite.registerDefaultInstance(Index.class, index);
    }

    private Index() {
    }

    public static Index d(byte[] bArr) {
        return (Index) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public List<IndexField> c() {
        return this.fields_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f19836a[methodToInvoke.ordinal()]) {
            case 1:
                return new Index();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0003\u001b\u0004\f", new Object[]{"name_", "queryScope_", "fields_", IndexField.class, "state_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d1<Index> d1Var = PARSER;
                if (d1Var == null) {
                    synchronized (Index.class) {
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
}
