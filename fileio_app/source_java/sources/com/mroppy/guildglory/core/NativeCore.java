package com.mroppy.guildglory.core;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class NativeCore {
    static {
            java.lang.String r0 = "glory_core"
            java.lang.System.loadLibrary(r0)
            return
    }

    private NativeCore() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final native java.lang.String activateLicense(java.lang.String r0, java.lang.String r1);

    public static final native boolean checkAccountsStatus();

    public static final native boolean checkHonorScores();

    public static final native java.lang.String checkSavedLicense();

    public static final native void clearConsole();

    public static final native boolean clearTokenCache(java.lang.String r0);

    public static final native int deleteAccountsFiltered(java.lang.String r0, int r1);

    public static final native java.lang.String getSnapshot();

    public static final native java.lang.String init(java.lang.Object r0, java.lang.String r1);

    public static final native boolean runAccountTool(java.lang.String r0, java.lang.String r1, java.lang.String r2);

    public static final native boolean saveProxiesJson(java.lang.String r0);

    public static final native boolean setAccountsJson(java.lang.String r0);

    public static final native boolean startGuestGen(java.lang.String r0, int r1, int r2, java.lang.String r3, java.lang.String r4, boolean r5, boolean r6, java.lang.String r7, java.lang.String r8, boolean r9);

    public static final native boolean startMatches(java.lang.String r0, int r1, java.lang.String r2);

    public static final native boolean stopGuestGen();

    public static final native boolean stopMatches(int r0, boolean r1);

    public static final native java.lang.String syncRemoteState(boolean r0);

    public static final native boolean testProxies();

    public static final native boolean updateSettingsJson(java.lang.String r0);

    public static final native boolean verifyCredit(java.lang.String r0);
}
