package com.microsoft.identity.common.java.commands.parameters;

import com.microsoft.identity.common.java.authscheme.IPoPAuthenticationSchemeParams;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
/* loaded from: classes4.dex */
public class GenerateShrCommandParameters extends CommandParameters {
    private String mHomeAccountId;
    private IPoPAuthenticationSchemeParams mPopParameters;

    /* loaded from: classes4.dex */
    public static abstract class GenerateShrCommandParametersBuilder<C extends GenerateShrCommandParameters, B extends GenerateShrCommandParametersBuilder<C, B>> extends CommandParameters.CommandParametersBuilder<C, B> {
        private String homeAccountId;
        private IPoPAuthenticationSchemeParams popParameters;

        private static void $fillValuesFromInstanceIntoBuilder(GenerateShrCommandParameters generateShrCommandParameters, GenerateShrCommandParametersBuilder<?, ?> generateShrCommandParametersBuilder) {
            generateShrCommandParametersBuilder.homeAccountId(generateShrCommandParameters.mHomeAccountId);
            generateShrCommandParametersBuilder.popParameters(generateShrCommandParameters.mPopParameters);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public /* bridge */ /* synthetic */ CommandParameters.CommandParametersBuilder $fillValuesFrom(CommandParameters commandParameters) {
            return $fillValuesFrom((GenerateShrCommandParametersBuilder<C, B>) ((GenerateShrCommandParameters) commandParameters));
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract C build();

        public B homeAccountId(String str) {
            this.homeAccountId = str;
            return self();
        }

        public B popParameters(IPoPAuthenticationSchemeParams iPoPAuthenticationSchemeParams) {
            this.popParameters = iPoPAuthenticationSchemeParams;
            return self();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public abstract B self();

        @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public String toString() {
            return "GenerateShrCommandParameters.GenerateShrCommandParametersBuilder(super=" + super.toString() + ", homeAccountId=" + this.homeAccountId + ", popParameters=" + this.popParameters + ")";
        }

        protected B $fillValuesFrom(C c10) {
            super.$fillValuesFrom((GenerateShrCommandParametersBuilder<C, B>) c10);
            $fillValuesFromInstanceIntoBuilder((GenerateShrCommandParameters) c10, (GenerateShrCommandParametersBuilder<?, ?>) this);
            return self();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class GenerateShrCommandParametersBuilderImpl extends GenerateShrCommandParametersBuilder<GenerateShrCommandParameters, GenerateShrCommandParametersBuilderImpl> {
        private GenerateShrCommandParametersBuilderImpl() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.commands.parameters.GenerateShrCommandParameters.GenerateShrCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public GenerateShrCommandParametersBuilderImpl self() {
            return this;
        }

        @Override // com.microsoft.identity.common.java.commands.parameters.GenerateShrCommandParameters.GenerateShrCommandParametersBuilder, com.microsoft.identity.common.java.commands.parameters.CommandParameters.CommandParametersBuilder
        public GenerateShrCommandParameters build() {
            return new GenerateShrCommandParameters(this);
        }
    }

    protected GenerateShrCommandParameters(GenerateShrCommandParametersBuilder<?, ?> generateShrCommandParametersBuilder) {
        super(generateShrCommandParametersBuilder);
        this.mHomeAccountId = ((GenerateShrCommandParametersBuilder) generateShrCommandParametersBuilder).homeAccountId;
        this.mPopParameters = ((GenerateShrCommandParametersBuilder) generateShrCommandParametersBuilder).popParameters;
    }

    public static GenerateShrCommandParametersBuilder<?, ?> builder() {
        return new GenerateShrCommandParametersBuilderImpl();
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    protected boolean canEqual(Object obj) {
        return obj instanceof GenerateShrCommandParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenerateShrCommandParameters)) {
            return false;
        }
        GenerateShrCommandParameters generateShrCommandParameters = (GenerateShrCommandParameters) obj;
        if (!generateShrCommandParameters.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        String homeAccountId = getHomeAccountId();
        String homeAccountId2 = generateShrCommandParameters.getHomeAccountId();
        if (homeAccountId != null ? !homeAccountId.equals(homeAccountId2) : homeAccountId2 != null) {
            return false;
        }
        IPoPAuthenticationSchemeParams popParameters = getPopParameters();
        IPoPAuthenticationSchemeParams popParameters2 = generateShrCommandParameters.getPopParameters();
        if (popParameters != null ? popParameters.equals(popParameters2) : popParameters2 == null) {
            return true;
        }
        return false;
    }

    public String getHomeAccountId() {
        return this.mHomeAccountId;
    }

    public IPoPAuthenticationSchemeParams getPopParameters() {
        return this.mPopParameters;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public int hashCode() {
        int hashCode;
        int hashCode2 = super.hashCode();
        String homeAccountId = getHomeAccountId();
        int i10 = hashCode2 * 59;
        int i11 = 43;
        if (homeAccountId == null) {
            hashCode = 43;
        } else {
            hashCode = homeAccountId.hashCode();
        }
        int i12 = i10 + hashCode;
        IPoPAuthenticationSchemeParams popParameters = getPopParameters();
        int i13 = i12 * 59;
        if (popParameters != null) {
            i11 = popParameters.hashCode();
        }
        return i13 + i11;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.CommandParameters
    public GenerateShrCommandParametersBuilder<?, ?> toBuilder() {
        return new GenerateShrCommandParametersBuilderImpl().$fillValuesFrom((GenerateShrCommandParametersBuilderImpl) this);
    }
}
