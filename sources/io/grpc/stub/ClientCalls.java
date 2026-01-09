package io.grpc.stub;

import com.google.common.base.t;
import io.grpc.c;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
public final class ClientCalls {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f46557a = Logger.getLogger(ClientCalls.class.getName());

    /* renamed from: b  reason: collision with root package name */
    static boolean f46558b;

    /* renamed from: c  reason: collision with root package name */
    static final c.a<StubType> f46559c;

    /* loaded from: classes5.dex */
    enum StubType {
        BLOCKING,
        FUTURE,
        ASYNC
    }

    static {
        boolean z10;
        if (!t.a(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))) {
            z10 = true;
        } else {
            z10 = false;
        }
        f46558b = z10;
        f46559c = c.a.b("internal-stub-type");
    }

    private ClientCalls() {
    }
}
