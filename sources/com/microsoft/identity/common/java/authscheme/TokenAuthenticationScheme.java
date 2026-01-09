package com.microsoft.identity.common.java.authscheme;

import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class TokenAuthenticationScheme extends AbstractAuthenticationScheme implements ITokenAuthenticationSchemeInternal {
    public static final String SCHEME_DELIMITER = " ";
    private static final long serialVersionUID = 8007073391895830795L;

    /* loaded from: classes4.dex */
    public static abstract class TokenAuthenticationSchemeBuilder<C extends TokenAuthenticationScheme, B extends TokenAuthenticationSchemeBuilder<C, B>> extends AbstractAuthenticationScheme.AbstractAuthenticationSchemeBuilder<C, B> {
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme.AbstractAuthenticationSchemeBuilder
        public /* bridge */ /* synthetic */ AbstractAuthenticationScheme.AbstractAuthenticationSchemeBuilder $fillValuesFrom(AbstractAuthenticationScheme abstractAuthenticationScheme) {
            return $fillValuesFrom((TokenAuthenticationSchemeBuilder<C, B>) ((TokenAuthenticationScheme) abstractAuthenticationScheme));
        }

        @Override // com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme.AbstractAuthenticationSchemeBuilder
        public abstract C build();

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme.AbstractAuthenticationSchemeBuilder
        public abstract B self();

        @Override // com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme.AbstractAuthenticationSchemeBuilder
        public String toString() {
            return "TokenAuthenticationScheme.TokenAuthenticationSchemeBuilder(super=" + super.toString() + ")";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public B $fillValuesFrom(C c10) {
            super.$fillValuesFrom((TokenAuthenticationSchemeBuilder<C, B>) c10);
            $fillValuesFromInstanceIntoBuilder((TokenAuthenticationScheme) c10, (TokenAuthenticationSchemeBuilder<?, ?>) this);
            return self();
        }

        private static void $fillValuesFromInstanceIntoBuilder(TokenAuthenticationScheme tokenAuthenticationScheme, TokenAuthenticationSchemeBuilder<?, ?> tokenAuthenticationSchemeBuilder) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TokenAuthenticationScheme(TokenAuthenticationSchemeBuilder<?, ?> tokenAuthenticationSchemeBuilder) {
        super(tokenAuthenticationSchemeBuilder);
    }

    @Override // com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme
    protected boolean canEqual(Object obj) {
        return obj instanceof TokenAuthenticationScheme;
    }

    @Override // com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof TokenAuthenticationScheme) && ((TokenAuthenticationScheme) obj).canEqual(this) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme
    public int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TokenAuthenticationScheme(@NonNull String str) {
        super(str);
        if (str == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
    }
}
