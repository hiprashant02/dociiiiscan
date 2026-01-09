package io.grpc.internal;

import io.grpc.ChannelLogger;
import io.grpc.InternalChannelz$ChannelTrace$Event;
import java.text.MessageFormat;
import java.util.logging.Level;
/* compiled from: ChannelLoggerImpl.java */
/* loaded from: classes5.dex */
final class n extends ChannelLogger {

    /* renamed from: a  reason: collision with root package name */
    private final o f45838a;

    /* renamed from: b  reason: collision with root package name */
    private final e2 f45839b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ChannelLoggerImpl.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45840a;

        static {
            int[] iArr = new int[ChannelLogger.ChannelLogLevel.values().length];
            f45840a = iArr;
            try {
                iArr[ChannelLogger.ChannelLogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45840a[ChannelLogger.ChannelLogLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45840a[ChannelLogger.ChannelLogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(o oVar, e2 e2Var) {
        this.f45838a = (o) com.google.common.base.o.o(oVar, "tracer");
        this.f45839b = (e2) com.google.common.base.o.o(e2Var, "time");
    }

    private boolean c(ChannelLogger.ChannelLogLevel channelLogLevel) {
        if (channelLogLevel != ChannelLogger.ChannelLogLevel.DEBUG && this.f45838a.c()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(io.grpc.d0 d0Var, ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
        Level f10 = f(channelLogLevel);
        if (o.f45847f.isLoggable(f10)) {
            o.d(d0Var, f10, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(io.grpc.d0 d0Var, ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
        Level f10 = f(channelLogLevel);
        if (o.f45847f.isLoggable(f10)) {
            o.d(d0Var, f10, MessageFormat.format(str, objArr));
        }
    }

    private static Level f(ChannelLogger.ChannelLogLevel channelLogLevel) {
        int i10 = a.f45840a[channelLogLevel.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return Level.FINEST;
            }
            return Level.FINER;
        }
        return Level.FINE;
    }

    private static InternalChannelz$ChannelTrace$Event.Severity g(ChannelLogger.ChannelLogLevel channelLogLevel) {
        int i10 = a.f45840a[channelLogLevel.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return InternalChannelz$ChannelTrace$Event.Severity.CT_INFO;
            }
            return InternalChannelz$ChannelTrace$Event.Severity.CT_WARNING;
        }
        return InternalChannelz$ChannelTrace$Event.Severity.CT_ERROR;
    }

    private void h(ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
        if (channelLogLevel == ChannelLogger.ChannelLogLevel.DEBUG) {
            return;
        }
        this.f45838a.f(new InternalChannelz$ChannelTrace$Event.a().b(str).c(g(channelLogLevel)).e(this.f45839b.a()).a());
    }

    @Override // io.grpc.ChannelLogger
    public void a(ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
        d(this.f45838a.b(), channelLogLevel, str);
        if (c(channelLogLevel)) {
            h(channelLogLevel, str);
        }
    }

    @Override // io.grpc.ChannelLogger
    public void b(ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
        String format;
        Level f10 = f(channelLogLevel);
        if (!c(channelLogLevel) && !o.f45847f.isLoggable(f10)) {
            format = null;
        } else {
            format = MessageFormat.format(str, objArr);
        }
        a(channelLogLevel, format);
    }
}
