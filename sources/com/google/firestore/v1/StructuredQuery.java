package com.google.firestore.v1;

import com.google.firestore.v1.b;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.c0;
import com.google.protobuf.d1;
import com.google.protobuf.u0;
import com.google.protobuf.z;
import java.util.List;
/* loaded from: classes2.dex */
public final class StructuredQuery extends GeneratedMessageLite<StructuredQuery, b> implements u0 {
    private static final StructuredQuery DEFAULT_INSTANCE;
    public static final int END_AT_FIELD_NUMBER = 8;
    public static final int FROM_FIELD_NUMBER = 2;
    public static final int LIMIT_FIELD_NUMBER = 5;
    public static final int OFFSET_FIELD_NUMBER = 6;
    public static final int ORDER_BY_FIELD_NUMBER = 4;
    private static volatile d1<StructuredQuery> PARSER = null;
    public static final int SELECT_FIELD_NUMBER = 1;
    public static final int START_AT_FIELD_NUMBER = 7;
    public static final int WHERE_FIELD_NUMBER = 3;
    private com.google.firestore.v1.b endAt_;
    private z limit_;
    private int offset_;
    private f select_;
    private com.google.firestore.v1.b startAt_;
    private Filter where_;
    private c0.i<c> from_ = GeneratedMessageLite.emptyProtobufList();
    private c0.i<e> orderBy_ = GeneratedMessageLite.emptyProtobufList();

    /* loaded from: classes2.dex */
    public static final class CompositeFilter extends GeneratedMessageLite<CompositeFilter, a> implements u0 {
        private static final CompositeFilter DEFAULT_INSTANCE;
        public static final int FILTERS_FIELD_NUMBER = 2;
        public static final int OP_FIELD_NUMBER = 1;
        private static volatile d1<CompositeFilter> PARSER;
        private c0.i<Filter> filters_ = GeneratedMessageLite.emptyProtobufList();
        private int op_;

        /* loaded from: classes2.dex */
        public enum Operator implements c0.c {
            OPERATOR_UNSPECIFIED(0),
            AND(1),
            OR(2),
            UNRECOGNIZED(-1);
            
            public static final int AND_VALUE = 1;
            public static final int OPERATOR_UNSPECIFIED_VALUE = 0;
            public static final int OR_VALUE = 2;
            private static final c0.d<Operator> internalValueMap = new a();
            private final int value;

            /* loaded from: classes2.dex */
            class a implements c0.d<Operator> {
                a() {
                }

                @Override // com.google.protobuf.c0.d
                /* renamed from: a */
                public Operator findValueByNumber(int i10) {
                    return Operator.forNumber(i10);
                }
            }

            /* loaded from: classes2.dex */
            private static final class b implements c0.e {

                /* renamed from: a  reason: collision with root package name */
                static final c0.e f19844a = new b();

                private b() {
                }

                @Override // com.google.protobuf.c0.e
                public boolean isInRange(int i10) {
                    if (Operator.forNumber(i10) != null) {
                        return true;
                    }
                    return false;
                }
            }

            Operator(int i10) {
                this.value = i10;
            }

