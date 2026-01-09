package io.opentelemetry.api.baggage.propagation;

import com.ironsource.b9;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import io.opentelemetry.api.baggage.Baggage;
import io.opentelemetry.api.baggage.BaggageBuilder;
import io.opentelemetry.api.baggage.BaggageEntry;
import io.opentelemetry.api.internal.StringUtils;
import io.opentelemetry.context.Context;
import io.opentelemetry.context.propagation.TextMapGetter;
import io.opentelemetry.context.propagation.TextMapPropagator;
import io.opentelemetry.context.propagation.TextMapSetter;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* loaded from: classes5.dex */
public final class W3CBaggagePropagator implements TextMapPropagator {
    private static final String FIELD = "baggage";
    private static final List<String> FIELDS = Collections.singletonList(FIELD);
    private static final W3CBaggagePropagator INSTANCE = new W3CBaggagePropagator();
    private static final PercentEscaper URL_ESCAPER = PercentEscaper.create();

    private W3CBaggagePropagator() {
    }

    private static boolean baggageIsInvalid(String str, BaggageEntry baggageEntry) {
        if (isValidBaggageKey(str) && isValidBaggageValue(baggageEntry.getValue())) {
            return false;
        }
        return true;
    }

    private static String baggageToString(Baggage baggage) {
        StringBuilder sb2 = new StringBuilder();
        baggage.forEach(new a(sb2));
        if (sb2.length() == 0) {
            return "";
        }
        sb2.setLength(sb2.length() - 1);
        return sb2.toString();
    }

    private static String encodeValue(String str) {
        return URL_ESCAPER.escape(str);
    }

    private static void extractEntries(String str, BaggageBuilder baggageBuilder) {
        new Parser(str).parseInto(baggageBuilder);
    }

    public static W3CBaggagePropagator getInstance() {
        return INSTANCE;
    }

    private static boolean isValidBaggageKey(String str) {
        if (str != null && !str.isEmpty() && StringUtils.isPrintableString(str)) {
            return true;
        }
        return false;
    }

    private static boolean isValidBaggageValue(String str) {
        if (str != null) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void lambda$baggageToString$0(StringBuilder sb2, String str, BaggageEntry baggageEntry) {
        if (baggageIsInvalid(str, baggageEntry)) {
            return;
        }
        sb2.append(str);
        sb2.append(b9.i.f23662b);
        sb2.append(encodeValue(baggageEntry.getValue()));
        String value = baggageEntry.getMetadata().getValue();
        if (value != null && !value.isEmpty()) {
            sb2.append(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER);
            sb2.append(encodeValue(value));
        }
        sb2.append(SchemaConstants.SEPARATOR_COMMA);
    }

    @Override // io.opentelemetry.context.propagation.TextMapPropagator
    public <C> Context extract(Context context, C c10, TextMapGetter<C> textMapGetter) {
        if (context == null) {
            return Context.root();
        }
        if (textMapGetter == null) {
            return context;
        }
        String str = textMapGetter.get(c10, FIELD);
        if (str == null) {
            return context;
        }
        if (str.isEmpty()) {
            return context;
        }
        BaggageBuilder builder = Baggage.builder();
        try {
            extractEntries(str, builder);
            return context.with(builder.build());
        } catch (RuntimeException unused) {
            return context;
        }
    }

    @Override // io.opentelemetry.context.propagation.TextMapPropagator
    public Collection<String> fields() {
        return FIELDS;
    }

    @Override // io.opentelemetry.context.propagation.TextMapPropagator
    public <C> void inject(Context context, C c10, TextMapSetter<C> textMapSetter) {
        if (context != null && textMapSetter != null) {
            Baggage fromContext = Baggage.fromContext(context);
            if (fromContext.isEmpty()) {
                return;
            }
            String baggageToString = baggageToString(fromContext);
            if (!baggageToString.isEmpty()) {
                textMapSetter.set(c10, FIELD, baggageToString);
            }
        }
    }
}
