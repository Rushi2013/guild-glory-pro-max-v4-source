package androidx.core.os;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EnvironmentCompat {
    @java.lang.Deprecated
    public static final java.lang.String MEDIA_UNKNOWN = "unknown";

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api21Impl {
        private Api21Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static java.lang.String getExternalStorageState(java.io.File r0) {
                java.lang.String r0 = android.os.Environment.getExternalStorageState(r0)
                return r0
        }
    }

    private EnvironmentCompat() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String getStorageState(java.io.File r0) {
            java.lang.String r0 = androidx.core.os.EnvironmentCompat.Api21Impl.getExternalStorageState(r0)
            return r0
    }
}
