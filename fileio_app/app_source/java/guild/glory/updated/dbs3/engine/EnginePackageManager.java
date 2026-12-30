package com.guild.glory.updated.dbs3.engine;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class EnginePackageManager extends android.content.pm.PackageManager {
    private final android.content.pm.PackageInfo info;

    public EnginePackageManager(byte[] r3) {
            r2 = this;
            r2.<init>()
            android.content.pm.PackageInfo r0 = new android.content.pm.PackageInfo
            r0.<init>()
            java.lang.String r1 = "com.mroppy.guildglory"
            r0.packageName = r1
            java.lang.String r1 = "OB56 V5"
            r0.versionName = r1
            r1 = 5
            r0.versionCode = r1
            android.content.pm.Signature r1 = new android.content.pm.Signature
            r1.<init>(r3)
            android.content.pm.Signature[] r3 = new android.content.pm.Signature[]{r1}
            r0.signatures = r3
            r2.info = r0
            return
    }

    @Override // android.content.pm.PackageManager
    public void addPackageToPreferred(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public boolean addPermission(android.content.pm.PermissionInfo r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public boolean addPermissionAsync(android.content.pm.PermissionInfo r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public void addPreferredActivity(android.content.IntentFilter r1, int r2, android.content.ComponentName[] r3, android.content.ComponentName r4) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public boolean canRequestPackageInstalls() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public java.lang.String[] canonicalToCurrentPackageNames(java.lang.String[] r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int checkPermission(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int checkSignatures(int r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int checkSignatures(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public void clearInstantAppCookie() {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public void clearPackagePreferredActivities(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public java.lang.String[] currentToCanonicalPackageNames(java.lang.String[] r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public void extendVerificationTimeout(int r1, int r2, long r3) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getActivityBanner(android.content.ComponentName r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getActivityBanner(android.content.Intent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getActivityIcon(android.content.ComponentName r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getActivityIcon(android.content.Intent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ActivityInfo getActivityInfo(android.content.ComponentName r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getActivityLogo(android.content.ComponentName r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getActivityLogo(android.content.Intent r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.PermissionGroupInfo> getAllPermissionGroups(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getApplicationBanner(android.content.pm.ApplicationInfo r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getApplicationBanner(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int getApplicationEnabledSetting(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getApplicationIcon(android.content.pm.ApplicationInfo r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getApplicationIcon(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ApplicationInfo getApplicationInfo(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.lang.CharSequence getApplicationLabel(android.content.pm.ApplicationInfo r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getApplicationLogo(android.content.pm.ApplicationInfo r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getApplicationLogo(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ChangedPackages getChangedPackages(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int getComponentEnabledSetting(android.content.ComponentName r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getDefaultActivityIcon() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getDrawable(java.lang.String r1, int r2, android.content.pm.ApplicationInfo r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.ApplicationInfo> getInstalledApplications(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.PackageInfo> getInstalledPackages(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.lang.String getInstallerPackageName(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public byte[] getInstantAppCookie() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public int getInstantAppCookieMaxBytes() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.InstrumentationInfo getInstrumentationInfo(android.content.ComponentName r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.Intent getLaunchIntentForPackage(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.Intent getLeanbackLaunchIntentForPackage(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.lang.String getNameForUid(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int[] getPackageGids(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int[] getPackageGids(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.PackageInfo getPackageInfo(android.content.pm.VersionedPackage r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.PackageInfo getPackageInfo(java.lang.String r1, int r2) {
            r0 = this;
            java.lang.String r2 = "com.mroppy.guildglory"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto Lb
            android.content.pm.PackageInfo r1 = r0.info
            return r1
        Lb:
            android.content.pm.PackageManager$NameNotFoundException r2 = new android.content.pm.PackageManager$NameNotFoundException
            r2.<init>(r1)
            throw r2
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.PackageInstaller getPackageInstaller() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public int getPackageUid(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.lang.String[] getPackagesForUid(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.PackageInfo> getPackagesHoldingPermissions(java.lang.String[] r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.PermissionGroupInfo getPermissionGroupInfo(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.PermissionInfo getPermissionInfo(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public int getPreferredActivities(java.util.List<android.content.IntentFilter> r1, java.util.List<android.content.ComponentName> r2, java.lang.String r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.PackageInfo> getPreferredPackages(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ProviderInfo getProviderInfo(android.content.ComponentName r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ActivityInfo getReceiverInfo(android.content.ComponentName r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.res.Resources getResourcesForActivity(android.content.ComponentName r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.res.Resources getResourcesForApplication(android.content.pm.ApplicationInfo r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.res.Resources getResourcesForApplication(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ServiceInfo getServiceInfo(android.content.ComponentName r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.SharedLibraryInfo> getSharedLibraries(int r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.FeatureInfo[] getSystemAvailableFeatures() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public java.lang.String[] getSystemSharedLibraryNames() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public java.lang.CharSequence getText(java.lang.String r1, int r2, android.content.pm.ApplicationInfo r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getUserBadgedDrawableForDensity(android.graphics.drawable.Drawable r1, android.os.UserHandle r2, android.graphics.Rect r3, int r4) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.graphics.drawable.Drawable getUserBadgedIcon(android.graphics.drawable.Drawable r1, android.os.UserHandle r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.lang.CharSequence getUserBadgedLabel(java.lang.CharSequence r1, android.os.UserHandle r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.res.XmlResourceParser getXml(java.lang.String r1, int r2, android.content.pm.ApplicationInfo r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public boolean hasSystemFeature(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public boolean hasSystemFeature(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public boolean isInstantApp() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public boolean isInstantApp(java.lang.String r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public boolean isPermissionRevokedByPolicy(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public boolean isSafeMode() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.ResolveInfo> queryBroadcastReceivers(android.content.Intent r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.ProviderInfo> queryContentProviders(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.InstrumentationInfo> queryInstrumentation(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.ResolveInfo> queryIntentActivities(android.content.Intent r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.ResolveInfo> queryIntentActivityOptions(android.content.ComponentName r1, android.content.Intent[] r2, android.content.Intent r3, int r4) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.ResolveInfo> queryIntentContentProviders(android.content.Intent r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.ResolveInfo> queryIntentServices(android.content.Intent r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public java.util.List<android.content.pm.PermissionInfo> queryPermissionsByGroup(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public void removePackageFromPreferred(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public void removePermission(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ResolveInfo resolveActivity(android.content.Intent r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ProviderInfo resolveContentProvider(java.lang.String r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public android.content.pm.ResolveInfo resolveService(android.content.Intent r1, int r2) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // android.content.pm.PackageManager
    public void setApplicationCategoryHint(java.lang.String r1, int r2) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public void setApplicationEnabledSetting(java.lang.String r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public void setComponentEnabledSetting(android.content.ComponentName r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public void setInstallerPackageName(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public void updateInstantAppCookie(byte[] r1) {
            r0 = this;
            return
    }

    @Override // android.content.pm.PackageManager
    public void verifyPendingInstall(int r1, int r2) {
            r0 = this;
            return
    }
}
