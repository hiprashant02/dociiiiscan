package io.grpc.okhttp;

import com.google.common.base.o;
import io.grpc.okhttp.internal.framed.ErrorCode;
import java.util.EnumMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
class OkHttpFrameLogger {

    /* renamed from: a  reason: collision with root package name */
    private final Logger f46332a;

    /* renamed from: b  reason: collision with root package name */
    private final Level f46333b;

    /* loaded from: classes5.dex */
    enum Direction {
        INBOUND,
        OUTBOUND
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum SettingParams {
        HEADER_TABLE_SIZE(1),
        ENABLE_PUSH(2),
        MAX_CONCURRENT_STREAMS(4),
        MAX_FRAME_SIZE(5),
        MAX_HEADER_LIST_SIZE(6),
        INITIAL_WINDOW_SIZE(7);
        
        private final int bit;

        SettingParams(int i10) {
            this.bit = i10;
        }

        public int getBit() {
            return this.bit;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OkHttpFrameLogger(Level level, Class<?> cls) {
        this(level, Logger.getLogger(cls.getName()));
    }

    private boolean a() {
        return this.f46332a.isLoggable(this.f46333b);
    }

    private static String l(mj.g gVar) {
        SettingParams[] values;
        EnumMap enumMap = new EnumMap(SettingParams.class);
        for (SettingParams settingParams : SettingParams.values()) {
            if (gVar.d(settingParams.getBit())) {
                enumMap.put((EnumMap) settingParams, (SettingParams) Integer.valueOf(gVar.a(settingParams.getBit())));
            }
        }
        return enumMap.toString();
    }

    private static String m(okio.e eVar) {
        if (eVar.C0() <= 64) {
            return eVar.G0().j();
        }
        return eVar.I0((int) Math.min(eVar.C0(), 64L)).j() + "...";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Direction direction, int i10, okio.e eVar, int i11, boolean z10) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " DATA: streamId=" + i10 + " endStream=" + z10 + " length=" + i11 + " bytes=" + m(eVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Direction direction, int i10, ErrorCode errorCode, okio.h hVar) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " GO_AWAY: lastStreamId=" + i10 + " errorCode=" + errorCode + " length=" + hVar.u() + " bytes=" + m(new okio.e().c1(hVar)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Direction direction, int i10, List<mj.c> list, boolean z10) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " HEADERS: streamId=" + i10 + " headers=" + list + " endStream=" + z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Direction direction, long j10) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " PING: ack=false bytes=" + j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Direction direction, long j10) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " PING: ack=true bytes=" + j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Direction direction, int i10, int i11, List<mj.c> list) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " PUSH_PROMISE: streamId=" + i10 + " promisedStreamId=" + i11 + " headers=" + list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(Direction direction, int i10, ErrorCode errorCode) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " RST_STREAM: streamId=" + i10 + " errorCode=" + errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Direction direction, mj.g gVar) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " SETTINGS: ack=false settings=" + l(gVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Direction direction) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " SETTINGS: ack=true");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Direction direction, int i10, long j10) {
        if (a()) {
            Logger logger = this.f46332a;
            Level level = this.f46333b;
            logger.log(level, direction + " WINDOW_UPDATE: streamId=" + i10 + " windowSizeIncrement=" + j10);
        }
    }

    OkHttpFrameLogger(Level level, Logger logger) {
        this.f46333b = (Level) o.o(level, "level");
        this.f46332a = (Logger) o.o(logger, "logger");
    }
}
