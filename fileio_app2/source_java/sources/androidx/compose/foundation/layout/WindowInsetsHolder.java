package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 E2\u00020\u0001:\u0001EB\u0019\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010=\u001a\u00020>2\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010?\u001a\u00020>2\u0006\u0010\u0004\u001a\u00020\u0005J\u0018\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\bJ\u000e\u0010C\u001a\u00020>2\u0006\u0010A\u001a\u00020\u0003J\u000e\u0010D\u001a\u00020>2\u0006\u0010A\u001a\u00020\u0003R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0011\u0010\u0017\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0011\u0010\u0019\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\fR\u0011\u0010!\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\fR\u0011\u0010#\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0010R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0011\u0010+\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0011\u0010-\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\fR\u0011\u0010/\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0010R\u0011\u00101\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\fR\u0011\u00103\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0010R\u0011\u00105\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\fR\u0011\u00107\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\fR\u0011\u00109\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0010R\u0011\u0010;\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0010¨\u0006F"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsHolder;", "", "insets", "Landroidx/core/view/WindowInsetsCompat;", "view", "Landroid/view/View;", "(Landroidx/core/view/WindowInsetsCompat;Landroid/view/View;)V", "accessCount", "", "captionBar", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "getCaptionBar", "()Landroidx/compose/foundation/layout/AndroidWindowInsets;", "captionBarIgnoringVisibility", "Landroidx/compose/foundation/layout/ValueInsets;", "getCaptionBarIgnoringVisibility", "()Landroidx/compose/foundation/layout/ValueInsets;", "consumes", "", "getConsumes", "()Z", "displayCutout", "getDisplayCutout", "ime", "getIme", "imeAnimationSource", "getImeAnimationSource", "imeAnimationTarget", "getImeAnimationTarget", "insetsListener", "Landroidx/compose/foundation/layout/InsetsListener;", "mandatorySystemGestures", "getMandatorySystemGestures", "navigationBars", "getNavigationBars", "navigationBarsIgnoringVisibility", "getNavigationBarsIgnoringVisibility", "safeContent", "Landroidx/compose/foundation/layout/WindowInsets;", "getSafeContent", "()Landroidx/compose/foundation/layout/WindowInsets;", "safeDrawing", "getSafeDrawing", "safeGestures", "getSafeGestures", "statusBars", "getStatusBars", "statusBarsIgnoringVisibility", "getStatusBarsIgnoringVisibility", "systemBars", "getSystemBars", "systemBarsIgnoringVisibility", "getSystemBarsIgnoringVisibility", "systemGestures", "getSystemGestures", "tappableElement", "getTappableElement", "tappableElementIgnoringVisibility", "getTappableElementIgnoringVisibility", "waterfall", "getWaterfall", "decrementAccessors", "", "incrementAccessors", "update", "windowInsets", "types", "updateImeAnimationSource", "updateImeAnimationTarget", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInsetsHolder {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.layout.WindowInsetsHolder.Companion Companion = null;
    private static boolean testInsets;
    private static final java.util.WeakHashMap<android.view.View, androidx.compose.foundation.layout.WindowInsetsHolder> viewMap = null;
    private int accessCount;
    private final androidx.compose.foundation.layout.AndroidWindowInsets captionBar;
    private final androidx.compose.foundation.layout.ValueInsets captionBarIgnoringVisibility;
    private final boolean consumes;
    private final androidx.compose.foundation.layout.AndroidWindowInsets displayCutout;
    private final androidx.compose.foundation.layout.AndroidWindowInsets ime;
    private final androidx.compose.foundation.layout.ValueInsets imeAnimationSource;
    private final androidx.compose.foundation.layout.ValueInsets imeAnimationTarget;
    private final androidx.compose.foundation.layout.InsetsListener insetsListener;
    private final androidx.compose.foundation.layout.AndroidWindowInsets mandatorySystemGestures;
    private final androidx.compose.foundation.layout.AndroidWindowInsets navigationBars;
    private final androidx.compose.foundation.layout.ValueInsets navigationBarsIgnoringVisibility;
    private final androidx.compose.foundation.layout.WindowInsets safeContent;
    private final androidx.compose.foundation.layout.WindowInsets safeDrawing;
    private final androidx.compose.foundation.layout.WindowInsets safeGestures;
    private final androidx.compose.foundation.layout.AndroidWindowInsets statusBars;
    private final androidx.compose.foundation.layout.ValueInsets statusBarsIgnoringVisibility;
    private final androidx.compose.foundation.layout.AndroidWindowInsets systemBars;
    private final androidx.compose.foundation.layout.ValueInsets systemBarsIgnoringVisibility;
    private final androidx.compose.foundation.layout.AndroidWindowInsets systemGestures;
    private final androidx.compose.foundation.layout.AndroidWindowInsets tappableElement;
    private final androidx.compose.foundation.layout.ValueInsets tappableElementIgnoringVisibility;
    private final androidx.compose.foundation.layout.ValueInsets waterfall;

    /* compiled from: WindowInsets.android.kt */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004H\u0007J\"\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsHolder$Companion;", "", "()V", "testInsets", "", "viewMap", "Ljava/util/WeakHashMap;", "Landroid/view/View;", "Landroidx/compose/foundation/layout/WindowInsetsHolder;", "current", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsetsHolder;", "getOrCreateFor", "view", "setUseTestInsets", "", "systemInsets", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "windowInsets", "Landroidx/core/view/WindowInsetsCompat;", "type", "", "name", "", "valueInsetsIgnoringVisibility", "Landroidx/compose/foundation/layout/ValueInsets;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ androidx.compose.foundation.layout.AndroidWindowInsets access$systemInsets(androidx.compose.foundation.layout.WindowInsetsHolder.Companion r0, androidx.core.view.WindowInsetsCompat r1, int r2, java.lang.String r3) {
                androidx.compose.foundation.layout.AndroidWindowInsets r0 = r0.systemInsets(r1, r2, r3)
                return r0
        }

        public static final /* synthetic */ androidx.compose.foundation.layout.ValueInsets access$valueInsetsIgnoringVisibility(androidx.compose.foundation.layout.WindowInsetsHolder.Companion r0, androidx.core.view.WindowInsetsCompat r1, int r2, java.lang.String r3) {
                androidx.compose.foundation.layout.ValueInsets r0 = r0.valueInsetsIgnoringVisibility(r1, r2, r3)
                return r0
        }

        private final androidx.compose.foundation.layout.WindowInsetsHolder getOrCreateFor(android.view.View r5) {
                r4 = this;
                java.util.WeakHashMap r0 = androidx.compose.foundation.layout.WindowInsetsHolder.access$getViewMap$cp()
                monitor-enter(r0)
                java.util.WeakHashMap r1 = androidx.compose.foundation.layout.WindowInsetsHolder.access$getViewMap$cp()     // Catch: java.lang.Throwable -> L1e
                java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r2 = r1.get(r5)     // Catch: java.lang.Throwable -> L1e
                if (r2 != 0) goto L1a
                androidx.compose.foundation.layout.WindowInsetsHolder r2 = new androidx.compose.foundation.layout.WindowInsetsHolder     // Catch: java.lang.Throwable -> L1e
                r3 = 0
                r2.<init>(r3, r5, r3)     // Catch: java.lang.Throwable -> L1e
                r1.put(r5, r2)     // Catch: java.lang.Throwable -> L1e
            L1a:
                androidx.compose.foundation.layout.WindowInsetsHolder r2 = (androidx.compose.foundation.layout.WindowInsetsHolder) r2     // Catch: java.lang.Throwable -> L1e
                monitor-exit(r0)
                return r2
            L1e:
                r5 = move-exception
                monitor-exit(r0)
                throw r5
        }

        private final androidx.compose.foundation.layout.AndroidWindowInsets systemInsets(androidx.core.view.WindowInsetsCompat r2, int r3, java.lang.String r4) {
                r1 = this;
                androidx.compose.foundation.layout.AndroidWindowInsets r0 = new androidx.compose.foundation.layout.AndroidWindowInsets
                r0.<init>(r3, r4)
                if (r2 == 0) goto La
                r0.update$foundation_layout_release(r2, r3)
            La:
                return r0
        }

        private final androidx.compose.foundation.layout.ValueInsets valueInsetsIgnoringVisibility(androidx.core.view.WindowInsetsCompat r1, int r2, java.lang.String r3) {
                r0 = this;
                if (r1 == 0) goto L8
                androidx.core.graphics.Insets r1 = r1.getInsetsIgnoringVisibility(r2)
                if (r1 != 0) goto La
            L8:
                androidx.core.graphics.Insets r1 = androidx.core.graphics.Insets.NONE
            La:
                androidx.compose.foundation.layout.ValueInsets r1 = androidx.compose.foundation.layout.WindowInsets_androidKt.ValueInsets(r1, r3)
                return r1
        }

        public final androidx.compose.foundation.layout.WindowInsetsHolder current(androidx.compose.runtime.Composer r4, int r5) {
                r3 = this;
                java.lang.String r0 = "C(current)627@22834L7,630@22926L161,630@22901L186:WindowInsets.android.kt#2w3rfo"
                r1 = -1366542614(0xffffffffae8c36ea, float:-6.3762176E-11)
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
                boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r0 == 0) goto L14
                r0 = -1
                java.lang.String r2 = "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:626)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
            L14:
                androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
                androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
                r0 = 2023513938(0x789c5f52, float:2.5372864E34)
                java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
                java.lang.Object r5 = r4.consume(r5)
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
                android.view.View r5 = (android.view.View) r5
                androidx.compose.foundation.layout.WindowInsetsHolder r0 = r3.getOrCreateFor(r5)
                r1 = 334587174(0x13f16526, float:6.0936693E-27)
                java.lang.String r2 = "CC(remember):WindowInsets.android.kt#9igjgp"
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r2)
                boolean r1 = r4.changedInstance(r0)
                boolean r2 = r4.changedInstance(r5)
                r1 = r1 | r2
                java.lang.Object r2 = r4.rememberedValue()
                if (r1 != 0) goto L4e
                androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r1 = r1.getEmpty()
                if (r2 != r1) goto L59
            L4e:
                androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1$1 r1 = new androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1$1
                r1.<init>(r0, r5)
                r2 = r1
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                r4.updateRememberedValue(r2)
            L59:
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
                r5 = 0
                androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r2, r4, r5)
                boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r5 == 0) goto L6b
                androidx.compose.runtime.ComposerKt.traceEventEnd()
            L6b:
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
                return r0
        }

        public final void setUseTestInsets(boolean r1) {
                r0 = this;
                androidx.compose.foundation.layout.WindowInsetsHolder.access$setTestInsets$cp(r1)
                return
        }
    }

    static {
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r0 = new androidx.compose.foundation.layout.WindowInsetsHolder$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.layout.WindowInsetsHolder.Companion = r0
            r0 = 8
            androidx.compose.foundation.layout.WindowInsetsHolder.$stable = r0
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            androidx.compose.foundation.layout.WindowInsetsHolder.viewMap = r0
            return
    }

    private WindowInsetsHolder(androidx.core.view.WindowInsetsCompat r10, android.view.View r11) {
            r9 = this;
            r9.<init>()
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r0 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            int r1 = androidx.core.view.WindowInsetsCompat.Type.captionBar()
            java.lang.String r2 = "captionBar"
            androidx.compose.foundation.layout.AndroidWindowInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r1, r2)
            r9.captionBar = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.displayCutout()
            java.lang.String r2 = "displayCutout"
            androidx.compose.foundation.layout.AndroidWindowInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r1, r2)
            r9.displayCutout = r1
            int r2 = androidx.core.view.WindowInsetsCompat.Type.ime()
            java.lang.String r3 = "ime"
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r2, r3)
            r9.ime = r2
            int r3 = androidx.core.view.WindowInsetsCompat.Type.mandatorySystemGestures()
            java.lang.String r4 = "mandatorySystemGestures"
            androidx.compose.foundation.layout.AndroidWindowInsets r3 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r3, r4)
            r9.mandatorySystemGestures = r3
            int r4 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            java.lang.String r5 = "navigationBars"
            androidx.compose.foundation.layout.AndroidWindowInsets r4 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r4, r5)
            r9.navigationBars = r4
            int r4 = androidx.core.view.WindowInsetsCompat.Type.statusBars()
            java.lang.String r5 = "statusBars"
            androidx.compose.foundation.layout.AndroidWindowInsets r4 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r4, r5)
            r9.statusBars = r4
            int r4 = androidx.core.view.WindowInsetsCompat.Type.systemBars()
            java.lang.String r5 = "systemBars"
            androidx.compose.foundation.layout.AndroidWindowInsets r4 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r4, r5)
            r9.systemBars = r4
            int r5 = androidx.core.view.WindowInsetsCompat.Type.systemGestures()
            java.lang.String r6 = "systemGestures"
            androidx.compose.foundation.layout.AndroidWindowInsets r5 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r5, r6)
            r9.systemGestures = r5
            int r6 = androidx.core.view.WindowInsetsCompat.Type.tappableElement()
            java.lang.String r7 = "tappableElement"
            androidx.compose.foundation.layout.AndroidWindowInsets r6 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$systemInsets(r0, r10, r6, r7)
            r9.tappableElement = r6
            if (r10 == 0) goto L83
            androidx.core.view.DisplayCutoutCompat r7 = r10.getDisplayCutout()
            if (r7 == 0) goto L83
            androidx.core.graphics.Insets r7 = r7.getWaterfallInsets()
            if (r7 != 0) goto L85
        L83:
            androidx.core.graphics.Insets r7 = androidx.core.graphics.Insets.NONE
        L85:
            java.lang.String r8 = "waterfall"
            androidx.compose.foundation.layout.ValueInsets r7 = androidx.compose.foundation.layout.WindowInsets_androidKt.ValueInsets(r7, r8)
            r9.waterfall = r7
            androidx.compose.foundation.layout.WindowInsets r4 = (androidx.compose.foundation.layout.WindowInsets) r4
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            androidx.compose.foundation.layout.WindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsKt.union(r4, r2)
            androidx.compose.foundation.layout.WindowInsets r1 = (androidx.compose.foundation.layout.WindowInsets) r1
            androidx.compose.foundation.layout.WindowInsets r1 = androidx.compose.foundation.layout.WindowInsetsKt.union(r2, r1)
            r9.safeDrawing = r1
            androidx.compose.foundation.layout.WindowInsets r6 = (androidx.compose.foundation.layout.WindowInsets) r6
            androidx.compose.foundation.layout.WindowInsets r3 = (androidx.compose.foundation.layout.WindowInsets) r3
            androidx.compose.foundation.layout.WindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsKt.union(r6, r3)
            androidx.compose.foundation.layout.WindowInsets r5 = (androidx.compose.foundation.layout.WindowInsets) r5
            androidx.compose.foundation.layout.WindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsKt.union(r2, r5)
            androidx.compose.foundation.layout.WindowInsets r7 = (androidx.compose.foundation.layout.WindowInsets) r7
            androidx.compose.foundation.layout.WindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsKt.union(r2, r7)
            r9.safeGestures = r2
            androidx.compose.foundation.layout.WindowInsets r1 = androidx.compose.foundation.layout.WindowInsetsKt.union(r1, r2)
            r9.safeContent = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.captionBar()
            java.lang.String r2 = "captionBarIgnoringVisibility"
            androidx.compose.foundation.layout.ValueInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(r0, r10, r1, r2)
            r9.captionBarIgnoringVisibility = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            java.lang.String r2 = "navigationBarsIgnoringVisibility"
            androidx.compose.foundation.layout.ValueInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(r0, r10, r1, r2)
            r9.navigationBarsIgnoringVisibility = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.statusBars()
            java.lang.String r2 = "statusBarsIgnoringVisibility"
            androidx.compose.foundation.layout.ValueInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(r0, r10, r1, r2)
            r9.statusBarsIgnoringVisibility = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.systemBars()
            java.lang.String r2 = "systemBarsIgnoringVisibility"
            androidx.compose.foundation.layout.ValueInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(r0, r10, r1, r2)
            r9.systemBarsIgnoringVisibility = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.tappableElement()
            java.lang.String r2 = "tappableElementIgnoringVisibility"
            androidx.compose.foundation.layout.ValueInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(r0, r10, r1, r2)
            r9.tappableElementIgnoringVisibility = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.ime()
            java.lang.String r2 = "imeAnimationTarget"
            androidx.compose.foundation.layout.ValueInsets r1 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(r0, r10, r1, r2)
            r9.imeAnimationTarget = r1
            int r1 = androidx.core.view.WindowInsetsCompat.Type.ime()
            java.lang.String r2 = "imeAnimationSource"
            androidx.compose.foundation.layout.ValueInsets r10 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(r0, r10, r1, r2)
            r9.imeAnimationSource = r10
            android.view.ViewParent r10 = r11.getParent()
            boolean r11 = r10 instanceof android.view.View
            r0 = 0
            if (r11 == 0) goto L11d
            android.view.View r10 = (android.view.View) r10
            goto L11e
        L11d:
            r10 = r0
        L11e:
            if (r10 == 0) goto L127
            int r11 = androidx.compose.ui.R.id.consume_window_insets_tag
            java.lang.Object r10 = r10.getTag(r11)
            goto L128
        L127:
            r10 = r0
        L128:
            boolean r11 = r10 instanceof java.lang.Boolean
            if (r11 == 0) goto L12f
            r0 = r10
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L12f:
            if (r0 == 0) goto L136
            boolean r10 = r0.booleanValue()
            goto L137
        L136:
            r10 = 1
        L137:
            r9.consumes = r10
            androidx.compose.foundation.layout.InsetsListener r10 = new androidx.compose.foundation.layout.InsetsListener
            r10.<init>(r9)
            r9.insetsListener = r10
            return
    }

    public /* synthetic */ WindowInsetsHolder(androidx.core.view.WindowInsetsCompat r1, android.view.View r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.util.WeakHashMap access$getViewMap$cp() {
            java.util.WeakHashMap<android.view.View, androidx.compose.foundation.layout.WindowInsetsHolder> r0 = androidx.compose.foundation.layout.WindowInsetsHolder.viewMap
            return r0
    }

    public static final /* synthetic */ void access$setTestInsets$cp(boolean r0) {
            androidx.compose.foundation.layout.WindowInsetsHolder.testInsets = r0
            return
    }

    public static /* synthetic */ void update$default(androidx.compose.foundation.layout.WindowInsetsHolder r0, androidx.core.view.WindowInsetsCompat r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.update(r1, r2)
            return
    }

    public final void decrementAccessors(android.view.View r2) {
            r1 = this;
            int r0 = r1.accessCount
            int r0 = r0 + (-1)
            r1.accessCount = r0
            if (r0 != 0) goto L16
            r0 = 0
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(r2, r0)
            androidx.core.view.ViewCompat.setWindowInsetsAnimationCallback(r2, r0)
            androidx.compose.foundation.layout.InsetsListener r0 = r1.insetsListener
            android.view.View$OnAttachStateChangeListener r0 = (android.view.View.OnAttachStateChangeListener) r0
            r2.removeOnAttachStateChangeListener(r0)
        L16:
            return
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getCaptionBar() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.captionBar
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getCaptionBarIgnoringVisibility() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.captionBarIgnoringVisibility
            return r0
    }

    public final boolean getConsumes() {
            r1 = this;
            boolean r0 = r1.consumes
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getDisplayCutout() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.displayCutout
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getIme() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.ime
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getImeAnimationSource() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.imeAnimationSource
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getImeAnimationTarget() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.imeAnimationTarget
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getMandatorySystemGestures() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.mandatorySystemGestures
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getNavigationBars() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.navigationBars
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getNavigationBarsIgnoringVisibility() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.navigationBarsIgnoringVisibility
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getSafeContent() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.safeContent
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getSafeDrawing() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.safeDrawing
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getSafeGestures() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.safeGestures
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getStatusBars() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.statusBars
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getStatusBarsIgnoringVisibility() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.statusBarsIgnoringVisibility
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getSystemBars() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.systemBars
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getSystemBarsIgnoringVisibility() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.systemBarsIgnoringVisibility
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getSystemGestures() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.systemGestures
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getTappableElement() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.tappableElement
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getTappableElementIgnoringVisibility() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.tappableElementIgnoringVisibility
            return r0
    }

    public final androidx.compose.foundation.layout.ValueInsets getWaterfall() {
            r1 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r1.waterfall
            return r0
    }

    public final void incrementAccessors(android.view.View r2) {
            r1 = this;
            int r0 = r1.accessCount
            if (r0 != 0) goto L22
            androidx.compose.foundation.layout.InsetsListener r0 = r1.insetsListener
            androidx.core.view.OnApplyWindowInsetsListener r0 = (androidx.core.view.OnApplyWindowInsetsListener) r0
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(r2, r0)
            boolean r0 = r2.isAttachedToWindow()
            if (r0 == 0) goto L14
            r2.requestApplyInsets()
        L14:
            androidx.compose.foundation.layout.InsetsListener r0 = r1.insetsListener
            android.view.View$OnAttachStateChangeListener r0 = (android.view.View.OnAttachStateChangeListener) r0
            r2.addOnAttachStateChangeListener(r0)
            androidx.compose.foundation.layout.InsetsListener r0 = r1.insetsListener
            androidx.core.view.WindowInsetsAnimationCompat$Callback r0 = (androidx.core.view.WindowInsetsAnimationCompat.Callback) r0
            androidx.core.view.ViewCompat.setWindowInsetsAnimationCallback(r2, r0)
        L22:
            int r2 = r1.accessCount
            int r2 = r2 + 1
            r1.accessCount = r2
            return
    }

    public final void update(androidx.core.view.WindowInsetsCompat r2, int r3) {
            r1 = this;
            boolean r0 = androidx.compose.foundation.layout.WindowInsetsHolder.testInsets
            if (r0 == 0) goto Lf
            android.view.WindowInsets r2 = r2.toWindowInsets()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.core.view.WindowInsetsCompat r2 = androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(r2)
        Lf:
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.captionBar
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.ime
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.displayCutout
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.navigationBars
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.statusBars
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.systemBars
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.systemGestures
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.tappableElement
            r0.update$foundation_layout_release(r2, r3)
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.mandatorySystemGestures
            r0.update$foundation_layout_release(r2, r3)
            if (r3 != 0) goto La6
            androidx.compose.foundation.layout.ValueInsets r3 = r1.captionBarIgnoringVisibility
            int r0 = androidx.core.view.WindowInsetsCompat.Type.captionBar()
            androidx.core.graphics.Insets r0 = r2.getInsetsIgnoringVisibility(r0)
            androidx.compose.foundation.layout.InsetsValues r0 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r0)
            r3.setValue$foundation_layout_release(r0)
            androidx.compose.foundation.layout.ValueInsets r3 = r1.navigationBarsIgnoringVisibility
            int r0 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            androidx.core.graphics.Insets r0 = r2.getInsetsIgnoringVisibility(r0)
            androidx.compose.foundation.layout.InsetsValues r0 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r0)
            r3.setValue$foundation_layout_release(r0)
            androidx.compose.foundation.layout.ValueInsets r3 = r1.statusBarsIgnoringVisibility
            int r0 = androidx.core.view.WindowInsetsCompat.Type.statusBars()
            androidx.core.graphics.Insets r0 = r2.getInsetsIgnoringVisibility(r0)
            androidx.compose.foundation.layout.InsetsValues r0 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r0)
            r3.setValue$foundation_layout_release(r0)
            androidx.compose.foundation.layout.ValueInsets r3 = r1.systemBarsIgnoringVisibility
            int r0 = androidx.core.view.WindowInsetsCompat.Type.systemBars()
            androidx.core.graphics.Insets r0 = r2.getInsetsIgnoringVisibility(r0)
            androidx.compose.foundation.layout.InsetsValues r0 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r0)
            r3.setValue$foundation_layout_release(r0)
            androidx.compose.foundation.layout.ValueInsets r3 = r1.tappableElementIgnoringVisibility
            int r0 = androidx.core.view.WindowInsetsCompat.Type.tappableElement()
            androidx.core.graphics.Insets r0 = r2.getInsetsIgnoringVisibility(r0)
            androidx.compose.foundation.layout.InsetsValues r0 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r0)
            r3.setValue$foundation_layout_release(r0)
            androidx.core.view.DisplayCutoutCompat r2 = r2.getDisplayCutout()
            if (r2 == 0) goto La6
            androidx.core.graphics.Insets r2 = r2.getWaterfallInsets()
            androidx.compose.foundation.layout.ValueInsets r3 = r1.waterfall
            androidx.compose.foundation.layout.InsetsValues r2 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r2)
            r3.setValue$foundation_layout_release(r2)
        La6:
            androidx.compose.runtime.snapshots.Snapshot$Companion r2 = androidx.compose.runtime.snapshots.Snapshot.Companion
            r2.sendApplyNotifications()
            return
    }

    public final void updateImeAnimationSource(androidx.core.view.WindowInsetsCompat r3) {
            r2 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r2.imeAnimationSource
            int r1 = androidx.core.view.WindowInsetsCompat.Type.ime()
            androidx.core.graphics.Insets r3 = r3.getInsets(r1)
            androidx.compose.foundation.layout.InsetsValues r3 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r3)
            r0.setValue$foundation_layout_release(r3)
            return
    }

    public final void updateImeAnimationTarget(androidx.core.view.WindowInsetsCompat r3) {
            r2 = this;
            androidx.compose.foundation.layout.ValueInsets r0 = r2.imeAnimationTarget
            int r1 = androidx.core.view.WindowInsetsCompat.Type.ime()
            androidx.core.graphics.Insets r3 = r3.getInsets(r1)
            androidx.compose.foundation.layout.InsetsValues r3 = androidx.compose.foundation.layout.WindowInsets_androidKt.toInsetsValues(r3)
            r0.setValue$foundation_layout_release(r3)
            return
    }
}
