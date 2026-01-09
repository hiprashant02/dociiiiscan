package zendesk.core;

import aj.f;
/* loaded from: classes5.dex */
public interface PushRegistrationProvider {
    boolean isRegisteredForPush();

    void registerWithDeviceIdentifier(String str, f<String> fVar);

    void registerWithUAChannelId(String str, f<String> fVar);

    void unregisterDevice(f<Void> fVar);
}
