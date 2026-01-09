package io.opentelemetry.api.metrics;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.internal.ValidationUtil;
import io.opentelemetry.context.Context;
import java.util.function.Consumer;
/* loaded from: classes5.dex */
class DefaultMeter implements Meter {
    private static final Meter INSTANCE = new DefaultMeter();
    private static final LongCounterBuilder NOOP_LONG_COUNTER_BUILDER = new NoopLongCounterBuilder(null);
    private static final LongUpDownCounterBuilder NOOP_LONG_UP_DOWN_COUNTER_BUILDER = new NoopLongUpDownCounterBuilder(null);
    private static final DoubleHistogramBuilder NOOP_DOUBLE_HISTOGRAM_BUILDER = new NoopDoubleHistogramBuilder(null);
    private static final DoubleGaugeBuilder NOOP_DOUBLE_GAUGE_BUILDER = new NoopDoubleGaugeBuilder(null);
    private static final BatchCallback NOOP_BATCH_CALLBACK = new AnonymousClass1();
    private static final ObservableDoubleMeasurement NOOP_OBSERVABLE_DOUBLE_MEASUREMENT = new NoopObservableDoubleMeasurement(null);
    private static final ObservableLongMeasurement NOOP_OBSERVABLE_LONG_MEASUREMENT = new NoopObservableLongMeasurement(null);

