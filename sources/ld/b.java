package ld;

import com.google.firestore.v1.ListenRequest;
import com.google.firestore.v1.ListenResponse;
import com.google.firestore.v1.j;
import com.google.firestore.v1.k;
import io.grpc.MethodDescriptor;
import io.grpc.c;
import io.grpc.d;
import io.grpc.stub.b;
/* compiled from: FirestoreGrpc.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static volatile MethodDescriptor<j, k> f48461a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile MethodDescriptor<ListenRequest, ListenResponse> f48462b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FirestoreGrpc.java */
    /* loaded from: classes2.dex */
    public class a implements b.a<C0621b> {
        a() {
        }

        @Override // io.grpc.stub.b.a
        /* renamed from: b */
        public C0621b a(d dVar, c cVar) {
            return new C0621b(dVar, cVar, null);
        }
    }

    /* compiled from: FirestoreGrpc.java */
    /* renamed from: ld.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0621b extends io.grpc.stub.a<C0621b> {
        /* synthetic */ C0621b(d dVar, c cVar, a aVar) {
            this(dVar, cVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.stub.b
        /* renamed from: g */
        public C0621b a(d dVar, c cVar) {
            return new C0621b(dVar, cVar);
        }

        private C0621b(d dVar, c cVar) {
            super(dVar, cVar);
        }
    }

    private b() {
    }

    public static MethodDescriptor<ListenRequest, ListenResponse> a() {
        MethodDescriptor<ListenRequest, ListenResponse> methodDescriptor = f48462b;
        if (methodDescriptor == null) {
            synchronized (b.class) {
                methodDescriptor = f48462b;
                if (methodDescriptor == null) {
                    methodDescriptor = MethodDescriptor.g().f(MethodDescriptor.MethodType.BIDI_STREAMING).b(MethodDescriptor.b("google.firestore.v1.Firestore", "Listen")).e(true).c(oj.b.b(ListenRequest.g())).d(oj.b.b(ListenResponse.c())).a();
                    f48462b = methodDescriptor;
                }
            }
        }
        return methodDescriptor;
    }

    public static MethodDescriptor<j, k> b() {
        MethodDescriptor<j, k> methodDescriptor = f48461a;
        if (methodDescriptor == null) {
            synchronized (b.class) {
                methodDescriptor = f48461a;
                if (methodDescriptor == null) {
                    methodDescriptor = MethodDescriptor.g().f(MethodDescriptor.MethodType.BIDI_STREAMING).b(MethodDescriptor.b("google.firestore.v1.Firestore", "Write")).e(true).c(oj.b.b(j.h())).d(oj.b.b(k.d())).a();
                    f48461a = methodDescriptor;
                }
            }
        }
        return methodDescriptor;
    }

    public static C0621b c(d dVar) {
        return (C0621b) io.grpc.stub.a.e(new a(), dVar);
    }
}
