package com.softworks.ytlite;
/* compiled from: UsageSync.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/softworks/ytlite/UsageSync;", "", "()V", "KEY_DEV_DAY", "", "PREFS", "SKIP_PLAY_PERCENT", "", "TAG", "baseUrl", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "appId", "context", "Landroid/content/Context;", "configure", "", "base", "deviceId", "doPut", "path", "body", "ensureBase", "put", "reportActivity", "reportDevice", "reportLogin", "email", "reportPlay", "watchSeconds", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class UsageSync {
    public static final com.softworks.ytlite.UsageSync INSTANCE = null;
    private static final java.lang.String KEY_DEV_DAY = null;
    private static final java.lang.String PREFS = null;
    private static final int SKIP_PLAY_PERCENT = 25;
    private static final java.lang.String TAG = null;
    private static java.lang.String baseUrl;
    private static final java.util.concurrent.ExecutorService io = null;

    public static /* synthetic */ void $r8$lambda$QxJGagDRoAV9UVTuVCsIErelsm8(long r0, android.content.Context r2) {
            reportActivity$lambda$2(r0, r2)
            return
    }

    public static /* synthetic */ java.lang.Thread $r8$lambda$URgq2BYRbTE9QI1HF0LwXxGuuvI(java.lang.Runnable r0) {
            java.lang.Thread r0 = io$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ void $r8$lambda$mv9oCvshKE8TsnCCBhnz83UVLHo(android.content.Context r0, java.lang.String r1, java.lang.String r2) {
            put$lambda$3(r0, r1, r2)
            return
    }

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x004c: FILL_ARRAY_DATA  , data: [-70, 16, 45, 118, -33, 6, -9, -13, -116} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0056: FILL_ARRAY_DATA  , data: [-17, 99, 76, 17, -70, 85, -114, -99} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.UsageSync.TAG = r0
            r0 = 10
            byte[] r0 = new byte[r0]
            r0 = {x005e: FILL_ARRAY_DATA  , data: [96, 33, 30, 22, -69, 12, 78, 2, 123, 49} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0068: FILL_ARRAY_DATA  , data: [21, 82, 127, 113, -34, 83, 61, 123} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.UsageSync.PREFS = r0
            r0 = 14
            byte[] r0 = new byte[r0]
            r0 = {x0070: FILL_ARRAY_DATA  , data: [-55, 69, -102, -55, 37, -7, 11, -85, -33, 84, -77, -14, 54, -27} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x007c: FILL_ARRAY_DATA  , data: [-83, 32, -20, -106, 87, -100, 123, -60} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.UsageSync.KEY_DEV_DAY = r0
            com.softworks.ytlite.UsageSync r0 = new com.softworks.ytlite.UsageSync
            r0.<init>()
            com.softworks.ytlite.UsageSync.INSTANCE = r0
            com.softworks.ytlite.UsageSync$$ExternalSyntheticLambda1 r0 = new com.softworks.ytlite.UsageSync$$ExternalSyntheticLambda1
            r0.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            com.softworks.ytlite.UsageSync.io = r0
            return
    }

    private UsageSync() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String appId(android.content.Context r6) {
            r5 = this;
            r0 = 8
            com.softworks.ytlite.n r1 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = r6.getPackageName()     // Catch: java.lang.Throwable -> L20
            r3 = 19
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L20
            r3 = {x0032: FILL_ARRAY_DATA  , data: [14, 55, 94, -111, -47, -107, -107, -59, 14, 55, 100, -96, -35, -109, -42, -118, 71, 124, 3} // fill-array     // Catch: java.lang.Throwable -> L20
            byte[] r4 = new byte[r0]     // Catch: java.lang.Throwable -> L20
            r4 = {x0040: FILL_ARRAY_DATA  , data: [105, 82, 42, -63, -80, -10, -2, -92} // fill-array     // Catch: java.lang.Throwable -> L20
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = r1.b6(r2)     // Catch: java.lang.Throwable -> L20
            goto L30
        L20:
            r1 = move-exception
            r2 = 7
            byte[] r2 = new byte[r2]
            r2 = {x0048: FILL_ARRAY_DATA  , data: [-77, 109, 40, 67, -2, 50, 37} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [-58, 3, 67, 45, -111, 69, 75, -59} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r2, r0)
        L30:
            return r0
    }

    private final java.lang.String deviceId(android.content.Context r7) {
            r6 = this;
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            android.content.Context r1 = r7.getApplicationContext()
            r2 = 26
            byte[] r2 = new byte[r2]
            r2 = {x003e: FILL_ARRAY_DATA  , data: [-36, 83, -81, -13, 87, -71, -82, -9, -40, 87, -81, -37, 72, -89, -127, -15, -43, 66, -66, -54, 83, -31, -20, -80, -107, 31} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0050: FILL_ARRAY_DATA  , data: [-69, 54, -37, -78, 39, -55, -62, -98} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            long r0 = r0.b0(r1)
            java.lang.String r2 = java.lang.Long.toHexString(r0)
            r4 = 16
            byte[] r5 = new byte[r4]
            r5 = {x0058: FILL_ARRAY_DATA  , data: [77, -25, -76, 4, -90, 15, 108, 21, 80, -26, -101, 73, -16, 114, 54, 78} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x0064: FILL_ARRAY_DATA  , data: [57, -120, -4, 97, -34, 92, 24, 103} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r3 = 48
            java.lang.String r2 = kotlin.text.StringsKt.padStart(r2, r4, r3)
            return r2
    }

    private final void doPut(android.content.Context r17, java.lang.String r18, java.lang.String r19) {
            r16 = this;
            r1 = r18
            java.lang.String r2 = "report "
            r0 = 1
            char[] r3 = new char[r0]
            r4 = 0
            r5 = 47
            r3[r4] = r5
            java.lang.String r3 = kotlin.text.StringsKt.trim(r1, r3)
            r6 = r3
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            char[] r7 = new char[r0]
            r7[r4] = r5
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            java.util.List r3 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            int r6 = r3.size()
            r7 = 3
            if (r6 >= r7) goto L27
            return
        L27:
            java.lang.Object r6 = r3.get(r4)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r8 = r16.ensureBase(r17)
            if (r8 != 0) goto L34
            return
        L34:
            char[] r9 = new char[r0]
            r9[r4] = r5
            java.lang.String r5 = kotlin.text.StringsKt.trimEnd(r8, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.StringBuilder r5 = r9.append(r5)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r9 = ".json"
            java.lang.StringBuilder r5 = r5.append(r9)
            java.lang.String r5 = r5.toString()
            java.net.URL r9 = new java.net.URL     // Catch: java.lang.Throwable -> L184
            r9.<init>(r5)     // Catch: java.lang.Throwable -> L184
            java.net.URLConnection r9 = r9.openConnection()     // Catch: java.lang.Throwable -> L184
            r10 = 63
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L184
            r10 = {x01c6: FILL_ARRAY_DATA  , data: [78, 5, -40, 0, 2, -80, 36, 74, 78, 31, -64, 76, 64, -74, 101, 71, 65, 3, -64, 76, 86, -68, 101, 74, 79, 30, -103, 2, 87, -65, 41, 4, 84, 9, -60, 9, 2, -71, 36, 82, 65, 94, -38, 9, 86, -3, 13, 80, 84, 0, -31, 62, 110, -112, 42, 74, 78, 21, -41, 24, 75, -68, 43} // fill-array     // Catch: java.lang.Throwable -> L184
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L184
            r12 = {x01ea: FILL_ARRAY_DATA  , data: [32, 112, -76, 108, 34, -45, 69, 36} // fill-array     // Catch: java.lang.Throwable -> L184
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L184
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9, r10)     // Catch: java.lang.Throwable -> L184
            java.net.HttpURLConnection r9 = (java.net.HttpURLConnection) r9     // Catch: java.lang.Throwable -> L184
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L178
            r7 = {x01f2: FILL_ARRAY_DATA  , data: [61, -59, -55} // fill-array     // Catch: java.lang.Throwable -> L178
            byte[] r10 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r10 = {x01f8: FILL_ARRAY_DATA  , data: [109, -112, -99, -59, 21, -92, 99, -65} // fill-array     // Catch: java.lang.Throwable -> L178
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r10)     // Catch: java.lang.Throwable -> L178
            r9.setRequestMethod(r7)     // Catch: java.lang.Throwable -> L178
            java.util.Random r7 = new java.util.Random     // Catch: java.lang.Throwable -> L178
            r7.<init>()     // Catch: java.lang.Throwable -> L178
            int r7 = r7.nextInt()     // Catch: java.lang.Throwable -> L178
            int r7 = java.lang.Math.abs(r7)     // Catch: java.lang.Throwable -> L178
            int r7 = r7 % 4000
            int r7 = r7 + 6000
            r9.setConnectTimeout(r7)     // Catch: java.lang.Throwable -> L178
            r9.setReadTimeout(r7)     // Catch: java.lang.Throwable -> L178
            r10 = 6
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L178
            r10 = {x0200: FILL_ARRAY_DATA  , data: [-13, 94, -98, -91, -38, 45} // fill-array     // Catch: java.lang.Throwable -> L178
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r12 = {x0208: FILL_ARRAY_DATA  , data: [-78, 61, -3, -64, -86, 89, 99, -100} // fill-array     // Catch: java.lang.Throwable -> L178
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L178
            r12 = 16
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L178
            r12 = {x0210: FILL_ARRAY_DATA  , data: [78, 27, 126, 27, 101, 123, 90, -50, 70, 4, 96, 88, 102, 107, 84, -44} // fill-array     // Catch: java.lang.Throwable -> L178
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r13 = {x021c: FILL_ARRAY_DATA  , data: [47, 107, 14, 119, 12, 24, 59, -70} // fill-array     // Catch: java.lang.Throwable -> L178
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L178
            r9.setRequestProperty(r10, r12)     // Catch: java.lang.Throwable -> L178
            r10 = 13
            byte[] r12 = new byte[r10]     // Catch: java.lang.Throwable -> L178
            r12 = {x0224: FILL_ARRAY_DATA  , data: [115, 76, 116, 10, 85, -79, -67, 15, 94, 89, 101, 13, 92} // fill-array     // Catch: java.lang.Throwable -> L178
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r13 = {x0230: FILL_ARRAY_DATA  , data: [48, 45, 23, 98, 48, -100, -2, 96} // fill-array     // Catch: java.lang.Throwable -> L178
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L178
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r13 = {x0238: FILL_ARRAY_DATA  , data: [-32, 49, 126, 118, -25, 54, 104, 63} // fill-array     // Catch: java.lang.Throwable -> L178
            byte[] r14 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r14 = {x0240: FILL_ARRAY_DATA  , data: [-114, 94, 83, 21, -122, 85, 0, 90} // fill-array     // Catch: java.lang.Throwable -> L178
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)     // Catch: java.lang.Throwable -> L178
            r9.setRequestProperty(r12, r13)     // Catch: java.lang.Throwable -> L178
            r9.setDoOutput(r0)     // Catch: java.lang.Throwable -> L178
            r12 = 12
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L178
            r12 = {x0248: FILL_ARRAY_DATA  , data: [-10, 15, 107, -78, 28, -12, -97, 40, -31, 25, 117, -93} // fill-array     // Catch: java.lang.Throwable -> L178
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r13 = {x0252: FILL_ARRAY_DATA  , data: [-75, 96, 5, -58, 121, -102, -21, 5} // fill-array     // Catch: java.lang.Throwable -> L178
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r13)     // Catch: java.lang.Throwable -> L178
            r13 = 31
            byte[] r13 = new byte[r13]     // Catch: java.lang.Throwable -> L178
            r13 = {x025a: FILL_ARRAY_DATA  , data: [-32, -71, -3, 125, 98, -46, -24, 96, -24, -90, -29, 62, 97, -62, -26, 122, -70, -23, -18, 121, 106, -61, -6, 113, -11, -12, -8, 101, 109, -100, -79} // fill-array     // Catch: java.lang.Throwable -> L178
            byte[] r14 = new byte[r11]     // Catch: java.lang.Throwable -> L178
            r14 = {x026e: FILL_ARRAY_DATA  , data: [-127, -55, -115, 17, 11, -79, -119, 20} // fill-array     // Catch: java.lang.Throwable -> L178
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)     // Catch: java.lang.Throwable -> L178
            r9.setRequestProperty(r12, r13)     // Catch: java.lang.Throwable -> L178
            java.io.OutputStream r12 = r9.getOutputStream()     // Catch: java.lang.Throwable -> L178
            java.io.Closeable r12 = (java.io.Closeable) r12     // Catch: java.lang.Throwable -> L178
            r13 = r12
            java.io.OutputStream r13 = (java.io.OutputStream) r13     // Catch: java.lang.Throwable -> L16b
            r14 = 0
            java.nio.charset.Charset r15 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L16b
            r4 = r19
            byte[] r15 = r4.getBytes(r15)     // Catch: java.lang.Throwable -> L169
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L169
            r10 = {x0276: FILL_ARRAY_DATA  , data: [-110, -4, -96, -31, -25, -70, 102, 110, -35, -73, -6, -115, -73} // fill-array     // Catch: java.lang.Throwable -> L169
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L169
            r11 = {x0282: FILL_ARRAY_DATA  , data: [-11, -103, -44, -93, -98, -50, 3, 29} // fill-array     // Catch: java.lang.Throwable -> L169
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> L169
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, r10)     // Catch: java.lang.Throwable -> L169
            r13.write(r15)     // Catch: java.lang.Throwable -> L169
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L169
            r10 = 0
            kotlin.io.CloseableKt.closeFinally(r12, r10)     // Catch: java.lang.Throwable -> L176
            int r10 = r9.getResponseCode()     // Catch: java.lang.Throwable -> L176
            r11 = 200(0xc8, float:2.8E-43)
            if (r11 > r10) goto L140
            r11 = 300(0x12c, float:4.2E-43)
            if (r10 >= r11) goto L140
            goto L141
        L140:
            r0 = 0
        L141:
            if (r0 != 0) goto L163
            java.lang.String r0 = com.softworks.ytlite.UsageSync.TAG     // Catch: java.lang.Throwable -> L176
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L176
            r11.<init>()     // Catch: java.lang.Throwable -> L176
            java.lang.StringBuilder r11 = r11.append(r2)     // Catch: java.lang.Throwable -> L176
            java.lang.StringBuilder r11 = r11.append(r6)     // Catch: java.lang.Throwable -> L176
            java.lang.String r12 = " → "
            java.lang.StringBuilder r11 = r11.append(r12)     // Catch: java.lang.Throwable -> L176
            java.lang.StringBuilder r11 = r11.append(r10)     // Catch: java.lang.Throwable -> L176
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L176
            android.util.Log.w(r0, r11)     // Catch: java.lang.Throwable -> L176
        L163:
            r9.disconnect()     // Catch: java.lang.Throwable -> L167
            goto L168
        L167:
            r0 = move-exception
        L168:
            goto L1c4
        L169:
            r0 = move-exception
            goto L16e
        L16b:
            r0 = move-exception
            r4 = r19
        L16e:
            r10 = r0
            throw r10     // Catch: java.lang.Throwable -> L170
        L170:
            r0 = move-exception
            r11 = r0
            kotlin.io.CloseableKt.closeFinally(r12, r10)     // Catch: java.lang.Throwable -> L176
            throw r11     // Catch: java.lang.Throwable -> L176
        L176:
            r0 = move-exception
            goto L17b
        L178:
            r0 = move-exception
            r4 = r19
        L17b:
            r7 = r0
            r9.disconnect()     // Catch: java.lang.Throwable -> L180
            goto L181
        L180:
            r0 = move-exception
        L181:
            throw r7     // Catch: java.lang.Throwable -> L182
        L182:
            r0 = move-exception
            goto L187
        L184:
            r0 = move-exception
            r4 = r19
        L187:
            r7 = r0
            java.lang.String r0 = com.softworks.ytlite.UsageSync.TAG
            java.lang.String r9 = r7.getMessage()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.StringBuilder r2 = r10.append(r2)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r10 = " failed: "
            java.lang.StringBuilder r2 = r2.append(r10)
            java.lang.StringBuilder r2 = r2.append(r9)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r0, r2)
            java.util.Random r0 = new java.util.Random     // Catch: java.lang.Throwable -> L1c3
            r0.<init>()     // Catch: java.lang.Throwable -> L1c3
            int r0 = r0.nextInt()     // Catch: java.lang.Throwable -> L1c3
            int r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> L1c3
            int r0 = r0 % 2500
            long r9 = (long) r0     // Catch: java.lang.Throwable -> L1c3
            r11 = 1500(0x5dc, double:7.41E-321)
            long r9 = r9 + r11
            java.lang.Thread.sleep(r9)     // Catch: java.lang.Throwable -> L1c3
            goto L1c4
        L1c3:
            r0 = move-exception
        L1c4:
            return
    }

    private final java.lang.String ensureBase(android.content.Context r3) {
            r2 = this;
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L8
            r1 = 2
            java.lang.String r0 = r0.a8(r3, r1)     // Catch: java.lang.Throwable -> L8
            goto Lb
        L8:
            r0 = move-exception
            r1 = 0
            r0 = r1
        Lb:
            return r0
    }

    private static final java.lang.Thread io$lambda$1(java.lang.Runnable r4) {
            java.lang.Thread r0 = new java.lang.Thread
            r1 = 12
            byte[] r1 = new byte[r1]
            r1 = {x001e: FILL_ARRAY_DATA  , data: [77, 102, 36, 21, -39, 68, 97, -81, 123, 56, 44, 29} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0028: FILL_ARRAY_DATA  , data: [24, 21, 69, 114, -68, 23, 24, -63} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r0.<init>(r4, r1)
            r1 = r0
            r2 = 0
            r3 = 1
            r1.setDaemon(r3)
            return r0
    }

    private final void put(android.content.Context r4, java.lang.String r5, java.lang.String r6) {
            r3 = this;
            android.content.Context r0 = r4.getApplicationContext()
            if (r0 != 0) goto L7
            r0 = r4
        L7:
            java.util.concurrent.ExecutorService r1 = com.softworks.ytlite.UsageSync.io
            com.softworks.ytlite.UsageSync$$ExternalSyntheticLambda2 r2 = new com.softworks.ytlite.UsageSync$$ExternalSyntheticLambda2
            r2.<init>(r0, r5, r6)
            r1.execute(r2)
            return
    }

    private static final void put$lambda$3(android.content.Context r4, java.lang.String r5, java.lang.String r6) {
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x003e: FILL_ARRAY_DATA  , data: [19, 63, 90, 82, 43, 60, -55} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0046: FILL_ARRAY_DATA  , data: [55, 94, 42, 34, 104, 72, -79, 124} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 5
            byte[] r2 = new byte[r0]
            r2 = {x004e: FILL_ARRAY_DATA  , data: [87, 64, -80, -1, -109} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0056: FILL_ARRAY_DATA  , data: [115, 48, -47, -117, -5, -108, -18, -62} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            byte[] r0 = new byte[r0]
            r0 = {x005e: FILL_ARRAY_DATA  , data: [-93, 99, 27, -66, -3} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0066: FILL_ARRAY_DATA  , data: [-121, 1, 116, -38, -124, 55, -85, 35} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.softworks.ytlite.UsageSync r0 = com.softworks.ytlite.UsageSync.INSTANCE
            r0.doPut(r4, r5, r6)
            return
    }

    private static final void reportActivity$lambda$2(long r9, android.content.Context r11) {
            r0 = 8
            byte[] r1 = new byte[r0]
            r1 = {x00a6: FILL_ARRAY_DATA  , data: [24, 40, -33, -21, 25, 2, 58, -2} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x00ae: FILL_ARRAY_DATA  , data: [60, 75, -80, -123, 109, 103, 66, -118} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Thread.sleep(r9)     // Catch: java.lang.InterruptedException -> La4
            com.softworks.ytlite.UsageSync r0 = com.softworks.ytlite.UsageSync.INSTANCE
            java.lang.String r0 = r0.ensureBase(r11)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L29
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L27
            goto L29
        L27:
            r0 = 0
            goto L2a
        L29:
            r0 = 1
        L2a:
            if (r0 == 0) goto L2d
            return
        L2d:
            com.softworks.ytlite.UsageSync r0 = com.softworks.ytlite.UsageSync.INSTANCE
            java.lang.String r0 = r0.appId(r11)
            com.softworks.ytlite.UsageSync r1 = com.softworks.ytlite.UsageSync.INSTANCE
            java.lang.String r1 = r1.deviceId(r11)
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r5 = "-"
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "{\"ts\":"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.String r6 = ",\"dev\":\""
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r6 = "\",\"app\":\""
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r6 = "\"}"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.softworks.ytlite.UsageSync r6 = com.softworks.ytlite.UsageSync.INSTANCE
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "/activity/"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r8 = "/"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r4)
            java.lang.String r7 = r7.toString()
            r6.put(r11, r7, r5)
            return
        La4:
            r0 = move-exception
            return
    }

    public final void configure(java.lang.String r1) {
            r0 = this;
            return
    }

    public final void reportActivity(android.content.Context r5) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x003a: FILL_ARRAY_DATA  , data: [62, -71, -75, 58, -108, 68, 81} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0042: FILL_ARRAY_DATA  , data: [93, -42, -37, 78, -15, 60, 37, 108} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.Random r0 = new java.util.Random     // Catch: java.lang.Throwable -> L38
            r0.<init>()     // Catch: java.lang.Throwable -> L38
            int r0 = r0.nextInt()     // Catch: java.lang.Throwable -> L38
            int r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> L38
            int r0 = r0 % 12
            long r0 = (long) r0     // Catch: java.lang.Throwable -> L38
            r2 = 60000(0xea60, double:2.9644E-319)
            long r0 = r0 * r2
            r2 = 180000(0x2bf20, double:8.8932E-319)
            long r0 = r0 + r2
            java.util.concurrent.ExecutorService r2 = com.softworks.ytlite.UsageSync.io     // Catch: java.lang.Throwable -> L38
            com.softworks.ytlite.UsageSync$$ExternalSyntheticLambda0 r3 = new com.softworks.ytlite.UsageSync$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L38
            r3.<init>(r0, r5)     // Catch: java.lang.Throwable -> L38
            r2.execute(r3)     // Catch: java.lang.Throwable -> L38
            goto L39
        L38:
            r0 = move-exception
        L39:
            return
    }

    public final void reportDevice(android.content.Context r10) {
            r9 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x00b2: FILL_ARRAY_DATA  , data: [9, -118, -98, 101, 56, 98, 24} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00ba: FILL_ARRAY_DATA  , data: [106, -27, -16, 17, 93, 26, 108, 86} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = com.softworks.ytlite.UsageSync.PREFS     // Catch: java.lang.Throwable -> Lb0
            r2 = 0
            android.content.SharedPreferences r0 = r10.getSharedPreferences(r0, r2)     // Catch: java.lang.Throwable -> Lb0
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> Lb0
            byte[] r3 = new byte[r1]     // Catch: java.lang.Throwable -> Lb0
            r3 = {x00c2: FILL_ARRAY_DATA  , data: [96, 126, -70, -118, 44, 86, 80, -19} // fill-array     // Catch: java.lang.Throwable -> Lb0
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> Lb0
            r1 = {x00ca: FILL_ARRAY_DATA  , data: [25, 7, -61, -13, 97, 27, 52, -119} // fill-array     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)     // Catch: java.lang.Throwable -> Lb0
            java.util.Locale r3 = java.util.Locale.US     // Catch: java.lang.Throwable -> Lb0
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> Lb0
            java.util.Date r1 = new java.util.Date     // Catch: java.lang.Throwable -> Lb0
            r1.<init>()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = r2.format(r1)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r2 = com.softworks.ytlite.UsageSync.KEY_DEV_DAY     // Catch: java.lang.Throwable -> Lb0
            r3 = 0
            java.lang.String r2 = r0.getString(r2, r3)     // Catch: java.lang.Throwable -> Lb0
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)     // Catch: java.lang.Throwable -> Lb0
            if (r2 == 0) goto L49
            return
        L49:
            java.lang.String r2 = r9.appId(r10)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r3 = r9.deviceId(r10)     // Catch: java.lang.Throwable -> Lb0
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb0
            r6.<init>()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r7 = "{\"firstSeen\":"
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r6 = r6.append(r4)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r7 = ",\"dev\":\""
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r6 = r6.append(r3)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r7 = "\",\"app\":\""
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r6 = r6.append(r2)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r7 = "\"}"
            java.lang.StringBuilder r6 = r6.append(r7)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb0
            r7.<init>()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r8 = "/users/"
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r7 = r7.append(r2)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r8 = "/"
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> Lb0
            java.lang.StringBuilder r7 = r7.append(r3)     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb0
            r9.put(r10, r7, r6)     // Catch: java.lang.Throwable -> Lb0
            android.content.SharedPreferences$Editor r7 = r0.edit()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r8 = com.softworks.ytlite.UsageSync.KEY_DEV_DAY     // Catch: java.lang.Throwable -> Lb0
            android.content.SharedPreferences$Editor r7 = r7.putString(r8, r1)     // Catch: java.lang.Throwable -> Lb0
            r7.apply()     // Catch: java.lang.Throwable -> Lb0
            goto Lb1
        Lb0:
            r0 = move-exception
        Lb1:
            return
    }

    public final void reportLogin(android.content.Context r22, java.lang.String r23) {
            r21 = this;
            r1 = r22
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x00f8: FILL_ARRAY_DATA  , data: [-23, -40, 119, -114, -33, 97, -76} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0100: FILL_ARRAY_DATA  , data: [-118, -73, 25, -6, -70, 25, -64, -54} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = r21.ensureBase(r22)     // Catch: java.lang.Throwable -> Lf4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> Lf4
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L2a
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> Lf4
            if (r0 == 0) goto L28
            goto L2a
        L28:
            r0 = r3
            goto L2b
        L2a:
            r0 = r4
        L2b:
            if (r0 == 0) goto L2e
            return
        L2e:
            java.lang.String r0 = r21.appId(r22)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r5 = r21.deviceId(r22)     // Catch: java.lang.Throwable -> Lf4
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lf4
            if (r23 != 0) goto L40
            java.lang.String r8 = ""
            r9 = r8
            goto L42
        L40:
            r9 = r23
        L42:
            byte[] r8 = new byte[r4]     // Catch: java.lang.Throwable -> Lf4
            r10 = 38
            r8[r3] = r10     // Catch: java.lang.Throwable -> Lf4
            byte[] r10 = new byte[r2]     // Catch: java.lang.Throwable -> Lf4
            r10 = {x0108: FILL_ARRAY_DATA  , data: [122, 41, -20, -69, -47, 105, 26, 107} // fill-array     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r8, r10)     // Catch: java.lang.Throwable -> Lf4
            r8 = 2
            byte[] r11 = new byte[r8]     // Catch: java.lang.Throwable -> Lf4
            r11 = {x0110: FILL_ARRAY_DATA  , data: [-44, -52} // fill-array     // Catch: java.lang.Throwable -> Lf4
            byte[] r12 = new byte[r2]     // Catch: java.lang.Throwable -> Lf4
            r12 = {x0116: FILL_ARRAY_DATA  , data: [-120, -112, -119, 121, -109, 30, -112, 67} // fill-array     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> Lf4
            r12 = 0
            r13 = 4
            r14 = 0
            java.lang.String r15 = kotlin.text.StringsKt.replace$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> Lf4
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> Lf4
            r9 = -82
            r4[r3] = r9     // Catch: java.lang.Throwable -> Lf4
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> Lf4
            r3 = {x011e: FILL_ARRAY_DATA  , data: [-116, -33, 67, 105, -89, 89, -57, 98} // fill-array     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r16 = com.softworks.ytlite.StringFog.decrypt(r4, r3)     // Catch: java.lang.Throwable -> Lf4
            byte[] r3 = new byte[r8]     // Catch: java.lang.Throwable -> Lf4
            r3 = {x0126: FILL_ARRAY_DATA  , data: [-48, -51} // fill-array     // Catch: java.lang.Throwable -> Lf4
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Lf4
            r2 = {x012c: FILL_ARRAY_DATA  , data: [-116, -17, -71, -13, 28, -111, 64, -81} // fill-array     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r17 = com.softworks.ytlite.StringFog.decrypt(r3, r2)     // Catch: java.lang.Throwable -> Lf4
            r18 = 0
            r19 = 4
            r20 = 0
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf4
            r3.<init>()     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r4 = "{\"ts\":"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r3 = r3.append(r6)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r4 = ",\"dev\":\""
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r3 = r3.append(r5)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r4 = "\",\"app\":\""
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r3 = r3.append(r0)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r4 = "\",\"email\":\""
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r3 = r3.append(r2)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r4 = "\"}"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf4
            r4.<init>()     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r8 = "/logins/"
            java.lang.StringBuilder r4 = r4.append(r8)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r4 = r4.append(r0)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r8 = "/"
            java.lang.StringBuilder r4 = r4.append(r8)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r8 = "-"
            java.lang.StringBuilder r4 = r4.append(r8)     // Catch: java.lang.Throwable -> Lf4
            java.lang.StringBuilder r4 = r4.append(r6)     // Catch: java.lang.Throwable -> Lf4
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lf4
            r8 = r21
            r8.put(r1, r4, r3)     // Catch: java.lang.Throwable -> Lf2
            goto Lf7
        Lf2:
            r0 = move-exception
            goto Lf7
        Lf4:
            r0 = move-exception
            r8 = r21
        Lf7:
            return
    }

    public final void reportPlay(android.content.Context r22, long r23) {
            r21 = this;
            r1 = r21
            r2 = r22
            java.lang.String r0 = "-"
            r3 = 7
            byte[] r3 = new byte[r3]
            r3 = {x0146: FILL_ARRAY_DATA  , data: [23, -9, -15, -59, -24, 80, -100} // fill-array
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x014e: FILL_ARRAY_DATA  , data: [116, -104, -97, -79, -115, 40, -24, 70} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.util.Random r3 = new java.util.Random     // Catch: java.lang.Throwable -> L144
            r3.<init>()     // Catch: java.lang.Throwable -> L144
            int r3 = r3.nextInt()     // Catch: java.lang.Throwable -> L144
            int r3 = java.lang.Math.abs(r3)     // Catch: java.lang.Throwable -> L144
            int r3 = r3 % 100
            r5 = 25
            if (r3 >= r5) goto L2f
            return
        L2f:
            java.lang.String r3 = r21.appId(r22)     // Catch: java.lang.Throwable -> L144
            java.lang.String r5 = r21.deviceId(r22)     // Catch: java.lang.Throwable -> L144
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L144
            r8.<init>()     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r8 = r8.append(r5)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r8 = r8.append(r0)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r8 = r8.append(r6)     // Catch: java.lang.Throwable -> L144
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L144
            r9 = 1
            byte[] r10 = new byte[r9]     // Catch: java.lang.Throwable -> L144
            r11 = -81
            r12 = 0
            r10[r12] = r11     // Catch: java.lang.Throwable -> L144
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L144
            r4 = {x0156: FILL_ARRAY_DATA  , data: [-98, 42, -37, -72, 75, -98, -105, 0} // fill-array     // Catch: java.lang.Throwable -> L144
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r10, r4)     // Catch: java.lang.Throwable -> L144
            r10 = r23
            double r13 = (double) r10     // Catch: java.lang.Throwable -> L144
            double r15 = java.lang.Math.random()     // Catch: java.lang.Throwable -> L144
            r17 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            double r15 = r15 * r17
            r17 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r15 = r15 + r17
            double r13 = r13 * r15
            long r13 = (long) r13     // Catch: java.lang.Throwable -> L144
            r9 = 1
            long r9 = kotlin.ranges.RangesKt.coerceAtLeast(r13, r9)     // Catch: java.lang.Throwable -> L144
            java.util.Random r11 = new java.util.Random     // Catch: java.lang.Throwable -> L144
            r11.<init>()     // Catch: java.lang.Throwable -> L144
            r13 = 90000(0x15f90, float:1.26117E-40)
            int r11 = r11.nextInt(r13)     // Catch: java.lang.Throwable -> L144
            long r13 = (long) r11     // Catch: java.lang.Throwable -> L144
            long r13 = java.lang.Math.abs(r13)     // Catch: java.lang.Throwable -> L144
            long r13 = r13 + r6
            java.lang.String r11 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L144
            java.util.Random r16 = new java.util.Random     // Catch: java.lang.Throwable -> L144
            r16.<init>()     // Catch: java.lang.Throwable -> L144
            int r16 = r16.nextInt()     // Catch: java.lang.Throwable -> L144
            int r16 = java.lang.Math.abs(r16)     // Catch: java.lang.Throwable -> L144
            int r16 = r16 % 2
            if (r16 != 0) goto La7
            r12 = 1
        La7:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L144
            r15.<init>()     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r15 = r15.append(r5)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r0 = r15.append(r0)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r0 = r0.append(r13)     // Catch: java.lang.Throwable -> L144
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L144
            java.lang.String r15 = "/watch/"
            r16 = r5
            java.lang.String r5 = "/views/"
            r17 = 0
            r19 = r6
            java.lang.String r6 = "/"
            if (r12 == 0) goto L107
            int r7 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r7 <= 0) goto L107
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L144
            r7.<init>()     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r7 = r7.append(r15)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r7 = r7.append(r3)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r7 = r7.append(r6)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r7 = r7.append(r0)     // Catch: java.lang.Throwable -> L144
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L144
            r1.put(r2, r7, r11)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L144
            r7.<init>()     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r7.append(r5)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r3)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> L144
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L144
            r1.put(r2, r5, r4)     // Catch: java.lang.Throwable -> L144
            goto L145
        L107:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L144
            r7.<init>()     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r7.append(r5)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r3)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> L144
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L144
            r1.put(r2, r5, r4)     // Catch: java.lang.Throwable -> L144
            int r5 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r5 <= 0) goto L145
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L144
            r5.<init>()     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r15)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r3)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L144
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> L144
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L144
            r1.put(r2, r5, r11)     // Catch: java.lang.Throwable -> L144
            goto L145
        L144:
            r0 = move-exception
        L145:
            return
    }
}
