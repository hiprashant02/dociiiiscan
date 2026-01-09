package com.google.firestore.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.c0;
import com.google.protobuf.d1;
import java.util.Collections;
import java.util.List;
/* compiled from: ArrayValue.java */
/* loaded from: classes2.dex */
public final class a extends GeneratedMessageLite<a, b> implements ld.a {
    private static final a DEFAULT_INSTANCE;
    private static volatile d1<a> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private c0.i<Value> values_ = GeneratedMessageLite.emptyProtobufList();

    /* compiled from: ArrayValue.java */
    /* renamed from: com.google.firestore.v1.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C0369a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19854a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f19854a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19854a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19854a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19854a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19854a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19854a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19854a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: ArrayValue.java */
    /* loaded from: classes2.dex */
    public static final class b extends GeneratedMessageLite.b<a, b> implements ld.a {
        /* synthetic */ b(C0369a c0369a) {
            this();
        }

        @Override // ld.a
        public List<Value> a() {
            return Collections.unmodifiableList(((a) this.instance).a());
        }

        public b b(Iterable<? extends Value> iterable) {
            copyOnWrite();
            ((a) this.instance).f(iterable);
            return this;
        }

        public b c(Value value) {
            copyOnWrite();
            ((a) this.instance).g(value);
            return this;
        }

        public Value d(int i10) {
            return ((a) this.instance).j(i10);
        }

        public int e() {
            return ((a) this.instance).k();
        }

        public b g(int i10) {
            copyOnWrite();
            ((a) this.instance).m(i10);
            return this;
        }

        private b() {
            super(a.DEFAULT_INSTANCE);
        }
    }

    static {
        a aVar = new a();
        DEFAULT_INSTANCE = aVar;
        GeneratedMessageLite.registerDefaultInstance(a.class, aVar);
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Iterable<? extends Value> iterable) {
        h();
        com.google.protobuf.a.addAll((Iterable) iterable, (List) this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Value value) {
        value.getClass();
        h();
        this.values_.add(value);
    }

    private void h() {
        c0.i<Value> iVar = this.values_;
        if (!iVar.isModifiable()) {
            this.values_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public static a i() {
        return DEFAULT_INSTANCE;
    }

    public static b l() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i10) {
        h();
        this.values_.remove(i10);
    }

    @Override // ld.a
    public List<Value> a() {
        return this.values_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (C0369a.f19854a[methodToInvoke.ordinal()]) {
            case 1:
                return new a();
            case 2:
                return new b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", Value.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d1<a> d1Var = PARSER;
                if (d1Var == null) {
                    synchronized (a.class) {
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

    public Value j(int i10) {
        return this.values_.get(i10);
    }

    public int k() {
        return this.values_.size();
    }
}
