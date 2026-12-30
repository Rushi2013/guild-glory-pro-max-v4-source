package com.softworks.ytlite;
/* compiled from: BridgeNames.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ \u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/softworks/ytlite/BridgeNames;", "", "()V", "KEY_AMBIENT", "", "KEY_ENGINE", "KEY_FLAG_PREFIX", "PREFS", "ambient", "context", "Landroid/content/Context;", "engine", "flagPrefix", "name", "key", "len", "", "randomChars", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class BridgeNames {
    public static final com.softworks.ytlite.BridgeNames INSTANCE = null;
    private static final java.lang.String KEY_AMBIENT = null;
    private static final java.lang.String KEY_ENGINE = null;
    private static final java.lang.String KEY_FLAG_PREFIX = null;
    private static final java.lang.String PREFS = null;

    static {
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [47, -86, -19, -63, 111, -117, -87, -41, 44, -75, -31, -42} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x005a: FILL_ARRAY_DATA  , data: [77, -40, -124, -91, 8, -18, -10, -71} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.BridgeNames.PREFS = r0
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0062: FILL_ARRAY_DATA  , data: [112, 54, 28, -50, -75, 121} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x006a: FILL_ARRAY_DATA  , data: [21, 88, 123, -89, -37, 28, -112, -68} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.BridgeNames.KEY_ENGINE = r0
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0072: FILL_ARRAY_DATA  , data: [2, -24, -117, 57, 44, 41, -79} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x007a: FILL_ARRAY_DATA  , data: [99, -123, -23, 80, 73, 71, -59, 14} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.BridgeNames.KEY_AMBIENT = r0
            r0 = 11
            byte[] r0 = new byte[r0]
            r0 = {x0082: FILL_ARRAY_DATA  , data: [78, 54, -78, 98, -41, 62, -125, -49, 78, 51, -85} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x008c: FILL_ARRAY_DATA  , data: [40, 90, -45, 5, -120, 78, -15, -86} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.BridgeNames.KEY_FLAG_PREFIX = r0
            com.softworks.ytlite.BridgeNames r0 = new com.softworks.ytlite.BridgeNames
            r0.<init>()
            com.softworks.ytlite.BridgeNames.INSTANCE = r0
            return
    }

    private BridgeNames() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String name(android.content.Context r5, java.lang.String r6, int r7) {
            r4 = this;
            java.lang.String r0 = com.softworks.ytlite.BridgeNames.PREFS
            r1 = 0
            android.content.SharedPreferences r0 = r5.getSharedPreferences(r0, r1)
            r1 = 0
            java.lang.String r1 = r0.getString(r6, r1)
            if (r1 == 0) goto L11
            r2 = 0
            return r1
        L11:
            java.lang.String r1 = r4.randomChars(r7)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "_"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences$Editor r2 = r0.edit()
            android.content.SharedPreferences$Editor r2 = r2.putString(r6, r1)
            r2.apply()
            return r1
    }

    private final java.lang.String randomChars(int r14) {
            r13 = this;
            r0 = 62
            byte[] r0 = new byte[r0]
            r0 = {x003a: FILL_ARRAY_DATA  , data: [-95, -25, -128, 83, 87, 56, 97, -115, -87, -17, -120, 91, 95, 48, 105, -107, -79, -9, -112, 67, 71, 40, 113, -99, -71, -1, -94, 117, 113, 26, 67, -93, -121, -51, -86, 125, 121, 18, 75, -85, -113, -43, -78, 101, 97, 10, 83, -77, -105, -35, -70, 109, 2, 111, 52, -42, -12, -80, -43, 0, 10, 103} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x005e: FILL_ARRAY_DATA  , data: [-64, -123, -29, 55, 50, 94, 6, -27} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
            r3 = 1
            r2.<init>(r3, r14)
            r4 = r2
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.String r2 = ""
            r5 = r2
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            com.softworks.ytlite.BridgeNames$randomChars$1 r2 = new com.softworks.ytlite.BridgeNames$randomChars$1
            r2.<init>(r0, r1)
            r10 = r2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r11 = 30
            r12 = 0
            java.lang.String r2 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r2
    }

    public final java.lang.String ambient(android.content.Context r4) {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [-58, 66, -7, 120, -82, -4, 13} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0024: FILL_ARRAY_DATA  , data: [-91, 45, -105, 12, -53, -124, 121, -107} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = com.softworks.ytlite.BridgeNames.KEY_AMBIENT
            java.lang.String r0 = r3.name(r4, r0, r1)
            return r0
    }

    public final java.lang.String engine(android.content.Context r4) {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [65, -71, -24, 81, 9, 27, 64} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0024: FILL_ARRAY_DATA  , data: [34, -42, -122, 37, 108, 99, 52, 63} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = com.softworks.ytlite.BridgeNames.KEY_ENGINE
            java.lang.String r0 = r3.name(r4, r0, r1)
            return r0
    }

    public final java.lang.String flagPrefix(android.content.Context r5) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [39, 96, -79, 113, -49, 30, 72} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0058: FILL_ARRAY_DATA  , data: [68, 15, -33, 5, -86, 102, 60, 77} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = com.softworks.ytlite.BridgeNames.PREFS
            r1 = 0
            android.content.SharedPreferences r0 = r5.getSharedPreferences(r0, r1)
            java.lang.String r1 = com.softworks.ytlite.BridgeNames.KEY_FLAG_PREFIX
            r2 = 0
            java.lang.String r1 = r0.getString(r1, r2)
            if (r1 == 0) goto L26
            r2 = 0
            return r1
        L26:
            r1 = 6
            java.lang.String r1 = r4.randomChars(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "_"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences$Editor r2 = r0.edit()
            java.lang.String r3 = com.softworks.ytlite.BridgeNames.KEY_FLAG_PREFIX
            android.content.SharedPreferences$Editor r2 = r2.putString(r3, r1)
            r2.apply()
            return r1
    }
}
