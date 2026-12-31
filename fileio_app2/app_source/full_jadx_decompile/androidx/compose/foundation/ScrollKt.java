package androidx.compose.foundation;
/* compiled from: Scroll.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a2\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\t\u001a6\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002\u001a2\u0010\u0010\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\t¨\u0006\u0011"}, d2 = {"rememberScrollState", "Landroidx/compose/foundation/ScrollState;", "initial", "", "(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;", "horizontalScroll", "Landroidx/compose/ui/Modifier;", "state", "enabled", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "reverseScrolling", "scroll", "isScrollable", "isVertical", "verticalScroll", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollKt {
    public static final androidx.compose.ui.Modifier horizontalScroll(androidx.compose.ui.Modifier r6, androidx.compose.foundation.ScrollState r7, boolean r8, androidx.compose.foundation.gestures.FlingBehavior r9, boolean r10) {
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r10
            r3 = r9
            r4 = r8
            androidx.compose.ui.Modifier r6 = scroll(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static /* synthetic */ androidx.compose.ui.Modifier horizontalScroll$default(androidx.compose.ui.Modifier r0, androidx.compose.foundation.ScrollState r1, boolean r2, androidx.compose.foundation.gestures.FlingBehavior r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 1
        L5:
            r6 = r5 & 4
            if (r6 == 0) goto La
            r3 = 0
        La:
            r5 = r5 & 8
            if (r5 == 0) goto Lf
            r4 = 0
        Lf:
            androidx.compose.ui.Modifier r0 = horizontalScroll(r0, r1, r2, r3, r4)
            return r0
    }

    public static final androidx.compose.foundation.ScrollState rememberScrollState(int r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            java.lang.String r0 = "C(rememberScrollState)70@3262L46,70@3218L90:Scroll.kt#71ulvw"
            r1 = -1464256199(0xffffffffa8b93939, float:-2.0563942E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            r0 = 1
            r14 = r14 & r0
            r2 = 0
            if (r14 == 0) goto Le
            r11 = r2
        Le:
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L1a
            r14 = -1
            java.lang.String r3 = "androidx.compose.foundation.rememberScrollState (Scroll.kt:69)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r14, r3)
        L1a:
            java.lang.Object[] r4 = new java.lang.Object[r2]
            androidx.compose.foundation.ScrollState$Companion r14 = androidx.compose.foundation.ScrollState.Companion
            androidx.compose.runtime.saveable.Saver r5 = r14.getSaver()
            r14 = -506669717(0xffffffffe1ccd56b, float:-4.7231427E20)
            java.lang.String r1 = "CC(remember):Scroll.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r14, r1)
            r14 = r13 & 14
            r14 = r14 ^ 6
            r1 = 4
            if (r14 <= r1) goto L37
            boolean r14 = r12.changed(r11)
            if (r14 != 0) goto L3d
        L37:
            r13 = r13 & 6
            if (r13 != r1) goto L3c
            goto L3d
        L3c:
            r0 = r2
        L3d:
            java.lang.Object r13 = r12.rememberedValue()
            if (r0 != 0) goto L4b
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r13 != r14) goto L55
        L4b:
            androidx.compose.foundation.ScrollKt$rememberScrollState$1$1 r13 = new androidx.compose.foundation.ScrollKt$rememberScrollState$1$1
            r13.<init>(r11)
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r12.updateRememberedValue(r13)
        L55:
            r7 = r13
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r9 = 0
            r10 = 4
            r6 = 0
            r8 = r12
            java.lang.Object r11 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.ScrollState r11 = (androidx.compose.foundation.ScrollState) r11
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L6e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r11
    }

    private static final androidx.compose.ui.Modifier scroll(androidx.compose.ui.Modifier r8, androidx.compose.foundation.ScrollState r9, boolean r10, androidx.compose.foundation.gestures.FlingBehavior r11, boolean r12, boolean r13) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L14
            androidx.compose.foundation.ScrollKt$scroll$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.ScrollKt$scroll$$inlined$debugInspectorInfo$1
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L18
        L14:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L18:
            androidx.compose.foundation.ScrollKt$scroll$2 r7 = new androidx.compose.foundation.ScrollKt$scroll$2
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function3 r7 = (kotlin.jvm.functions.Function3) r7
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.ComposedModifierKt.composed(r8, r0, r7)
            return r8
    }

    public static final androidx.compose.ui.Modifier verticalScroll(androidx.compose.ui.Modifier r6, androidx.compose.foundation.ScrollState r7, boolean r8, androidx.compose.foundation.gestures.FlingBehavior r9, boolean r10) {
            r5 = 1
            r0 = r6
            r1 = r7
            r2 = r10
            r3 = r9
            r4 = r8
            androidx.compose.ui.Modifier r6 = scroll(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static /* synthetic */ androidx.compose.ui.Modifier verticalScroll$default(androidx.compose.ui.Modifier r0, androidx.compose.foundation.ScrollState r1, boolean r2, androidx.compose.foundation.gestures.FlingBehavior r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 1
        L5:
            r6 = r5 & 4
            if (r6 == 0) goto La
            r3 = 0
        La:
            r5 = r5 & 8
            if (r5 == 0) goto Lf
            r4 = 0
        Lf:
            androidx.compose.ui.Modifier r0 = verticalScroll(r0, r1, r2, r3, r4)
            return r0
    }
}
