package com.google.firestore.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.c0;
import com.google.protobuf.d1;
import com.google.protobuf.u0;
import java.util.List;
/* compiled from: Cursor.java */
/* loaded from: classes2.dex */
public final class b extends GeneratedMessageLite<b, C0370b> implements u0 {
    public static final int BEFORE_FIELD_NUMBER = 2;
    private static final b DEFAULT_INSTANCE;
    private static volatile d1<b> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private boolean before_;
    private c0.i<Value> values_ = GeneratedMessageLite.emptyProtobufList();

    /* compiled from: Cursor.java */
    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19855a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f19855a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19855a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19855a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19855a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19855a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19855a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19855a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: Cursor.java */
    /* renamed from: com.google.firestore.v1.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0370b extends GeneratedMessageLite.b<b, C0370b> implements u0 {
        /* synthetic */ C0370b(a aVar) {
            this();
        }

        public C0370b b(Iterable<? extends Value> iterable) {
            copyOnWrite();
            ((b) this.instance).e(iterable);
            return this;
        }

        public C0370b c(boolean z10) {
            copyOnWrite();
            ((b) this.instance).j(z10);
            return this;
        }

        private C0370b() {
            super(b.DEFAULT_INSTANCE);
        }
    }

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        GeneratedMessageLite.registerDefaultInstance(b.class, bVar);
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Iterable<? extends Value> iterable) {
        f();
        com.google.protobuf.a.addAll((Iterable) iterable, (List) this.values_);
    }

    private void f() {
        c0.i<Value> iVar = this.values_;
        if (!iVar.isModifiable()) {
            this.values_ = GeneratedMessageLite.mutableCopy(iVar);
        }
    }

    public static b h() {
        return DEFAULT_INSTANCE;
    }

    public static C0370b i() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z10) {
        this.before_ = z10;
    }

    public List<Value> a() {
        return this.values_;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a.f19855a[methodToInvoke.ordinal()]) {
            case 1:
                return new b();
            case 2:
                return new C0370b(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"values_", Value.class, "before_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d1<b> d1Var = PARSER;
                if (d1Var == null) {
                    synchronized (b.class) {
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

    public boolean g() {
        return this.before_;
    }
}
