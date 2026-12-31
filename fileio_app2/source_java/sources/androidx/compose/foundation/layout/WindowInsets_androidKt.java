package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.android.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020UH\u0000\u001a\f\u0010V\u001a\u00020W*\u00020SH\u0000\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001e\u0010\u0007\u001a\u00020\u0001*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"\u001e\u0010\n\u001a\u00020\u0001*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006\"\u0015\u0010\r\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0011\u001a\u00020\u000e*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0010\"(\u0010\u0015\u001a\u00020\u0001*\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\".\u0010\u0015\u001a\u00020\u0001*\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00018F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e\"\u0004\b\u0019\u0010\u001f\"\u0015\u0010 \u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b!\u0010\u0010\"\u0015\u0010\"\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b#\u0010\u0010\"\u001e\u0010$\u001a\u00020\u000e*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0010\"\u001e\u0010'\u001a\u00020\u000e*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0010\"\u001e\u0010*\u001a\u00020\u0001*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0004\u001a\u0004\b*\u0010\u0006\"\u001e\u0010,\u001a\u00020\u0001*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010\u0004\u001a\u0004\b,\u0010\u0006\"\u001e\u0010.\u001a\u00020\u0001*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b/\u0010\u0004\u001a\u0004\b.\u0010\u0006\"\u0015\u00100\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b1\u0010\u0010\"\u0015\u00102\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b3\u0010\u0010\"\u001e\u00104\u001a\u00020\u000e*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0010\"\u0015\u00107\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b8\u0010\u0010\"\u0015\u00109\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b:\u0010\u0010\"\u0015\u0010;\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b<\u0010\u0010\"\u0015\u0010=\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\b>\u0010\u0010\"\u001e\u0010?\u001a\u00020\u000e*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\b@\u0010\u0004\u001a\u0004\bA\u0010\u0010\"\u0015\u0010B\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\bC\u0010\u0010\"\u001e\u0010D\u001a\u00020\u000e*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bE\u0010\u0004\u001a\u0004\bF\u0010\u0010\"\u0015\u0010G\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\bH\u0010\u0010\"\u0015\u0010I\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\bJ\u0010\u0010\"\u001e\u0010K\u001a\u00020\u000e*\u00020\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010\u0004\u001a\u0004\bM\u0010\u0010\"\u0015\u0010N\u001a\u00020\u000e*\u00020\u00028G¢\u0006\u0006\u001a\u0004\bO\u0010\u0010¨\u0006X"}, d2 = {"areNavigationBarsVisible", "", "Landroidx/compose/foundation/layout/WindowInsets$Companion;", "getAreNavigationBarsVisible$annotations", "(Landroidx/compose/foundation/layout/WindowInsets$Companion;)V", "getAreNavigationBarsVisible", "(Landroidx/compose/foundation/layout/WindowInsets$Companion;Landroidx/compose/runtime/Composer;I)Z", "areStatusBarsVisible", "getAreStatusBarsVisible$annotations", "getAreStatusBarsVisible", "areSystemBarsVisible", "getAreSystemBarsVisible$annotations", "getAreSystemBarsVisible", "captionBar", "Landroidx/compose/foundation/layout/WindowInsets;", "getCaptionBar", "(Landroidx/compose/foundation/layout/WindowInsets$Companion;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "captionBarIgnoringVisibility", "getCaptionBarIgnoringVisibility$annotations", "getCaptionBarIgnoringVisibility", "value", "consumeWindowInsets", "Landroidx/compose/ui/platform/AbstractComposeView;", "getConsumeWindowInsets", "(Landroidx/compose/ui/platform/AbstractComposeView;)Z", "setConsumeWindowInsets", "(Landroidx/compose/ui/platform/AbstractComposeView;Z)V", "Landroidx/compose/ui/platform/ComposeView;", "getConsumeWindowInsets$annotations", "(Landroidx/compose/ui/platform/ComposeView;)V", "(Landroidx/compose/ui/platform/ComposeView;)Z", "(Landroidx/compose/ui/platform/ComposeView;Z)V", "displayCutout", "getDisplayCutout", "ime", "getIme", "imeAnimationSource", "getImeAnimationSource$annotations", "getImeAnimationSource", "imeAnimationTarget", "getImeAnimationTarget$annotations", "getImeAnimationTarget", "isCaptionBarVisible", "isCaptionBarVisible$annotations", "isImeVisible", "isImeVisible$annotations", "isTappableElementVisible", "isTappableElementVisible$annotations", "mandatorySystemGestures", "getMandatorySystemGestures", "navigationBars", "getNavigationBars", "navigationBarsIgnoringVisibility", "getNavigationBarsIgnoringVisibility$annotations", "getNavigationBarsIgnoringVisibility", "safeContent", "getSafeContent", "safeDrawing", "getSafeDrawing", "safeGestures", "getSafeGestures", "statusBars", "getStatusBars", "statusBarsIgnoringVisibility", "getStatusBarsIgnoringVisibility$annotations", "getStatusBarsIgnoringVisibility", "systemBars", "getSystemBars", "systemBarsIgnoringVisibility", "getSystemBarsIgnoringVisibility$annotations", "getSystemBarsIgnoringVisibility", "systemGestures", "getSystemGestures", "tappableElement", "getTappableElement", "tappableElementIgnoringVisibility", "getTappableElementIgnoringVisibility$annotations", "getTappableElementIgnoringVisibility", "waterfall", "getWaterfall", "ValueInsets", "Landroidx/compose/foundation/layout/ValueInsets;", "insets", "Landroidx/core/graphics/Insets;", "name", "", "toInsetsValues", "Landroidx/compose/foundation/layout/InsetsValues;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInsets_androidKt {
    public static final androidx.compose.foundation.layout.ValueInsets ValueInsets(androidx.core.graphics.Insets r1, java.lang.String r2) {
            androidx.compose.foundation.layout.ValueInsets r0 = new androidx.compose.foundation.layout.ValueInsets
            androidx.compose.foundation.layout.InsetsValues r1 = toInsetsValues(r1)
            r0.<init>(r1, r2)
            return r0
    }

    public static final boolean getAreNavigationBarsVisible(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C366@12711L9:WindowInsets.android.kt#2w3rfo"
            r0 = 710310464(0x2a567a40, float:1.9049432E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-areNavigationBarsVisible> (WindowInsets.android.kt:366)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getNavigationBars()
            boolean r2 = r2.isVisible()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static /* synthetic */ void getAreNavigationBarsVisible$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final boolean getAreStatusBarsVisible(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C354@12319L9:WindowInsets.android.kt#2w3rfo"
            r0 = 1613283456(0x6028c080, float:4.863944E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-areStatusBarsVisible> (WindowInsets.android.kt:354)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getStatusBars()
            boolean r2 = r2.isVisible()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static /* synthetic */ void getAreStatusBarsVisible$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final boolean getAreSystemBarsVisible(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C378@13099L9:WindowInsets.android.kt#2w3rfo"
            r0 = 1985490720(0x76582f20, float:1.0961835E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-areSystemBarsVisible> (WindowInsets.android.kt:378)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getSystemBars()
            boolean r2 = r2.isVisible()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static /* synthetic */ void getAreSystemBarsVisible$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getCaptionBar(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C142@4955L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1832025528(0xffffffff92cd8248, float:-1.2969436E-27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-captionBar> (WindowInsets.android.kt:142)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getCaptionBar()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getCaptionBarIgnoringVisibility(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C266@9266L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1731251574(0xffffffff98cf328a, float:-5.3559277E-24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-captionBarIgnoringVisibility> (WindowInsets.android.kt:266)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getCaptionBarIgnoringVisibility()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static /* synthetic */ void getCaptionBarIgnoringVisibility$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final boolean getConsumeWindowInsets(androidx.compose.ui.platform.AbstractComposeView r1) {
            int r0 = androidx.compose.ui.R.id.consume_window_insets_tag
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto Ld
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 == 0) goto L15
            boolean r1 = r1.booleanValue()
            goto L16
        L15:
            r1 = 1
        L16:
            return r1
    }

    public static final /* synthetic */ boolean getConsumeWindowInsets(androidx.compose.ui.platform.ComposeView r1) {
            int r0 = androidx.compose.ui.R.id.consume_window_insets_tag
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto Ld
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            if (r1 == 0) goto L15
            boolean r1 = r1.booleanValue()
            goto L16
        L15:
            r1 = 1
        L16:
            return r1
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use AbstractComposeView.consumeWindowInsets")
    public static /* synthetic */ void getConsumeWindowInsets$annotations(androidx.compose.ui.platform.ComposeView r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getDisplayCutout(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C151@5303L9:WindowInsets.android.kt#2w3rfo"
            r0 = 1324817724(0x4ef71d3c, float:2.0729441E9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:151)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getDisplayCutout()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getIme(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C165@5937L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1466917860(0xffffffffa8909c1c, float:-1.6054913E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-ime> (WindowInsets.android.kt:165)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getIme()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getImeAnimationSource(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C404@14002L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1126064918(0xffffffffbce19cea, float:-0.027540643)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-imeAnimationSource> (WindowInsets.android.kt:404)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getImeAnimationSource()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static /* synthetic */ void getImeAnimationSource$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getImeAnimationTarget(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C419@14543L9:WindowInsets.android.kt#2w3rfo"
            r0 = -466319786(0xffffffffe4348656, float:-1.3320375E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-imeAnimationTarget> (WindowInsets.android.kt:419)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getImeAnimationTarget()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static /* synthetic */ void getImeAnimationTarget$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getMandatorySystemGestures(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C174@6271L9:WindowInsets.android.kt#2w3rfo"
            r0 = 1369492988(0x51a0cdfc, float:8.633133E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-mandatorySystemGestures> (WindowInsets.android.kt:174)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getMandatorySystemGestures()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getNavigationBars(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C184@6630L9:WindowInsets.android.kt#2w3rfo"
            r0 = 1596175702(0x5f23b556, float:1.1796429E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-navigationBars> (WindowInsets.android.kt:184)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getNavigationBars()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getNavigationBarsIgnoringVisibility(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C280@9832L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1990981160(0xffffffff895409d8, float:-2.55232E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-navigationBarsIgnoringVisibility> (WindowInsets.android.kt:280)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getNavigationBarsIgnoringVisibility()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static /* synthetic */ void getNavigationBarsIgnoringVisibility$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getSafeContent(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C254@8858L9:WindowInsets.android.kt#2w3rfo"
            r0 = -2026663876(0xffffffff8733903c, float:-1.350885E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-safeContent> (WindowInsets.android.kt:254)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getSafeContent()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getSafeDrawing(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C234@8107L9:WindowInsets.android.kt#2w3rfo"
            r0 = -49441252(0xfffffffffd0d961c, float:-1.1762535E37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:234)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getSafeDrawing()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getSafeGestures(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C245@8541L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1594247780(0xffffffffa0f9b59c, float:-4.230242E-19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-safeGestures> (WindowInsets.android.kt:245)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getSafeGestures()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getStatusBars(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C192@6849L9:WindowInsets.android.kt#2w3rfo"
            r0 = -675090670(0xffffffffd7c2ef12, float:-4.286641E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-statusBars> (WindowInsets.android.kt:192)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getStatusBars()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getStatusBarsIgnoringVisibility(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C292@10273L9:WindowInsets.android.kt#2w3rfo"
            r0 = 594020756(0x23680994, float:1.25787734E-17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-statusBarsIgnoringVisibility> (WindowInsets.android.kt:292)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getStatusBarsIgnoringVisibility()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static /* synthetic */ void getStatusBarsIgnoringVisibility$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getSystemBars(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C200@7064L9:WindowInsets.android.kt#2w3rfo"
            r0 = -282936756(0xffffffffef22ba4c, float:-5.036179E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-systemBars> (WindowInsets.android.kt:200)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getSystemBars()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getSystemBarsIgnoringVisibility(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C305@10710L9:WindowInsets.android.kt#2w3rfo"
            r0 = 1564566798(0x5d41650e, float:8.709725E17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-systemBarsIgnoringVisibility> (WindowInsets.android.kt:305)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getSystemBarsIgnoringVisibility()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static /* synthetic */ void getSystemBarsIgnoringVisibility$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getSystemGestures(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C208@7287L9:WindowInsets.android.kt#2w3rfo"
            r0 = 989216224(0x3af63de0, float:0.0018786751)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-systemGestures> (WindowInsets.android.kt:208)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getSystemGestures()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getTappableElement(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C216@7516L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1994205284(0xffffffff8922d79c, float:-1.960142E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-tappableElement> (WindowInsets.android.kt:216)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getTappableElement()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final androidx.compose.foundation.layout.WindowInsets getTappableElementIgnoringVisibility(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C318@11155L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1488788292(0xffffffffa742e4bc, float:-2.7046906E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-tappableElementIgnoringVisibility> (WindowInsets.android.kt:318)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getTappableElementIgnoringVisibility()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static /* synthetic */ void getTappableElementIgnoringVisibility$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final androidx.compose.foundation.layout.WindowInsets getWaterfall(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C224@7745L9:WindowInsets.android.kt#2w3rfo"
            r0 = 1943241020(0x73d3813c, float:3.3514277E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-waterfall> (WindowInsets.android.kt:224)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.ValueInsets r2 = r2.getWaterfall()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            return r2
    }

    public static final boolean isCaptionBarVisible(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C330@11561L9:WindowInsets.android.kt#2w3rfo"
            r0 = -501076620(0xffffffffe2222d74, float:-7.4791195E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-isCaptionBarVisible> (WindowInsets.android.kt:330)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getCaptionBar()
            boolean r2 = r2.isVisible()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static /* synthetic */ void isCaptionBarVisible$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final boolean isImeVisible(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C342@11942L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1873571424(0xffffffff905391a0, float:-4.1724598E-29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-isImeVisible> (WindowInsets.android.kt:342)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getIme()
            boolean r2 = r2.isVisible()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static /* synthetic */ void isImeVisible$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final boolean isTappableElementVisible(androidx.compose.foundation.layout.WindowInsets.Companion r2, androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r2 = "C389@13490L9:WindowInsets.android.kt#2w3rfo"
            r0 = -1737201120(0xffffffff98746a20, float:-3.158984E-24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L14
            r2 = -1
            java.lang.String r1 = "androidx.compose.foundation.layout.<get-isTappableElementVisible> (WindowInsets.android.kt:389)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r2, r1)
        L14:
            androidx.compose.foundation.layout.WindowInsetsHolder$Companion r2 = androidx.compose.foundation.layout.WindowInsetsHolder.Companion
            r4 = 6
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r2.current(r3, r4)
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r2.getTappableElement()
            boolean r2 = r2.isVisible()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r2
    }

    public static /* synthetic */ void isTappableElementVisible$annotations(androidx.compose.foundation.layout.WindowInsets.Companion r0) {
            return
    }

    public static final void setConsumeWindowInsets(androidx.compose.ui.platform.AbstractComposeView r1, boolean r2) {
            int r0 = androidx.compose.ui.R.id.consume_window_insets_tag
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setTag(r0, r2)
            return
    }

    public static final /* synthetic */ void setConsumeWindowInsets(androidx.compose.ui.platform.ComposeView r1, boolean r2) {
            int r0 = androidx.compose.ui.R.id.consume_window_insets_tag
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.setTag(r0, r2)
            return
    }

    public static final androidx.compose.foundation.layout.InsetsValues toInsetsValues(androidx.core.graphics.Insets r4) {
            androidx.compose.foundation.layout.InsetsValues r0 = new androidx.compose.foundation.layout.InsetsValues
            int r1 = r4.left
            int r2 = r4.top
            int r3 = r4.right
            int r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