    /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements BatchCallback {
        AnonymousClass1() {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopDoubleCounter implements DoubleCounter {
        private NoopDoubleCounter() {
        }

        /* synthetic */ NoopDoubleCounter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounter
        public void add(double d10) {
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounter
        public void add(double d10, Attributes attributes) {
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounter
        public void add(double d10, Attributes attributes, Context context) {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopDoubleHistogram implements DoubleHistogram {
        private NoopDoubleHistogram() {
        }

        /* synthetic */ NoopDoubleHistogram(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.DoubleHistogram
        public void record(double d10) {
        }

        @Override // io.opentelemetry.api.metrics.DoubleHistogram
        public void record(double d10, Attributes attributes) {
        }

        @Override // io.opentelemetry.api.metrics.DoubleHistogram
        public void record(double d10, Attributes attributes, Context context) {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopDoubleUpDownCounter implements DoubleUpDownCounter {
        private NoopDoubleUpDownCounter() {
        }

        /* synthetic */ NoopDoubleUpDownCounter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounter
        public void add(double d10) {
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounter
        public void add(double d10, Attributes attributes) {
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounter
        public void add(double d10, Attributes attributes, Context context) {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopLongCounter implements LongCounter {
        private NoopLongCounter() {
        }

        /* synthetic */ NoopLongCounter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.LongCounter
        public void add(long j10) {
        }

        @Override // io.opentelemetry.api.metrics.LongCounter
        public void add(long j10, Attributes attributes) {
        }

        @Override // io.opentelemetry.api.metrics.LongCounter
        public void add(long j10, Attributes attributes, Context context) {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopLongHistogram implements LongHistogram {
        private NoopLongHistogram() {
        }

        /* synthetic */ NoopLongHistogram(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.LongHistogram
        public void record(long j10) {
        }

        @Override // io.opentelemetry.api.metrics.LongHistogram
        public void record(long j10, Attributes attributes) {
        }

        @Override // io.opentelemetry.api.metrics.LongHistogram
        public void record(long j10, Attributes attributes, Context context) {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopLongUpDownCounter implements LongUpDownCounter {
        private NoopLongUpDownCounter() {
        }

        /* synthetic */ NoopLongUpDownCounter(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounter
        public void add(long j10) {
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounter
        public void add(long j10, Attributes attributes) {
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounter
        public void add(long j10, Attributes attributes, Context context) {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopObservableDoubleMeasurement implements ObservableDoubleMeasurement {
        private NoopObservableDoubleMeasurement() {
        }

        /* synthetic */ NoopObservableDoubleMeasurement(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.ObservableDoubleMeasurement
        public void record(double d10) {
        }

        @Override // io.opentelemetry.api.metrics.ObservableDoubleMeasurement
        public void record(double d10, Attributes attributes) {
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopObservableLongMeasurement implements ObservableLongMeasurement {
        private NoopObservableLongMeasurement() {
        }

        /* synthetic */ NoopObservableLongMeasurement(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.ObservableLongMeasurement
        public void record(long j10) {
        }

        @Override // io.opentelemetry.api.metrics.ObservableLongMeasurement
        public void record(long j10, Attributes attributes) {
        }
    }

    private DefaultMeter() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Meter getInstance() {
        return INSTANCE;
    }

    @Override // io.opentelemetry.api.metrics.Meter
    public BatchCallback batchCallback(Runnable runnable, ObservableMeasurement observableMeasurement, ObservableMeasurement... observableMeasurementArr) {
        return NOOP_BATCH_CALLBACK;
    }

    @Override // io.opentelemetry.api.metrics.Meter
    public LongCounterBuilder counterBuilder(String str) {
        ValidationUtil.checkValidInstrumentName(str);
        return NOOP_LONG_COUNTER_BUILDER;
    }

    @Override // io.opentelemetry.api.metrics.Meter
    public DoubleGaugeBuilder gaugeBuilder(String str) {
        ValidationUtil.checkValidInstrumentName(str);
        return NOOP_DOUBLE_GAUGE_BUILDER;
    }

    @Override // io.opentelemetry.api.metrics.Meter
    public DoubleHistogramBuilder histogramBuilder(String str) {
        ValidationUtil.checkValidInstrumentName(str);
        return NOOP_DOUBLE_HISTOGRAM_BUILDER;
    }

    @Override // io.opentelemetry.api.metrics.Meter
    public LongUpDownCounterBuilder upDownCounterBuilder(String str) {
        ValidationUtil.checkValidInstrumentName(str);
        return NOOP_LONG_UP_DOWN_COUNTER_BUILDER;
    }

    /* loaded from: classes5.dex */
    private static class NoopDoubleCounterBuilder implements DoubleCounterBuilder {
        private static final DoubleCounter NOOP_COUNTER = new NoopDoubleCounter(null);
        private static final ObservableDoubleCounter NOOP_OBSERVABLE_COUNTER = new AnonymousClass1();

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopDoubleCounterBuilder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements ObservableDoubleCounter {
            AnonymousClass1() {
            }
        }

        private NoopDoubleCounterBuilder() {
        }

        /* synthetic */ NoopDoubleCounterBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounterBuilder
        public DoubleCounter build() {
            return NOOP_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounterBuilder
        public ObservableDoubleMeasurement buildObserver() {
            return DefaultMeter.NOOP_OBSERVABLE_DOUBLE_MEASUREMENT;
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounterBuilder
        public ObservableDoubleCounter buildWithCallback(Consumer<ObservableDoubleMeasurement> consumer) {
            return NOOP_OBSERVABLE_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounterBuilder
        public DoubleCounterBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.DoubleCounterBuilder
        public DoubleCounterBuilder setDescription(String str) {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopDoubleGaugeBuilder implements DoubleGaugeBuilder {
        private static final ObservableDoubleGauge NOOP = new AnonymousClass1();
        private static final LongGaugeBuilder NOOP_LONG_GAUGE_BUILDER = new NoopLongGaugeBuilder(null);

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopDoubleGaugeBuilder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements ObservableDoubleGauge {
            AnonymousClass1() {
            }
        }

        private NoopDoubleGaugeBuilder() {
        }

        /* synthetic */ NoopDoubleGaugeBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.DoubleGaugeBuilder
        public ObservableDoubleMeasurement buildObserver() {
            return DefaultMeter.NOOP_OBSERVABLE_DOUBLE_MEASUREMENT;
        }

        @Override // io.opentelemetry.api.metrics.DoubleGaugeBuilder
        public ObservableDoubleGauge buildWithCallback(Consumer<ObservableDoubleMeasurement> consumer) {
            return NOOP;
        }

        @Override // io.opentelemetry.api.metrics.DoubleGaugeBuilder
        public LongGaugeBuilder ofLongs() {
            return NOOP_LONG_GAUGE_BUILDER;
        }

        @Override // io.opentelemetry.api.metrics.DoubleGaugeBuilder
        public DoubleGaugeBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.DoubleGaugeBuilder
        public DoubleGaugeBuilder setDescription(String str) {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopDoubleHistogramBuilder implements DoubleHistogramBuilder {
        private static final DoubleHistogram NOOP = new NoopDoubleHistogram(null);
        private static final LongHistogramBuilder NOOP_LONG_HISTOGRAM_BUILDER = new NoopLongHistogramBuilder(null);

        private NoopDoubleHistogramBuilder() {
        }

        /* synthetic */ NoopDoubleHistogramBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.DoubleHistogramBuilder
        public DoubleHistogram build() {
            return NOOP;
        }

        @Override // io.opentelemetry.api.metrics.DoubleHistogramBuilder
        public LongHistogramBuilder ofLongs() {
            return NOOP_LONG_HISTOGRAM_BUILDER;
        }

        @Override // io.opentelemetry.api.metrics.DoubleHistogramBuilder
        public DoubleHistogramBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.DoubleHistogramBuilder
        public DoubleHistogramBuilder setDescription(String str) {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopDoubleUpDownCounterBuilder implements DoubleUpDownCounterBuilder {
        private static final DoubleUpDownCounter NOOP_UP_DOWN_COUNTER = new AnonymousClass1();
        private static final ObservableDoubleUpDownCounter NOOP_OBSERVABLE_UP_DOWN_COUNTER = new AnonymousClass2();

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopDoubleUpDownCounterBuilder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 extends NoopDoubleUpDownCounter {
            AnonymousClass1() {
                super(null);
            }
        }

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopDoubleUpDownCounterBuilder$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass2 implements ObservableDoubleUpDownCounter {
            AnonymousClass2() {
            }
        }

        private NoopDoubleUpDownCounterBuilder() {
        }

        /* synthetic */ NoopDoubleUpDownCounterBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounterBuilder
        public DoubleUpDownCounter build() {
            return NOOP_UP_DOWN_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounterBuilder
        public ObservableDoubleMeasurement buildObserver() {
            return DefaultMeter.NOOP_OBSERVABLE_DOUBLE_MEASUREMENT;
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounterBuilder
        public ObservableDoubleUpDownCounter buildWithCallback(Consumer<ObservableDoubleMeasurement> consumer) {
            return NOOP_OBSERVABLE_UP_DOWN_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounterBuilder
        public DoubleUpDownCounterBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.DoubleUpDownCounterBuilder
        public DoubleUpDownCounterBuilder setDescription(String str) {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopLongCounterBuilder implements LongCounterBuilder {
        private static final LongCounter NOOP_COUNTER = new NoopLongCounter(null);
        private static final ObservableLongCounter NOOP_OBSERVABLE_COUNTER = new AnonymousClass1();
        private static final DoubleCounterBuilder NOOP_DOUBLE_COUNTER_BUILDER = new NoopDoubleCounterBuilder(null);

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopLongCounterBuilder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements ObservableLongCounter {
            AnonymousClass1() {
            }
        }

        private NoopLongCounterBuilder() {
        }

        /* synthetic */ NoopLongCounterBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.LongCounterBuilder
        public LongCounter build() {
            return NOOP_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.LongCounterBuilder
        public ObservableLongMeasurement buildObserver() {
            return DefaultMeter.NOOP_OBSERVABLE_LONG_MEASUREMENT;
        }

        @Override // io.opentelemetry.api.metrics.LongCounterBuilder
        public ObservableLongCounter buildWithCallback(Consumer<ObservableLongMeasurement> consumer) {
            return NOOP_OBSERVABLE_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.LongCounterBuilder
        public DoubleCounterBuilder ofDoubles() {
            return NOOP_DOUBLE_COUNTER_BUILDER;
        }

        @Override // io.opentelemetry.api.metrics.LongCounterBuilder
        public LongCounterBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.LongCounterBuilder
        public LongCounterBuilder setDescription(String str) {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopLongGaugeBuilder implements LongGaugeBuilder {
        private static final ObservableLongGauge NOOP = new AnonymousClass1();

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopLongGaugeBuilder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements ObservableLongGauge {
            AnonymousClass1() {
            }
        }

        private NoopLongGaugeBuilder() {
        }

        /* synthetic */ NoopLongGaugeBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.LongGaugeBuilder
        public ObservableLongMeasurement buildObserver() {
            return DefaultMeter.NOOP_OBSERVABLE_LONG_MEASUREMENT;
        }

        @Override // io.opentelemetry.api.metrics.LongGaugeBuilder
        public ObservableLongGauge buildWithCallback(Consumer<ObservableLongMeasurement> consumer) {
            return NOOP;
        }

        @Override // io.opentelemetry.api.metrics.LongGaugeBuilder
        public LongGaugeBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.LongGaugeBuilder
        public LongGaugeBuilder setDescription(String str) {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopLongHistogramBuilder implements LongHistogramBuilder {
        private static final LongHistogram NOOP = new NoopLongHistogram(null);

        private NoopLongHistogramBuilder() {
        }

        /* synthetic */ NoopLongHistogramBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.LongHistogramBuilder
        public LongHistogram build() {
            return NOOP;
        }

        @Override // io.opentelemetry.api.metrics.LongHistogramBuilder
        public LongHistogramBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.LongHistogramBuilder
        public LongHistogramBuilder setDescription(String str) {
            return this;
        }
    }

    /* loaded from: classes5.dex */
    private static class NoopLongUpDownCounterBuilder implements LongUpDownCounterBuilder {
        private static final LongUpDownCounter NOOP_UP_DOWN_COUNTER = new AnonymousClass1();
        private static final ObservableLongUpDownCounter NOOP_OBSERVABLE_UP_DOWN_COUNTER = new AnonymousClass2();
        private static final DoubleUpDownCounterBuilder NOOP_DOUBLE_UP_DOWN_COUNTER_BUILDER = new NoopDoubleUpDownCounterBuilder(null);

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopLongUpDownCounterBuilder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 extends NoopLongUpDownCounter {
            AnonymousClass1() {
                super(null);
            }
        }

        /* renamed from: io.opentelemetry.api.metrics.DefaultMeter$NoopLongUpDownCounterBuilder$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass2 implements ObservableLongUpDownCounter {
            AnonymousClass2() {
            }
        }

        private NoopLongUpDownCounterBuilder() {
        }

        /* synthetic */ NoopLongUpDownCounterBuilder(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounterBuilder
        public LongUpDownCounter build() {
            return NOOP_UP_DOWN_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounterBuilder
        public ObservableLongMeasurement buildObserver() {
            return DefaultMeter.NOOP_OBSERVABLE_LONG_MEASUREMENT;
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounterBuilder
        public ObservableLongUpDownCounter buildWithCallback(Consumer<ObservableLongMeasurement> consumer) {
            return NOOP_OBSERVABLE_UP_DOWN_COUNTER;
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounterBuilder
        public DoubleUpDownCounterBuilder ofDoubles() {
            return NOOP_DOUBLE_UP_DOWN_COUNTER_BUILDER;
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounterBuilder
        public LongUpDownCounterBuilder setUnit(String str) {
            ValidationUtil.checkValidInstrumentUnit(str);
            return this;
        }

        @Override // io.opentelemetry.api.metrics.LongUpDownCounterBuilder
        public LongUpDownCounterBuilder setDescription(String str) {
            return this;
        }
    }
}