            public static Operator forNumber(int i10) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            return null;
                        }
                        return OR;
                    }
                    return AND;
                }
                return OPERATOR_UNSPECIFIED;
            }

            public static c0.d<Operator> internalGetValueMap() {
                return internalValueMap;
            }

            public static c0.e internalGetVerifier() {
                return b.f19844a;
            }

            @Override // com.google.protobuf.c0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Operator valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<CompositeFilter, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a b(Iterable<? extends Filter> iterable) {
                copyOnWrite();
                ((CompositeFilter) this.instance).e(iterable);
                return this;
            }

            public a c(Operator operator) {
                copyOnWrite();
                ((CompositeFilter) this.instance).k(operator);
                return this;
            }

            private a() {
                super(CompositeFilter.DEFAULT_INSTANCE);
            }
        }

        static {
            CompositeFilter compositeFilter = new CompositeFilter();
            DEFAULT_INSTANCE = compositeFilter;
            GeneratedMessageLite.registerDefaultInstance(CompositeFilter.class, compositeFilter);
        }

        private CompositeFilter() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(Iterable<? extends Filter> iterable) {
            f();
            com.google.protobuf.a.addAll((Iterable) iterable, (List) this.filters_);
        }

        private void f() {
            c0.i<Filter> iVar = this.filters_;
            if (!iVar.isModifiable()) {
                this.filters_ = GeneratedMessageLite.mutableCopy(iVar);
            }
        }

        public static CompositeFilter g() {
            return DEFAULT_INSTANCE;
        }

        public static a j() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(Operator operator) {
            this.op_ = operator.getNumber();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new CompositeFilter();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", Filter.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<CompositeFilter> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (CompositeFilter.class) {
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

        public List<Filter> h() {
            return this.filters_;
        }

        public Operator i() {
            Operator forNumber = Operator.forNumber(this.op_);
            if (forNumber == null) {
                return Operator.UNRECOGNIZED;
            }
            return forNumber;
        }
    }

    /* loaded from: classes2.dex */
    public enum Direction implements c0.c {
        DIRECTION_UNSPECIFIED(0),
        ASCENDING(1),
        DESCENDING(2),
        UNRECOGNIZED(-1);
        
        public static final int ASCENDING_VALUE = 1;
        public static final int DESCENDING_VALUE = 2;
        public static final int DIRECTION_UNSPECIFIED_VALUE = 0;
        private static final c0.d<Direction> internalValueMap = new a();
        private final int value;

        /* loaded from: classes2.dex */
        class a implements c0.d<Direction> {
            a() {
            }

            @Override // com.google.protobuf.c0.d
            /* renamed from: a */
            public Direction findValueByNumber(int i10) {
                return Direction.forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        private static final class b implements c0.e {

            /* renamed from: a  reason: collision with root package name */
            static final c0.e f19845a = new b();

            private b() {
            }

            @Override // com.google.protobuf.c0.e
            public boolean isInRange(int i10) {
                if (Direction.forNumber(i10) != null) {
                    return true;
                }
                return false;
            }
        }

        Direction(int i10) {
            this.value = i10;
        }

        public static Direction forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return null;
                    }
                    return DESCENDING;
                }
                return ASCENDING;
            }
            return DIRECTION_UNSPECIFIED;
        }

        public static c0.d<Direction> internalGetValueMap() {
            return internalValueMap;
        }

        public static c0.e internalGetVerifier() {
            return b.f19845a;
        }

        @Override // com.google.protobuf.c0.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static Direction valueOf(int i10) {
            return forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    public static final class FieldFilter extends GeneratedMessageLite<FieldFilter, a> implements u0 {
        private static final FieldFilter DEFAULT_INSTANCE;
        public static final int FIELD_FIELD_NUMBER = 1;
        public static final int OP_FIELD_NUMBER = 2;
        private static volatile d1<FieldFilter> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 3;
        private d field_;
        private int op_;
        private Value value_;

        /* loaded from: classes2.dex */
        public enum Operator implements c0.c {
            OPERATOR_UNSPECIFIED(0),
            LESS_THAN(1),
            LESS_THAN_OR_EQUAL(2),
            GREATER_THAN(3),
            GREATER_THAN_OR_EQUAL(4),
            EQUAL(5),
            NOT_EQUAL(6),
            ARRAY_CONTAINS(7),
            IN(8),
            ARRAY_CONTAINS_ANY(9),
            NOT_IN(10),
            UNRECOGNIZED(-1);
            
            public static final int ARRAY_CONTAINS_ANY_VALUE = 9;
            public static final int ARRAY_CONTAINS_VALUE = 7;
            public static final int EQUAL_VALUE = 5;
            public static final int GREATER_THAN_OR_EQUAL_VALUE = 4;
            public static final int GREATER_THAN_VALUE = 3;
            public static final int IN_VALUE = 8;
            public static final int LESS_THAN_OR_EQUAL_VALUE = 2;
            public static final int LESS_THAN_VALUE = 1;
            public static final int NOT_EQUAL_VALUE = 6;
            public static final int NOT_IN_VALUE = 10;
            public static final int OPERATOR_UNSPECIFIED_VALUE = 0;
            private static final c0.d<Operator> internalValueMap = new a();
            private final int value;

            /* loaded from: classes2.dex */
            class a implements c0.d<Operator> {
                a() {
                }

                @Override // com.google.protobuf.c0.d
                /* renamed from: a */
                public Operator findValueByNumber(int i10) {
                    return Operator.forNumber(i10);
                }
            }

            /* loaded from: classes2.dex */
            private static final class b implements c0.e {

                /* renamed from: a  reason: collision with root package name */
                static final c0.e f19846a = new b();

                private b() {
                }

                @Override // com.google.protobuf.c0.e
                public boolean isInRange(int i10) {
                    if (Operator.forNumber(i10) != null) {
                        return true;
                    }
                    return false;
                }
            }

            Operator(int i10) {
                this.value = i10;
            }

            public static Operator forNumber(int i10) {
                switch (i10) {
                    case 0:
                        return OPERATOR_UNSPECIFIED;
                    case 1:
                        return LESS_THAN;
                    case 2:
                        return LESS_THAN_OR_EQUAL;
                    case 3:
                        return GREATER_THAN;
                    case 4:
                        return GREATER_THAN_OR_EQUAL;
                    case 5:
                        return EQUAL;
                    case 6:
                        return NOT_EQUAL;
                    case 7:
                        return ARRAY_CONTAINS;
                    case 8:
                        return IN;
                    case 9:
                        return ARRAY_CONTAINS_ANY;
                    case 10:
                        return NOT_IN;
                    default:
                        return null;
                }
            }

            public static c0.d<Operator> internalGetValueMap() {
                return internalValueMap;
            }

            public static c0.e internalGetVerifier() {
                return b.f19846a;
            }

            @Override // com.google.protobuf.c0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Operator valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<FieldFilter, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a b(d dVar) {
                copyOnWrite();
                ((FieldFilter) this.instance).k(dVar);
                return this;
            }

            public a c(Operator operator) {
                copyOnWrite();
                ((FieldFilter) this.instance).l(operator);
                return this;
            }

            public a d(Value value) {
                copyOnWrite();
                ((FieldFilter) this.instance).m(value);
                return this;
            }

            private a() {
                super(FieldFilter.DEFAULT_INSTANCE);
            }
        }

        static {
            FieldFilter fieldFilter = new FieldFilter();
            DEFAULT_INSTANCE = fieldFilter;
            GeneratedMessageLite.registerDefaultInstance(FieldFilter.class, fieldFilter);
        }

        private FieldFilter() {
        }

        public static FieldFilter f() {
            return DEFAULT_INSTANCE;
        }

        public static a j() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(d dVar) {
            dVar.getClass();
            this.field_ = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(Operator operator) {
            this.op_ = operator.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(Value value) {
            value.getClass();
            this.value_ = value;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new FieldFilter();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\f\u0003\t", new Object[]{"field_", "op_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<FieldFilter> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (FieldFilter.class) {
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

        public d g() {
            d dVar = this.field_;
            if (dVar == null) {
                return d.d();
            }
            return dVar;
        }

        public Operator h() {
            Operator forNumber = Operator.forNumber(this.op_);
            if (forNumber == null) {
                return Operator.UNRECOGNIZED;
            }
            return forNumber;
        }

        public Value i() {
            Value value = this.value_;
            if (value == null) {
                return Value.q();
            }
            return value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Filter extends GeneratedMessageLite<Filter, a> implements u0 {
        public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
        private static final Filter DEFAULT_INSTANCE;
        public static final int FIELD_FILTER_FIELD_NUMBER = 2;
        private static volatile d1<Filter> PARSER = null;
        public static final int UNARY_FILTER_FIELD_NUMBER = 3;
        private int filterTypeCase_ = 0;
        private Object filterType_;

        /* loaded from: classes2.dex */
        public enum FilterTypeCase {
            COMPOSITE_FILTER(1),
            FIELD_FILTER(2),
            UNARY_FILTER(3),
            FILTERTYPE_NOT_SET(0);
            
            private final int value;

            FilterTypeCase(int i10) {
                this.value = i10;
            }

            public static FilterTypeCase forNumber(int i10) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                return null;
                            }
                            return UNARY_FILTER;
                        }
                        return FIELD_FILTER;
                    }
                    return COMPOSITE_FILTER;
                }
                return FILTERTYPE_NOT_SET;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static FilterTypeCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<Filter, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a b(CompositeFilter.a aVar) {
                copyOnWrite();
                ((Filter) this.instance).l(aVar.build());
                return this;
            }

            public a c(FieldFilter.a aVar) {
                copyOnWrite();
                ((Filter) this.instance).m(aVar.build());
                return this;
            }

            public a d(UnaryFilter.a aVar) {
                copyOnWrite();
                ((Filter) this.instance).n(aVar.build());
                return this;
            }

            private a() {
                super(Filter.DEFAULT_INSTANCE);
            }
        }

        static {
            Filter filter = new Filter();
            DEFAULT_INSTANCE = filter;
            GeneratedMessageLite.registerDefaultInstance(Filter.class, filter);
        }

        private Filter() {
        }

        public static Filter g() {
            return DEFAULT_INSTANCE;
        }

        public static a k() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(CompositeFilter compositeFilter) {
            compositeFilter.getClass();
            this.filterType_ = compositeFilter;
            this.filterTypeCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void m(FieldFilter fieldFilter) {
            fieldFilter.getClass();
            this.filterType_ = fieldFilter;
            this.filterTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(UnaryFilter unaryFilter) {
            unaryFilter.getClass();
            this.filterType_ = unaryFilter;
            this.filterTypeCase_ = 3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Filter();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", CompositeFilter.class, FieldFilter.class, UnaryFilter.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<Filter> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (Filter.class) {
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

        public CompositeFilter f() {
            if (this.filterTypeCase_ == 1) {
                return (CompositeFilter) this.filterType_;
            }
            return CompositeFilter.g();
        }

        public FieldFilter h() {
            if (this.filterTypeCase_ == 2) {
                return (FieldFilter) this.filterType_;
            }
            return FieldFilter.f();
        }

        public FilterTypeCase i() {
            return FilterTypeCase.forNumber(this.filterTypeCase_);
        }

        public UnaryFilter j() {
            if (this.filterTypeCase_ == 3) {
                return (UnaryFilter) this.filterType_;
            }
            return UnaryFilter.e();
        }
    }

    /* loaded from: classes2.dex */
    public static final class UnaryFilter extends GeneratedMessageLite<UnaryFilter, a> implements u0 {
        private static final UnaryFilter DEFAULT_INSTANCE;
        public static final int FIELD_FIELD_NUMBER = 2;
        public static final int OP_FIELD_NUMBER = 1;
        private static volatile d1<UnaryFilter> PARSER;
        private int op_;
        private int operandTypeCase_ = 0;
        private Object operandType_;

        /* loaded from: classes2.dex */
        public enum OperandTypeCase {
            FIELD(2),
            OPERANDTYPE_NOT_SET(0);
            
            private final int value;

            OperandTypeCase(int i10) {
                this.value = i10;
            }

            public static OperandTypeCase forNumber(int i10) {
                if (i10 != 0) {
                    if (i10 != 2) {
                        return null;
                    }
                    return FIELD;
                }
                return OPERANDTYPE_NOT_SET;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static OperandTypeCase valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public enum Operator implements c0.c {
            OPERATOR_UNSPECIFIED(0),
            IS_NAN(2),
            IS_NULL(3),
            IS_NOT_NAN(4),
            IS_NOT_NULL(5),
            UNRECOGNIZED(-1);
            
            public static final int IS_NAN_VALUE = 2;
            public static final int IS_NOT_NAN_VALUE = 4;
            public static final int IS_NOT_NULL_VALUE = 5;
            public static final int IS_NULL_VALUE = 3;
            public static final int OPERATOR_UNSPECIFIED_VALUE = 0;
            private static final c0.d<Operator> internalValueMap = new a();
            private final int value;

            /* loaded from: classes2.dex */
            class a implements c0.d<Operator> {
                a() {
                }

                @Override // com.google.protobuf.c0.d
                /* renamed from: a */
                public Operator findValueByNumber(int i10) {
                    return Operator.forNumber(i10);
                }
            }

            /* loaded from: classes2.dex */
            private static final class b implements c0.e {

                /* renamed from: a  reason: collision with root package name */
                static final c0.e f19847a = new b();

                private b() {
                }

                @Override // com.google.protobuf.c0.e
                public boolean isInRange(int i10) {
                    if (Operator.forNumber(i10) != null) {
                        return true;
                    }
                    return false;
                }
            }

            Operator(int i10) {
                this.value = i10;
            }

            public static Operator forNumber(int i10) {
                if (i10 != 0) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                if (i10 != 5) {
                                    return null;
                                }
                                return IS_NOT_NULL;
                            }
                            return IS_NOT_NAN;
                        }
                        return IS_NULL;
                    }
                    return IS_NAN;
                }
                return OPERATOR_UNSPECIFIED;
            }

            public static c0.d<Operator> internalGetValueMap() {
                return internalValueMap;
            }

            public static c0.e internalGetVerifier() {
                return b.f19847a;
            }

            @Override // com.google.protobuf.c0.c
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static Operator valueOf(int i10) {
                return forNumber(i10);
            }
        }

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<UnaryFilter, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a b(d dVar) {
                copyOnWrite();
                ((UnaryFilter) this.instance).i(dVar);
                return this;
            }

            public a c(Operator operator) {
                copyOnWrite();
                ((UnaryFilter) this.instance).j(operator);
                return this;
            }

            private a() {
                super(UnaryFilter.DEFAULT_INSTANCE);
            }
        }

        static {
            UnaryFilter unaryFilter = new UnaryFilter();
            DEFAULT_INSTANCE = unaryFilter;
            GeneratedMessageLite.registerDefaultInstance(UnaryFilter.class, unaryFilter);
        }

        private UnaryFilter() {
        }

        public static UnaryFilter e() {
            return DEFAULT_INSTANCE;
        }

        public static a h() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(d dVar) {
            dVar.getClass();
            this.operandType_ = dVar;
            this.operandTypeCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Operator operator) {
            this.op_ = operator.getNumber();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new UnaryFilter();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"operandType_", "operandTypeCase_", "op_", d.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<UnaryFilter> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (UnaryFilter.class) {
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

        public d f() {
            if (this.operandTypeCase_ == 2) {
                return (d) this.operandType_;
            }
            return d.d();
        }

        public Operator g() {
            Operator forNumber = Operator.forNumber(this.op_);
            if (forNumber == null) {
                return Operator.UNRECOGNIZED;
            }
            return forNumber;
        }
    }

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19848a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f19848a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19848a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19848a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19848a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19848a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19848a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19848a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends GeneratedMessageLite.b<StructuredQuery, b> implements u0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b b(c.a aVar) {
            copyOnWrite();
            ((StructuredQuery) this.instance).i(aVar.build());
            return this;
        }

        public b c(e eVar) {
            copyOnWrite();
            ((StructuredQuery) this.instance).j(eVar);
            return this;
        }

        public b d(b.C0370b c0370b) {
            copyOnWrite();
            ((StructuredQuery) this.instance).A(c0370b.build());
            return this;
        }

        public b e(z.b bVar) {
            copyOnWrite();
            ((StructuredQuery) this.instance).B(bVar.build());
            return this;
        }

        public b g(b.C0370b c0370b) {
            copyOnWrite();
            ((StructuredQuery) this.instance).C(c0370b.build());
            return this;
        }

        public b h(Filter filter) {
            copyOnWrite();
            ((StructuredQuery) this.instance).D(filter);
            return this;
        }

        private b() {
            super(StructuredQuery.DEFAULT_INSTANCE);
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends GeneratedMessageLite<c, a> implements u0 {
        public static final int ALL_DESCENDANTS_FIELD_NUMBER = 3;
        public static final int COLLECTION_ID_FIELD_NUMBER = 2;
        private static final c DEFAULT_INSTANCE;
        private static volatile d1<c> PARSER;
        private boolean allDescendants_;
        private String collectionId_ = "";

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<c, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a b(boolean z10) {
                copyOnWrite();
                ((c) this.instance).h(z10);
                return this;
            }

            public a c(String str) {
                copyOnWrite();
                ((c) this.instance).i(str);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            GeneratedMessageLite.registerDefaultInstance(c.class, cVar);
        }

        private c() {
        }

        public static a g() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(boolean z10) {
            this.allDescendants_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(String str) {
            str.getClass();
            this.collectionId_ = str;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002Ȉ\u0003\u0007", new Object[]{"collectionId_", "allDescendants_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<c> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (c.class) {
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

        public boolean e() {
            return this.allDescendants_;
        }

        public String f() {
            return this.collectionId_;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends GeneratedMessageLite<d, a> implements u0 {
        private static final d DEFAULT_INSTANCE;
        public static final int FIELD_PATH_FIELD_NUMBER = 2;
        private static volatile d1<d> PARSER;
        private String fieldPath_ = "";

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<d, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a b(String str) {
                copyOnWrite();
                ((d) this.instance).g(str);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            GeneratedMessageLite.registerDefaultInstance(d.class, dVar);
        }

        private d() {
        }

        public static d d() {
            return DEFAULT_INSTANCE;
        }

        public static a f() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(String str) {
            str.getClass();
            this.fieldPath_ = str;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"fieldPath_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<d> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (d.class) {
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

        public String e() {
            return this.fieldPath_;
        }
    }

    /* loaded from: classes2.dex */
    public static final class e extends GeneratedMessageLite<e, a> implements u0 {
        private static final e DEFAULT_INSTANCE;
        public static final int DIRECTION_FIELD_NUMBER = 2;
        public static final int FIELD_FIELD_NUMBER = 1;
        private static volatile d1<e> PARSER;
        private int direction_;
        private d field_;

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<e, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            public a b(Direction direction) {
                copyOnWrite();
                ((e) this.instance).h(direction);
                return this;
            }

            public a c(d dVar) {
                copyOnWrite();
                ((e) this.instance).i(dVar);
                return this;
            }

            private a() {
                super(e.DEFAULT_INSTANCE);
            }
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            GeneratedMessageLite.registerDefaultInstance(e.class, eVar);
        }

        private e() {
        }

        public static a g() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(Direction direction) {
            this.direction_ = direction.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(d dVar) {
            dVar.getClass();
            this.field_ = dVar;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\f", new Object[]{"field_", "direction_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<e> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (e.class) {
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

        public Direction e() {
            Direction forNumber = Direction.forNumber(this.direction_);
            if (forNumber == null) {
                return Direction.UNRECOGNIZED;
            }
            return forNumber;
        }

        public d f() {
            d dVar = this.field_;
            if (dVar == null) {
                return d.d();
            }
            return dVar;
        }
    }

    /* loaded from: classes2.dex */
    public static final class f extends GeneratedMessageLite<f, a> implements u0 {
        private static final f DEFAULT_INSTANCE;
        public static final int FIELDS_FIELD_NUMBER = 2;
        private static volatile d1<f> PARSER;
        private c0.i<d> fields_ = GeneratedMessageLite.emptyProtobufList();

        /* loaded from: classes2.dex */
        public static final class a extends GeneratedMessageLite.b<f, a> implements u0 {
            /* synthetic */ a(a aVar) {
                this();
            }

            private a() {
                super(f.DEFAULT_INSTANCE);
            }
        }

        static {
            f fVar = new f();
            DEFAULT_INSTANCE = fVar;
            GeneratedMessageLite.registerDefaultInstance(f.class, fVar);
        }

        private f() {
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a.f19848a[methodToInvoke.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return new a(null);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"fields_", d.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    d1<f> d1Var = PARSER;
                    if (d1Var == null) {
                        synchronized (f.class) {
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

    static {
        StructuredQuery structuredQuery = new StructuredQuery();
        DEFAULT_INSTANCE = structuredQuery;
        GeneratedMessageLite.registerDefaultInstance(StructuredQuery.class, structuredQuery);
    }

    private StructuredQuery() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(com.google.firestore.v1.b bVar) {
        bVar.getClass();
        this.endAt_ = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(z zVar) {
        zVar.getClass();
        this.limit_ = zVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(com.google.firestore.v1.b bVar) {
        bVar.getClass();
        this.startAt_ = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Filter filter) {
        filter.getClass();
        this.where_ = filter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(c cVar) {
        cVar.getClass();
        k();
        this.from_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(e eVar) {
        eVar.getClass();
        l();
        this.orderBy_.add(eVar);
    }

    private void k() {
        c0.i<c> iVar = this.from_;
        if (!iVar.isModifiable()) {
            this.from_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    private void l() {
        c0.i<e> iVar = this.orderBy_;
        if (!iVar.isModifiable()) {
            this.orderBy_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public static StructuredQuery m() {
        return DEFAULT_INSTANCE;
    }

    public static b z() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f19848a[methodToInvoke.ordinal()]) {
            case 1:
                return new StructuredQuery();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0000\u0001\b\b\u0000\u0002\u0000\u0001\t\u0002\u001b\u0003\t\u0004\u001b\u0005\t\u0006\u0004\u0007\t\b\t", new Object[]{"select_", "from_", c.class, "where_", "orderBy_", e.class, "limit_", "offset_", "startAt_", "endAt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d1<StructuredQuery> d1Var = PARSER;
                if (d1Var == null) {
                    synchronized (StructuredQuery.class) {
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

    public com.google.firestore.v1.b n() {
        com.google.firestore.v1.b bVar = this.endAt_;
        if (bVar == null) {
            return com.google.firestore.v1.b.h();
        }
        return bVar;
    }

    public c o(int i10) {
        return this.from_.get(i10);
    }

    public int p() {
        return this.from_.size();
    }

    public z q() {
        z zVar = this.limit_;
        if (zVar == null) {
            return z.getDefaultInstance();
        }
        return zVar;
    }

    public e r(int i10) {
        return this.orderBy_.get(i10);
    }

    public int s() {
        return this.orderBy_.size();
    }

    public com.google.firestore.v1.b t() {
        com.google.firestore.v1.b bVar = this.startAt_;
        if (bVar == null) {
            return com.google.firestore.v1.b.h();
        }
        return bVar;
    }

    public Filter u() {
        Filter filter = this.where_;
        if (filter == null) {
            return Filter.g();
        }
        return filter;
    }

    public boolean v() {
        if (this.endAt_ != null) {
            return true;
        }
        return false;
    }

    public boolean w() {
        if (this.limit_ != null) {
            return true;
        }
        return false;
    }

    public boolean x() {
        if (this.startAt_ != null) {
            return true;
        }
        return false;
    }

    public boolean y() {
        if (this.where_ != null) {
            return true;
        }
        return false;
    }
}
