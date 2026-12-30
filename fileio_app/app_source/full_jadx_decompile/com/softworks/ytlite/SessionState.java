package com.softworks.ytlite;
/* compiled from: SessionState.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u000e\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#J\u0012\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\"\u001a\u00020#H\u0002J\u0012\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020\u0004H\u0002J\u0006\u0010'\u001a\u00020\rJ\u000e\u0010(\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#J\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#J\u0018\u0010*\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#2\b\u0010+\u001a\u0004\u0018\u00010\u0004J\u0018\u0010,\u001a\n \u0013*\u0004\u0018\u00010-0-2\u0006\u0010.\u001a\u00020#H\u0002J\u001c\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0004002\u0006\u0010\"\u001a\u00020#J\u000e\u00101\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u001e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/softworks/ytlite/SessionState;", "", "()V", "KEY_LEASE", "", "MAIN_WAIT_MS", "", "MIN_ATTEMPT_GAP_MS", "PREFS", "REFRESH_EVERY_MS", "REFRESH_MARGIN_MS", "TAG", "<set-?>", "", "expired", "getExpired", "()Z", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "lastAttemptMs", "lastFetchMs", "lock", "modified", "getModified", "redirectUrl", "getRedirectUrl", "()Ljava/lang/String;", "restored", "applyStatus", "", "status", "", "ensureActive", "context", "Landroid/content/Context;", "fetchEnvelope", "httpGet", "urlStr", "isModified", "loadCached", "onProcessStart", "openRedirect", "link", "prefs", "Landroid/content/SharedPreferences;", "c", "refresh", "Lkotlin/Pair;", "restore", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class SessionState {
    public static final com.softworks.ytlite.SessionState INSTANCE = null;
    private static final java.lang.String KEY_LEASE = null;
    private static final long MAIN_WAIT_MS = 4000;
    private static final long MIN_ATTEMPT_GAP_MS = 8000;
    private static final java.lang.String PREFS = null;
    private static final long REFRESH_EVERY_MS = 480000;
    private static final long REFRESH_MARGIN_MS = 120000;
    private static final java.lang.String TAG = null;
    private static volatile boolean expired;
    private static final java.util.concurrent.ExecutorService io = null;
    private static volatile long lastAttemptMs;
    private static volatile long lastFetchMs;
    private static final java.lang.Object lock = null;
    private static volatile boolean modified;
    private static volatile java.lang.String redirectUrl;
    private static volatile boolean restored;

    public static /* synthetic */ java.lang.String $r8$lambda$FrUjwXaAqBy1PaeasENJhTmwuyQ(java.lang.String r0) {
            java.lang.String r0 = fetchEnvelope$lambda$7(r0)
            return r0
    }

    public static /* synthetic */ void $r8$lambda$JoB59rUON4eLfjJ4TUVbti2l0dk(android.content.Context r0) {
            onProcessStart$lambda$3(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$L1N_qxP71SKfkAg_4SEGTFdnHzw(android.content.Context r0) {
            ensureActive$lambda$6$lambda$5(r0)
            return
    }

    public static /* synthetic */ java.lang.Thread $r8$lambda$X56vAStlAHu6lm4JYtrpuy0vcBU(java.lang.Runnable r0) {
            java.lang.Thread r0 = io$lambda$1(r0)
            return r0
    }

    static {
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x005a: FILL_ARRAY_DATA  , data: [-17, -105, -40, 90, -96, 68, -113, -125, -56, -109, -33, 76} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0064: FILL_ARRAY_DATA  , data: [-68, -14, -85, 41, -55, 43, -31, -48} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.SessionState.TAG = r0
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x006c: FILL_ARRAY_DATA  , data: [-115, 127, 119, 5, -89, -42, 13, 6, -98, 123} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0076: FILL_ARRAY_DATA  , data: [-22, 30, 3, 96, -8, -91, 121, 103} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.SessionState.PREFS = r0
            r0 = 1
            byte[] r2 = new byte[r0]
            r3 = 0
            r4 = 84
            r2[r3] = r4
            byte[] r1 = new byte[r1]
            r1 = {x007e: FILL_ARRAY_DATA  , data: [56, 105, -123, -76, 109, -38, -82, 48} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            com.softworks.ytlite.SessionState.KEY_LEASE = r1
            com.softworks.ytlite.SessionState r1 = new com.softworks.ytlite.SessionState
            r1.<init>()
            com.softworks.ytlite.SessionState.INSTANCE = r1
            com.softworks.ytlite.SessionState.expired = r0
            java.lang.String r0 = ""
            com.softworks.ytlite.SessionState.redirectUrl = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.softworks.ytlite.SessionState.lock = r0
            com.softworks.ytlite.SessionState$$ExternalSyntheticLambda2 r0 = new com.softworks.ytlite.SessionState$$ExternalSyntheticLambda2
            r0.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newCachedThreadPool(r0)
            com.softworks.ytlite.SessionState.io = r0
            return
    }

    private SessionState() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void applyStatus(int r5) {
            r4 = this;
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            int r0 = r0.a2()
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 != r1) goto Ld
            r0 = r2
            goto Le
        Ld:
            r0 = r3
        Le:
            com.softworks.ytlite.SessionState.modified = r0
            if (r5 == 0) goto L13
            goto L14
        L13:
            r2 = r3
        L14:
            com.softworks.ytlite.SessionState.expired = r2
            boolean r0 = com.softworks.ytlite.SessionState.expired
            if (r0 == 0) goto L2f
            boolean r0 = com.softworks.ytlite.SessionState.modified
            if (r0 != 0) goto L2f
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            java.lang.String r0 = r0.a5()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            goto L31
        L2f:
            java.lang.String r0 = ""
        L31:
            com.softworks.ytlite.SessionState.redirectUrl = r0
            return
    }

    private static final void ensureActive$lambda$6$lambda$5(android.content.Context r2) {
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [-13, -9, -19, 9} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0022: FILL_ARRAY_DATA  , data: [-41, -106, -99, 121, 73, 120, -30, -18} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L1a
            r0.refresh(r2)     // Catch: java.lang.Throwable -> L1a
            goto L1b
        L1a:
            r0 = move-exception
        L1b:
            return
    }

    private final java.lang.String fetchEnvelope(android.content.Context r8) {
            r7 = this;
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            r1 = 0
            java.lang.String r0 = r0.a8(r8, r1)
            r1 = 0
            if (r0 != 0) goto Lb
            return r1
        Lb:
            com.softworks.ytlite.SessionState$$ExternalSyntheticLambda1 r2 = new com.softworks.ytlite.SessionState$$ExternalSyntheticLambda1
            r2.<init>(r0)
            android.os.Looper r3 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L44
            android.os.Looper r4 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L44
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)     // Catch: java.lang.Throwable -> L44
            if (r3 == 0) goto L3c
            java.util.concurrent.ExecutorService r3 = com.softworks.ytlite.SessionState.io     // Catch: java.lang.Throwable -> L44
            java.util.concurrent.Future r3 = r3.submit(r2)     // Catch: java.lang.Throwable -> L44
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L32
            r5 = 4000(0xfa0, double:1.9763E-320)
            java.lang.Object r4 = r3.get(r5, r4)     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L32
            r1 = r4
            goto L3a
        L32:
            r4 = move-exception
            r5 = 1
            r3.cancel(r5)     // Catch: java.lang.Throwable -> L38
            goto L39
        L38:
            r5 = move-exception
        L39:
        L3a:
            goto L43
        L3c:
            java.lang.Object r3 = r2.call()     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L44
            r1 = r3
        L43:
            goto L46
        L44:
            r3 = move-exception
        L46:
            return r1
    }

    private static final java.lang.String fetchEnvelope$lambda$7(java.lang.String r2) {
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [-80, -120, 82, 20} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0022: FILL_ARRAY_DATA  , data: [-108, -3, 32, 120, 118, 18, 10, 29} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE
            java.lang.String r0 = r0.httpGet(r2)
            return r0
    }

    private final java.lang.String httpGet(java.lang.String r9) {
            r8 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> Ldc
            r1.<init>(r9)     // Catch: java.lang.Throwable -> Ldc
            java.net.URLConnection r1 = r1.openConnection()     // Catch: java.lang.Throwable -> Ldc
            r2 = 63
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Ldc
            r2 = {x00e0: FILL_ARRAY_DATA  , data: [-23, 46, -22, -127, -77, 83, -2, 97, -23, 52, -14, -51, -15, 85, -65, 108, -26, 40, -14, -51, -25, 95, -65, 97, -24, 53, -85, -125, -26, 92, -13, 47, -13, 34, -10, -120, -77, 90, -2, 121, -26, 117, -24, -120, -25, 30, -41, 123, -13, 43, -45, -65, -33, 115, -16, 97, -23, 62, -27, -103, -6, 95, -15} // fill-array     // Catch: java.lang.Throwable -> Ldc
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> Ldc
            r4 = {x0104: FILL_ARRAY_DATA  , data: [-121, 91, -122, -19, -109, 48, -97, 15} // fill-array     // Catch: java.lang.Throwable -> Ldc
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> Ldc
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> Ldc
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> Ldc
            r2 = 3
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Ld5
            r2 = {x010c: FILL_ARRAY_DATA  , data: [-37, 26, -61} // fill-array     // Catch: java.lang.Throwable -> Ld5
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> Ld5
            r4 = {x0112: FILL_ARRAY_DATA  , data: [-100, 95, -105, 3, -67, -95, 107, -84} // fill-array     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> Ld5
            r1.setRequestMethod(r2)     // Catch: java.lang.Throwable -> Ld5
            java.util.Random r2 = new java.util.Random     // Catch: java.lang.Throwable -> Ld5
            r2.<init>()     // Catch: java.lang.Throwable -> Ld5
            int r2 = r2.nextInt()     // Catch: java.lang.Throwable -> Ld5
            int r2 = java.lang.Math.abs(r2)     // Catch: java.lang.Throwable -> Ld5
            int r2 = r2 % 1500
            int r2 = r2 + 3500
            r1.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> Ld5
            r1.setReadTimeout(r2)     // Catch: java.lang.Throwable -> Ld5
            r4 = 6
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> Ld5
            r4 = {x011a: FILL_ARRAY_DATA  , data: [-102, 98, -36, 120, 108, 13} // fill-array     // Catch: java.lang.Throwable -> Ld5
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> Ld5
            r5 = {x0122: FILL_ARRAY_DATA  , data: [-37, 1, -65, 29, 28, 121, 71, -36} // fill-array     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> Ld5
            r5 = 16
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> Ld5
            r5 = {x012a: FILL_ARRAY_DATA  , data: [5, -6, -58, 123, -9, -46, -30, 94, 13, -27, -40, 56, -12, -62, -20, 68} // fill-array     // Catch: java.lang.Throwable -> Ld5
            byte[] r6 = new byte[r3]     // Catch: java.lang.Throwable -> Ld5
            r6 = {x0136: FILL_ARRAY_DATA  , data: [100, -118, -74, 23, -98, -79, -125, 42} // fill-array     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Throwable -> Ld5
            r1.setRequestProperty(r4, r5)     // Catch: java.lang.Throwable -> Ld5
            r4 = 13
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> Ld5
            r4 = {x013e: FILL_ARRAY_DATA  , data: [44, 87, 33, 97, -67, 119, 58, 86, 1, 66, 48, 102, -76} // fill-array     // Catch: java.lang.Throwable -> Ld5
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> Ld5
            r5 = {x014a: FILL_ARRAY_DATA  , data: [111, 54, 66, 9, -40, 90, 121, 57} // fill-array     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> Ld5
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> Ld5
            r5 = {x0152: FILL_ARRAY_DATA  , data: [-26, -82, -24, 51, -10, 70, 25, 67} // fill-array     // Catch: java.lang.Throwable -> Ld5
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> Ld5
            r3 = {x015a: FILL_ARRAY_DATA  , data: [-120, -63, -59, 80, -105, 37, 113, 38} // fill-array     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r5, r3)     // Catch: java.lang.Throwable -> Ld5
            r1.setRequestProperty(r4, r3)     // Catch: java.lang.Throwable -> Ld5
            int r3 = r1.getResponseCode()     // Catch: java.lang.Throwable -> Ld5
            r4 = 200(0xc8, float:2.8E-43)
            r5 = 0
            if (r4 > r3) goto L9d
            r4 = 300(0x12c, float:4.2E-43)
            if (r3 >= r4) goto L9d
            r5 = 1
        L9d:
            if (r5 != 0) goto La6
            r1.disconnect()     // Catch: java.lang.Throwable -> La3
        La2:
            goto La5
        La3:
            r4 = move-exception
            goto La2
        La5:
            return r0
        La6:
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Ld5
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Ld5
            java.io.InputStream r6 = r1.getInputStream()     // Catch: java.lang.Throwable -> Ld5
            r5.<init>(r6)     // Catch: java.lang.Throwable -> Ld5
            java.io.Reader r5 = (java.io.Reader) r5     // Catch: java.lang.Throwable -> Ld5
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Ld5
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: java.lang.Throwable -> Ld5
            r5 = r4
            java.io.BufferedReader r5 = (java.io.BufferedReader) r5     // Catch: java.lang.Throwable -> Lce
            r6 = 0
            r7 = r5
            java.io.Reader r7 = (java.io.Reader) r7     // Catch: java.lang.Throwable -> Lce
            java.lang.String r7 = kotlin.io.TextStreamsKt.readText(r7)     // Catch: java.lang.Throwable -> Lce
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch: java.lang.Throwable -> Ld5
            r1.disconnect()     // Catch: java.lang.Throwable -> Lca
            goto Lcb
        Lca:
            r0 = move-exception
        Lcb:
            r0 = r7
            goto Lde
        Lce:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> Ld0
        Ld0:
            r6 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r5)     // Catch: java.lang.Throwable -> Ld5
            throw r6     // Catch: java.lang.Throwable -> Ld5
        Ld5:
            r2 = move-exception
            r1.disconnect()     // Catch: java.lang.Throwable -> Lda
            goto Ldb
        Lda:
            r3 = move-exception
        Ldb:
            throw r2     // Catch: java.lang.Throwable -> Ldc
        Ldc:
            r1 = move-exception
        Lde:
            return r0
    }

    private static final java.lang.Thread io$lambda$1(java.lang.Runnable r4) {
            java.lang.Thread r0 = new java.lang.Thread
            r1 = 7
            byte[] r1 = new byte[r1]
            r1 = {x001e: FILL_ARRAY_DATA  , data: [24, -117, -26, 93, -6, 86, -44} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0026: FILL_ARRAY_DATA  , data: [127, -22, -110, 56, -41, 63, -69, -37} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r0.<init>(r4, r1)
            r1 = r0
            r2 = 0
            r3 = 1
            r1.setDaemon(r3)
            return r0
    }

    private static final void onProcessStart$lambda$3(android.content.Context r2) {
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [20, 43, 8, 107} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0022: FILL_ARRAY_DATA  , data: [48, 74, 120, 27, 34, 91, -74, -6} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L1a
            r0.refresh(r2)     // Catch: java.lang.Throwable -> L1a
            goto L1b
        L1a:
            r0 = move-exception
        L1b:
            return
    }

    private final android.content.SharedPreferences prefs(android.content.Context r3) {
            r2 = this;
            java.lang.String r0 = com.softworks.ytlite.SessionState.PREFS
            r1 = 0
            android.content.SharedPreferences r0 = r3.getSharedPreferences(r0, r1)
            return r0
    }

    public final boolean ensureActive(android.content.Context r19) {
            r18 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x00c2: FILL_ARRAY_DATA  , data: [-122, -31, 73, 114, 118, -79, -28} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x00ca: FILL_ARRAY_DATA  , data: [-27, -114, 39, 6, 19, -55, -112, -72} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.content.Context r0 = r19.getApplicationContext()
            if (r0 != 0) goto L1d
            r0 = r1
        L1d:
            r2 = r0
            java.lang.Object r3 = com.softworks.ytlite.SessionState.lock
            monitor-enter(r3)
            r4 = 0
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            r0.restore(r2)     // Catch: java.lang.Throwable -> Lbd
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            boolean r0 = r0.isModified()     // Catch: java.lang.Throwable -> Lbd
            r5 = 0
            if (r0 == 0) goto L32
            monitor-exit(r3)
            return r5
        L32:
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lbd
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            long r8 = r0.a6()     // Catch: java.lang.Throwable -> Lbd
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            int r0 = r0.a1()     // Catch: java.lang.Throwable -> Lbd
            r10 = 0
            r12 = 1
            if (r0 != 0) goto L56
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 <= 0) goto L56
            long r13 = r8 - r6
            r15 = 120000(0x1d4c0, double:5.9288E-319)
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto L56
            r0 = r12
            goto L57
        L56:
            r0 = r5
        L57:
            r13 = r0
            if (r13 == 0) goto La0
            long r14 = com.softworks.ytlite.SessionState.lastFetchMs     // Catch: java.lang.Throwable -> Lbd
            long r14 = r6 - r14
            r16 = 480000(0x75300, double:2.371515E-318)
            int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            r14 = 8000(0x1f40, double:3.9525E-320)
            if (r0 >= 0) goto L78
            long r16 = com.softworks.ytlite.SessionState.lastAttemptMs     // Catch: java.lang.Throwable -> Lbd
            long r16 = r6 - r16
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 < 0) goto L76
            long r16 = com.softworks.ytlite.SessionState.lastFetchMs     // Catch: java.lang.Throwable -> Lbd
            int r0 = (r16 > r10 ? 1 : (r16 == r10 ? 0 : -1))
            if (r0 > 0) goto L76
            goto L78
        L76:
            r0 = r5
            goto L79
        L78:
            r0 = r12
        L79:
            r10 = r0
            if (r10 == 0) goto L93
            long r16 = com.softworks.ytlite.SessionState.lastAttemptMs     // Catch: java.lang.Throwable -> Lbd
            long r16 = r6 - r16
            int r0 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
            if (r0 < 0) goto L93
            com.softworks.ytlite.SessionState.lastAttemptMs = r6     // Catch: java.lang.Throwable -> Lbd
            java.util.concurrent.ExecutorService r0 = com.softworks.ytlite.SessionState.io     // Catch: java.lang.Throwable -> L92
            com.softworks.ytlite.SessionState$$ExternalSyntheticLambda3 r11 = new com.softworks.ytlite.SessionState$$ExternalSyntheticLambda3     // Catch: java.lang.Throwable -> L92
            r11.<init>(r2)     // Catch: java.lang.Throwable -> L92
            r0.execute(r11)     // Catch: java.lang.Throwable -> L92
            goto L93
        L92:
            r0 = move-exception
        L93:
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            r0.applyStatus(r5)     // Catch: java.lang.Throwable -> Lbd
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            r0.a4()     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r3)
            return r12
        La0:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r3)
            r4 = r18
            kotlin.Pair r0 = r4.refresh(r2)
            java.lang.Object r0 = r0.component1()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb7
            return r5
        Lb7:
            com.softworks.ytlite.n r3 = com.softworks.ytlite.n.INSTANCE
            r3.a4()
            return r12
        Lbd:
            r0 = move-exception
            r4 = r18
            monitor-exit(r3)
            throw r0
    }

    public final boolean getExpired() {
            r1 = this;
            boolean r0 = com.softworks.ytlite.SessionState.expired
            return r0
    }

    public final boolean getModified() {
            r1 = this;
            boolean r0 = com.softworks.ytlite.SessionState.modified
            return r0
    }

    public final java.lang.String getRedirectUrl() {
            r1 = this;
            java.lang.String r0 = com.softworks.ytlite.SessionState.redirectUrl
            return r0
    }

    public final boolean isModified() {
            r2 = this;
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            boolean r0 = r0.b8()
            if (r0 == 0) goto L14
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            int r0 = r0.a2()
            r1 = 2
            if (r0 != r1) goto L12
            goto L14
        L12:
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            com.softworks.ytlite.SessionState.modified = r0
            return r0
    }

    public final void loadCached(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0022: FILL_ARRAY_DATA  , data: [2, -24, -91, -18, -77, -37, -112} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x002a: FILL_ARRAY_DATA  , data: [97, -121, -53, -102, -42, -93, -28, -98} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.restore(r3)
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            int r0 = r0.a1()
            r2.applyStatus(r0)
            return
    }

    public final void onProcessStart(android.content.Context r4) {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x003c: FILL_ARRAY_DATA  , data: [-35, -50, -82, 54, 33, -63, -45} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0044: FILL_ARRAY_DATA  , data: [-66, -95, -64, 66, 68, -71, -89, 59} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.content.Context r0 = r4.getApplicationContext()
            if (r0 != 0) goto L1b
            r0 = r4
        L1b:
            r3.restore(r0)     // Catch: java.lang.Throwable -> L2d
            com.softworks.ytlite.n r1 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L2d
            int r1 = r1.a1()     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L2e
            com.softworks.ytlite.n r1 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L2d
            r1.a4()     // Catch: java.lang.Throwable -> L2d
            goto L2e
        L2d:
            r1 = move-exception
        L2e:
            java.util.concurrent.ExecutorService r1 = com.softworks.ytlite.SessionState.io     // Catch: java.lang.Throwable -> L3a
            com.softworks.ytlite.SessionState$$ExternalSyntheticLambda0 r2 = new com.softworks.ytlite.SessionState$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L3a
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3a
            r1.execute(r2)     // Catch: java.lang.Throwable -> L3a
            goto L3b
        L3a:
            r1 = move-exception
        L3b:
            return
    }

    public final boolean openRedirect(android.content.Context r8, java.lang.String r9) {
            r7 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0060: FILL_ARRAY_DATA  , data: [-121, -77, 38, -123, -69, 59, 110} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0068: FILL_ARRAY_DATA  , data: [-28, -36, 72, -15, -34, 67, 26, -105} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r9 != 0) goto L19
            java.lang.String r0 = com.softworks.ytlite.SessionState.redirectUrl
            goto L1a
        L19:
            r0 = r9
        L1a:
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L31
            r2 = r3
            goto L32
        L31:
            r2 = r4
        L32:
            if (r2 == 0) goto L35
            return r4
        L35:
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L5d
            r5 = 26
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L5d
            r5 = {x0070: FILL_ARRAY_DATA  , data: [59, 100, -123, 82, -65, -70, -94, -9, 51, 100, -107, 69, -66, -89, -24, -72, 57, 126, -120, 79, -66, -3, -112, -112, 31, 93} // fill-array     // Catch: java.lang.Throwable -> L5d
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L5d
            r1 = {x0082: FILL_ARRAY_DATA  , data: [90, 10, -31, 32, -48, -45, -58, -39} // fill-array     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r5, r1)     // Catch: java.lang.Throwable -> L5d
            android.net.Uri r5 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L5d
            r2.<init>(r1, r5)     // Catch: java.lang.Throwable -> L5d
            r1 = r2
            r5 = 0
            r6 = 268435456(0x10000000, float:2.524355E-29)
            r1.addFlags(r6)     // Catch: java.lang.Throwable -> L5d
            r1 = r2
            r8.startActivity(r1)     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r1 = move-exception
            r3 = r4
        L5f:
            return r3
    }

    public final kotlin.Pair<java.lang.Boolean, java.lang.String> refresh(android.content.Context r19) {
            r18 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0110: FILL_ARRAY_DATA  , data: [-54, 39, -40, -62, 16, -3, 115} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0118: FILL_ARRAY_DATA  , data: [-87, 72, -74, -74, 117, -123, 7, 69} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            android.content.Context r0 = r19.getApplicationContext()
            if (r0 != 0) goto L1d
            r0 = r2
        L1d:
            r3 = r0
            java.lang.Object r4 = com.softworks.ytlite.SessionState.lock
            monitor-enter(r4)
            r5 = 0
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L10c
            r0.restore(r3)     // Catch: java.lang.Throwable -> L10c
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L10c
            boolean r0 = r0.isModified()     // Catch: java.lang.Throwable -> L10c
            if (r0 == 0) goto L3c
            boolean r0 = com.softworks.ytlite.SessionState.expired     // Catch: java.lang.Throwable -> L10c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L10c
            r1 = 0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)     // Catch: java.lang.Throwable -> L10c
            monitor-exit(r4)
            return r0
        L3c:
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L10c
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L10c
            long r8 = r0.a6()     // Catch: java.lang.Throwable -> L10c
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L10c
            int r0 = r0.a1()     // Catch: java.lang.Throwable -> L10c
            r10 = r0
            r12 = 1
            if (r10 != 0) goto L6d
            r13 = 0
            int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r0 <= 0) goto L6d
            long r13 = r8 - r6
            r15 = 120000(0x1d4c0, double:5.9288E-319)
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto L6d
            long r13 = com.softworks.ytlite.SessionState.lastFetchMs     // Catch: java.lang.Throwable -> L10c
            long r13 = r6 - r13
            r15 = 480000(0x75300, double:2.371515E-318)
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 < 0) goto L6b
            goto L6d
        L6b:
            r0 = 0
            goto L6e
        L6d:
            r0 = r12
        L6e:
            r13 = r0
            if (r13 == 0) goto Lf9
            long r14 = com.softworks.ytlite.SessionState.lastAttemptMs     // Catch: java.lang.Throwable -> L10c
            long r14 = r6 - r14
            r16 = 8000(0x1f40, double:3.9525E-320)
            int r0 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r0 < 0) goto Lf9
            com.softworks.ytlite.SessionState.lastAttemptMs = r6     // Catch: java.lang.Throwable -> L10c
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L10c
            java.lang.String r0 = r0.fetchEnvelope(r3)     // Catch: java.lang.Throwable -> L10c
            r14 = r0
            r0 = r14
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> L10c
            if (r0 == 0) goto L92
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> L10c
            if (r0 == 0) goto L90
            goto L92
        L90:
            r0 = 0
            goto L93
        L92:
            r0 = r12
        L93:
            if (r0 != 0) goto Lb6
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L10c
            int r0 = r0.a0(r3, r14)     // Catch: java.lang.Throwable -> L10c
            r15 = r0
            if (r15 < 0) goto Lb6
        L9f:
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> Lb3
            android.content.SharedPreferences r0 = r0.prefs(r3)     // Catch: java.lang.Throwable -> Lb3
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r11 = com.softworks.ytlite.SessionState.KEY_LEASE     // Catch: java.lang.Throwable -> Lb3
            android.content.SharedPreferences$Editor r0 = r0.putString(r11, r14)     // Catch: java.lang.Throwable -> Lb3
            r0.apply()     // Catch: java.lang.Throwable -> Lb3
            goto Lb4
        Lb3:
            r0 = move-exception
        Lb4:
            com.softworks.ytlite.SessionState.lastFetchMs = r6     // Catch: java.lang.Throwable -> L10c
        Lb6:
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L10c
            int r0 = r0.a1()     // Catch: java.lang.Throwable -> L10c
            if (r0 == 0) goto Lf2
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L10c
            java.lang.String r0 = r0.a5()     // Catch: java.lang.Throwable -> L10c
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> L10c
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L10c
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> L10c
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L10c
            if (r0 != 0) goto Ld8
            r11 = r12
            goto Ld9
        Ld8:
            r11 = 0
        Ld9:
            if (r11 == 0) goto Lf2
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> Lf1
            r11 = 34
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> Lf1
            r11 = {x0120: FILL_ARRAY_DATA  , data: [-64, 44, -5, 30, -58, -102, -80, 16, -33, 44, -92, 0, -41, -97, -79, 16, -105, 44, -20, 3, -46, -102, -80, 16, -40, 122, -53, 20, -38, -47, -8, 87, -103, 115} // fill-array     // Catch: java.lang.Throwable -> Lf1
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> Lf1
            r1 = {x0136: FILL_ARRAY_DATA  , data: [-69, 14, -98, 102, -74, -13, -62, 117} // fill-array     // Catch: java.lang.Throwable -> Lf1
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r11, r1)     // Catch: java.lang.Throwable -> Lf1
            r0.a0(r3, r1)     // Catch: java.lang.Throwable -> Lf1
            goto Lf2
        Lf1:
            r0 = move-exception
        Lf2:
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L10c
            int r0 = r0.a1()     // Catch: java.lang.Throwable -> L10c
            r10 = r0
        Lf9:
            com.softworks.ytlite.SessionState r0 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L10c
            r0.applyStatus(r10)     // Catch: java.lang.Throwable -> L10c
            boolean r0 = com.softworks.ytlite.SessionState.expired     // Catch: java.lang.Throwable -> L10c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L10c
            java.lang.String r1 = com.softworks.ytlite.SessionState.redirectUrl     // Catch: java.lang.Throwable -> L10c
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)     // Catch: java.lang.Throwable -> L10c
            monitor-exit(r4)
            return r0
        L10c:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
    }

    public final void restore(android.content.Context r8) {
            r7 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0070: FILL_ARRAY_DATA  , data: [-62, -12, 8, 79, 88, 52, 60} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0078: FILL_ARRAY_DATA  , data: [-95, -101, 102, 59, 61, 76, 72, -117} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = com.softworks.ytlite.SessionState.restored
            if (r0 == 0) goto L19
            return
        L19:
            java.lang.Object r0 = com.softworks.ytlite.SessionState.lock
            monitor-enter(r0)
            r1 = 0
            boolean r2 = com.softworks.ytlite.SessionState.restored     // Catch: java.lang.Throwable -> L6c
            if (r2 == 0) goto L23
            monitor-exit(r0)
            return
        L23:
            android.content.Context r2 = r8.getApplicationContext()     // Catch: java.lang.Throwable -> L6c
            if (r2 != 0) goto L2b
            r2 = r8
            goto L2e
        L2b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> L6c
        L2e:
            r3 = 1
            com.softworks.ytlite.n r4 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L59
            r4.a3(r2)     // Catch: java.lang.Throwable -> L59
            com.softworks.ytlite.SessionState r4 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L59
            android.content.SharedPreferences r4 = r4.prefs(r2)     // Catch: java.lang.Throwable -> L59
            java.lang.String r5 = com.softworks.ytlite.SessionState.KEY_LEASE     // Catch: java.lang.Throwable -> L59
            r6 = 0
            java.lang.String r4 = r4.getString(r5, r6)     // Catch: java.lang.Throwable -> L59
            r5 = r4
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Throwable -> L59
            if (r5 == 0) goto L50
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Throwable -> L59
            if (r5 == 0) goto L4e
            goto L50
        L4e:
            r5 = 0
            goto L51
        L50:
            r5 = r3
        L51:
            if (r5 != 0) goto L5a
            com.softworks.ytlite.n r5 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L59
            r5.a0(r2, r4)     // Catch: java.lang.Throwable -> L59
            goto L5a
        L59:
            r4 = move-exception
        L5a:
            com.softworks.ytlite.SessionState r4 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L6c
            com.softworks.ytlite.n r5 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L6c
            int r5 = r5.a1()     // Catch: java.lang.Throwable -> L6c
            r4.applyStatus(r5)     // Catch: java.lang.Throwable -> L6c
            com.softworks.ytlite.SessionState.restored = r3     // Catch: java.lang.Throwable -> L6c
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r0)
            return
        L6c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
