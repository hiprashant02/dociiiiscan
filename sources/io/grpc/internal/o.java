package io.grpc.internal;

import com.box.androidsdk.content.models.BoxItem;
import com.ironsource.b9;
import io.grpc.ChannelLogger;
import io.grpc.InternalChannelz$ChannelTrace$Event;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ChannelTracer.java */
/* loaded from: classes5.dex */
public final class o {

    /* renamed from: f  reason: collision with root package name */
    static final Logger f45847f = Logger.getLogger(ChannelLogger.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final Object f45848a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final io.grpc.d0 f45849b;

    /* renamed from: c  reason: collision with root package name */
    private final Collection<InternalChannelz$ChannelTrace$Event> f45850c;

    /* renamed from: d  reason: collision with root package name */
    private final long f45851d;

    /* renamed from: e  reason: collision with root package name */
    private int f45852e;

    /* compiled from: ChannelTracer.java */
    /* loaded from: classes5.dex */
    class a extends ArrayDeque<InternalChannelz$ChannelTrace$Event> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f45853a;

        a(int i10) {
            this.f45853a = i10;
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
        /* renamed from: a */
        public boolean add(InternalChannelz$ChannelTrace$Event internalChannelz$ChannelTrace$Event) {
            if (size() == this.f45853a) {
                removeFirst();
            }
            o.a(o.this);
            return super.add(internalChannelz$ChannelTrace$Event);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChannelTracer.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45855a;

        static {
            int[] iArr = new int[InternalChannelz$ChannelTrace$Event.Severity.values().length];
            f45855a = iArr;
            try {
                iArr[InternalChannelz$ChannelTrace$Event.Severity.CT_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45855a[InternalChannelz$ChannelTrace$Event.Severity.CT_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(io.grpc.d0 d0Var, int i10, long j10, String str) {
        com.google.common.base.o.o(str, BoxItem.FIELD_DESCRIPTION);
        this.f45849b = (io.grpc.d0) com.google.common.base.o.o(d0Var, "logId");
        if (i10 > 0) {
            this.f45850c = new a(i10);
        } else {
            this.f45850c = null;
        }
        this.f45851d = j10;
        InternalChannelz$ChannelTrace$Event.a aVar = new InternalChannelz$ChannelTrace$Event.a();
        e(aVar.b(str + " created").c(InternalChannelz$ChannelTrace$Event.Severity.CT_INFO).e(j10).a());
    }

    static /* synthetic */ int a(o oVar) {
        int i10 = oVar.f45852e;
        oVar.f45852e = i10 + 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(io.grpc.d0 d0Var, Level level, String str) {
        Logger logger = f45847f;
        if (logger.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, b9.i.f23666d + d0Var + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public io.grpc.d0 b() {
        return this.f45849b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        boolean z10;
        synchronized (this.f45848a) {
            if (this.f45850c != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(InternalChannelz$ChannelTrace$Event internalChannelz$ChannelTrace$Event) {
        Level level;
        int i10 = b.f45855a[internalChannelz$ChannelTrace$Event.f45205b.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                level = Level.FINEST;
            } else {
                level = Level.FINER;
            }
        } else {
            level = Level.FINE;
        }
        f(internalChannelz$ChannelTrace$Event);
        d(this.f45849b, level, internalChannelz$ChannelTrace$Event.f45204a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(InternalChannelz$ChannelTrace$Event internalChannelz$ChannelTrace$Event) {
        synchronized (this.f45848a) {
            Collection<InternalChannelz$ChannelTrace$Event> collection = this.f45850c;
            if (collection != null) {
                collection.add(internalChannelz$ChannelTrace$Event);
            }
        }
    }
}
