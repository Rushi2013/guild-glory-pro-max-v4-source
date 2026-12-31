package androidx.compose.material3;
/* compiled from: SheetDefaults.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\rH\u0000\u001aA\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00140\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0014H\u0001¢\u0006\u0002\u0010\u0019\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u001a"}, d2 = {"BottomSheetAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "DragHandleVerticalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "sheetState", "Landroidx/compose/material3/SheetState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "onFling", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "velocity", "", "rememberSheetState", "skipPartiallyExpanded", "", "confirmValueChange", "Landroidx/compose/material3/SheetValue;", "initialValue", "skipHiddenState", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/material3/SheetValue;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SheetState;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SheetDefaultsKt {
    private static final androidx.compose.animation.core.AnimationSpec<java.lang.Float> BottomSheetAnimationSpec = null;
    private static final float DragHandleVerticalPadding = 0.0f;

    static {
            r0 = 22
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding = r0
            androidx.compose.animation.core.Easing r0 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
            r1 = 2
            r2 = 0
            r3 = 300(0x12c, float:4.2E-43)
            r4 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r3, r4, r0, r1, r2)
            androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
            androidx.compose.material3.SheetDefaultsKt.BottomSheetAnimationSpec = r0
            return
    }

    public static final androidx.compose.ui.input.nestedscroll.NestedScrollConnection ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection(androidx.compose.material3.SheetState r1, androidx.compose.foundation.gestures.Orientation r2, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r3) {
            androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1 r0 = new androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1
            r0.<init>(r1, r3, r2)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r0
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationSpec access$getBottomSheetAnimationSpec$p() {
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = androidx.compose.material3.SheetDefaultsKt.BottomSheetAnimationSpec
            return r0
    }

    public static final /* synthetic */ float access$getDragHandleVerticalPadding$p() {
            float r0 = androidx.compose.material3.SheetDefaultsKt.DragHandleVerticalPadding
            return r0
    }

    public static final androidx.compose.material3.SheetState rememberSheetState(boolean r14, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SheetValue, java.lang.Boolean> r15, androidx.compose.material3.SheetValue r16, boolean r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r7 = r18
            r0 = r19
            java.lang.String r1 = "C(rememberSheetState)P(3)408@15981L7,420@16374L180,409@16000L554:SheetDefaults.kt#uh7d8r"
            r2 = 1032784200(0x3d8f0948, float:0.06984192)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r1)
            r1 = r20 & 1
            r3 = 0
            if (r1 == 0) goto L13
            r9 = r3
            goto L14
        L13:
            r9 = r14
        L14:
            r1 = r20 & 2
            if (r1 == 0) goto L1e
            androidx.compose.material3.SheetDefaultsKt$rememberSheetState$1 r1 = androidx.compose.material3.SheetDefaultsKt$rememberSheetState$1.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r12 = r1
            goto L1f
        L1e:
            r12 = r15
        L1f:
            r1 = r20 & 4
            if (r1 == 0) goto L27
            androidx.compose.material3.SheetValue r1 = androidx.compose.material3.SheetValue.Hidden
            r11 = r1
            goto L29
        L27:
            r11 = r16
        L29:
            r1 = r20 & 8
            if (r1 == 0) goto L2f
            r13 = r3
            goto L31
        L2f:
            r13 = r17
        L31:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L3d
            r1 = -1
            java.lang.String r4 = "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:407)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r4)
        L3d:
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r4)
            java.lang.Object r1 = r7.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            r10 = r1
            androidx.compose.ui.unit.Density r10 = (androidx.compose.ui.unit.Density) r10
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r13)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r12, r2}
            androidx.compose.material3.SheetState$Companion r2 = androidx.compose.material3.SheetState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.Saver(r9, r12, r10, r13)
            r4 = -349419818(0xffffffffeb2c46d6, float:-2.0826975E26)
            java.lang.String r5 = "CC(remember):SheetDefaults.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r4, r5)
            r4 = r0 & 14
            r4 = r4 ^ 6
            r5 = 4
            r6 = 1
            if (r4 <= r5) goto L7d
            boolean r4 = r7.changed(r9)
            if (r4 != 0) goto L81
        L7d:
            r4 = r0 & 6
            if (r4 != r5) goto L83
        L81:
            r4 = r6
            goto L84
        L83:
            r4 = r3
        L84:
            boolean r5 = r7.changed(r10)
            r4 = r4 | r5
            r5 = r0 & 896(0x380, float:1.256E-42)
            r5 = r5 ^ 384(0x180, float:5.38E-43)
            r8 = 256(0x100, float:3.59E-43)
            if (r5 <= r8) goto L97
            boolean r5 = r7.changed(r11)
            if (r5 != 0) goto L9b
        L97:
            r5 = r0 & 384(0x180, float:5.38E-43)
            if (r5 != r8) goto L9d
        L9b:
            r5 = r6
            goto L9e
        L9d:
            r5 = r3
        L9e:
            r4 = r4 | r5
            r5 = r0 & 112(0x70, float:1.57E-43)
            r5 = r5 ^ 48
            r8 = 32
            if (r5 <= r8) goto Lad
            boolean r5 = r7.changed(r12)
            if (r5 != 0) goto Lb1
        Lad:
            r5 = r0 & 48
            if (r5 != r8) goto Lb3
        Lb1:
            r5 = r6
            goto Lb4
        Lb3:
            r5 = r3
        Lb4:
            r4 = r4 | r5
            r5 = r0 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 ^ 3072(0xc00, float:4.305E-42)
            r8 = 2048(0x800, float:2.87E-42)
            if (r5 <= r8) goto Lc3
            boolean r5 = r7.changed(r13)
            if (r5 != 0) goto Lc7
        Lc3:
            r0 = r0 & 3072(0xc00, float:4.305E-42)
            if (r0 != r8) goto Lc8
        Lc7:
            r3 = r6
        Lc8:
            r0 = r4 | r3
            java.lang.Object r3 = r18.rememberedValue()
            if (r0 != 0) goto Ld8
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto Le4
        Ld8:
            androidx.compose.material3.SheetDefaultsKt$rememberSheetState$2$1 r0 = new androidx.compose.material3.SheetDefaultsKt$rememberSheetState$2$1
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13)
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r7.updateRememberedValue(r3)
        Le4:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            r5 = 0
            r6 = 4
            r4 = 0
            r0 = r1
            r1 = r2
            r2 = r4
            r4 = r18
            java.lang.Object r0 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.SheetState r0 = (androidx.compose.material3.SheetState) r0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L100
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L100:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }
}
