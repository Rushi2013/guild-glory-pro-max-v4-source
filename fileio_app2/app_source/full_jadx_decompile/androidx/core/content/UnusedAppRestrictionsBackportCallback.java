package androidx.core.content;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class UnusedAppRestrictionsBackportCallback {
    private androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback mCallback;

    public UnusedAppRestrictionsBackportCallback(androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback r1) {
            r0 = this;
            r0.<init>()
            r0.mCallback = r1
            return
    }

    public void onResult(boolean r2, boolean r3) throws android.os.RemoteException {
            r1 = this;
            androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback r0 = r1.mCallback
            r0.onIsPermissionRevocationEnabledForAppResult(r2, r3)
            return
    }
}
