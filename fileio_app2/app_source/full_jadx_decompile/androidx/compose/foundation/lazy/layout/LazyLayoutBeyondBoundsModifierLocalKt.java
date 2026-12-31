package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001aA\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"unsupportedDirection", "", "lazyLayoutBeyondBoundsModifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "reverseLayout", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;ZLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutBeyondBoundsModifierLocalKt {
    public static final /* synthetic */ java.lang.Void access$unsupportedDirection() {
            java.lang.Void r0 = unsupportedDirection()
            return r0
    }

    public static final androidx.compose.ui.Modifier lazyLayoutBeyondBoundsModifier(androidx.compose.ui.Modifier r6, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState r7, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo r8, boolean r9, androidx.compose.ui.unit.LayoutDirection r10, androidx.compose.foundation.gestures.Orientation r11, boolean r12, androidx.compose.runtime.Composer r13, int r14) {
            java.lang.String r0 = "C(lazyLayoutBeyondBoundsModifier)P(5!1,4,2,3):LazyLayoutBeyondBoundsModifierLocal.kt#wow0x6"
            r1 = 1331498025(0x4f5d0c29, float:3.7085617E9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.layout.lazyLayoutBeyondBoundsModifier (LazyLayoutBeyondBoundsModifierLocal.kt:51)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            if (r12 != 0) goto L21
            r7 = -1890658823(0xffffffff8f4ed5f9, float:-1.0197794E-29)
            r13.startReplaceGroup(r7)
            r13.endReplaceGroup()
            goto Lce
        L21:
            r12 = -1890632411(0xffffffff8f4f3d25, float:-1.0217664E-29)
            r13.startReplaceGroup(r12)
            java.lang.String r12 = "54@2427L270"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r12)
            r12 = -753724309(0xffffffffd313146b, float:-6.3170275E11)
            java.lang.String r0 = "CC(remember):LazyLayoutBeyondBoundsModifierLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r12, r0)
            r12 = r14 & 112(0x70, float:1.57E-43)
            r12 = r12 ^ 48
            r0 = 32
            r1 = 0
            r2 = 1
            if (r12 <= r0) goto L44
            boolean r12 = r13.changed(r7)
            if (r12 != 0) goto L48
        L44:
            r12 = r14 & 48
            if (r12 != r0) goto L4a
        L48:
            r12 = r2
            goto L4b
        L4a:
            r12 = r1
        L4b:
            r0 = r14 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r0 <= r3) goto L59
            boolean r0 = r13.changed(r8)
            if (r0 != 0) goto L5d
        L59:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != r3) goto L5f
        L5d:
            r0 = r2
            goto L60
        L5f:
            r0 = r1
        L60:
            r12 = r12 | r0
            r0 = r14 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 ^ 3072(0xc00, float:4.305E-42)
            r3 = 2048(0x800, float:2.87E-42)
            if (r0 <= r3) goto L6f
            boolean r0 = r13.changed(r9)
            if (r0 != 0) goto L73
        L6f:
            r0 = r14 & 3072(0xc00, float:4.305E-42)
            if (r0 != r3) goto L75
        L73:
            r0 = r2
            goto L76
        L75:
            r0 = r1
        L76:
            r12 = r12 | r0
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r14
            r0 = r0 ^ 24576(0x6000, float:3.4438E-41)
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r0 <= r3) goto L87
            boolean r0 = r13.changed(r10)
            if (r0 != 0) goto L8b
        L87:
            r0 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r0 != r3) goto L8d
        L8b:
            r0 = r2
            goto L8e
        L8d:
            r0 = r1
        L8e:
            r12 = r12 | r0
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r14
            r3 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 ^ r3
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r0 <= r4) goto L9f
            boolean r0 = r13.changed(r11)
            if (r0 != 0) goto La2
        L9f:
            r14 = r14 & r3
            if (r14 != r4) goto La3
        La2:
            r1 = r2
        La3:
            r12 = r12 | r1
            java.lang.Object r14 = r13.rememberedValue()
            if (r12 != 0) goto Lb2
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r14 != r12) goto Lc0
        Lb2:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal r14 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal
            r0 = r14
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r13.updateRememberedValue(r14)
        Lc0:
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal r14 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocal) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.Modifier r14 = (androidx.compose.ui.Modifier) r14
            androidx.compose.ui.Modifier r6 = r6.then(r14)
            r13.endReplaceGroup()
        Lce:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Ld7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld7:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r6
    }

    private static final java.lang.Void unsupportedDirection() {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Lazy list does not support beyond bounds layout for the specified direction"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
