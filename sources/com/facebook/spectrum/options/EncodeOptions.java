package com.facebook.spectrum.options;

import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.spectrum.options.Options;
import com.facebook.spectrum.requirements.EncodeRequirement;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class EncodeOptions extends Options {

    /* loaded from: classes2.dex */
    public static class b extends Options.a<b> {
        public EncodeOptions f() {
            return new EncodeOptions(this);
        }

        protected b g(EncodeRequirement encodeRequirement) {
            this.f16068a = (EncodeRequirement) i9.a.b(encodeRequirement);
            return this;
        }

        private b(EncodeRequirement encodeRequirement) {
            g(encodeRequirement);
        }
    }

    public static b b(EncodeRequirement encodeRequirement) {
        return new b(encodeRequirement);
    }

    @Override // com.facebook.spectrum.options.Options
    public String toString() {
        return a("EncodeOptions");
    }

    private EncodeOptions(b bVar) {
        super(bVar);
    }
}
