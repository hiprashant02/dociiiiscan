package zendesk.core;

import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class SessionConfiguration {
    private Identity identity;
    private Locale locale;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class Builder {
        private Identity identity;
        private Locale locale;

        /* renamed from: zendesk.core.SessionConfiguration$Builder$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements Identity {
            AnonymousClass1() {
            }
        }

        public SessionConfiguration build() {
            return new SessionConfiguration(this);
        }

        Builder setIdentity(Identity identity) {
            this.identity = identity;
            return this;
        }

        Builder setLocale(Locale locale) {
            this.locale = locale;
            return this;
        }

        private Builder(SessionConfiguration sessionConfiguration) {
            this.identity = new AnonymousClass1();
            this.locale = Locale.getDefault();
            this.identity = sessionConfiguration.getIdentity();
        }

        Builder() {
            this.identity = new AnonymousClass1();
            this.locale = Locale.getDefault();
        }
    }

    Identity getIdentity() {
        return this.identity;
    }

    Locale getLocale() {
        return this.locale;
    }

    Builder newBuilder() {
        return new Builder();
    }

    private SessionConfiguration(Builder builder) {
        this.identity = builder.identity;
        this.locale = builder.locale;
    }
}
