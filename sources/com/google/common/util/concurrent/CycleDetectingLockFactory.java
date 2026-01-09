package com.google.common.util.concurrent;

import com.google.common.collect.MapMaker;
import com.google.common.collect.l;
import com.google.common.collect.n;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
/* loaded from: classes3.dex */
public class CycleDetectingLockFactory {

    /* renamed from: a  reason: collision with root package name */
    private static final ConcurrentMap<Class<? extends Enum<?>>, Map<? extends Enum<?>, c>> f18420a = new MapMaker().h().f();

    /* renamed from: b  reason: collision with root package name */
    private static final e f18421b = new e(CycleDetectingLockFactory.class);

    /* renamed from: c  reason: collision with root package name */
    private static final ThreadLocal<ArrayList<c>> f18422c = new a();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes3.dex */
    public static abstract class Policies {
        public static final Policies THROW = new AnonymousClass1("THROW", 0);
        public static final Policies WARN = new AnonymousClass2("WARN", 1);
        public static final Policies DISABLED = new AnonymousClass3("DISABLED", 2);
        private static final /* synthetic */ Policies[] $VALUES = $values();

        /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$Policies$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass2 extends Policies {
            AnonymousClass2(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
                CycleDetectingLockFactory.f18421b.a().log(Level.SEVERE, "Detected potential deadlock", (Throwable) potentialDeadlockException);
            }
        }

        private static /* synthetic */ Policies[] $values() {
            return new Policies[]{THROW, WARN, DISABLED};
        }

        private Policies(String str, int i10) {
        }

        public static Policies valueOf(String str) {
            return (Policies) Enum.valueOf(Policies.class, str);
        }

        public static Policies[] values() {
            return (Policies[]) $VALUES.clone();
        }

        public abstract /* synthetic */ void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException);

        /* synthetic */ Policies(String str, int i10, a aVar) {
            this(str, i10);
        }

        /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$Policies$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass1 extends Policies {
            AnonymousClass1(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
                throw potentialDeadlockException;
            }
        }

        /* renamed from: com.google.common.util.concurrent.CycleDetectingLockFactory$Policies$3  reason: invalid class name */
        /* loaded from: classes3.dex */
        enum AnonymousClass3 extends Policies {
            AnonymousClass3(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class PotentialDeadlockException extends b {

        /* renamed from: c  reason: collision with root package name */
        private final b f18423c;

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb2 = new StringBuilder(message);
            for (Throwable th2 = this.f18423c; th2 != null; th2 = th2.getCause()) {
                sb2.append(", ");
                sb2.append(th2.getMessage());
            }
            return sb2.toString();
        }
    }

    /* loaded from: classes3.dex */
    class a extends ThreadLocal<ArrayList<c>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public ArrayList<c> initialValue() {
            return n.i(3);
        }
    }

    /* loaded from: classes3.dex */
    private static class b extends IllegalStateException {

        /* renamed from: a  reason: collision with root package name */
        static final StackTraceElement[] f18424a = new StackTraceElement[0];

        /* renamed from: b  reason: collision with root package name */
        static final l<String> f18425b = l.r(CycleDetectingLockFactory.class.getName(), b.class.getName(), c.class.getName());
    }

    /* loaded from: classes3.dex */
    private static class c {
    }
}
