package com.microsoft.identity.common.internal.commands.parameters;

import android.app.Activity;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
/* loaded from: classes4.dex */
public class AndroidActivityInteractiveTokenCommandParameters extends InteractiveTokenCommandParameters {
    private final transient Activity activity;

    /* loaded from: classes4.dex */
    public static abstract class AndroidActivityInteractiveTokenCommandParametersBuilder<C extends AndroidActivityInteractiveTokenCommandParameters, B extends AndroidActivityInteractiveTokenCommandParametersBuilder<C, B>> extends InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder<C, B> {
        private Activity activity;

        private static void $fillValuesFromInstanceIntoBuilder(AndroidActivityInteractiveTokenCommandParameters androidActivityInteractiveTokenCommandParameters, AndroidActivityInteractiveTokenCommandParametersBuilder<?, ?> androidActivityInteractiveTokenCommandParametersBuilder) {
            androidActivityInteractiveTokenCommandParametersBuilder.activity(androidActivityInteractiveTokenCommandParameters.activity);
        }

        protected B $fillValuesFrom(C c10) {
            super.$fillValuesFrom((AndroidActivityInteractiveTokenCommandParametersBuilder<C, B>) c10);
            $fillValuesFromInstanceIntoBuilder((AndroidActivityInteractiveTokenCommandParameters) c10, (AndroidActivityInteractiveTokenCommandParametersBuilder<?, ?>) this);
            return self();
        }

        public B activity(Activity activity) {
            this.activity = activity;
            return self();
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract C build();

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract B self();

        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public String toString() {
            return "AndroidActivityInteractiveTokenCommandParameters.AndroidActivityInteractiveTokenCommandParametersBuilder(super=" + super.toString() + ", activity=" + this.activity + ")";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public /* bridge */ /* synthetic */ CommandParameters.CommandParametersBuilder $fillValuesFrom(CommandParameters commandParameters) {
            return $fillValuesFrom((AndroidActivityInteractiveTokenCommandParametersBuilder<C, B>) ((AndroidActivityInteractiveTokenCommandParameters) commandParameters));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder
        public /* bridge */ /* synthetic */ InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder $fillValuesFrom(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
            return $fillValuesFrom((AndroidActivityInteractiveTokenCommandParametersBuilder<C, B>) ((AndroidActivityInteractiveTokenCommandParameters) interactiveTokenCommandParameters));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder
        public /* bridge */ /* synthetic */ TokenCommandParameters.TokenCommandParametersBuilder $fillValuesFrom(TokenCommandParameters tokenCommandParameters) {
            return $fillValuesFrom((AndroidActivityInteractiveTokenCommandParametersBuilder<C, B>) ((AndroidActivityInteractiveTokenCommandParameters) tokenCommandParameters));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class AndroidActivityInteractiveTokenCommandParametersBuilderImpl extends AndroidActivityInteractiveTokenCommandParametersBuilder<AndroidActivityInteractiveTokenCommandParameters, AndroidActivityInteractiveTokenCommandParametersBuilderImpl> {
        private AndroidActivityInteractiveTokenCommandParametersBuilderImpl() {
        }

        @Override // com.microsoft.identity.common.internal.commands.parameters.AndroidActivityInteractiveTokenCommandParameters.AndroidActivityInteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public AndroidActivityInteractiveTokenCommandParameters build() {
            return new AndroidActivityInteractiveTokenCommandParameters(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.internal.commands.parameters.AndroidActivityInteractiveTokenCommandParameters.AndroidActivityInteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters.TokenCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public AndroidActivityInteractiveTokenCommandParametersBuilderImpl self() {
            return this;
        }
    }

    protected AndroidActivityInteractiveTokenCommandParameters(AndroidActivityInteractiveTokenCommandParametersBuilder<?, ?> androidActivityInteractiveTokenCommandParametersBuilder) {
        super(androidActivityInteractiveTokenCommandParametersBuilder);
        this.activity = ((AndroidActivityInteractiveTokenCommandParametersBuilder) androidActivityInteractiveTokenCommandParametersBuilder).activity;
    }

    public static AndroidActivityInteractiveTokenCommandParametersBuilder<?, ?> builder() {
        return new AndroidActivityInteractiveTokenCommandParametersBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    protected boolean canEqual(Object obj) {
        return obj instanceof AndroidActivityInteractiveTokenCommandParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AndroidActivityInteractiveTokenCommandParameters) && ((AndroidActivityInteractiveTokenCommandParameters) obj).canEqual(this) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    public Activity getActivity() {
        return this.activity;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters, com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public AndroidActivityInteractiveTokenCommandParametersBuilder<?, ?> toBuilder() {
        return new AndroidActivityInteractiveTokenCommandParametersBuilderImpl().$fillValuesFrom((AndroidActivityInteractiveTokenCommandParametersBuilderImpl) this);
    }
}
