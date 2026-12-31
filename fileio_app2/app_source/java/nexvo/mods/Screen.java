package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/nexvo/mods/Screen;", "", "<init>", "(Ljava/lang/String;I)V", "SPLASH", "VERIFY", "WELCOME", "PERMS", "MAIN", "EXPIRED", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public enum Screen extends java.lang.Enum<com.nexvo.mods.Screen> {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = null;
    private static final /* synthetic */ com.nexvo.mods.Screen[] $VALUES = null;
    public static final com.nexvo.mods.Screen EXPIRED = null;
    public static final com.nexvo.mods.Screen MAIN = null;
    public static final com.nexvo.mods.Screen PERMS = null;
    public static final com.nexvo.mods.Screen SPLASH = null;
    public static final com.nexvo.mods.Screen VERIFY = null;
    public static final com.nexvo.mods.Screen WELCOME = null;

    private static final /* synthetic */ com.nexvo.mods.Screen[] $values() {
            com.nexvo.mods.Screen r0 = com.nexvo.mods.Screen.SPLASH
            com.nexvo.mods.Screen r1 = com.nexvo.mods.Screen.VERIFY
            com.nexvo.mods.Screen r2 = com.nexvo.mods.Screen.WELCOME
            com.nexvo.mods.Screen r3 = com.nexvo.mods.Screen.PERMS
            com.nexvo.mods.Screen r4 = com.nexvo.mods.Screen.MAIN
            com.nexvo.mods.Screen r5 = com.nexvo.mods.Screen.EXPIRED
            com.nexvo.mods.Screen[] r0 = new com.nexvo.mods.Screen[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.nexvo.mods.Screen r0 = new com.nexvo.mods.Screen
            java.lang.String r1 = "SPLASH"
            r2 = 0
            r0.<init>(r1, r2)
            com.nexvo.mods.Screen.SPLASH = r0
            com.nexvo.mods.Screen r0 = new com.nexvo.mods.Screen
            java.lang.String r1 = "VERIFY"
            r2 = 1
            r0.<init>(r1, r2)
            com.nexvo.mods.Screen.VERIFY = r0
            com.nexvo.mods.Screen r0 = new com.nexvo.mods.Screen
            java.lang.String r1 = "WELCOME"
            r2 = 2
            r0.<init>(r1, r2)
            com.nexvo.mods.Screen.WELCOME = r0
            com.nexvo.mods.Screen r0 = new com.nexvo.mods.Screen
            java.lang.String r1 = "PERMS"
            r2 = 3
            r0.<init>(r1, r2)
            com.nexvo.mods.Screen.PERMS = r0
            com.nexvo.mods.Screen r0 = new com.nexvo.mods.Screen
            java.lang.String r1 = "MAIN"
            r2 = 4
            r0.<init>(r1, r2)
            com.nexvo.mods.Screen.MAIN = r0
            com.nexvo.mods.Screen r0 = new com.nexvo.mods.Screen
            java.lang.String r1 = "EXPIRED"
            r2 = 5
            r0.<init>(r1, r2)
            com.nexvo.mods.Screen.EXPIRED = r0
            com.nexvo.mods.Screen[] r0 = $values()
            com.nexvo.mods.Screen.$VALUES = r0
            java.lang.Enum[] r0 = (java.lang.Enum[]) r0
            kotlin.enums.EnumEntries r0 = kotlin.enums.EnumEntriesKt.enumEntries(r0)
            com.nexvo.mods.Screen.$ENTRIES = r0
            return
    }

    Screen(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static kotlin.enums.EnumEntries<com.nexvo.mods.Screen> getEntries() {
            kotlin.enums.EnumEntries r0 = com.nexvo.mods.Screen.$ENTRIES
            return r0
    }

    public static com.nexvo.mods.Screen valueOf(java.lang.String r1) {
            java.lang.Class<com.nexvo.mods.Screen> r0 = com.nexvo.mods.Screen.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.nexvo.mods.Screen r1 = (com.nexvo.mods.Screen) r1
            return r1
    }

    public static com.nexvo.mods.Screen[] values() {
            com.nexvo.mods.Screen[] r0 = com.nexvo.mods.Screen.$VALUES
            java.lang.Object r0 = r0.clone()
            com.nexvo.mods.Screen[] r0 = (com.nexvo.mods.Screen[]) r0
            return r0
    }
}
