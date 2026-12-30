package com.softworks.ytlite;
/* compiled from: Heartbeat.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010%\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0004J\u000e\u0010'\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010(\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0004J\u0016\u0010)\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u0018\u0010*\u001a\n ,*\u0004\u0018\u00010+0+2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010-\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010.\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010/\u001a\u00020\u0004H\u0002J\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u0004012\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u0004012\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u00103\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u0016\u00104\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u0016\u00105\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/softworks/ytlite/Heartbeat;", "", "()V", "KEY_BOT_WALL_TS", "", "KEY_COUNT", "KEY_CURRENT", "KEY_DAY", "KEY_DAY_TARGET", "KEY_KW_INDEX", "KEY_LAST_FULL_WATCH", "KEY_PAUSED", "KEY_TS", "KEY_USED_BROWSE_KWS", "KEY_USED_KWS", "KEY_VID_PREFIX", "advanceKeywordIndex", "", "c", "Landroid/content/Context;", "botWallRemainingMs", "", "clear", "countToday", "", "dayTarget", "isAlive", "", "isFreshView", "isVidFresh", "vid", "keywordIndex", "mark", "paused", "currentSec", "", "markBotWall", "markBrowseKeywordUsed", "kw", "markFullWatchFinished", "markKeywordUsed", "markVidPlayed", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "registerSession", "resetUsedKeywords", "today", "usedBrowseKeywords", "", "usedKeywords", "vidCountToday", "vidDayTarget", "vidLastPlay", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class Heartbeat {
    public static final com.softworks.ytlite.Heartbeat INSTANCE = null;
    private static final java.lang.String KEY_BOT_WALL_TS = null;
    private static final java.lang.String KEY_COUNT = null;
    private static final java.lang.String KEY_CURRENT = null;
    private static final java.lang.String KEY_DAY = null;
    private static final java.lang.String KEY_DAY_TARGET = null;
    private static final java.lang.String KEY_KW_INDEX = null;
    private static final java.lang.String KEY_LAST_FULL_WATCH = null;
    private static final java.lang.String KEY_PAUSED = null;
    private static final java.lang.String KEY_TS = null;
    private static final java.lang.String KEY_USED_BROWSE_KWS = null;
    private static final java.lang.String KEY_USED_KWS = null;
    private static final java.lang.String KEY_VID_PREFIX = null;

    static {
            r0 = 5
            byte[] r1 = new byte[r0]
            r1 = {x00d8: FILL_ARRAY_DATA  , data: [-82, -120, -92, -75, 40} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00e0: FILL_ARRAY_DATA  , data: [-58, -22, -5, -63, 91, -95, 9, 38} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            com.softworks.ytlite.Heartbeat.KEY_TS = r1
            r1 = 9
            byte[] r1 = new byte[r1]
            r1 = {x00e8: FILL_ARRAY_DATA  , data: [-62, 112, -79, -87, 81, 126, -20, -78, -50} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x00f2: FILL_ARRAY_DATA  , data: [-86, 18, -18, -39, 48, 11, -97, -41} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            com.softworks.ytlite.Heartbeat.KEY_PAUSED = r1
            byte[] r0 = new byte[r0]
            r0 = {x00fa: FILL_ARRAY_DATA  , data: [100, -27, -62, -96, -52} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0102: FILL_ARRAY_DATA  , data: [12, -121, -99, -61, -72, 32, 70, -87} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_CURRENT = r0
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x010a: FILL_ARRAY_DATA  , data: [-48, -26, -103, 2, 63, 110} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0112: FILL_ARRAY_DATA  , data: [-72, -124, -58, 102, 94, 23, 64, 67} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_DAY = r0
            byte[] r0 = new byte[r2]
            r0 = {x011a: FILL_ARRAY_DATA  , data: [114, 105, 22, 41, 116, -72, 72, -28} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0122: FILL_ARRAY_DATA  , data: [26, 11, 73, 74, 27, -51, 38, -112} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_COUNT = r0
            r0 = 13
            byte[] r0 = new byte[r0]
            r0 = {x012a: FILL_ARRAY_DATA  , data: [38, 94, -122, -116, -68, -106, 72, -7, 47, 78, -66, -115, -87} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0136: FILL_ARRAY_DATA  , data: [78, 60, -39, -24, -35, -17, 23, -115} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_DAY_TARGET = r0
            r0 = 11
            byte[] r1 = new byte[r0]
            r1 = {x013e: FILL_ARRAY_DATA  , data: [-76, -4, -52, 1, 66, -99, 121, -2, -72, -5, -21} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0148: FILL_ARRAY_DATA  , data: [-36, -98, -109, 106, 53, -62, 16, -112} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            com.softworks.ytlite.Heartbeat.KEY_KW_INDEX = r1
            byte[] r0 = new byte[r0]
            r0 = {x0150: FILL_ARRAY_DATA  , data: [28, -23, 67, 77, -28, 100, -128, 47, 31, -4, 111} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x015a: FILL_ARRAY_DATA  , data: [116, -117, 28, 56, -105, 1, -28, 112} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_USED_KWS = r0
            r0 = 18
            byte[] r1 = new byte[r0]
            r1 = {x0162: FILL_ARRAY_DATA  , data: [56, 123, 53, 17, 116, -10, -42, 0, 50, 107, 5, 19, 116, -10, -19, 52, 39, 106} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0170: FILL_ARRAY_DATA  , data: [80, 25, 106, 100, 7, -109, -78, 95} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            com.softworks.ytlite.Heartbeat.KEY_USED_BROWSE_KWS = r1
            byte[] r0 = new byte[r0]
            r0 = {x0178: FILL_ARRAY_DATA  , data: [119, -57, -27, -31, 2, -22, -3, -51, 121, -48, -42, -31, 60, -18, -24, -26, 124, -51} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0186: FILL_ARRAY_DATA  , data: [31, -91, -70, -115, 99, -103, -119, -110} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_LAST_FULL_WATCH = r0
            r0 = 14
            byte[] r0 = new byte[r0]
            r0 = {x018e: FILL_ARRAY_DATA  , data: [67, 38, -7, 5, 116, 17, -112, 114, 74, 40, -54, 56, 111, 22} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x019a: FILL_ARRAY_DATA  , data: [43, 68, -90, 103, 27, 101, -49, 5} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_BOT_WALL_TS = r0
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x01a2: FILL_ARRAY_DATA  , data: [-100, 81, 31, -92, 108, -7, -110} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x01aa: FILL_ARRAY_DATA  , data: [-12, 51, 64, -46, 5, -99, -51, -57} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.Heartbeat.KEY_VID_PREFIX = r0
            com.softworks.ytlite.Heartbeat r0 = new com.softworks.ytlite.Heartbeat
            r0.<init>()
            com.softworks.ytlite.Heartbeat.INSTANCE = r0
            return
    }

    private Heartbeat() {
            r0 = this;
            r0.<init>()
            return
    }

    private final android.content.SharedPreferences prefs(android.content.Context r3) {
            r2 = this;
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x0018: FILL_ARRAY_DATA  , data: [-9, 64, -87, 37, 92, -48, 120, -112, -4, 81, -93, 63} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0022: FILL_ARRAY_DATA  , data: [-114, 52, -59, 76, 40, -75, 39, -32} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r1 = 0
            android.content.SharedPreferences r0 = r3.getSharedPreferences(r0, r1)
            return r0
    }

    private final java.lang.String today() {
            r4 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0034: FILL_ARRAY_DATA  , data: [53, -84, -34, 45, 67, -125, 102, 95} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x003c: FILL_ARRAY_DATA  , data: [76, -43, -89, 84, 14, -50, 2, 59} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            java.util.Locale r3 = java.util.Locale.US
            r0.<init>(r2, r3)
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            java.lang.String r0 = r0.format(r2)
            r2 = 11
            byte[] r2 = new byte[r2]
            r2 = {x0044: FILL_ARRAY_DATA  , data: [-33, 114, 79, -29, -107, 55, 67, 52, -105, 51, 20} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x004e: FILL_ARRAY_DATA  , data: [-71, 29, 61, -114, -12, 67, 107, 26} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public final void advanceKeywordIndex(android.content.Context r5) {
            r4 = this;
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = 0
            r3 = 62
            r1[r2] = r3
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0030: FILL_ARRAY_DATA  , data: [93, 15, -21, -19, -9, 5, -40, -89} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            android.content.SharedPreferences r1 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L2e
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = com.softworks.ytlite.Heartbeat.KEY_KW_INDEX     // Catch: java.lang.Throwable -> L2e
            int r3 = r4.keywordIndex(r5)     // Catch: java.lang.Throwable -> L2e
            int r3 = r3 + r0
            android.content.SharedPreferences$Editor r0 = r1.putInt(r2, r3)     // Catch: java.lang.Throwable -> L2e
            r0.apply()     // Catch: java.lang.Throwable -> L2e
            goto L2f
        L2e:
            r0 = move-exception
        L2f:
            return
    }

    public final long botWallRemainingMs(android.content.Context r9) {
            r8 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 110(0x6e, float:1.54E-43)
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0038: FILL_ARRAY_DATA  , data: [13, -91, -14, -112, 32, -62, 106, -74} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 0
            android.content.SharedPreferences r2 = r8.prefs(r9)     // Catch: java.lang.Throwable -> L36
            java.lang.String r3 = com.softworks.ytlite.Heartbeat.KEY_BOT_WALL_TS     // Catch: java.lang.Throwable -> L36
            long r2 = r2.getLong(r3, r0)     // Catch: java.lang.Throwable -> L36
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 > 0) goto L28
            goto L35
        L28:
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L36
            long r4 = r4 - r2
            r6 = 21600000(0x1499700, double:1.0671818E-316)
            long r6 = r6 - r4
            long r0 = java.lang.Math.max(r0, r6)     // Catch: java.lang.Throwable -> L36
        L35:
            goto L37
        L36:
            r2 = move-exception
        L37:
            return r0
    }

    public final void clear(android.content.Context r4) {
            r3 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 119(0x77, float:1.67E-43)
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0032: FILL_ARRAY_DATA  , data: [20, -53, 45, 10, 70, -93, 109, 46} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.SharedPreferences r0 = r3.prefs(r4)     // Catch: java.lang.Throwable -> L2f
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_TS     // Catch: java.lang.Throwable -> L2f
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_PAUSED     // Catch: java.lang.Throwable -> L2f
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> L2f
            r0.apply()     // Catch: java.lang.Throwable -> L2f
            goto L30
        L2f:
            r0 = move-exception
        L30:
            return
    }

    public final int countToday(android.content.Context r5) {
            r4 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = -23
            r2 = 0
            r0[r2] = r1
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0038: FILL_ARRAY_DATA  , data: [-118, -1, 11, 43, 85, 99, -78, -54} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.SharedPreferences r0 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L35
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_DAY     // Catch: java.lang.Throwable -> L35
            r3 = 0
            java.lang.String r1 = r0.getString(r1, r3)     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = r4.today()     // Catch: java.lang.Throwable -> L35
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)     // Catch: java.lang.Throwable -> L35
            if (r1 != 0) goto L2d
            goto L36
        L2d:
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_COUNT     // Catch: java.lang.Throwable -> L35
            int r1 = r0.getInt(r1, r2)     // Catch: java.lang.Throwable -> L35
            r2 = r1
            goto L36
        L35:
            r0 = move-exception
        L36:
            return r2
    }

    public final int dayTarget(android.content.Context r6) {
            r5 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = -31
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0038: FILL_ARRAY_DATA  , data: [-126, 93, -42, 15, -24, 90, 102, -97} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 2
            android.content.SharedPreferences r1 = r5.prefs(r6)     // Catch: java.lang.Throwable -> L35
            java.lang.String r2 = r5.today()     // Catch: java.lang.Throwable -> L35
            java.lang.String r3 = com.softworks.ytlite.Heartbeat.KEY_DAY     // Catch: java.lang.Throwable -> L35
            r4 = 0
            java.lang.String r3 = r1.getString(r3, r4)     // Catch: java.lang.Throwable -> L35
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)     // Catch: java.lang.Throwable -> L35
            if (r3 != 0) goto L2e
            goto L34
        L2e:
            java.lang.String r3 = com.softworks.ytlite.Heartbeat.KEY_DAY_TARGET     // Catch: java.lang.Throwable -> L35
            int r0 = r1.getInt(r3, r0)     // Catch: java.lang.Throwable -> L35
        L34:
            goto L36
        L35:
            r1 = move-exception
        L36:
            return r0
    }

    public final boolean isAlive(android.content.Context r11) {
            r10 = this;
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = 82
            r3 = 0
            r1[r3] = r2
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0042: FILL_ARRAY_DATA  , data: [49, -102, -13, -78, -109, -88, 21, -3} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            android.content.SharedPreferences r1 = r10.prefs(r11)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r2 = com.softworks.ytlite.Heartbeat.KEY_TS     // Catch: java.lang.Throwable -> L3f
            r4 = 0
            long r6 = r1.getLong(r2, r4)     // Catch: java.lang.Throwable -> L3f
            int r2 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r2 <= 0) goto L3c
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3f
            long r4 = r4 - r6
            r8 = 1800000(0x1b7740, double:8.89318E-318)
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 >= 0) goto L3c
            java.lang.String r2 = com.softworks.ytlite.Heartbeat.KEY_PAUSED     // Catch: java.lang.Throwable -> L3f
            boolean r2 = r1.getBoolean(r2, r3)     // Catch: java.lang.Throwable -> L3f
            if (r2 != 0) goto L3c
            goto L3d
        L3c:
            r0 = r3
        L3d:
            r3 = r0
            goto L41
        L3f:
            r0 = move-exception
        L41:
            return r3
    }

    public final boolean isFreshView(android.content.Context r18) {
            r17 = this;
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = 5
            r3 = 0
            r1[r3] = r2
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0078: FILL_ARRAY_DATA  , data: [102, 28, -2, -3, 108, 56, -15, -108} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r2 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            android.content.SharedPreferences r1 = r17.prefs(r18)     // Catch: java.lang.Throwable -> L75
            java.lang.String r4 = r17.today()     // Catch: java.lang.Throwable -> L75
            java.lang.String r5 = com.softworks.ytlite.Heartbeat.KEY_DAY_TARGET     // Catch: java.lang.Throwable -> L75
            int r5 = r1.getInt(r5, r3)     // Catch: java.lang.Throwable -> L75
            if (r5 > 0) goto L29
            r5 = 2
        L29:
            java.lang.String r6 = com.softworks.ytlite.Heartbeat.KEY_DAY     // Catch: java.lang.Throwable -> L75
            r7 = 0
            java.lang.String r6 = r1.getString(r6, r7)     // Catch: java.lang.Throwable -> L75
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)     // Catch: java.lang.Throwable -> L75
            if (r6 != 0) goto L38
            r6 = r3
            goto L3e
        L38:
            java.lang.String r6 = com.softworks.ytlite.Heartbeat.KEY_COUNT     // Catch: java.lang.Throwable -> L75
            int r6 = r1.getInt(r6, r3)     // Catch: java.lang.Throwable -> L75
        L3e:
            if (r6 >= r5) goto L42
            r7 = r0
            goto L43
        L42:
            r7 = r3
        L43:
            java.lang.String r8 = com.softworks.ytlite.Heartbeat.KEY_LAST_FULL_WATCH     // Catch: java.lang.Throwable -> L75
            r9 = 0
            long r11 = r1.getLong(r8, r9)     // Catch: java.lang.Throwable -> L75
            java.util.Random r8 = new java.util.Random     // Catch: java.lang.Throwable -> L75
            r8.<init>()     // Catch: java.lang.Throwable -> L75
            long r13 = r8.nextLong()     // Catch: java.lang.Throwable -> L75
            long r13 = java.lang.Math.abs(r13)     // Catch: java.lang.Throwable -> L75
            r15 = 14400000(0xdbba00, double:7.1145453E-317)
            long r13 = r13 % r15
            r15 = 28800000(0x1b77400, double:1.42290906E-316)
            long r13 = r13 + r15
            if (r7 == 0) goto L72
            int r8 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r8 == 0) goto L71
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L75
            long r8 = r8 - r11
            int r8 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r8 < 0) goto L72
        L71:
            goto L73
        L72:
            r0 = r3
        L73:
            r3 = r0
            goto L77
        L75:
            r0 = move-exception
        L77:
            return r3
    }

    public final boolean isVidFresh(android.content.Context r11, java.lang.String r12) {
            r10 = this;
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = 13
            r3 = 0
            r1[r3] = r2
            r2 = 8
            byte[] r4 = new byte[r2]
            r4 = {x0064: FILL_ARRAY_DATA  , data: [110, 25, -100, 109, -47, -5, -88, -41} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            r1 = 3
            byte[] r1 = new byte[r1]
            r1 = {x006c: FILL_ARRAY_DATA  , data: [-2, -62, 18} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x0072: FILL_ARRAY_DATA  , data: [-120, -85, 118, -9, -32, -40, -6, -64} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            int r1 = r10.vidDayTarget(r11, r12)     // Catch: java.lang.Throwable -> L61
            int r2 = r10.vidCountToday(r11, r12)     // Catch: java.lang.Throwable -> L61
            long r4 = r10.vidLastPlay(r11, r12)     // Catch: java.lang.Throwable -> L61
            java.util.Random r6 = new java.util.Random     // Catch: java.lang.Throwable -> L61
            r6.<init>()     // Catch: java.lang.Throwable -> L61
            long r6 = r6.nextLong()     // Catch: java.lang.Throwable -> L61
            long r6 = java.lang.Math.abs(r6)     // Catch: java.lang.Throwable -> L61
            r8 = 14400000(0xdbba00, double:7.1145453E-317)
            long r6 = r6 % r8
            r8 = 28800000(0x1b77400, double:1.42290906E-316)
            long r6 = r6 + r8
            if (r2 >= r1) goto L5e
            r8 = 0
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 == 0) goto L5d
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L61
            long r8 = r8 - r4
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 < 0) goto L5e
        L5d:
            goto L5f
        L5e:
            r0 = r3
        L5f:
            r3 = r0
            goto L62
        L61:
            r0 = move-exception
        L62:
            return r3
    }

    public final int keywordIndex(android.content.Context r4) {
            r3 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 118(0x76, float:1.65E-43)
            r2 = 0
            r0[r2] = r1
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0024: FILL_ARRAY_DATA  , data: [21, -74, -82, -110, 51, -12, -49, -58} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.SharedPreferences r0 = r3.prefs(r4)     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_KW_INDEX     // Catch: java.lang.Throwable -> L21
            int r2 = r0.getInt(r1, r2)     // Catch: java.lang.Throwable -> L21
            goto L22
        L21:
            r0 = move-exception
        L22:
            return r2
    }

    public final void mark(android.content.Context r5, boolean r6, double r7) {
            r4 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 32
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x003c: FILL_ARRAY_DATA  , data: [67, 34, 62, 92, 96, 40, 41, -15} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.SharedPreferences r0 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L3a
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_TS     // Catch: java.lang.Throwable -> L3a
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3a
            android.content.SharedPreferences$Editor r0 = r0.putLong(r1, r2)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_PAUSED     // Catch: java.lang.Throwable -> L3a
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r1, r6)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_CURRENT     // Catch: java.lang.Throwable -> L3a
            long r2 = (long) r7     // Catch: java.lang.Throwable -> L3a
            android.content.SharedPreferences$Editor r0 = r0.putLong(r1, r2)     // Catch: java.lang.Throwable -> L3a
            r0.apply()     // Catch: java.lang.Throwable -> L3a
            goto L3b
        L3a:
            r0 = move-exception
        L3b:
            return
    }

    public final void markBotWall(android.content.Context r5) {
            r4 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 86
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0030: FILL_ARRAY_DATA  , data: [53, -83, -115, -6, 5, 3, -18, -69} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.SharedPreferences r0 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L2d
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_BOT_WALL_TS     // Catch: java.lang.Throwable -> L2d
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2d
            android.content.SharedPreferences$Editor r0 = r0.putLong(r1, r2)     // Catch: java.lang.Throwable -> L2d
            r0.apply()     // Catch: java.lang.Throwable -> L2d
            goto L2e
        L2d:
            r0 = move-exception
        L2e:
            return
    }

    public final void markBrowseKeywordUsed(android.content.Context r7, java.lang.String r8) {
            r6 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = -35
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0094: FILL_ARRAY_DATA  , data: [-66, -28, -107, -33, -56, 108, -58, 121} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x009c: FILL_ARRAY_DATA  , data: [43, 111} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00a2: FILL_ARRAY_DATA  , data: [64, 24, -32, -8, -31, -98, 31, 43} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.content.SharedPreferences r0 = r6.prefs(r7)     // Catch: java.lang.Throwable -> L92
            java.lang.String r2 = r6.today()     // Catch: java.lang.Throwable -> L92
            r3 = 22
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L92
            r4 = {x00aa: FILL_ARRAY_DATA  , data: [-39, -32, 67, -6, -23, -84, -63, -81, -45, -16, 115, -8, -23, -84, -6, -101, -58, -15, 67, -21, -5, -80} // fill-array     // Catch: java.lang.Throwable -> L92
            byte[] r5 = new byte[r1]     // Catch: java.lang.Throwable -> L92
            r5 = {x00ba: FILL_ARRAY_DATA  , data: [-79, -126, 28, -113, -102, -55, -91, -16} // fill-array     // Catch: java.lang.Throwable -> L92
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L92
            r5 = 0
            java.lang.String r4 = r0.getString(r4, r5)     // Catch: java.lang.Throwable -> L92
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)     // Catch: java.lang.Throwable -> L92
            if (r4 != 0) goto L70
            android.content.SharedPreferences$Editor r4 = r0.edit()     // Catch: java.lang.Throwable -> L92
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L92
            r3 = {x00c2: FILL_ARRAY_DATA  , data: [99, -120, -8, -62, 37, -81, -31, -126, 105, -104, -56, -64, 37, -81, -38, -74, 124, -103, -8, -45, 55, -77} // fill-array     // Catch: java.lang.Throwable -> L92
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L92
            r1 = {x00d2: FILL_ARRAY_DATA  , data: [11, -22, -89, -73, 86, -54, -123, -35} // fill-array     // Catch: java.lang.Throwable -> L92
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r1 = r4.putString(r1, r2)     // Catch: java.lang.Throwable -> L92
            java.lang.String r3 = com.softworks.ytlite.Heartbeat.KEY_USED_BROWSE_KWS     // Catch: java.lang.Throwable -> L92
            java.util.Set r4 = kotlin.collections.SetsKt.setOf(r8)     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r1 = r1.putStringSet(r3, r4)     // Catch: java.lang.Throwable -> L92
            r1.apply()     // Catch: java.lang.Throwable -> L92
            goto L93
        L70:
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_USED_BROWSE_KWS     // Catch: java.lang.Throwable -> L92
            java.util.Set r3 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L92
            java.util.Set r1 = r0.getStringSet(r1, r3)     // Catch: java.lang.Throwable -> L92
            if (r1 != 0) goto L80
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L92
        L80:
            java.util.Set r1 = kotlin.collections.SetsKt.plus(r1, r8)     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r3 = r0.edit()     // Catch: java.lang.Throwable -> L92
            java.lang.String r4 = com.softworks.ytlite.Heartbeat.KEY_USED_BROWSE_KWS     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r3 = r3.putStringSet(r4, r1)     // Catch: java.lang.Throwable -> L92
            r3.apply()     // Catch: java.lang.Throwable -> L92
            goto L93
        L92:
            r0 = move-exception
        L93:
            return
    }

    public final void markFullWatchFinished(android.content.Context r5) {
            r4 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 65
            r0[r1] = r2
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0030: FILL_ARRAY_DATA  , data: [34, 99, -122, 119, -74, 106, 112, -33} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.SharedPreferences r0 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L2d
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_LAST_FULL_WATCH     // Catch: java.lang.Throwable -> L2d
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2d
            android.content.SharedPreferences$Editor r0 = r0.putLong(r1, r2)     // Catch: java.lang.Throwable -> L2d
            r0.apply()     // Catch: java.lang.Throwable -> L2d
            goto L2e
        L2d:
            r0 = move-exception
        L2e:
            return
    }

    public final void markKeywordUsed(android.content.Context r7, java.lang.String r8) {
            r6 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = -73
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0094: FILL_ARRAY_DATA  , data: [-44, 56, -79, 68, -107, -45, -88, 91} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x009c: FILL_ARRAY_DATA  , data: [25, -58} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00a2: FILL_ARRAY_DATA  , data: [114, -79, 124, -97, 34, 121, 16, -18} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.content.SharedPreferences r0 = r6.prefs(r7)     // Catch: java.lang.Throwable -> L92
            java.lang.String r2 = r6.today()     // Catch: java.lang.Throwable -> L92
            r3 = 15
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L92
            r4 = {x00aa: FILL_ARRAY_DATA  , data: [-27, 68, -81, -125, -64, -25, 11, 11, -26, 81, -125, -87, -41, -29, 22} // fill-array     // Catch: java.lang.Throwable -> L92
            byte[] r5 = new byte[r1]     // Catch: java.lang.Throwable -> L92
            r5 = {x00b6: FILL_ARRAY_DATA  , data: [-115, 38, -16, -10, -77, -126, 111, 84} // fill-array     // Catch: java.lang.Throwable -> L92
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L92
            r5 = 0
            java.lang.String r4 = r0.getString(r4, r5)     // Catch: java.lang.Throwable -> L92
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)     // Catch: java.lang.Throwable -> L92
            if (r4 != 0) goto L70
            android.content.SharedPreferences$Editor r4 = r0.edit()     // Catch: java.lang.Throwable -> L92
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L92
            r3 = {x00be: FILL_ARRAY_DATA  , data: [-107, -63, 83, -13, 26, -31, -114, -91, -106, -44, 127, -39, 13, -27, -109} // fill-array     // Catch: java.lang.Throwable -> L92
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L92
            r1 = {x00ca: FILL_ARRAY_DATA  , data: [-3, -93, 12, -122, 105, -124, -22, -6} // fill-array     // Catch: java.lang.Throwable -> L92
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r1 = r4.putString(r1, r2)     // Catch: java.lang.Throwable -> L92
            java.lang.String r3 = com.softworks.ytlite.Heartbeat.KEY_USED_KWS     // Catch: java.lang.Throwable -> L92
            java.util.Set r4 = kotlin.collections.SetsKt.setOf(r8)     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r1 = r1.putStringSet(r3, r4)     // Catch: java.lang.Throwable -> L92
            r1.apply()     // Catch: java.lang.Throwable -> L92
            goto L93
        L70:
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_USED_KWS     // Catch: java.lang.Throwable -> L92
            java.util.Set r3 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L92
            java.util.Set r1 = r0.getStringSet(r1, r3)     // Catch: java.lang.Throwable -> L92
            if (r1 != 0) goto L80
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L92
        L80:
            java.util.Set r1 = kotlin.collections.SetsKt.plus(r1, r8)     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r3 = r0.edit()     // Catch: java.lang.Throwable -> L92
            java.lang.String r4 = com.softworks.ytlite.Heartbeat.KEY_USED_KWS     // Catch: java.lang.Throwable -> L92
            android.content.SharedPreferences$Editor r3 = r3.putStringSet(r4, r1)     // Catch: java.lang.Throwable -> L92
            r3.apply()     // Catch: java.lang.Throwable -> L92
            goto L93
        L92:
            r0 = move-exception
        L93:
            return
    }

    public final void markVidPlayed(android.content.Context r11, java.lang.String r12) {
            r10 = this;
            java.lang.String r0 = "_day"
            java.lang.String r1 = "hb_vid_"
            r2 = 1
            byte[] r3 = new byte[r2]
            r4 = 86
            r5 = 0
            r3[r5] = r4
            r4 = 8
            byte[] r6 = new byte[r4]
            r6 = {x010a: FILL_ARRAY_DATA  , data: [53, 118, -112, -47, -58, -71, -82, 57} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            r3 = 3
            byte[] r3 = new byte[r3]
            r3 = {x0112: FILL_ARRAY_DATA  , data: [71, 44, -55} // fill-array
            byte[] r4 = new byte[r4]
            r4 = {x0118: FILL_ARRAY_DATA  , data: [49, 69, -83, -114, -55, -58, 74, 87} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            android.content.SharedPreferences r3 = r10.prefs(r11)     // Catch: java.lang.Throwable -> L108
            java.lang.String r4 = r10.today()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L108
            r6.<init>()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r1)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r12)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r0)     // Catch: java.lang.Throwable -> L108
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L108
            r7 = 0
            java.lang.String r6 = r3.getString(r6, r7)     // Catch: java.lang.Throwable -> L108
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)     // Catch: java.lang.Throwable -> L108
            java.lang.String r7 = "_last"
            java.lang.String r8 = "_count"
            if (r6 != 0) goto Lb0
            android.content.SharedPreferences$Editor r5 = r3.edit()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L108
            r6.<init>()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r1)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r12)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r0 = r6.append(r0)     // Catch: java.lang.Throwable -> L108
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L108
            android.content.SharedPreferences$Editor r0 = r5.putString(r0, r4)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L108
            r5.<init>()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r5 = r5.append(r1)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r5 = r5.append(r12)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r5 = r5.append(r8)     // Catch: java.lang.Throwable -> L108
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L108
            android.content.SharedPreferences$Editor r0 = r0.putInt(r5, r2)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L108
            r2.<init>()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r1 = r2.append(r1)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r1 = r1.append(r12)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r1 = r1.append(r7)     // Catch: java.lang.Throwable -> L108
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L108
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L108
            android.content.SharedPreferences$Editor r0 = r0.putLong(r1, r5)     // Catch: java.lang.Throwable -> L108
            r0.apply()     // Catch: java.lang.Throwable -> L108
            goto L109
        Lb0:
            android.content.SharedPreferences$Editor r0 = r3.edit()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L108
            r6.<init>()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r1)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r12)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r6 = r6.append(r8)     // Catch: java.lang.Throwable -> L108
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L108
            r9.<init>()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r9 = r9.append(r1)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r9 = r9.append(r12)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r8 = r9.append(r8)     // Catch: java.lang.Throwable -> L108
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L108
            int r5 = r3.getInt(r8, r5)     // Catch: java.lang.Throwable -> L108
            int r5 = r5 + r2
            android.content.SharedPreferences$Editor r0 = r0.putInt(r6, r5)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L108
            r2.<init>()     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r1 = r2.append(r1)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r1 = r1.append(r12)     // Catch: java.lang.Throwable -> L108
            java.lang.StringBuilder r1 = r1.append(r7)     // Catch: java.lang.Throwable -> L108
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L108
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L108
            android.content.SharedPreferences$Editor r0 = r0.putLong(r1, r5)     // Catch: java.lang.Throwable -> L108
            r0.apply()     // Catch: java.lang.Throwable -> L108
            goto L109
        L108:
            r0 = move-exception
        L109:
            return
    }

    public final void registerSession(android.content.Context r8) {
            r7 = this;
            r0 = 1
            byte[] r1 = new byte[r0]
            r2 = -128(0xffffffffffffff80, float:NaN)
            r3 = 0
            r1[r3] = r2
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0070: FILL_ARRAY_DATA  , data: [-29, 99, -48, 93, 96, 46, 40, -103} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            android.content.SharedPreferences r1 = r7.prefs(r8)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r2 = r7.today()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r4 = com.softworks.ytlite.Heartbeat.KEY_DAY     // Catch: java.lang.Throwable -> L6e
            r5 = 0
            java.lang.String r4 = r1.getString(r4, r5)     // Catch: java.lang.Throwable -> L6e
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)     // Catch: java.lang.Throwable -> L6e
            if (r4 != 0) goto L59
        L2d:
            java.util.Random r3 = new java.util.Random     // Catch: java.lang.Throwable -> L6e
            r3.<init>()     // Catch: java.lang.Throwable -> L6e
            int r3 = r3.nextInt()     // Catch: java.lang.Throwable -> L6e
            int r3 = java.lang.Math.abs(r3)     // Catch: java.lang.Throwable -> L6e
            int r3 = r3 % 3
            int r3 = r3 + 2
            android.content.SharedPreferences$Editor r4 = r1.edit()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = com.softworks.ytlite.Heartbeat.KEY_DAY     // Catch: java.lang.Throwable -> L6e
            android.content.SharedPreferences$Editor r4 = r4.putString(r5, r2)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = com.softworks.ytlite.Heartbeat.KEY_DAY_TARGET     // Catch: java.lang.Throwable -> L6e
            android.content.SharedPreferences$Editor r4 = r4.putInt(r5, r3)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = com.softworks.ytlite.Heartbeat.KEY_COUNT     // Catch: java.lang.Throwable -> L6e
            android.content.SharedPreferences$Editor r0 = r4.putInt(r5, r0)     // Catch: java.lang.Throwable -> L6e
            r0.apply()     // Catch: java.lang.Throwable -> L6e
            goto L6f
        L59:
            android.content.SharedPreferences$Editor r4 = r1.edit()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = com.softworks.ytlite.Heartbeat.KEY_COUNT     // Catch: java.lang.Throwable -> L6e
            java.lang.String r6 = com.softworks.ytlite.Heartbeat.KEY_COUNT     // Catch: java.lang.Throwable -> L6e
            int r3 = r1.getInt(r6, r3)     // Catch: java.lang.Throwable -> L6e
            int r3 = r3 + r0
            android.content.SharedPreferences$Editor r0 = r4.putInt(r5, r3)     // Catch: java.lang.Throwable -> L6e
            r0.apply()     // Catch: java.lang.Throwable -> L6e
            goto L6f
        L6e:
            r0 = move-exception
        L6f:
            return
    }

    public final void resetUsedKeywords(android.content.Context r5) {
            r4 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = -22
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x005a: FILL_ARRAY_DATA  , data: [-119, -124, 120, -50, -78, -105, 34, -76} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.SharedPreferences r0 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L57
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L57
            java.lang.String r2 = com.softworks.ytlite.Heartbeat.KEY_USED_KWS     // Catch: java.lang.Throwable -> L57
            android.content.SharedPreferences$Editor r0 = r0.remove(r2)     // Catch: java.lang.Throwable -> L57
            r2 = 15
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L57
            r2 = {x0062: FILL_ARRAY_DATA  , data: [16, -105, -78, 94, 92, -15, -121, 27, 19, -126, -98, 116, 75, -11, -102} // fill-array     // Catch: java.lang.Throwable -> L57
            byte[] r3 = new byte[r1]     // Catch: java.lang.Throwable -> L57
            r3 = {x006e: FILL_ARRAY_DATA  , data: [120, -11, -19, 43, 47, -108, -29, 68} // fill-array     // Catch: java.lang.Throwable -> L57
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L57
            android.content.SharedPreferences$Editor r0 = r0.remove(r2)     // Catch: java.lang.Throwable -> L57
            java.lang.String r2 = com.softworks.ytlite.Heartbeat.KEY_USED_BROWSE_KWS     // Catch: java.lang.Throwable -> L57
            android.content.SharedPreferences$Editor r0 = r0.remove(r2)     // Catch: java.lang.Throwable -> L57
            r2 = 22
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L57
            r2 = {x0076: FILL_ARRAY_DATA  , data: [81, 41, 93, -45, 97, -43, -38, 82, 91, 57, 109, -47, 97, -43, -31, 102, 78, 56, 93, -62, 115, -55} // fill-array     // Catch: java.lang.Throwable -> L57
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L57
            r1 = {x0086: FILL_ARRAY_DATA  , data: [57, 75, 2, -90, 18, -80, -66, 13} // fill-array     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)     // Catch: java.lang.Throwable -> L57
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> L57
            r0.apply()     // Catch: java.lang.Throwable -> L57
            goto L58
        L57:
            r0 = move-exception
        L58:
            return
    }

    public final java.util.Set<java.lang.String> usedBrowseKeywords(android.content.Context r5) {
            r4 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 56
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0056: FILL_ARRAY_DATA  , data: [91, 116, 41, 6, -4, 78, 72, 108} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.SharedPreferences r0 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = r4.today()     // Catch: java.lang.Throwable -> L50
            r3 = 22
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L50
            r3 = {x005e: FILL_ARRAY_DATA  , data: [0, -35, 19, 77, -2, -74, 32, -55, 10, -51, 35, 79, -2, -74, 27, -3, 31, -52, 19, 92, -20, -86} // fill-array     // Catch: java.lang.Throwable -> L50
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L50
            r1 = {x006e: FILL_ARRAY_DATA  , data: [104, -65, 76, 56, -115, -45, 68, -106} // fill-array     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)     // Catch: java.lang.Throwable -> L50
            r3 = 0
            java.lang.String r1 = r0.getString(r1, r3)     // Catch: java.lang.Throwable -> L50
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L3f
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L50
            goto L4f
        L3f:
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_USED_BROWSE_KWS     // Catch: java.lang.Throwable -> L50
            java.util.Set r3 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L50
            java.util.Set r1 = r0.getStringSet(r1, r3)     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L4f
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L50
        L4f:
            goto L55
        L50:
            r0 = move-exception
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()
        L55:
            return r1
    }

    public final java.util.Set<java.lang.String> usedKeywords(android.content.Context r5) {
            r4 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 37
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0056: FILL_ARRAY_DATA  , data: [70, -44, 10, -20, -125, -32, -13, 97} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.SharedPreferences r0 = r4.prefs(r5)     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = r4.today()     // Catch: java.lang.Throwable -> L50
            r3 = 15
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L50
            r3 = {x005e: FILL_ARRAY_DATA  , data: [-28, -100, -90, 88, -43, -16, -116, 33, -25, -119, -118, 114, -62, -12, -111} // fill-array     // Catch: java.lang.Throwable -> L50
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L50
            r1 = {x006a: FILL_ARRAY_DATA  , data: [-116, -2, -7, 45, -90, -107, -24, 126} // fill-array     // Catch: java.lang.Throwable -> L50
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)     // Catch: java.lang.Throwable -> L50
            r3 = 0
            java.lang.String r1 = r0.getString(r1, r3)     // Catch: java.lang.Throwable -> L50
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L3f
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L50
            goto L4f
        L3f:
            java.lang.String r1 = com.softworks.ytlite.Heartbeat.KEY_USED_KWS     // Catch: java.lang.Throwable -> L50
            java.util.Set r3 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L50
            java.util.Set r1 = r0.getStringSet(r1, r3)     // Catch: java.lang.Throwable -> L50
            if (r1 != 0) goto L4f
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L50
        L4f:
            goto L55
        L50:
            r0 = move-exception
            java.util.Set r1 = kotlin.collections.SetsKt.emptySet()
        L55:
            return r1
    }

    public final int vidCountToday(android.content.Context r6, java.lang.String r7) {
            r5 = this;
            java.lang.String r0 = "hb_vid_"
            r1 = 1
            byte[] r1 = new byte[r1]
            r2 = -1
            r3 = 0
            r1[r3] = r2
            r2 = 8
            byte[] r4 = new byte[r2]
            r4 = {x0074: FILL_ARRAY_DATA  , data: [-100, -114, 38, 2, -124, -102, -14, 117} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            r1 = 3
            byte[] r1 = new byte[r1]
            r1 = {x007c: FILL_ARRAY_DATA  , data: [4, -63, -110} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x0082: FILL_ARRAY_DATA  , data: [114, -88, -10, 8, -79, -36, 94, -50} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            android.content.SharedPreferences r1 = r5.prefs(r6)     // Catch: java.lang.Throwable -> L72
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r2.<init>()     // Catch: java.lang.Throwable -> L72
            java.lang.StringBuilder r2 = r2.append(r0)     // Catch: java.lang.Throwable -> L72
            java.lang.StringBuilder r2 = r2.append(r7)     // Catch: java.lang.Throwable -> L72
            java.lang.String r4 = "_day"
            java.lang.StringBuilder r2 = r2.append(r4)     // Catch: java.lang.Throwable -> L72
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L72
            r4 = 0
            java.lang.String r2 = r1.getString(r2, r4)     // Catch: java.lang.Throwable -> L72
            java.lang.String r4 = r5.today()     // Catch: java.lang.Throwable -> L72
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)     // Catch: java.lang.Throwable -> L72
            if (r2 != 0) goto L55
            goto L71
        L55:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L72
            r2.<init>()     // Catch: java.lang.Throwable -> L72
            java.lang.StringBuilder r0 = r2.append(r0)     // Catch: java.lang.Throwable -> L72
            java.lang.StringBuilder r0 = r0.append(r7)     // Catch: java.lang.Throwable -> L72
            java.lang.String r2 = "_count"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L72
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L72
            int r0 = r1.getInt(r0, r3)     // Catch: java.lang.Throwable -> L72
            r3 = r0
        L71:
            goto L73
        L72:
            r0 = move-exception
        L73:
            return r3
    }

    public final int vidDayTarget(android.content.Context r10, java.lang.String r11) {
            r9 = this;
            java.lang.String r0 = "_day"
            java.lang.String r1 = "hb_vid_"
            r2 = 1
            byte[] r3 = new byte[r2]
            r4 = 0
            r5 = -31
            r3[r4] = r5
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x00c2: FILL_ARRAY_DATA  , data: [-126, 76, -116, -78, 14, 23, -92, -57} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            r3 = 3
            byte[] r3 = new byte[r3]
            r3 = {x00ca: FILL_ARRAY_DATA  , data: [30, -75, 120} // fill-array
            byte[] r4 = new byte[r4]
            r4 = {x00d0: FILL_ARRAY_DATA  , data: [104, -36, 28, 51, 45, 36, 88, -3} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            android.content.SharedPreferences r3 = r9.prefs(r10)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r4 = r9.today()     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbf
            r5.<init>()     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r5 = r5.append(r1)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r5 = r5.append(r11)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> Lbf
            r6 = 0
            java.lang.String r5 = r3.getString(r5, r6)     // Catch: java.lang.Throwable -> Lbf
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r4)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r6 = "_target"
            if (r5 != 0) goto La4
        L58:
            java.util.Random r5 = new java.util.Random     // Catch: java.lang.Throwable -> Lbf
            r5.<init>()     // Catch: java.lang.Throwable -> Lbf
            int r5 = r5.nextInt()     // Catch: java.lang.Throwable -> Lbf
            int r5 = java.lang.Math.abs(r5)     // Catch: java.lang.Throwable -> Lbf
            int r5 = r5 % 2
            int r5 = r5 + r2
            android.content.SharedPreferences$Editor r7 = r3.edit()     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbf
            r8.<init>()     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r8 = r8.append(r1)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r8 = r8.append(r11)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r0 = r8.append(r0)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lbf
            android.content.SharedPreferences$Editor r0 = r7.putString(r0, r4)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbf
            r7.<init>()     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r1 = r7.append(r1)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r1 = r1.append(r11)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r1 = r1.append(r6)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lbf
            android.content.SharedPreferences$Editor r0 = r0.putInt(r1, r5)     // Catch: java.lang.Throwable -> Lbf
            r0.apply()     // Catch: java.lang.Throwable -> Lbf
            r2 = r5
            goto Lbe
        La4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbf
            r0.<init>()     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r0 = r0.append(r11)     // Catch: java.lang.Throwable -> Lbf
            java.lang.StringBuilder r0 = r0.append(r6)     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lbf
            int r0 = r3.getInt(r0, r2)     // Catch: java.lang.Throwable -> Lbf
            r2 = r0
        Lbe:
            goto Lc0
        Lbf:
            r0 = move-exception
        Lc0:
            return r2
    }

    public final long vidLastPlay(android.content.Context r6, java.lang.String r7) {
            r5 = this;
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 11
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x004e: FILL_ARRAY_DATA  , data: [104, -61, 12, 86, -58, -99, 22, 99} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x0056: FILL_ARRAY_DATA  , data: [20, -46, 36} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x005c: FILL_ARRAY_DATA  , data: [98, -69, 64, 66, 114, 46, 64, 124} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 0
            android.content.SharedPreferences r2 = r5.prefs(r6)     // Catch: java.lang.Throwable -> L4c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r3.<init>()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r4 = "hb_vid_"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L4c
            java.lang.StringBuilder r3 = r3.append(r7)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r4 = "_last"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L4c
            long r0 = r2.getLong(r3, r0)     // Catch: java.lang.Throwable -> L4c
            goto L4d
        L4c:
            r2 = move-exception
        L4d:
            return r0
    }
}
