package com.softworks.ytlite;
/* compiled from: q.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/softworks/ytlite/q;", "", "()V", "KEY_EMAIL", "", "KEY_SIGNED_IN", "PREFS", "TAG", "checkInFlight", "", "probeDomains", "", "[Ljava/lang/String;", "clearSignedIn", "", "context", "Landroid/content/Context;", "hasSessionCookie", "markSignedIn", "email", "requiresLogin", "showLogin", "signedEmail", "wasSignedIn", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class q {
    public static final com.softworks.ytlite.q INSTANCE = null;
    private static final java.lang.String KEY_EMAIL = null;
    private static final java.lang.String KEY_SIGNED_IN = null;
    private static final java.lang.String PREFS = null;
    private static final java.lang.String TAG = null;
    private static volatile boolean checkInFlight;
    private static final java.lang.String[] probeDomains = null;

    static {
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 93
            r0[r1] = r2
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x008a: FILL_ARRAY_DATA  , data: [44, 62, 96, 113, 97, -20, -10, -114} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.q.TAG = r0
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x0092: FILL_ARRAY_DATA  , data: [1, -43, 53, -55, 9, -45, -34, 36, 25, -33} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x009c: FILL_ARRAY_DATA  , data: [109, -70, 82, -96, 103, -116, -71, 69} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.q.PREFS = r0
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x00a4: FILL_ARRAY_DATA  , data: [0, -7, -52, -23, -42, 120, 31, -99, 29} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00ae: FILL_ARRAY_DATA  , data: [115, -112, -85, -121, -77, 28, 64, -12} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.q.KEY_SIGNED_IN = r0
            r0 = 12
            byte[] r2 = new byte[r0]
            r2 = {x00b6: FILL_ARRAY_DATA  , data: [-78, 33, 85, 110, -98, 105, -77, 94, -84, 41, 91, 108} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x00c0: FILL_ARRAY_DATA  , data: [-63, 72, 50, 0, -5, 13, -20, 59} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            com.softworks.ytlite.q.KEY_EMAIL = r2
            com.softworks.ytlite.q r2 = new com.softworks.ytlite.q
            r2.<init>()
            com.softworks.ytlite.q.INSTANCE = r2
            r2 = 13
            byte[] r2 = new byte[r2]
            r2 = {x00c8: FILL_ARRAY_DATA  , data: [48, -115, 48, -19, 94, -39, 25, 25, 56, -115, 42, -19, 70} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x00d4: FILL_ARRAY_DATA  , data: [93, -93, 73, -126, 43, -83, 108, 123} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            r3 = 11
            byte[] r3 = new byte[r3]
            r3 = {x00dc: FILL_ARRAY_DATA  , data: [-106, 30, 81, 105, 13, -123, -86, -78, -116, 30, 73} // fill-array
            byte[] r4 = new byte[r1]
            r4 = {x00e6: FILL_ARRAY_DATA  , data: [-17, 113, 36, 29, 120, -25, -49, -100} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            byte[] r0 = new byte[r0]
            r0 = {x00ee: FILL_ARRAY_DATA  , data: [33, 13, -12, 1, -60, -127, -59, 70, 33, 23, -12, 25} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00f8: FILL_ARRAY_DATA  , data: [15, 116, -101, 116, -80, -12, -89, 35} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0}
            com.softworks.ytlite.q.probeDomains = r0
            return
    }

    private q() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void clearSignedIn(android.content.Context r4) {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0034: FILL_ARRAY_DATA  , data: [30, -123, 53, 63, 59, -115, -60} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x003c: FILL_ARRAY_DATA  , data: [125, -22, 91, 75, 94, -11, -80, 62} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = com.softworks.ytlite.q.PREFS     // Catch: java.lang.Throwable -> L32
            r1 = 0
            android.content.SharedPreferences r0 = r4.getSharedPreferences(r0, r1)     // Catch: java.lang.Throwable -> L32
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L32
            java.lang.String r2 = com.softworks.ytlite.q.KEY_SIGNED_IN     // Catch: java.lang.Throwable -> L32
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r2, r1)     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = com.softworks.ytlite.q.KEY_EMAIL     // Catch: java.lang.Throwable -> L32
            java.lang.String r2 = ""
            android.content.SharedPreferences$Editor r0 = r0.putString(r1, r2)     // Catch: java.lang.Throwable -> L32
            r0.apply()     // Catch: java.lang.Throwable -> L32
            goto L33
        L32:
            r0 = move-exception
        L33:
            return
    }

    public final boolean hasSessionCookie(android.content.Context r17) {
            r16 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x00f6: FILL_ARRAY_DATA  , data: [28, 4, -109, -37, -43, 4, 12} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00fe: FILL_ARRAY_DATA  , data: [127, 107, -3, -81, -80, 124, 120, -61} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r2 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r3 = 0
            android.webkit.CookieManager r0 = android.webkit.CookieManager.getInstance()     // Catch: java.lang.Throwable -> Ld7
            java.lang.String[] r4 = com.softworks.ytlite.q.probeDomains     // Catch: java.lang.Throwable -> Ld7
            int r5 = r4.length     // Catch: java.lang.Throwable -> Ld7
            r6 = r3
        L20:
            r7 = 3
            r8 = 0
            r9 = 2
            r10 = 1
            if (r6 >= r5) goto L86
            r11 = r4[r6]     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r12 = r0.getCookie(r11)     // Catch: java.lang.Throwable -> Ld7
            if (r12 == 0) goto L4a
            r13 = r12
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13     // Catch: java.lang.Throwable -> Ld7
            r14 = 10
            byte[] r14 = new byte[r14]     // Catch: java.lang.Throwable -> Ld7
            r14 = {x0106: FILL_ARRAY_DATA  , data: [67, 37, -25, 114, 88, -4, -112, -116, 73, 37} // fill-array     // Catch: java.lang.Throwable -> Ld7
            byte[] r15 = new byte[r1]     // Catch: java.lang.Throwable -> Ld7
            r15 = {x0110: FILL_ARRAY_DATA  , data: [15, 106, -96, 59, 22, -93, -39, -62} // fill-array     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r14, r15)     // Catch: java.lang.Throwable -> Ld7
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14     // Catch: java.lang.Throwable -> Ld7
            boolean r13 = kotlin.text.StringsKt.contains$default(r13, r14, r3, r9, r8)     // Catch: java.lang.Throwable -> Ld7
            if (r13 == 0) goto L4a
            return r10
        L4a:
            if (r12 == 0) goto L66
            r13 = r12
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13     // Catch: java.lang.Throwable -> Ld7
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> Ld7
            r7 = {x0118: FILL_ARRAY_DATA  , data: [51, -76, -20} // fill-array     // Catch: java.lang.Throwable -> Ld7
            byte[] r14 = new byte[r1]     // Catch: java.lang.Throwable -> Ld7
            r14 = {x011e: FILL_ARRAY_DATA  , data: [96, -3, -88, 118, 109, -118, -58, 63} // fill-array     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r14)     // Catch: java.lang.Throwable -> Ld7
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Throwable -> Ld7
            boolean r7 = kotlin.text.StringsKt.contains$default(r13, r7, r3, r9, r8)     // Catch: java.lang.Throwable -> Ld7
            if (r7 == 0) goto L66
            return r10
        L66:
            if (r12 == 0) goto L83
            r7 = r12
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Throwable -> Ld7
            r13 = 5
            byte[] r13 = new byte[r13]     // Catch: java.lang.Throwable -> Ld7
            r13 = {x0126: FILL_ARRAY_DATA  , data: [32, 13, 114, -22, -58} // fill-array     // Catch: java.lang.Throwable -> Ld7
            byte[] r14 = new byte[r1]     // Catch: java.lang.Throwable -> Ld7
            r14 = {x012e: FILL_ARRAY_DATA  , data: [115, 68, 54, -87, -123, 0, -109, 30} // fill-array     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)     // Catch: java.lang.Throwable -> Ld7
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13     // Catch: java.lang.Throwable -> Ld7
            boolean r7 = kotlin.text.StringsKt.contains$default(r7, r13, r3, r9, r8)     // Catch: java.lang.Throwable -> Ld7
            if (r7 == 0) goto L83
            return r10
        L83:
            int r6 = r6 + 1
            goto L20
        L86:
            java.lang.String[] r4 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> Ld7
            r5 = 11
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> Ld7
            r5 = {x0136: FILL_ARRAY_DATA  , data: [27, -33, 86, -84, -101, 17, -55, 72, 1, -33, 78} // fill-array     // Catch: java.lang.Throwable -> Ld7
            byte[] r6 = new byte[r1]     // Catch: java.lang.Throwable -> Ld7
            r6 = {x0140: FILL_ARRAY_DATA  , data: [98, -80, 35, -40, -18, 115, -84, 102} // fill-array     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Throwable -> Ld7
            r4[r3] = r5     // Catch: java.lang.Throwable -> Ld7
            r5 = 15
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> Ld7
            r5 = {x0148: FILL_ARRAY_DATA  , data: [110, -108, -36, 100, 103, 28, 15, 3, 108, -127, -50, 100, 125, 28, 23} // fill-array     // Catch: java.lang.Throwable -> Ld7
            byte[] r6 = new byte[r1]     // Catch: java.lang.Throwable -> Ld7
            r6 = {x0154: FILL_ARRAY_DATA  , data: [25, -29, -85, 74, 30, 115, 122, 119} // fill-array     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Throwable -> Ld7
            r4[r10] = r5     // Catch: java.lang.Throwable -> Ld7
            int r5 = r4.length     // Catch: java.lang.Throwable -> Ld7
            r6 = r3
        Lae:
            if (r6 >= r5) goto Ld5
            r11 = r4[r6]     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r12 = r0.getCookie(r11)     // Catch: java.lang.Throwable -> Ld7
            if (r12 == 0) goto Ld2
            r13 = r12
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13     // Catch: java.lang.Throwable -> Ld7
            byte[] r14 = new byte[r7]     // Catch: java.lang.Throwable -> Ld7
            r14 = {x015c: FILL_ARRAY_DATA  , data: [108, 120, 66} // fill-array     // Catch: java.lang.Throwable -> Ld7
            byte[] r15 = new byte[r1]     // Catch: java.lang.Throwable -> Ld7
            r15 = {x0162: FILL_ARRAY_DATA  , data: [63, 49, 6, -114, -2, -66, -7, -32} // fill-array     // Catch: java.lang.Throwable -> Ld7
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r14, r15)     // Catch: java.lang.Throwable -> Ld7
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14     // Catch: java.lang.Throwable -> Ld7
            boolean r13 = kotlin.text.StringsKt.contains$default(r13, r14, r3, r9, r8)     // Catch: java.lang.Throwable -> Ld7
            if (r13 == 0) goto Ld2
            return r10
        Ld2:
            int r6 = r6 + 1
            goto Lae
        Ld5:
            goto Lf5
        Ld7:
            r0 = move-exception
            java.lang.String r1 = com.softworks.ytlite.q.TAG
            java.lang.String r4 = r0.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "cookie probe failed: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.w(r1, r4)
        Lf5:
            return r3
    }

    public final void markSignedIn(android.content.Context r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = ""
            r1 = 7
            byte[] r1 = new byte[r1]
            r1 = {x0062: FILL_ARRAY_DATA  , data: [14, -49, 15, 44, -68, 38, -41} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x006a: FILL_ARRAY_DATA  , data: [109, -96, 97, 88, -39, 94, -93, -38} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r1 = com.softworks.ytlite.q.PREFS     // Catch: java.lang.Throwable -> L3d
            r2 = 0
            android.content.SharedPreferences r1 = r5.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> L3d
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = com.softworks.ytlite.q.KEY_SIGNED_IN     // Catch: java.lang.Throwable -> L3d
            r3 = 1
            android.content.SharedPreferences$Editor r1 = r1.putBoolean(r2, r3)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = com.softworks.ytlite.q.KEY_EMAIL     // Catch: java.lang.Throwable -> L3d
            if (r6 != 0) goto L2f
            r3 = r0
            goto L30
        L2f:
            r3 = r6
        L30:
            android.content.SharedPreferences$Editor r1 = r1.putString(r2, r3)     // Catch: java.lang.Throwable -> L3d
            r1.apply()     // Catch: java.lang.Throwable -> L3d
            com.softworks.ytlite.UsageSync r1 = com.softworks.ytlite.UsageSync.INSTANCE     // Catch: java.lang.Throwable -> L3d
            r1.reportLogin(r5, r6)     // Catch: java.lang.Throwable -> L3d
            goto L3e
        L3d:
            r1 = move-exception
        L3e:
            java.lang.String r1 = com.softworks.ytlite.q.TAG
            if (r6 != 0) goto L43
            goto L44
        L43:
            r0 = r6
        L44:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "signed-in marked (email="
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = ")"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.i(r1, r0)
            return
    }

    public final boolean requiresLogin(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0022: FILL_ARRAY_DATA  , data: [-93, -75, -34, -30, 102, 60, -104} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x002a: FILL_ARRAY_DATA  , data: [-64, -38, -80, -106, 3, 68, -20, -25} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r2.wasSignedIn(r3)
            r1 = 1
            if (r0 != 0) goto L1c
            return r1
        L1c:
            boolean r0 = r2.hasSessionCookie(r3)
            r0 = r0 ^ r1
            return r0
    }

    public final void showLogin(android.content.Context r6) {
            r5 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x005c: FILL_ARRAY_DATA  , data: [-6, -108, -96, -60, -110, 36, 55} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0064: FILL_ARRAY_DATA  , data: [-103, -5, -50, -80, -9, 92, 67, 77} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.content.Intent r0 = new android.content.Intent     // Catch: java.lang.Throwable -> L3e
            java.lang.Class<x9.q4.c> r2 = x9.q4.c.class
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L3e
            r2 = r0
            r3 = 0
            r4 = 335544320(0x14000000, float:6.4623485E-27)
            r2.addFlags(r4)     // Catch: java.lang.Throwable -> L3e
            r6.startActivity(r0)     // Catch: java.lang.Throwable -> L3e
            java.lang.String r2 = com.softworks.ytlite.q.TAG     // Catch: java.lang.Throwable -> L3e
            r3 = 27
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L3e
            r3 = {x006c: FILL_ARRAY_DATA  , data: [20, -25, 118, 65, -28, -18, 73, -25, 12, -19, 49, 91, -23, -68, 75, -29, 22, -88, 99, 77, -5, -69, 75, -11, 12, -19, 117} // fill-array     // Catch: java.lang.Throwable -> L3e
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L3e
            r1 = {x007e: FILL_ARRAY_DATA  , data: [120, -120, 17, 40, -118, -50, 46, -122} // fill-array     // Catch: java.lang.Throwable -> L3e
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)     // Catch: java.lang.Throwable -> L3e
            android.util.Log.i(r2, r1)     // Catch: java.lang.Throwable -> L3e
            goto L5b
        L3e:
            r0 = move-exception
            java.lang.String r1 = com.softworks.ytlite.q.TAG
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "could not open login screen: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r1, r2)
        L5b:
            return
    }

    public final java.lang.String signedEmail(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = ""
            r1 = 7
            byte[] r1 = new byte[r1]
            r1 = {x002c: FILL_ARRAY_DATA  , data: [118, 29, 62, 82, -77, 35, 54} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0034: FILL_ARRAY_DATA  , data: [21, 114, 80, 38, -42, 91, 66, -13} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = com.softworks.ytlite.q.PREFS     // Catch: java.lang.Throwable -> L29
            r2 = 0
            android.content.SharedPreferences r1 = r4.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = com.softworks.ytlite.q.KEY_EMAIL     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = r1.getString(r2, r0)     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto L27
            goto L28
        L27:
            r0 = r1
        L28:
            goto L2b
        L29:
            r1 = move-exception
        L2b:
            return r0
    }

    public final boolean wasSignedIn(android.content.Context r4) {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0026: FILL_ARRAY_DATA  , data: [111, -126, -52, -57, -21, -53, 65} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x002e: FILL_ARRAY_DATA  , data: [12, -19, -94, -77, -114, -77, 53, -128} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            java.lang.String r1 = com.softworks.ytlite.q.PREFS     // Catch: java.lang.Throwable -> L23
            android.content.SharedPreferences r1 = r4.getSharedPreferences(r1, r0)     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = com.softworks.ytlite.q.KEY_SIGNED_IN     // Catch: java.lang.Throwable -> L23
            boolean r0 = r1.getBoolean(r2, r0)     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
            r1 = move-exception
        L25:
            return r0
    }
}
