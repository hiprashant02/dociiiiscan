package com.vungle.ads.internal.util;

import android.os.CountDownTimer;
import xj.e0;
/* compiled from: SuspendableTimer.kt */
/* loaded from: classes5.dex */
public final class t {
    private final double durationSecs;
    private boolean isCanceled;
    private boolean isPaused;
    private double nextDurationSecs;
    private final jk.a<e0> onFinish;
    private final jk.a<e0> onTick;
    private final boolean repeats;
    private long startTimeMillis;
    private CountDownTimer timer;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SuspendableTimer.kt */
    /* loaded from: classes5.dex */
    public static final class a extends kotlin.jvm.internal.s implements jk.a<e0> {
        public static final a INSTANCE = new a();

        a() {
            super(0);
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }
    }

    /* compiled from: SuspendableTimer.kt */
    /* loaded from: classes5.dex */
    public static final class b extends CountDownTimer {
        final /* synthetic */ t this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, t tVar) {
            super(j10, j10);
            this.this$0 = tVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            t tVar = this.this$0;
            tVar.onFinish.invoke();
            if (tVar.repeats && !tVar.isCanceled) {
                tVar.setNextDurationSecs$vungle_ads_release(tVar.durationSecs);
                tVar.start();
                return;
            }
            tVar.cancel();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            this.this$0.onTick.invoke();
        }
    }

    public t(double d10, boolean z10, jk.a<e0> onTick, jk.a<e0> onFinish) {
        kotlin.jvm.internal.r.g(onTick, "onTick");
        kotlin.jvm.internal.r.g(onFinish, "onFinish");
        this.durationSecs = d10;
        this.repeats = z10;
        this.onTick = onTick;
        this.onFinish = onFinish;
        this.nextDurationSecs = d10;
    }

    private final CountDownTimer createCountdown(long j10) {
        return new b(j10, this);
    }

    private final long getDurationMillis() {
        return (long) (this.durationSecs * 1000);
    }

    private final double getElapsedSecs() {
        return getElapsedMillis$vungle_ads_release() / 1000;
    }

    private final long getNextDurationMillis() {
        return (long) (this.nextDurationSecs * 1000);
    }

    public final void cancel() {
        this.isPaused = false;
        this.isCanceled = true;
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.timer = null;
    }

    public final long getElapsedMillis$vungle_ads_release() {
        long currentTimeMillis;
        long j10;
        if (this.isPaused) {
            currentTimeMillis = getDurationMillis();
            j10 = getNextDurationMillis();
        } else {
            currentTimeMillis = System.currentTimeMillis();
            j10 = this.startTimeMillis;
        }
        return currentTimeMillis - j10;
    }

    public final double getNextDurationSecs$vungle_ads_release() {
        return this.nextDurationSecs;
    }

    public final long getStartTimeMillis$vungle_ads_release() {
        return this.startTimeMillis;
    }

    public final CountDownTimer getTimer$vungle_ads_release() {
        return this.timer;
    }

    public final void pause() {
        if (this.timer == null) {
            return;
        }
        this.nextDurationSecs -= getElapsedSecs();
        this.isPaused = true;
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.timer = null;
    }

    public final void reset() {
        cancel();
        start();
    }

    public final void resume() {
        if (!this.isPaused) {
            return;
        }
        this.isPaused = false;
        start();
    }

    public final void setNextDurationSecs$vungle_ads_release(double d10) {
        this.nextDurationSecs = d10;
    }

    public final void setStartTimeMillis$vungle_ads_release(long j10) {
        this.startTimeMillis = j10;
    }

    public final void setTimer$vungle_ads_release(CountDownTimer countDownTimer) {
        this.timer = countDownTimer;
    }

    public final void start() {
        this.startTimeMillis = System.currentTimeMillis();
        CountDownTimer createCountdown = createCountdown(getNextDurationMillis());
        this.timer = createCountdown;
        if (createCountdown != null) {
            createCountdown.start();
        }
    }

    public /* synthetic */ t(double d10, boolean z10, jk.a aVar, jk.a aVar2, int i10, kotlin.jvm.internal.j jVar) {
        this(d10, z10, (i10 & 4) != 0 ? a.INSTANCE : aVar, aVar2);
    }

    public static /* synthetic */ void getElapsedMillis$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getNextDurationSecs$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getStartTimeMillis$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getTimer$vungle_ads_release$annotations() {
    }
}
