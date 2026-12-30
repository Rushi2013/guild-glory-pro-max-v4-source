package com.softworks.ytlite;
/* compiled from: AmbientSession.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0002\u0010\u000bJ\b\u0010\u0011\u001a\u00020\nH\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\nH\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0007R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/softworks/ytlite/AmbientSession;", "", "context", "Landroid/content/Context;", "onDone", "Lkotlin/Function0;", "", "onFail", "log", "Lkotlin/Function1;", "", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "bridgeName", "mainHandler", "Landroid/os/Handler;", "webView", "Landroid/webkit/WebView;", "ambientQuery", "destroy", "entryUrl", "injectBrowse", "start", "AmbientJs", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class AmbientSession {
    private final java.lang.String bridgeName;
    private final android.content.Context context;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final android.os.Handler mainHandler;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onDone;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onFail;
    private android.webkit.WebView webView;

    /* compiled from: AmbientSession.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/softworks/ytlite/AmbientSession$AmbientJs;", "", "(Lcom/softworks/ytlite/AmbientSession;)V", "done", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    private final class AmbientJs {
        final /* synthetic */ com.softworks.ytlite.AmbientSession this$0;

        public static /* synthetic */ void $r8$lambda$T3dipTP3svWDd8HoDuS_YJsHM_4(com.softworks.ytlite.AmbientSession r0) {
                done$lambda$0(r0)
                return
        }

        public AmbientJs(com.softworks.ytlite.AmbientSession r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        private static final void done$lambda$0(com.softworks.ytlite.AmbientSession r3) {
                r0 = 6
                byte[] r0 = new byte[r0]
                r0 = {x0036: FILL_ARRAY_DATA  , data: [-114, -123, 83, -28, 74, -80} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x003e: FILL_ARRAY_DATA  , data: [-6, -19, 58, -105, 110, -128, 65, -118} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                kotlin.jvm.functions.Function1 r0 = com.softworks.ytlite.AmbientSession.access$getLog$p(r3)
                r2 = 13
                byte[] r2 = new byte[r2]
                r2 = {x0046: FILL_ARRAY_DATA  , data: [2, 27, -77, 110, 78, 76, -101, -76, 67, 18, -66, 105, 78} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0052: FILL_ARRAY_DATA  , data: [99, 118, -47, 7, 43, 34, -17, -114} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
                r0.invoke(r1)
                com.softworks.ytlite.AmbientSession.access$destroy(r3)
                kotlin.jvm.functions.Function0 r0 = com.softworks.ytlite.AmbientSession.access$getOnDone$p(r3)
                r0.invoke()
                return
        }

        @android.webkit.JavascriptInterface
        public final void done() {
                r3 = this;
                com.softworks.ytlite.AmbientSession r0 = r3.this$0
                android.os.Handler r0 = com.softworks.ytlite.AmbientSession.access$getMainHandler$p(r0)
                com.softworks.ytlite.AmbientSession r1 = r3.this$0
                com.softworks.ytlite.AmbientSession$AmbientJs$$ExternalSyntheticLambda0 r2 = new com.softworks.ytlite.AmbientSession$AmbientJs$$ExternalSyntheticLambda0
                r2.<init>(r1)
                r0.post(r2)
                return
        }
    }

    public static /* synthetic */ void $r8$lambda$OqF_dA4PCCbTKeRm8y0gw8S3Ri8(com.softworks.ytlite.AmbientSession r0) {
            start$lambda$1$lambda$0(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$t6Xv_qi70y5Ed7VwQIAnXfSIkVc(com.softworks.ytlite.AmbientSession r0) {
            start$lambda$1(r0)
            return
    }

    public AmbientSession(android.content.Context r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r8) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x006a: FILL_ARRAY_DATA  , data: [89, 97, 92, -41, -100, 39, 92} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0072: FILL_ARRAY_DATA  , data: [58, 14, 50, -93, -7, 95, 40, -117} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 6
            byte[] r2 = new byte[r0]
            r2 = {x007a: FILL_ARRAY_DATA  , data: [89, 123, -15, 75, 12, 111} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0082: FILL_ARRAY_DATA  , data: [54, 21, -75, 36, 98, 10, 108, -5} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            byte[] r0 = new byte[r0]
            r0 = {x008a: FILL_ARRAY_DATA  , data: [69, 57, 9, -66, -40, 48} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0092: FILL_ARRAY_DATA  , data: [42, 87, 79, -33, -79, 92, -87, 99} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x009a: FILL_ARRAY_DATA  , data: [87, 104, 17} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00a0: FILL_ARRAY_DATA  , data: [59, 7, 118, -72, 13, -37, 28, -29} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r4.<init>()
            r4.context = r5
            r4.onDone = r6
            r4.onFail = r7
            r4.log = r8
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r4.mainHandler = r0
            com.softworks.ytlite.BridgeNames r0 = com.softworks.ytlite.BridgeNames.INSTANCE
            android.content.Context r1 = r4.context
            java.lang.String r0 = r0.ambient(r1)
            r4.bridgeName = r0
            return
    }

    public static final /* synthetic */ void access$destroy(com.softworks.ytlite.AmbientSession r0) {
            r0.destroy()
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getLog$p(com.softworks.ytlite.AmbientSession r1) {
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r1.log
            return r0
    }

    public static final /* synthetic */ android.os.Handler access$getMainHandler$p(com.softworks.ytlite.AmbientSession r1) {
            android.os.Handler r0 = r1.mainHandler
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnDone$p(com.softworks.ytlite.AmbientSession r1) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onDone
            return r0
    }

    public static final /* synthetic */ void access$injectBrowse(com.softworks.ytlite.AmbientSession r0) {
            r0.injectBrowse()
            return
    }

    private final java.lang.String ambientQuery() {
            r12 = this;
            r0 = 12
            byte[] r1 = new byte[r0]
            r1 = {x0096: FILL_ARRAY_DATA  , data: [37, -93, -2, -30, 122, -57, 58, -25, 39, -77, -1, -1} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00a0: FILL_ARRAY_DATA  , data: [67, -42, -112, -116, 3, -25, 76, -114} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            byte[] r1 = new byte[r0]
            r1 = {x00a8: FILL_ARRAY_DATA  , data: [-100, -66, -32, 25, 17, 60, -120, -15, -123, -84, -3, 31} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x00b2: FILL_ARRAY_DATA  , data: [-16, -33, -108, 124, 98, 72, -88, -100} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            byte[] r1 = new byte[r0]
            r1 = {x00ba: FILL_ARRAY_DATA  , data: [117, -110, -81, 110, 103, 59, -75, 48, 33, -114, -91, 119} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x00c4: FILL_ARRAY_DATA  , data: [1, -32, -54, 0, 3, 82, -37, 87} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r1 = 9
            byte[] r1 = new byte[r1]
            r1 = {x00cc: FILL_ARRAY_DATA  , data: [-89, -30, 10, -99, 94, 55, 87, 85, -96} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x00d6: FILL_ARRAY_DATA  , data: [-45, -115, 122, -67, 45, 88, 57, 50} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r1 = 11
            byte[] r3 = new byte[r1]
            r3 = {x00de: FILL_ARRAY_DATA  , data: [-11, -93, 90, -36, 114, -80, -13, -50, -25, -81, 71} // fill-array
            byte[] r8 = new byte[r2]
            r8 = {x00e8: FILL_ARRAY_DATA  , data: [-125, -54, 40, -67, 30, -112, -123, -89} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r3, r8)
            r3 = 10
            byte[] r3 = new byte[r3]
            r3 = {x00f0: FILL_ARRAY_DATA  , data: [46, -124, 116, 35, 12, 122, 32, 119, 33, -104} // fill-array
            byte[] r9 = new byte[r2]
            r9 = {x00fa: FILL_ARRAY_DATA  , data: [64, -31, 3, 80, 44, 14, 79, 19} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r3, r9)
            byte[] r0 = new byte[r0]
            r0 = {x0102: FILL_ARRAY_DATA  , data: [-57, 63, 126, -117, 17, -76, -114, -114, -56, 57, 99, -99} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x010c: FILL_ARRAY_DATA  , data: [-92, 80, 19, -18, 117, -51, -82, -19} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            byte[] r0 = new byte[r1]
            r0 = {x0114: FILL_ARRAY_DATA  , data: [-58, -26, 17, 8, -60, -84, 6, -73, -49, -18, 10} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x011e: FILL_ARRAY_DATA  , data: [-86, -113, 103, 109, -28, -33, 114, -59} // fill-array
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.lang.String[] r0 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            int r1 = r1.nextInt()
            int r1 = java.lang.Math.abs(r1)
            int r2 = r0.length
            int r1 = r1 % r2
            r1 = r0[r1]
            return r1
    }

    private final void destroy() {
            r5 = this;
            r0 = 0
            android.webkit.WebView r1 = r5.webView     // Catch: java.lang.Throwable -> L38
            if (r1 == 0) goto L37
            r2 = 0
            android.view.ViewParent r3 = r1.getParent()     // Catch: java.lang.Throwable -> L38
            boolean r4 = r3 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L38
            if (r4 == 0) goto L12
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3     // Catch: java.lang.Throwable -> L38
            goto L13
        L12:
            r3 = r0
        L13:
            if (r3 == 0) goto L1b
            r4 = r1
            android.view.View r4 = (android.view.View) r4     // Catch: java.lang.Throwable -> L38
            r3.removeView(r4)     // Catch: java.lang.Throwable -> L38
        L1b:
            r1.stopLoading()     // Catch: java.lang.Throwable -> L38
            r3 = 11
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L38
            r3 = {x003c: FILL_ARRAY_DATA  , data: [21, -45, 110, 108, 20, -128, -10, 48, 21, -33, 106} // fill-array     // Catch: java.lang.Throwable -> L38
            r4 = 8
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L38
            r4 = {x0046: FILL_ARRAY_DATA  , data: [116, -79, 1, 25, 96, -70, -108, 92} // fill-array     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L38
            r1.loadUrl(r3)     // Catch: java.lang.Throwable -> L38
            r1.destroy()     // Catch: java.lang.Throwable -> L38
        L37:
            goto L39
        L38:
            r1 = move-exception
        L39:
            r5.webView = r0
            return
    }

    private final java.lang.String entryUrl() {
            r4 = this;
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r1 = 100
            int r0 = r0.nextInt(r1)
            int r0 = java.lang.Math.abs(r0)
            r1 = 50
            r2 = 8
            if (r0 >= r1) goto L26
            r1 = 22
            byte[] r1 = new byte[r1]
            r1 = {x0080: FILL_ARRAY_DATA  , data: [6, -109, 116, 75, -103, -11, 94, 75, 3, -55, 121, 84, -97, -69, 4, 6, 11, -55, 99, 84, -121, -32} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x0090: FILL_ARRAY_DATA  , data: [110, -25, 0, 59, -22, -49, 113, 100} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            return r1
        L26:
            int r1 = r0 % 3
            switch(r1) {
                case 0: goto L67;
                case 1: goto L56;
                default: goto L2b;
            }
        L2b:
            java.lang.String r1 = r4.ambientQuery()
            r3 = 5
            byte[] r3 = new byte[r3]
            r3 = {x0098: FILL_ARRAY_DATA  , data: [-21, -41, 33, -72, -86} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00a0: FILL_ARRAY_DATA  , data: [-66, -125, 103, -107, -110, 61, -19, -73} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)
            java.lang.String r1 = java.net.URLEncoder.encode(r1, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "https://m.youtube.com/results?search_query="
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            goto L77
        L56:
            r1 = 40
            byte[] r1 = new byte[r1]
            r1 = {x00a8: FILL_ARRAY_DATA  , data: [29, 115, 117, -10, -99, -4, 63, -14, 24, 41, 120, -23, -101, -78, 101, -65, 16, 41, 98, -23, -125, -23, 118, -72, 16, 99, 46, -11, -101, -92, 99, -66, 7, 110, 113, -14, -121, -87, 126, -82} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00c0: FILL_ARRAY_DATA  , data: [117, 7, 1, -122, -18, -58, 16, -35} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            goto L77
        L67:
            r1 = 35
            byte[] r1 = new byte[r1]
            r1 = {x00c8: FILL_ARRAY_DATA  , data: [-114, 76, -27, -5, -60, 44, 70, -43, -117, 22, -24, -28, -62, 98, 28, -104, -125, 22, -14, -28, -38, 57, 15, -97, -125, 92, -66, -1, -59, 115, 7, -98, -113, 86, -10} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00de: FILL_ARRAY_DATA  , data: [-26, 56, -111, -117, -73, 22, 105, -6} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
        L77:
            return r1
    }

    private final void injectBrowse() {
            r13 = this;
            r0 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            r2 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            java.lang.String r4 = r13.bridgeName
            java.lang.String r5 = r13.bridgeName
            double r6 = r0 + r2
            java.lang.String r8 = r13.bridgeName
            java.lang.String r9 = r13.bridgeName
            java.lang.String r10 = r13.bridgeName
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "\n            (function(){\n                try {\n                    var links = document.querySelectorAll('a[href*=\"watch\"]');\n                    if (!links.length) { "
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r4 = r11.append(r4)
            java.lang.String r11 = ".done(); return; }\n                    // ── Tip 26 (2026-12-13): scroll-shape humanization ──────\n                    // The old script ALWAYS ran 2–4 passes of 350–800 px with\n                    // 500–1400 ms dwells — a fleet-wide uniform scroll histogram.\n                    // Now ~20% of sessions do NO scroll (a user who just\n                    // glances), ~20% a tiny nudge, the rest 1–6 passes with wide\n                    // dwell variance. Rolled once per session.\n                    var roll = Math.random();\n                    if (roll < "
            java.lang.StringBuilder r4 = r4.append(r11)
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r11 = ") { "
            java.lang.StringBuilder r4 = r4.append(r11)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ".done(); return; }\n                    if (roll < "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r5 = ") {\n                        window.scrollBy(0, 120);\n                        setTimeout(function(){ "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.String r5 = ".done(); }, 250);\n                        return;\n                    }\n                    var steps = 1 + Math.floor(Math.random()*6);\n                    var i = 0;\n                    function stepScroll(){\n                        window.scrollBy(0, 220 + Math.floor(Math.random()*681));\n                        i++;\n                        if (i < steps) { setTimeout(stepScroll, 400 + Math.floor(Math.random()*1801)); }\n                        else { "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.String r5 = ".done(); }\n                    }\n                    setTimeout(stepScroll, 250 + Math.floor(Math.random()*300));\n                } catch(e) { "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.String r5 = ".done(); }\n            })();\n        "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = kotlin.text.StringsKt.trimIndent(r4)
            android.webkit.WebView r5 = r13.webView
            if (r5 == 0) goto L78
            r6 = 0
            r5.evaluateJavascript(r4, r6)
        L78:
            return
    }

    private static final void start$lambda$1(com.softworks.ytlite.AmbientSession r7) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x00cc: FILL_ARRAY_DATA  , data: [-65, 96, 1, 61, -63, 43} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00d4: FILL_ARRAY_DATA  , data: [-53, 8, 104, 78, -27, 27, -126, 102} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r7.destroy()     // Catch: java.lang.Throwable -> La5
            android.webkit.WebView r0 = new android.webkit.WebView     // Catch: java.lang.Throwable -> La5
            android.content.Context r2 = r7.context     // Catch: java.lang.Throwable -> La5
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> La5
            r0.<init>(r2)     // Catch: java.lang.Throwable -> La5
            r2 = 0
            r0.setBackgroundColor(r2)     // Catch: java.lang.Throwable -> La5
            r3 = 0
            r0.setAlpha(r3)     // Catch: java.lang.Throwable -> La5
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams     // Catch: java.lang.Throwable -> La5
            r4 = 360(0x168, float:5.04E-43)
            r5 = 640(0x280, float:8.97E-43)
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> La5
            android.view.ViewGroup$LayoutParams r3 = (android.view.ViewGroup.LayoutParams) r3     // Catch: java.lang.Throwable -> La5
            r0.setLayoutParams(r3)     // Catch: java.lang.Throwable -> La5
            android.content.Context r3 = r7.context     // Catch: java.lang.Throwable -> La5
            android.content.res.Resources r3 = r3.getResources()     // Catch: java.lang.Throwable -> La5
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()     // Catch: java.lang.Throwable -> La5
            int r4 = r3.widthPixels     // Catch: java.lang.Throwable -> La5
            r5 = 1
            int r4 = r4 - r5
            float r4 = (float) r4     // Catch: java.lang.Throwable -> La5
            r0.setTranslationX(r4)     // Catch: java.lang.Throwable -> La5
            int r4 = r3.heightPixels     // Catch: java.lang.Throwable -> La5
            int r4 = r4 - r5
            float r4 = (float) r4     // Catch: java.lang.Throwable -> La5
            r0.setTranslationY(r4)     // Catch: java.lang.Throwable -> La5
            android.webkit.WebSettings r4 = r0.getSettings()     // Catch: java.lang.Throwable -> La5
            r6 = 16
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> La5
            r6 = {x00dc: FILL_ARRAY_DATA  , data: [109, -60, -68, 54, -34, -92, -32, -24, 100, -58, -69, 77, -107, -2, -70, -88} // fill-array     // Catch: java.lang.Throwable -> La5
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> La5
            r1 = {x00e8: FILL_ARRAY_DATA  , data: [10, -95, -56, 101, -69, -48, -108, -127} // fill-array     // Catch: java.lang.Throwable -> La5
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r6, r1)     // Catch: java.lang.Throwable -> La5
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)     // Catch: java.lang.Throwable -> La5
            r1 = r4
            r1.setJavaScriptEnabled(r5)     // Catch: java.lang.Throwable -> La5
            r1.setDomStorageEnabled(r5)     // Catch: java.lang.Throwable -> La5
            r1.setMediaPlaybackRequiresUserGesture(r2)     // Catch: java.lang.Throwable -> La5
            com.softworks.ytlite.AmbientSession$start$1$1 r2 = new com.softworks.ytlite.AmbientSession$start$1$1     // Catch: java.lang.Throwable -> La5
            r2.<init>(r7)     // Catch: java.lang.Throwable -> La5
            android.webkit.WebViewClient r2 = (android.webkit.WebViewClient) r2     // Catch: java.lang.Throwable -> La5
            r0.setWebViewClient(r2)     // Catch: java.lang.Throwable -> La5
            com.softworks.ytlite.AmbientSession$AmbientJs r2 = new com.softworks.ytlite.AmbientSession$AmbientJs     // Catch: java.lang.Throwable -> La5
            r2.<init>(r7)     // Catch: java.lang.Throwable -> La5
            com.softworks.ytlite.BridgeNames r4 = com.softworks.ytlite.BridgeNames.INSTANCE     // Catch: java.lang.Throwable -> La5
            android.content.Context r5 = r7.context     // Catch: java.lang.Throwable -> La5
            java.lang.String r4 = r4.ambient(r5)     // Catch: java.lang.Throwable -> La5
            r0.addJavascriptInterface(r2, r4)     // Catch: java.lang.Throwable -> La5
            r7.webView = r0     // Catch: java.lang.Throwable -> La5
            java.lang.String r2 = r7.entryUrl()     // Catch: java.lang.Throwable -> La5
            r0.loadUrl(r2)     // Catch: java.lang.Throwable -> La5
            android.os.Handler r2 = r7.mainHandler     // Catch: java.lang.Throwable -> La5
            com.softworks.ytlite.AmbientSession$$ExternalSyntheticLambda0 r4 = new com.softworks.ytlite.AmbientSession$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> La5
            r4.<init>(r7)     // Catch: java.lang.Throwable -> La5
            r5 = 3000(0xbb8, double:1.482E-320)
            r2.postDelayed(r4, r5)     // Catch: java.lang.Throwable -> La5
            goto Lca
        La5:
            r0 = move-exception
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r1 = r7.log
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "ambient: start error "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r1.invoke(r2)
            r7.destroy()
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r7.onFail
            r1.invoke()
        Lca:
            return
    }

    private static final void start$lambda$1$lambda$0(com.softworks.ytlite.AmbientSession r3) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0032: FILL_ARRAY_DATA  , data: [33, 102, 5, 13, -102, 91} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x003a: FILL_ARRAY_DATA  , data: [85, 14, 108, 126, -66, 107, -124, 70} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r3.log
            r2 = 28
            byte[] r2 = new byte[r2]
            r2 = {x0042: FILL_ARRAY_DATA  , data: [116, -61, 122, 12, -42, -77, 10, -84, 53, -38, 113, 8, -42, -78, 11, -30, 53, -51, 121, 21, -109, -81, 27, -9, 118, -58, 125, 1} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0054: FILL_ARRAY_DATA  , data: [21, -82, 24, 101, -77, -35, 126, -106} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r0.invoke(r1)
            r3.destroy()
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3.onDone
            r0.invoke()
            return
    }

    public final void start() {
            r3 = this;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r0 = r3.log
            r1 = 25
            byte[] r1 = new byte[r1]
            r1 = {x0022: FILL_ARRAY_DATA  , data: [33, -112, 73, 31, 78, 30, 38, -28, 96, -98, 89, 19, 74, 4, 59, -80, 39, -35, 92, 19, 73, 6, 59, -69, 55} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0034: FILL_ARRAY_DATA  , data: [64, -3, 43, 118, 43, 112, 82, -34} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r0.invoke(r1)
            android.os.Handler r0 = r3.mainHandler
            com.softworks.ytlite.AmbientSession$$ExternalSyntheticLambda1 r1 = new com.softworks.ytlite.AmbientSession$$ExternalSyntheticLambda1
            r1.<init>(r3)
            r0.post(r1)
            return
    }
}
