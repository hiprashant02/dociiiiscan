package com.microsoft.identity.common.java.configuration;

import com.microsoft.identity.common.java.logging.Logger;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class LibraryConfiguration {
    private static final String TAG = "LibraryConfiguration";
    private static LibraryConfiguration sInstance;
    private boolean authorizationInCurrentTask;
    private boolean refreshInEnabled;

    /* loaded from: classes4.dex */
    public static class LibraryConfigurationBuilder {
        private boolean authorizationInCurrentTask;
        private boolean refreshInEnabled;

        LibraryConfigurationBuilder() {
        }

        public LibraryConfigurationBuilder authorizationInCurrentTask(boolean z10) {
            this.authorizationInCurrentTask = z10;
            return this;
        }

        public LibraryConfiguration build() {
            return new LibraryConfiguration(this.authorizationInCurrentTask, this.refreshInEnabled);
        }

        public LibraryConfigurationBuilder refreshInEnabled(boolean z10) {
            this.refreshInEnabled = z10;
            return this;
        }

        public String toString() {
            return "LibraryConfiguration.LibraryConfigurationBuilder(authorizationInCurrentTask=" + this.authorizationInCurrentTask + ", refreshInEnabled=" + this.refreshInEnabled + ")";
        }
    }

    LibraryConfiguration(boolean z10, boolean z11) {
        this.authorizationInCurrentTask = z10;
        this.refreshInEnabled = z11;
    }

    public static LibraryConfigurationBuilder builder() {
        return new LibraryConfigurationBuilder();
    }

    private static synchronized LibraryConfiguration createDefaultInstance() {
        LibraryConfiguration build;
        synchronized (LibraryConfiguration.class) {
            build = builder().authorizationInCurrentTask(false).refreshInEnabled(false).build();
        }
        return build;
    }

    public static synchronized LibraryConfiguration getInstance() {
        LibraryConfiguration libraryConfiguration;
        synchronized (LibraryConfiguration.class) {
            if (sInstance == null) {
                sInstance = createDefaultInstance();
            }
            libraryConfiguration = sInstance;
        }
        return libraryConfiguration;
    }

    public static synchronized void intializeLibraryConfiguration(@NonNull LibraryConfiguration libraryConfiguration) {
        synchronized (LibraryConfiguration.class) {
            if (libraryConfiguration != null) {
                if (sInstance == null) {
                    sInstance = libraryConfiguration;
                } else {
                    Logger.warn(TAG, "MsalConfiguration was already initialized");
                }
            } else {
                throw new NullPointerException("config is marked non-null but is null");
            }
        }
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof LibraryConfiguration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LibraryConfiguration)) {
            return false;
        }
        LibraryConfiguration libraryConfiguration = (LibraryConfiguration) obj;
        if (libraryConfiguration.canEqual(this) && isAuthorizationInCurrentTask() == libraryConfiguration.isAuthorizationInCurrentTask() && isRefreshInEnabled() == libraryConfiguration.isRefreshInEnabled()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int i11 = 79;
        if (isAuthorizationInCurrentTask()) {
            i10 = 79;
        } else {
            i10 = 97;
        }
        int i12 = (i10 + 59) * 59;
        if (!isRefreshInEnabled()) {
            i11 = 97;
        }
        return i12 + i11;
    }

    public boolean isAuthorizationInCurrentTask() {
        return this.authorizationInCurrentTask;
    }

    public boolean isRefreshInEnabled() {
        return this.refreshInEnabled;
    }
}
