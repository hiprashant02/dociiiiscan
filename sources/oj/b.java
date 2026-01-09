package oj;

import com.google.common.base.o;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.d1;
import com.google.protobuf.l;
import com.google.protobuf.r;
import com.google.protobuf.t0;
import io.grpc.MethodDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.Reference;
/* compiled from: ProtoLiteUtils.java */
/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    static volatile r f49573a = r.getEmptyRegistry();

    /* compiled from: ProtoLiteUtils.java */
    /* loaded from: classes5.dex */
    private static final class a<T extends t0> implements MethodDescriptor.c {

        /* renamed from: c  reason: collision with root package name */
        private static final ThreadLocal<Reference<byte[]>> f49574c = new ThreadLocal<>();

        /* renamed from: a  reason: collision with root package name */
        private final d1<T> f49575a;

        /* renamed from: b  reason: collision with root package name */
        private final T f49576b;

        a(T t10) {
            this.f49576b = t10;
            this.f49575a = (d1<T>) t10.getParserForType();
        }

        private T d(l lVar) {
            T parseFrom = this.f49575a.parseFrom(lVar, b.f49573a);
            try {
                lVar.checkLastTagWas(0);
                return parseFrom;
            } catch (InvalidProtocolBufferException e10) {
                e10.setUnfinishedMessage(parseFrom);
                throw e10;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
        @Override // io.grpc.MethodDescriptor.c
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public T b(java.io.InputStream r6) {
            /*
                r5 = this;
                boolean r0 = r6 instanceof oj.a
                if (r0 == 0) goto L17
                r0 = r6
                oj.a r0 = (oj.a) r0
                com.google.protobuf.d1 r0 = r0.d()
                com.google.protobuf.d1<T extends com.google.protobuf.t0> r1 = r5.f49575a
                if (r0 != r1) goto L17
                r0 = r6
                oj.a r0 = (oj.a) r0     // Catch: java.lang.IllegalStateException -> L17
                com.google.protobuf.t0 r6 = r0.c()     // Catch: java.lang.IllegalStateException -> L17
                return r6
            L17:
                boolean r0 = r6 instanceof io.grpc.j0     // Catch: java.io.IOException -> La5
                if (r0 == 0) goto L81
                int r0 = r6.available()     // Catch: java.io.IOException -> La5
                if (r0 <= 0) goto L7c
                r1 = 4194304(0x400000, float:5.877472E-39)
                if (r0 > r1) goto L7c
                java.lang.ThreadLocal<java.lang.ref.Reference<byte[]>> r1 = oj.b.a.f49574c     // Catch: java.io.IOException -> La5
                java.lang.Object r2 = r1.get()     // Catch: java.io.IOException -> La5
                java.lang.ref.Reference r2 = (java.lang.ref.Reference) r2     // Catch: java.io.IOException -> La5
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r2.get()     // Catch: java.io.IOException -> La5
                byte[] r2 = (byte[]) r2     // Catch: java.io.IOException -> La5
                if (r2 == 0) goto L3a
                int r3 = r2.length     // Catch: java.io.IOException -> La5
                if (r3 >= r0) goto L44
            L3a:
                byte[] r2 = new byte[r0]     // Catch: java.io.IOException -> La5
                java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch: java.io.IOException -> La5
                r3.<init>(r2)     // Catch: java.io.IOException -> La5
                r1.set(r3)     // Catch: java.io.IOException -> La5
            L44:
                r1 = r0
            L45:
                if (r1 <= 0) goto L53
                int r3 = r0 - r1
                int r3 = r6.read(r2, r3, r1)     // Catch: java.io.IOException -> La5
                r4 = -1
                if (r3 != r4) goto L51
                goto L53
            L51:
                int r1 = r1 - r3
                goto L45
            L53:
                if (r1 != 0) goto L5b
                r1 = 0
                com.google.protobuf.l r0 = com.google.protobuf.l.newInstance(r2, r1, r0)     // Catch: java.io.IOException -> La5
                goto L82
            L5b:
                int r6 = r0 - r1
                java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.io.IOException -> La5
                java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> La5
                r2.<init>()     // Catch: java.io.IOException -> La5
                java.lang.String r3 = "size inaccurate: "
                r2.append(r3)     // Catch: java.io.IOException -> La5
                r2.append(r0)     // Catch: java.io.IOException -> La5
                java.lang.String r0 = " != "
                r2.append(r0)     // Catch: java.io.IOException -> La5
                r2.append(r6)     // Catch: java.io.IOException -> La5
                java.lang.String r6 = r2.toString()     // Catch: java.io.IOException -> La5
                r1.<init>(r6)     // Catch: java.io.IOException -> La5
                throw r1     // Catch: java.io.IOException -> La5
            L7c:
                if (r0 != 0) goto L81
                T extends com.google.protobuf.t0 r6 = r5.f49576b     // Catch: java.io.IOException -> La5
                return r6
            L81:
                r0 = 0
            L82:
                if (r0 != 0) goto L88
                com.google.protobuf.l r0 = com.google.protobuf.l.newInstance(r6)
            L88:
                r6 = 2147483647(0x7fffffff, float:NaN)
                r0.setSizeLimit(r6)
                com.google.protobuf.t0 r6 = r5.d(r0)     // Catch: com.google.protobuf.InvalidProtocolBufferException -> L93
                return r6
            L93:
                r6 = move-exception
                io.grpc.Status r0 = io.grpc.Status.f45253t
                java.lang.String r1 = "Invalid protobuf byte sequence"
                io.grpc.Status r0 = r0.q(r1)
                io.grpc.Status r6 = r0.p(r6)
                io.grpc.StatusRuntimeException r6 = r6.d()
                throw r6
            La5:
                r6 = move-exception
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                r0.<init>(r6)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: oj.b.a.b(java.io.InputStream):com.google.protobuf.t0");
        }

        @Override // io.grpc.MethodDescriptor.c
        /* renamed from: e */
        public InputStream a(T t10) {
            return new oj.a(t10, this.f49575a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long a(InputStream inputStream, OutputStream outputStream) {
        o.o(inputStream, "inputStream cannot be null!");
        o.o(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        long j10 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return j10;
            }
            outputStream.write(bArr, 0, read);
            j10 += read;
        }
    }

    public static <T extends t0> MethodDescriptor.c<T> b(T t10) {
        return new a(t10);
    }
}
