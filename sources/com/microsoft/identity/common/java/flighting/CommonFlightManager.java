package com.microsoft.identity.common.java.flighting;

import lombok.NonNull;
/* loaded from: classes4.dex */
public class CommonFlightManager {
    private static IFlightsProvider mFlightProvider;

    public static boolean isFlightEnabled(@NonNull IFlightConfig iFlightConfig) {
        if (iFlightConfig != null) {
            IFlightsProvider iFlightsProvider = mFlightProvider;
            if (iFlightsProvider == null) {
                return ((Boolean) iFlightConfig.getDefaultValue()).booleanValue();
            }
            return iFlightsProvider.isFlightEnabled(iFlightConfig);
        }
        throw new NullPointerException("flightConfig is marked non-null but is null");
    }

    public static void setFlightProvider(@NonNull IFlightsProvider iFlightsProvider) {
        if (iFlightsProvider != null) {
            mFlightProvider = iFlightsProvider;
            return;
        }
        throw new NullPointerException("flightProvider is marked non-null but is null");
    }
}
