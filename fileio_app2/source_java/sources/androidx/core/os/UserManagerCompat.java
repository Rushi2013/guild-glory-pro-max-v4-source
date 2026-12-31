package androidx.core.os;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class UserManagerCompat {

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static class Api24Impl {
        private Api24Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        static boolean isUserUnlocked(android.content.Context r1) {
                java.lang.Class<android.os.UserManager> r0 = android.os.UserManager.class
                java.lang.Object r1 = r1.getSystemService(r0)
                android.os.UserManager r1 = (android.os.UserManager) r1
                boolean r1 = r1.isUserUnlocked()
                return r1
        }
    }

    private UserManagerCompat() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean isUserUnlocked(android.content.Context r0) {
            boolean r0 = androidx.core.os.UserManagerCompat.Api24Impl.isUserUnlocked(r0)
            return r0
    }
}
