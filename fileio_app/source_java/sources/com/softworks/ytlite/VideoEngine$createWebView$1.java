package com.softworks.ytlite;
/* compiled from: VideoEngine.kt */
@kotlin.Metadata(d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J.\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001c\u0010\u0017\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u0018"}, d2 = {"com/softworks/ytlite/VideoEngine$createWebView$1", "Landroid/webkit/WebViewClient;", "doUpdateVisitedHistory", "", "view", "Landroid/webkit/WebView;", "url", "", "isReload", "", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "errorCode", "", "description", "failingUrl", "shouldInterceptRequest", "Landroid/webkit/WebResourceResponse;", "request", "Landroid/webkit/WebResourceRequest;", "shouldOverrideUrlLoading", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class VideoEngine$createWebView$1 extends android.webkit.WebViewClient {
    final /* synthetic */ com.softworks.ytlite.VideoEngine this$0;

    public static /* synthetic */ void $r8$lambda$iTTVs4KWcf5DTbtkwfqmn2CAntk(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            onReceivedError$lambda$1(r0, r1)
            return
    }

    VideoEngine$createWebView$1(com.softworks.ytlite.VideoEngine r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    private static final void onReceivedError$lambda$1(com.softworks.ytlite.VideoEngine r3, java.lang.String r4) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x002c: FILL_ARRAY_DATA  , data: [-124, 42, -30, 78, 40, -94} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0034: FILL_ARRAY_DATA  , data: [-16, 66, -117, 61, 12, -110, 36, 49} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r4 != 0) goto L27
            r0 = 22
            byte[] r0 = new byte[r0]
            r0 = {x003c: FILL_ARRAY_DATA  , data: [14, -67, 16, 104, -24, 127, -8, -28, 11, -25, 29, 119, -18, 49, -94, -87, 3, -25, 7, 119, -10, 106} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x004c: FILL_ARRAY_DATA  , data: [102, -55, 100, 24, -101, 69, -41, -53} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            goto L28
        L27:
            r0 = r4
        L28:
            com.softworks.ytlite.VideoEngine.access$loadUrl(r3, r0)
            return
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(android.webkit.WebView r10, java.lang.String r11, boolean r12) {
            r9 = this;
            super.doUpdateVisitedHistory(r10, r11, r12)
            if (r11 != 0) goto L6
            return
        L6:
            r0 = r11
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "doUpdateVisitedHistory url="
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x02e2: FILL_ARRAY_DATA  , data: [-75, 50, 77, -122, -57, 114, 65, 5} // fill-array
            byte[] r4 = new byte[r2]
            r4 = {x02ea: FILL_ARRAY_DATA  , data: [-102, 64, 40, -11, -78, 30, 53, 118} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r4 = 0
            r5 = 2
            r6 = 0
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r3, r4, r5, r6)
            if (r1 == 0) goto L71
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.String r1 = com.softworks.ytlite.VideoEngine.access$getClickerInjectedUrl$p(r1)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r1 != 0) goto L71
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r7 = "SPA nav to results ("
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r7 = ") – injecting result clicker"
            java.lang.StringBuilder r3 = r3.append(r7)
            java.lang.String r3 = r3.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r3)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$setClickerInjectedUrl$p(r1, r0)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$injectResultClicker(r1)
        L71:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = com.softworks.ytlite.VideoEngine.access$getPlayerInjected$p(r1)
            boolean r1 = r1.get()
            r3 = 6
            if (r1 == 0) goto Ldc
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r1)
            if (r1 != 0) goto Ldc
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r1)
            if (r1 != 0) goto Ldc
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            byte[] r7 = new byte[r3]
            r7 = {x02f2: FILL_ARRAY_DATA  , data: [73, 9, -25, 53, -19, -126} // fill-array
            byte[] r8 = new byte[r2]
            r8 = {x02fa: FILL_ARRAY_DATA  , data: [102, 126, -122, 65, -114, -22, 63, 108} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r5, r6)
            if (r1 == 0) goto Ldc
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            com.softworks.ytlite.VideoEngine r7 = r9.this$0
            java.lang.String r7 = com.softworks.ytlite.VideoEngine.access$targetId(r7)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r5, r6)
            if (r1 != 0) goto Ldc
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "SPA nav to non-target watch ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ") – killing up-next video, cycle continues (watchMs decides)"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$evaluateJsKillMedia(r1)
            return
        Ldc:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = com.softworks.ytlite.VideoEngine.access$getPlayedOnce$p(r1)
            boolean r1 = r1.get()
            if (r1 == 0) goto L146
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r1)
            if (r1 != 0) goto L146
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r1)
            if (r1 != 0) goto L146
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            byte[] r7 = new byte[r3]
            r7 = {x0302: FILL_ARRAY_DATA  , data: [37, 120, 27, -66, 127, -7} // fill-array
            byte[] r8 = new byte[r2]
            r8 = {x030a: FILL_ARRAY_DATA  , data: [10, 15, 122, -54, 28, -111, -21, -66} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r5, r6)
            if (r1 == 0) goto L146
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            com.softworks.ytlite.VideoEngine r7 = r9.this$0
            java.lang.String r7 = com.softworks.ytlite.VideoEngine.access$targetId(r7)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r5, r6)
            if (r1 != 0) goto L146
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "AFTER-PLAY guard: non-target watch URL ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ") – killing media, full target watch continues"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$evaluateJsKillMedia(r1)
            return
        L146:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r1)
            if (r1 == 0) goto L1b8
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r7 = 7
            byte[] r7 = new byte[r7]
            r7 = {x0312: FILL_ARRAY_DATA  , data: [85, -93, -65, 126, -71, 39, -44} // fill-array
            byte[] r8 = new byte[r2]
            r8 = {x031a: FILL_ARRAY_DATA  , data: [122, -48, -41, 17, -53, 83, -89, -22} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r5, r6)
            if (r1 == 0) goto L1b8
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r1)
            if (r1 == 0) goto L194
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "post-target tail round: shorts URL ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ") – recovering next tail round"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$postTargetNextRound(r1)
            goto L1b7
        L194:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "browse round: shorts URL ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ") – recovering next round (no sidebar scan)"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$browseNextRound(r1)
        L1b7:
            return
        L1b8:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r1)
            if (r1 == 0) goto L258
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            byte[] r7 = new byte[r3]
            r7 = {x0322: FILL_ARRAY_DATA  , data: [17, 42, -17, -54, -117, 10} // fill-array
            byte[] r8 = new byte[r2]
            r8 = {x032a: FILL_ARRAY_DATA  , data: [62, 93, -114, -66, -24, 98, -31, 77} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r5, r6)
            if (r1 == 0) goto L258
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            com.softworks.ytlite.VideoEngine r7 = r9.this$0
            java.lang.String r7 = com.softworks.ytlite.VideoEngine.access$targetId(r7)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r5, r6)
            if (r1 != 0) goto L258
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = com.softworks.ytlite.VideoEngine.access$getPlayerInjected$p(r1)
            boolean r1 = r1.get()
            if (r1 == 0) goto L1fe
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r1)
            if (r1 == 0) goto L258
        L1fe:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getExpectBrowseWatch$p(r1)
            if (r1 == 0) goto L225
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "SPA: short video watch confirmed ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ")"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            goto L257
        L225:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "SPA: short video watch page ("
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r4 = ") – starting short watch"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r3)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            r3 = 3
            byte[] r3 = new byte[r3]
            r3 = {x0332: FILL_ARRAY_DATA  , data: [74, -26, -45} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x0338: FILL_ARRAY_DATA  , data: [57, -106, -78, 37, 108, -119, -85, 123} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)
            com.softworks.ytlite.VideoEngine.access$browseStartWatch(r1, r2, r0)
        L257:
            return
        L258:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = com.softworks.ytlite.VideoEngine.access$getPlayerInjected$p(r1)
            boolean r1 = r1.get()
            if (r1 != 0) goto L2e0
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            byte[] r3 = new byte[r3]
            r3 = {x0340: FILL_ARRAY_DATA  , data: [62, 58, 55, -68, -23, 111} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x0348: FILL_ARRAY_DATA  , data: [17, 77, 86, -56, -118, 7, 58, -29} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r2, r4, r5, r6)
            if (r1 == 0) goto L2e0
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            com.softworks.ytlite.VideoEngine r2 = r9.this$0
            java.lang.String r2 = com.softworks.ytlite.VideoEngine.access$targetId(r2)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r2, r4, r5, r6)
            if (r1 == 0) goto L2e0
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            boolean r1 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r1)
            if (r1 != 0) goto L2e0
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "SPA nav to target watch ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ") – injecting player controller"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$setBrowseMode$p(r1, r4)
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.lang.Runnable r1 = com.softworks.ytlite.VideoEngine.access$getClickWatchdogTask$p(r1)
            if (r1 == 0) goto L2ce
            com.softworks.ytlite.VideoEngine r2 = r9.this$0
            r3 = 0
            android.os.Handler r5 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r2)
            r5.removeCallbacks(r1)
            com.softworks.ytlite.VideoEngine.access$setClickWatchdogTask$p(r2, r6)
        L2ce:
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            java.util.concurrent.atomic.AtomicBoolean r1 = com.softworks.ytlite.VideoEngine.access$getPlayerInjected$p(r1)
            r2 = 1
            boolean r1 = r1.compareAndSet(r4, r2)
            if (r1 == 0) goto L2e0
            com.softworks.ytlite.VideoEngine r1 = r9.this$0
            com.softworks.ytlite.VideoEngine.access$injectPlayerController(r1)
        L2e0:
            return
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(android.webkit.WebView r4, java.lang.String r5) {
            r3 = this;
            super.onPageFinished(r4, r5)
            if (r5 == 0) goto L30
            com.softworks.ytlite.VideoEngine r0 = r3.this$0
            java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r0)
            boolean r0 = r0.get()
            if (r0 != 0) goto L12
            goto L30
        L12:
            com.softworks.ytlite.VideoEngine r0 = r3.this$0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "onPageFinished url="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            com.softworks.ytlite.VideoEngine.access$log(r0, r1)
            com.softworks.ytlite.VideoEngine r0 = r3.this$0
            com.softworks.ytlite.VideoEngine.access$handlePage(r0, r5)
            return
        L30:
            return
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(android.webkit.WebView r20, java.lang.String r21, android.graphics.Bitmap r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            super.onPageStarted(r20, r21, r22)
            if (r21 != 0) goto Lc
            java.lang.String r2 = ""
            goto Le
        Lc:
            r2 = r21
        Le:
            r3 = 27
            byte[] r3 = new byte[r3]
            r3 = {x038e: FILL_ARRAY_DATA  , data: [-64, -113, -58, -59, -67, -60, -128, -55, -55, -104, -47, -38, -69, -112, -37, -107, -122, -100, -35, -38, -87, -110, -54, -56, -53, -108, -33} // fill-array
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x03a0: FILL_ARRAY_DATA  , data: [-88, -5, -78, -75, -50, -2, -81, -26} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            r5 = 0
            r6 = 2
            r7 = 0
            boolean r3 = kotlin.text.StringsKt.startsWith$default(r2, r3, r5, r6, r7)
            r8 = 1
            if (r3 != 0) goto L75
            r3 = 30
            byte[] r3 = new byte[r3]
            r3 = {x03a8: FILL_ARRAY_DATA  , data: [0, -100, 25, -108, -21, 63, -75, -36, 27, -115, 31, -110, -15, 102, -1, -35, 15, -121, 2, -125, -12, 96, -5, -125, 1, -101, 67, -121, -9, 104} // fill-array
            byte[] r9 = new byte[r4]
            r9 = {x03bc: FILL_ARRAY_DATA  , data: [104, -24, 109, -28, -104, 5, -102, -13} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r9)
            boolean r3 = kotlin.text.StringsKt.startsWith$default(r2, r3, r5, r6, r7)
            if (r3 != 0) goto L75
            r3 = r2
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r9 = 12
            byte[] r9 = new byte[r9]
            r9 = {x03c4: FILL_ARRAY_DATA  , data: [-15, 29, 13, 92, -110, 12, 124, -18, -51, 31, 22, 68} // fill-array
            byte[] r10 = new byte[r4]
            r10 = {x03ce: FILL_ARRAY_DATA  , data: [-94, 120, 127, 42, -5, 111, 25, -94} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r9, r5, r6, r7)
            if (r3 != 0) goto L75
            r3 = r2
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r9 = 6
            byte[] r9 = new byte[r9]
            r9 = {x03d6: FILL_ARRAY_DATA  , data: [-68, 96, 10, 83, -125, -14} // fill-array
            byte[] r10 = new byte[r4]
            r10 = {x03de: FILL_ARRAY_DATA  , data: [-49, 9, 109, 61, -22, -100, -113, 118} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r9, r5, r6, r7)
            if (r3 == 0) goto Lc5
        L75:
            com.softworks.ytlite.VideoEngine r3 = r0.this$0
            java.util.concurrent.atomic.AtomicBoolean r3 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r3)
            boolean r3 = r3.get()
            if (r3 == 0) goto Lc5
            com.softworks.ytlite.VideoEngine r3 = r0.this$0
            boolean r3 = com.softworks.ytlite.VideoEngine.access$getLoginRefused$p(r3)
            if (r3 != 0) goto Lc5
            com.softworks.ytlite.VideoEngine r3 = r0.this$0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "login wall detected at "
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r6 = " – refusing anonymous cycle"
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.String r4 = r4.toString()
            com.softworks.ytlite.VideoEngine.access$log(r3, r4)
            com.softworks.ytlite.VideoEngine r3 = r0.this$0
            com.softworks.ytlite.VideoEngine.access$setLoginRefused$p(r3, r8)
            com.softworks.ytlite.VideoEngine r3 = r0.this$0
            boolean r3 = com.softworks.ytlite.VideoEngine.access$fromUserOpen(r3)
            if (r3 == 0) goto Lbf
            com.softworks.ytlite.q r3 = com.softworks.ytlite.q.INSTANCE
            com.softworks.ytlite.VideoEngine r4 = r0.this$0
            android.content.Context r4 = com.softworks.ytlite.VideoEngine.access$getContext$p(r4)
            r3.showLogin(r4)
        Lbf:
            com.softworks.ytlite.VideoEngine r3 = r0.this$0
            com.softworks.ytlite.VideoEngine.access$finishCycle(r3, r5)
            return
        Lc5:
            java.util.Locale r3 = java.util.Locale.US
            byte[] r9 = new byte[r6]
            r9 = {x03e6: FILL_ARRAY_DATA  , data: [31, -98} // fill-array
            byte[] r10 = new byte[r4]
            r10 = {x03ec: FILL_ARRAY_DATA  , data: [74, -51, -40, -93, 7, -50, 29, -85} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r9)
            java.lang.String r3 = r2.toLowerCase(r3)
            r9 = 16
            byte[] r9 = new byte[r9]
            r9 = {x03f4: FILL_ARRAY_DATA  , data: [71, 9, -111, 42, 69, -27, 45, -76, 82, 21, -72, 109, 28, -82, 113, -34} // fill-array
            byte[] r10 = new byte[r4]
            r10 = {x0400: FILL_ARRAY_DATA  , data: [51, 102, -35, 69, 50, -128, 95, -9} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r9)
            r9 = r3
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            r10 = 7
            byte[] r11 = new byte[r10]
            r11 = {x0408: FILL_ARRAY_DATA  , data: [94, 3, -17, 73, 61, 54, -122} // fill-array
            byte[] r12 = new byte[r4]
            r12 = {x0410: FILL_ARRAY_DATA  , data: [113, 112, -128, 59, 79, 79, -87, 41} // fill-array
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            boolean r9 = kotlin.text.StringsKt.contains$default(r9, r11, r5, r6, r7)
            if (r9 != 0) goto L18c
            r9 = r3
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            byte[] r10 = new byte[r10]
            r10 = {x0418: FILL_ARRAY_DATA  , data: [-46, 93, -29, -96, 98, 63, 73} // fill-array
            byte[] r11 = new byte[r4]
            r11 = {x0420: FILL_ARRAY_DATA  , data: [-79, 60, -109, -44, 1, 87, 40, -52} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r9 = kotlin.text.StringsKt.contains$default(r9, r10, r5, r6, r7)
            if (r9 != 0) goto L18c
            r9 = r3
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            r10 = 9
            byte[] r10 = new byte[r10]
            r10 = {x0428: FILL_ARRAY_DATA  , data: [126, 25, -32, 15, 117, -39, 10, -30, 109} // fill-array
            byte[] r11 = new byte[r4]
            r11 = {x0432: FILL_ARRAY_DATA  , data: [12, 124, -125, 110, 5, -83, 105, -118} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r9 = kotlin.text.StringsKt.contains$default(r9, r10, r5, r6, r7)
            if (r9 != 0) goto L18c
            r9 = r3
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            r10 = 15
            byte[] r10 = new byte[r10]
            r10 = {x043a: FILL_ARRAY_DATA  , data: [76, -54, -50, 14, -84, 27, 50, 54, 77, -42, -38, 27, -65, 19, 61} // fill-array
            byte[] r11 = new byte[r4]
            r11 = {x0446: FILL_ARRAY_DATA  , data: [57, -92, -69, 125, -39, 122, 94, 27} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r9 = kotlin.text.StringsKt.contains$default(r9, r10, r5, r6, r7)
            if (r9 != 0) goto L18c
            r9 = r3
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            r10 = 11
            byte[] r11 = new byte[r10]
            r11 = {x044e: FILL_ARRAY_DATA  , data: [-105, 93, -87, 94, 102, 117, -57, -109, -101, 93, -87} // fill-array
            byte[] r12 = new byte[r4]
            r12 = {x0458: FILL_ARRAY_DATA  , data: [-7, 50, -35, 115, 7, 88, -75, -4} // fill-array
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            boolean r9 = kotlin.text.StringsKt.contains$default(r9, r11, r5, r6, r7)
            if (r9 != 0) goto L18c
            r9 = r3
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            byte[] r10 = new byte[r10]
            r10 = {x0460: FILL_ARRAY_DATA  , data: [-12, 66, -18, -53, -38, -122, -46, -85, -18, 66, -11} // fill-array
            byte[] r4 = new byte[r4]
            r4 = {x046a: FILL_ARRAY_DATA  , data: [-105, 45, -128, -83, -77, -12, -65, -117} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r10, r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.contains$default(r9, r4, r5, r6, r7)
            if (r4 == 0) goto L1cc
        L18c:
            com.softworks.ytlite.VideoEngine r4 = r0.this$0
            java.util.concurrent.atomic.AtomicBoolean r4 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r4)
            boolean r4 = r4.get()
            if (r4 == 0) goto L1cc
            com.softworks.ytlite.VideoEngine r4 = r0.this$0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "BOT WALL at "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r2)
            java.lang.String r7 = " – stamping cooldown, refusing cycle"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.softworks.ytlite.VideoEngine.access$log(r4, r6)
            com.softworks.ytlite.Heartbeat r4 = com.softworks.ytlite.Heartbeat.INSTANCE
            com.softworks.ytlite.VideoEngine r6 = r0.this$0
            android.content.Context r6 = com.softworks.ytlite.VideoEngine.access$getContext$p(r6)
            r4.markBotWall(r6)
            com.softworks.ytlite.VideoEngine r4 = r0.this$0
            com.softworks.ytlite.VideoEngine.access$setLoginRefused$p(r4, r8)
            com.softworks.ytlite.VideoEngine r4 = r0.this$0
            com.softworks.ytlite.VideoEngine.access$finishCycle(r4, r5)
            return
        L1cc:
            com.softworks.ytlite.VideoEngine r4 = r0.this$0
            kotlin.Pair r4 = com.softworks.ytlite.VideoEngine.access$screenProfile(r4)
            java.lang.Object r5 = r4.getFirst()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Object r6 = r4.getSecond()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "\n                    (function(){\n                        try {\n                            // ── #4 visibility handling ────────────────────────────\n                            // NO document.hidden / visibilityState spoofing here.\n                            // A WebView parked in a live WindowManager overlay\n                            // window is never actually hidden: the renderer keeps\n                            // running and the document reports its real state,\n                            // exactly like a foreground browser tab. Spoofing it\n                            // (forcing visible=true always) is an artificial\n                            // telemetry signal and adds a fingerprint a real\n                            // browser never has. YouTube pauses only when the\n                            // renderer is suspended — which the overlay layout\n                            // (always-visible window) prevents.\n                            // ── Tip 8 (2026-12-13): automation-spoof block REMOVED.\n                            // Object.defineProperty(navigator,'webdriver',…) /\n                            // window.chrome = {...} / navigator.plugins = {length:5}\n                            // are classic bot-patch signatures a fingerprint service\n                            // probes for. On a real Android WebView: webdriver is\n                            // already false, plugins.length is 0 (5 = fake desktop),\n                            // window.chrome is undefined. The renderer's real\n                            // answers are the consistent ones — let JS see them.\n                            // Only screen dimensions are pinned (stable per-device\n                            // spread so 500 devices don't report one identical\n                            // viewport); those match the overlay layout window.\n                            Object.defineProperty(screen, 'width',  {get: function(){ return "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r5)
            java.lang.String r9 = "; }});\n                            Object.defineProperty(screen, 'height', {get: function(){ return "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r6)
            java.lang.String r9 = "; }});\n                            Object.defineProperty(screen, 'availWidth',  {get: function(){ return "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r5)
            java.lang.String r9 = "; }});\n                            Object.defineProperty(screen, 'availHeight', {get: function(){ return "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r6)
            java.lang.String r9 = "; }});\n                        } catch(e) {}\n                    })();\n                "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = kotlin.text.StringsKt.trimIndent(r8)
            if (r1 == 0) goto L22a
            r1.evaluateJavascript(r8, r7)
        L22a:
            java.lang.String r9 = "(function(){ try{ if (window."
            if (r1 == 0) goto L2d7
            com.softworks.ytlite.VideoEngine r10 = r0.this$0
            java.lang.String r10 = com.softworks.ytlite.VideoEngine.access$getJsPrefix$p(r10)
            com.softworks.ytlite.VideoEngine r11 = r0.this$0
            java.lang.String r11 = com.softworks.ytlite.VideoEngine.access$getJsPrefix$p(r11)
            com.softworks.ytlite.VideoEngine r12 = r0.this$0
            java.lang.String r12 = com.softworks.ytlite.VideoEngine.access$targetId(r12)
            com.softworks.ytlite.VideoEngine r13 = r0.this$0
            boolean r13 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r13)
            com.softworks.ytlite.VideoEngine r14 = r0.this$0
            boolean r14 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r14)
            com.softworks.ytlite.VideoEngine r15 = r0.this$0
            java.lang.String r15 = com.softworks.ytlite.VideoEngine.access$getBridgeName$p(r15)
            com.softworks.ytlite.VideoEngine r7 = r0.this$0
            java.lang.String r7 = com.softworks.ytlite.VideoEngine.access$getBridgeName$p(r7)
            r16 = r2
            com.softworks.ytlite.VideoEngine r2 = r0.this$0
            java.lang.String r2 = com.softworks.ytlite.VideoEngine.access$getBridgeName$p(r2)
            r17 = r3
            com.softworks.ytlite.VideoEngine r3 = r0.this$0
            java.lang.String r3 = com.softworks.ytlite.VideoEngine.access$getBridgeName$p(r3)
            r18 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.String r10 = "sentryArmed) return; window."
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.StringBuilder r4 = r4.append(r11)
            java.lang.String r10 = "sentryArmed = true; var T = '"
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.StringBuilder r4 = r4.append(r12)
            java.lang.String r10 = "'; var BROWSE = "
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.StringBuilder r4 = r4.append(r13)
            java.lang.String r10 = "; var POST = "
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.StringBuilder r4 = r4.append(r14)
            java.lang.String r10 = "; function isBrowseRound(){ try{ if (!BROWSE) return false; var h = location.href||''; return h.indexOf('/watch') >= 0 && h.indexOf('v=' + T) < 0; }catch(e){ return false; } } function isPostTail(){ try{ return POST; }catch(e){ return false; } } function killAll(){ try{ var vs = document.querySelectorAll('video'); for (var i=0;i<vs.length;i++){ try{ vs[i].pause(); vs[i].removeAttribute('src'); vs[i].load(); }catch(e){} } }catch(e){} "
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.StringBuilder r4 = r4.append(r15)
            java.lang.String r10 = ".onPlayFinished(); } function checkUrl(){ try{ var h = location.href || ''; if (h.indexOf('/watch') >= 0 && h.indexOf('v=' + T) < 0 && !isBrowseRound() && !isPostTail()) { "
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r7 = ".log('sentry: non-target watch url '+h); killAll(); } }catch(e){} } var __origPS = history.pushState; history.pushState = function(){ __origPS.apply(history, arguments); checkUrl(); }; var __origRS = history.replaceState; history.replaceState = function(){ __origRS.apply(history, arguments); checkUrl(); }; document.addEventListener('play', function(e){ try{ var el = e.target; if (el && el.tagName === 'VIDEO'){ var h = location.href || ''; "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r4 = ".log('sentry: play event on ' + (h.indexOf('v=') >= 0 ? h.split('v=')[1].split('&')[0] : '?')); if (h.indexOf('/watch') >= 0 && h.indexOf('v=' + T) < 0 && !isBrowseRound() && !isPostTail()){ killAll(); } } }catch(e2){} }, true); new MutationObserver(function(){ try{ var vs = document.querySelectorAll('video'); if (vs.length > 1){ "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = ".log('sentry: multiple video elements (likely preroll ad swap) – ignoring'); } }catch(e){} }).observe(document.documentElement, {childList:true, subtree:true}); checkUrl(); }catch(e){} })();"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            r1.evaluateJavascript(r2, r3)
            goto L2dd
        L2d7:
            r16 = r2
            r17 = r3
            r18 = r4
        L2dd:
            com.softworks.ytlite.VideoEngine r2 = r0.this$0
            boolean r2 = com.softworks.ytlite.VideoEngine.access$currentSoundOn(r2)
            if (r2 != 0) goto L38d
        L2e6:
            double r2 = java.lang.Math.random()
            r10 = 4569063951553953530(0x3f689374bc6a7efa, double:0.003)
            double r2 = r2 * r10
            r10 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            double r2 = r2 + r10
            if (r1 == 0) goto L38d
            com.softworks.ytlite.VideoEngine r4 = r0.this$0
            java.lang.String r4 = com.softworks.ytlite.VideoEngine.access$getJsPrefix$p(r4)
            com.softworks.ytlite.VideoEngine r7 = r0.this$0
            java.lang.String r7 = com.softworks.ytlite.VideoEngine.access$getJsPrefix$p(r7)
            com.softworks.ytlite.VideoEngine r10 = r0.this$0
            java.lang.String r10 = com.softworks.ytlite.VideoEngine.access$getBridgeName$p(r10)
            com.softworks.ytlite.VideoEngine r11 = r0.this$0
            java.lang.String r11 = com.softworks.ytlite.VideoEngine.access$getJsPrefix$p(r11)
            com.softworks.ytlite.VideoEngine r12 = r0.this$0
            java.lang.String r12 = com.softworks.ytlite.VideoEngine.access$getJsPrefix$p(r12)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.StringBuilder r9 = r13.append(r9)
            java.lang.StringBuilder r4 = r9.append(r4)
            java.lang.String r9 = "silencerArmed) return; window."
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r7 = "silencerArmed = true; function __silent(el){ try{ if (el && el.tagName === 'VIDEO'){ if (el.muted) el.muted = false; if (el.volume !== "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r7 = "){ el.volume = "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r7 = "; "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.String r7 = ".log('whisper: volume="
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r7 = " on '+((el.currentSrc||'').split('/').pop().slice(0,24)||'video')); } } }catch(e){} } function __silenceAll(){ try{ var vs = document.querySelectorAll('video'); for (var i=0;i<vs.length;i++){ if (!vs[i]."
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r11)
            java.lang.String r7 = "silenced){ vs[i]."
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r12)
            java.lang.String r7 = "silenced = true; __silent(vs[i]); } } }catch(e){} } __silenceAll(); document.addEventListener('play', function(e){ __silent(e.target); }, true); document.addEventListener('volumechange', function(e){ var t = e.target; if (t && t.tagName === 'VIDEO' && t.volume !== "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r7 = ") t.volume = "
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r4 = r4.append(r2)
            java.lang.String r7 = "; }, true); new MutationObserver(function(){ __silenceAll(); }).observe(document.documentElement, {childList:true, subtree:true}); (function silencerLoop(){ __silenceAll(); setTimeout(silencerLoop, 1500 + Math.floor(Math.random()*2000)); })(); }catch(e){} })();"
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r4 = r4.toString()
            r7 = 0
            r1.evaluateJavascript(r4, r7)
        L38d:
            return
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(android.webkit.WebView r6, int r7, java.lang.String r8, java.lang.String r9) {
            r5 = this;
            super.onReceivedError(r6, r7, r8, r9)
            com.softworks.ytlite.VideoEngine r0 = r5.this$0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "WebView error code="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r2 = " desc="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r2 = " url="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r9)
            java.lang.String r1 = r1.toString()
            r2 = 0
            r3 = 2
            com.softworks.ytlite.VideoEngine.logErr$default(r0, r1, r2, r3, r2)
            r0 = -10
            r1 = 8
            if (r7 != r0) goto L4d
            com.softworks.ytlite.VideoEngine r0 = r5.this$0
            r2 = 54
            byte[] r2 = new byte[r2]
            r2 = {x0096: FILL_ARRAY_DATA  , data: [53, -112, -73, 69, -29, -50, 111, -78, 63, -107, -85, 69, -29, -46, 104, -93, 35, -127, -83, 95, -5, -59, 4, 30, -16, 81, -59, 115, -47, -18, 75, -114, 21, -90, -59, 50, -46, -27, 65, -116, 80, -82, -116, 116, -35, -96, 76, -99, 30, -90, -119, 127, -46, -87} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00b6: FILL_ARRAY_DATA  , data: [112, -62, -27, 26, -74, -128, 36, -4} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            com.softworks.ytlite.VideoEngine.access$log(r0, r1)
            return
        L4d:
            com.softworks.ytlite.VideoEngine r0 = r5.this$0
            int r0 = com.softworks.ytlite.VideoEngine.access$getRetries$p(r0)
            r2 = 1
            if (r0 >= r2) goto L8f
            com.softworks.ytlite.VideoEngine r0 = r5.this$0
            int r3 = com.softworks.ytlite.VideoEngine.access$getRetries$p(r0)
            int r3 = r3 + r2
            com.softworks.ytlite.VideoEngine.access$setRetries$p(r0, r3)
            com.softworks.ytlite.VideoEngine r0 = r5.this$0
            r2 = 16
            byte[] r2 = new byte[r2]
            r2 = {x00be: FILL_ARRAY_DATA  , data: [-91, 110, 127, 42, -11, -28, 127, -4, -71, 110, 127, 47, -29, -74, 55, -19} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00ca: FILL_ARRAY_DATA  , data: [-53, 11, 11, 93, -102, -106, 20, -36} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            com.softworks.ytlite.VideoEngine.access$log(r0, r1)
            com.softworks.ytlite.VideoEngine r0 = r5.this$0
            android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r0)
            com.softworks.ytlite.VideoEngine r1 = r5.this$0
            com.softworks.ytlite.VideoEngine$createWebView$1$$ExternalSyntheticLambda0 r2 = new com.softworks.ytlite.VideoEngine$createWebView$1$$ExternalSyntheticLambda0
            r2.<init>(r1, r9)
            com.softworks.ytlite.VideoEngine r1 = r5.this$0
            int r1 = com.softworks.ytlite.VideoEngine.access$jitter(r1)
            int r1 = r1 + 1500
            long r3 = (long) r1
            r0.postDelayed(r2, r3)
            goto L95
        L8f:
            com.softworks.ytlite.VideoEngine r0 = r5.this$0
            r1 = 0
            com.softworks.ytlite.VideoEngine.access$finishCycle(r0, r1)
        L95:
            return
    }

    @Override // android.webkit.WebViewClient
    public android.webkit.WebResourceResponse shouldInterceptRequest(android.webkit.WebView r2, android.webkit.WebResourceRequest r3) {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r8, android.webkit.WebResourceRequest r9) {
            r7 = this;
            r0 = 0
            if (r9 == 0) goto L8
            android.net.Uri r1 = r9.getUrl()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = 0
            if (r1 != 0) goto Ld
            return r2
        Ld:
            android.net.Uri r1 = r9.getUrl()
            java.lang.String r1 = r1.toString()
            r3 = 13
            byte[] r3 = new byte[r3]
            r3 = {x00a0: FILL_ARRAY_DATA  , data: [-86, 97, -85, 15, -28, -28, -69, 2, -10, 32, -42, 85, -65} // fill-array
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x00ac: FILL_ARRAY_DATA  , data: [-34, 14, -8, 123, -106, -115, -43, 101} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            r3 = 7
            byte[] r3 = new byte[r3]
            r3 = {x00b4: FILL_ARRAY_DATA  , data: [19, 48, -125, -115, -37, 119, -47} // fill-array
            byte[] r5 = new byte[r4]
            r5 = {x00bc: FILL_ARRAY_DATA  , data: [122, 94, -9, -24, -75, 3, -21, 125} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            r5 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r3, r2, r5, r0)
            if (r0 != 0) goto L41
            return r2
        L41:
            java.util.regex.Pattern r0 = com.softworks.ytlite.VideoEngine.access$getINTENT_VID_RE$cp()
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r2 = r0.find()
            r3 = 1
            if (r2 == 0) goto L8a
            com.softworks.ytlite.VideoEngine r2 = r7.this$0
            r5 = 56
            byte[] r5 = new byte[r5]
            r5 = {x00c4: FILL_ARRAY_DATA  , data: [118, -79, 79, -77, 87, -49, -39, -99, 48, -1, 95, -77, 92, -53, -61, -34, 118, -79, 80, -10, 80, -43, -105, -41, 109, -68, 94, -90, 77, -34, -121, -98, 63, -83, 94, -95, 75, -46, -105, -37, 113, -72, 27, -94, 86, -101, -108, -45, 107, -68, 83, -10, 73, -38, -124, -41} // fill-array
            byte[] r4 = new byte[r4]
            r4 = {x00e4: FILL_ARRAY_DATA  , data: [31, -33, 59, -42, 57, -69, -29, -78} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r5, r4)
            com.softworks.ytlite.VideoEngine.access$log(r2, r4)
            if (r8 == 0) goto L6d
            r8.stopLoading()
        L6d:
            com.softworks.ytlite.VideoEngine r2 = r7.this$0
            java.lang.String r4 = r0.group(r3)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "https://m.youtube.com/watch?v="
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            com.softworks.ytlite.VideoEngine.access$loadUrl(r2, r4)
            goto L9f
        L8a:
            com.softworks.ytlite.VideoEngine r2 = r7.this$0
            r5 = 34
            byte[] r5 = new byte[r5]
            r5 = {x00ec: FILL_ARRAY_DATA  , data: [66, -48, 105, -77, -22, -21, 86, -34, 4, -98, 106, -65, -16, -9, 3, -124, 95, -98, 107, -65, -32, -6, 3, -47, 66, -38, 61, -65, -29, -15, 3, -125, 78, -38} // fill-array
            byte[] r4 = new byte[r4]
            r4 = {x0102: FILL_ARRAY_DATA  , data: [43, -66, 29, -42, -124, -97, 108, -15} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r5, r4)
            com.softworks.ytlite.VideoEngine.access$log(r2, r4)
        L9f:
            return r3
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r8, java.lang.String r9) {
            r7 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            r1 = r9
            r2 = 7
            byte[] r2 = new byte[r2]
            r2 = {x0068: FILL_ARRAY_DATA  , data: [-80, -101, -18, -7, 102, -106, -6} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0070: FILL_ARRAY_DATA  , data: [-39, -11, -102, -100, 8, -30, -64, -31} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            r4 = 2
            r5 = 0
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r1, r2, r0, r4, r5)
            if (r2 != 0) goto L1f
            return r0
        L1f:
            java.util.regex.Pattern r0 = com.softworks.ytlite.VideoEngine.access$getINTENT_VID_RE$cp()
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.util.regex.Matcher r0 = r0.matcher(r2)
            boolean r2 = r0.find()
            r4 = 1
            if (r2 == 0) goto L67
            com.softworks.ytlite.VideoEngine r2 = r7.this$0
            r5 = 74
            byte[] r5 = new byte[r5]
            r5 = {x0078: FILL_ARRAY_DATA  , data: [7, -15, 73, -13, 80, 109, -109, -87, 65, -65, 89, -13, 91, 105, -119, -22, 7, -15, 86, -74, 87, 119, -35, -29, 28, -4, 88, -26, 74, 124, -51, -90, 70, -13, 88, -15, 95, 122, -48, -90, 13, -2, 81, -6, 92, 120, -54, -19, 71, -77, 29, -28, 91, 110, -37, -17, 26, -10, 83, -15, 30, 109, -58, -90, 25, -2, 73, -11, 86, 57, -39, -25, 9, -6} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00a2: FILL_ARRAY_DATA  , data: [110, -97, 61, -106, 62, 25, -87, -122} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r5, r3)
            com.softworks.ytlite.VideoEngine.access$log(r2, r3)
            if (r8 == 0) goto L4b
            r8.stopLoading()
        L4b:
            com.softworks.ytlite.VideoEngine r2 = r7.this$0
            java.lang.String r3 = r0.group(r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "https://m.youtube.com/watch?v="
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r3 = r3.toString()
            com.softworks.ytlite.VideoEngine.access$loadUrl(r2, r3)
        L67:
            return r4
    }
}
