package io.grpc;

import io.grpc.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
public final class ManagedChannelRegistry {

    /* renamed from: c  reason: collision with root package name */
    private static final Logger f45214c = Logger.getLogger(ManagedChannelRegistry.class.getName());

    /* renamed from: d  reason: collision with root package name */
    private static ManagedChannelRegistry f45215d;

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashSet<ManagedChannelProvider> f45216a = new LinkedHashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private List<ManagedChannelProvider> f45217b = Collections.emptyList();

    /* loaded from: classes5.dex */
    public static final class ProviderNotFoundException extends RuntimeException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements Comparator<ManagedChannelProvider> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(ManagedChannelProvider managedChannelProvider, ManagedChannelProvider managedChannelProvider2) {
            return managedChannelProvider.c() - managedChannelProvider2.c();
        }
    }

    /* loaded from: classes5.dex */
    private static final class b implements w0.b<ManagedChannelProvider> {
        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // io.grpc.w0.b
        /* renamed from: c */
        public int b(ManagedChannelProvider managedChannelProvider) {
            return managedChannelProvider.c();
        }

        @Override // io.grpc.w0.b
        /* renamed from: d */
        public boolean a(ManagedChannelProvider managedChannelProvider) {
            return managedChannelProvider.b();
        }
    }

    private synchronized void a(ManagedChannelProvider managedChannelProvider) {
        com.google.common.base.o.e(managedChannelProvider.b(), "isAvailable() returned false");
        this.f45216a.add(managedChannelProvider);
    }

    public static synchronized ManagedChannelRegistry b() {
        ManagedChannelRegistry managedChannelRegistry;
        synchronized (ManagedChannelRegistry.class) {
            if (f45215d == null) {
                List<ManagedChannelProvider> e10 = w0.e(ManagedChannelProvider.class, c(), ManagedChannelProvider.class.getClassLoader(), new b(null));
                f45215d = new ManagedChannelRegistry();
                for (ManagedChannelProvider managedChannelProvider : e10) {
                    Logger logger = f45214c;
                    logger.fine("Service loader found " + managedChannelProvider);
                    if (managedChannelProvider.b()) {
                        f45215d.a(managedChannelProvider);
                    }
                }
                f45215d.f();
            }
            managedChannelRegistry = f45215d;
        }
        return managedChannelRegistry;
    }

    static List<Class<?>> c() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(io.grpc.okhttp.d.class);
        } catch (ClassNotFoundException e10) {
            f45214c.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e10);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
        } catch (ClassNotFoundException e11) {
            f45214c.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e11);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
        } catch (ClassNotFoundException e12) {
            f45214c.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e12);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void f() {
        ArrayList arrayList = new ArrayList(this.f45216a);
        Collections.sort(arrayList, Collections.reverseOrder(new a()));
        this.f45217b = Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ManagedChannelProvider d() {
        List<ManagedChannelProvider> e10 = e();
        if (e10.isEmpty()) {
            return null;
        }
        return e10.get(0);
    }

    synchronized List<ManagedChannelProvider> e() {
        return this.f45217b;
    }
}
