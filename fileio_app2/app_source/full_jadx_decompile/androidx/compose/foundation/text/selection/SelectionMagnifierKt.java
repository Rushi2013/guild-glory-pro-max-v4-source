package androidx.compose.foundation.text.selection;
/* compiled from: SelectionMagnifier.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001aC\u0010\u0014\u001a\u00020\u0015*\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122'\u0010\u0017\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0018H\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0016\u0010\u0005\u001a\u00020\u0002X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c²\u0006\n\u0010\u001b\u001a\u00020\u0002X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"MagnifierSpringSpec", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/geometry/Offset;", "getMagnifierSpringSpec", "()Landroidx/compose/animation/core/SpringSpec;", "OffsetDisplacementThreshold", "getOffsetDisplacementThreshold", "()J", "J", "UnspecifiedAnimationVector2D", "Landroidx/compose/animation/core/AnimationVector2D;", "UnspecifiedSafeOffsetVectorConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "getUnspecifiedSafeOffsetVectorConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "rememberAnimatedMagnifierPosition", "Landroidx/compose/runtime/State;", "targetCalculation", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animatedSelectionMagnifier", "Landroidx/compose/ui/Modifier;", "magnifierCenter", "platformMagnifier", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animatedCenter", "foundation_release", "targetValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionMagnifierKt {
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> MagnifierSpringSpec = null;
    private static final long OffsetDisplacementThreshold = 0;
    private static final androidx.compose.animation.core.AnimationVector2D UnspecifiedAnimationVector2D = null;
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> UnspecifiedSafeOffsetVectorConverter = null;

    static {
            androidx.compose.animation.core.AnimationVector2D r0 = new androidx.compose.animation.core.AnimationVector2D
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.<init>(r1, r1)
            androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedAnimationVector2D = r0
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1 r0 = androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2 r1 = androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.animation.core.TwoWayConverter r0 = androidx.compose.animation.core.VectorConvertersKt.TwoWayConverter(r0, r1)
            androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter = r0
            r0 = 1008981770(0x3c23d70a, float:0.01)
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r0)
            androidx.compose.foundation.text.selection.SelectionMagnifierKt.OffsetDisplacementThreshold = r0
            androidx.compose.animation.core.SpringSpec r8 = new androidx.compose.animation.core.SpringSpec
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.compose.foundation.text.selection.SelectionMagnifierKt.MagnifierSpringSpec = r8
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.AnimationVector2D access$getUnspecifiedAnimationVector2D$p() {
            androidx.compose.animation.core.AnimationVector2D r0 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedAnimationVector2D
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.State access$rememberAnimatedMagnifierPosition(kotlin.jvm.functions.Function0 r0, androidx.compose.runtime.Composer r1, int r2) {
            androidx.compose.runtime.State r0 = rememberAnimatedMagnifierPosition(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ long access$rememberAnimatedMagnifierPosition$lambda$1(androidx.compose.runtime.State r2) {
            long r0 = rememberAnimatedMagnifierPosition$lambda$1(r2)
            return r0
    }

    public static final androidx.compose.ui.Modifier animatedSelectionMagnifier(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> r2, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, ? extends androidx.compose.ui.Modifier> r3) {
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1 r0 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r2 = 1
            r3 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.composed$default(r1, r3, r0, r2, r3)
            return r1
    }

    public static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> getMagnifierSpringSpec() {
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> r0 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.MagnifierSpringSpec
            return r0
    }

    public static final long getOffsetDisplacementThreshold() {
            long r0 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.OffsetDisplacementThreshold
            return r0
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> getUnspecifiedSafeOffsetVectorConverter() {
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> r0 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter
            return r0
    }

    private static final androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> rememberAnimatedMagnifierPosition(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> r9, androidx.compose.runtime.Composer r10, int r11) {
            java.lang.String r0 = "C(rememberAnimatedMagnifierPosition)77@2973L46,78@3041L208,82@3275L1165,82@3254L1186:SelectionMagnifier.kt#eksfi3"
            r1 = -1589795249(0xffffffffa13da64f, float:-6.42558E-19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:76)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r0, r2)
        L14:
            r11 = 494972156(0x1d80acfc, float:3.406018E-21)
            java.lang.String r0 = "CC(remember):SelectionMagnifier.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r11, r0)
            java.lang.Object r11 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r11 != r1) goto L2f
            androidx.compose.runtime.State r11 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r9)
            r10.updateRememberedValue(r11)
        L2f:
            androidx.compose.runtime.State r11 = (androidx.compose.runtime.State) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r9 = 494974494(0x1d80b61e, float:3.4069623E-21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r9, r0)
            java.lang.Object r9 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r9 != r1) goto L63
            androidx.compose.animation.core.Animatable r9 = new androidx.compose.animation.core.Animatable
            long r1 = rememberAnimatedMagnifierPosition$lambda$1(r11)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
            androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> r4 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter
            long r1 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.OffsetDisplacementThreshold
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m3588boximpl(r1)
            r7 = 8
            r8 = 0
            r6 = 0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10.updateRememberedValue(r9)
        L63:
            androidx.compose.animation.core.Animatable r9 = (androidx.compose.animation.core.Animatable) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2 = 494982939(0x1d80d71b, float:3.410373E-21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r0)
            boolean r0 = r10.changedInstance(r9)
            java.lang.Object r2 = r10.rememberedValue()
            if (r0 != 0) goto L82
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L8e
        L82:
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1 r0 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1
            r2 = 0
            r0.<init>(r11, r9, r2)
            r2 = r0
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r10.updateRememberedValue(r2)
        L8e:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r11 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r1, r2, r10, r11)
            androidx.compose.runtime.State r9 = r9.asState()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto La4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r9
    }

    private static final long rememberAnimatedMagnifierPosition$lambda$1(androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> r2) {
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.geometry.Offset r2 = (androidx.compose.ui.geometry.Offset) r2
            long r0 = r2.m3609unboximpl()
            return r0
    }
}
