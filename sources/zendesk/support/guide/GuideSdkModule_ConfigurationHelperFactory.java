package zendesk.support.guide;

import dagger.internal.b;
import dagger.internal.d;
/* loaded from: classes5.dex */
public final class GuideSdkModule_ConfigurationHelperFactory implements b<kp.b> {
    private final GuideSdkModule module;

    public GuideSdkModule_ConfigurationHelperFactory(GuideSdkModule guideSdkModule) {
        this.module = guideSdkModule;
    }

    public static kp.b configurationHelper(GuideSdkModule guideSdkModule) {
        return (kp.b) d.e(guideSdkModule.configurationHelper());
    }

    public static GuideSdkModule_ConfigurationHelperFactory create(GuideSdkModule guideSdkModule) {
        return new GuideSdkModule_ConfigurationHelperFactory(guideSdkModule);
    }

    @Override // vj.a
    public kp.b get() {
        return configurationHelper(this.module);
    }
}
