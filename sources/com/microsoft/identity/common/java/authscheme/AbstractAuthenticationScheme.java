package com.microsoft.identity.common.java.authscheme;

import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public abstract class AbstractAuthenticationScheme implements INameable {
    private static final long serialVersionUID = -2437270903389813253L;
    @c("name")
    private final String mName;

    /* loaded from: classes4.dex */
    public static abstract class AbstractAuthenticationSchemeBuilder<C extends AbstractAuthenticationScheme, B extends AbstractAuthenticationSchemeBuilder<C, B>> {
        private String name;

        private static void $fillValuesFromInstanceIntoBuilder(AbstractAuthenticationScheme abstractAuthenticationScheme, AbstractAuthenticationSchemeBuilder<?, ?> abstractAuthenticationSchemeBuilder) {
            abstractAuthenticationSchemeBuilder.name(abstractAuthenticationScheme.mName);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public B $fillValuesFrom(C c10) {
            $fillValuesFromInstanceIntoBuilder(c10, this);
            return self();
        }

        public abstract C build();

        public B name(String str) {
            this.name = str;
            return self();
        }

        protected abstract B self();

        public String toString() {
            return "AbstractAuthenticationScheme.AbstractAuthenticationSchemeBuilder(name=" + this.name + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static class SerializedNames {
        public static final String NAME = "name";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractAuthenticationScheme(AbstractAuthenticationSchemeBuilder<?, ?> abstractAuthenticationSchemeBuilder) {
        this.mName = ((AbstractAuthenticationSchemeBuilder) abstractAuthenticationSchemeBuilder).name;
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof AbstractAuthenticationScheme;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractAuthenticationScheme)) {
            return false;
        }
        AbstractAuthenticationScheme abstractAuthenticationScheme = (AbstractAuthenticationScheme) obj;
        if (!abstractAuthenticationScheme.canEqual(this)) {
            return false;
        }
        String name = getName();
        String name2 = abstractAuthenticationScheme.getName();
        if (name != null ? name.equals(name2) : name2 == null) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.authscheme.INameable
    public String getName() {
        return this.mName;
    }

    public int hashCode() {
        int hashCode;
        String name = getName();
        if (name == null) {
            hashCode = 43;
        } else {
            hashCode = name.hashCode();
        }
        return 59 + hashCode;
    }

    public String toString() {
        return "AbstractAuthenticationScheme{mName='" + this.mName + "'}";
    }

    public AbstractAuthenticationScheme(@NonNull String str) {
        if (str != null) {
            this.mName = str;
            return;
        }
        throw new NullPointerException("name is marked non-null but is null");
    }
}
