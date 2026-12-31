package androidx.compose.animation;
/* compiled from: AnimationModifier.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aV\u0010\t\u001a\u00020\n*\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2:\b\u0002\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e\u001a`\u0010\t\u001a\u00020\n*\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152:\b\u0002\u0010\r\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000e\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"InvalidSize", "Landroidx/compose/ui/unit/IntSize;", "getInvalidSize", "()J", "J", "isValid", "", "isValid-ozmzZPI", "(J)Z", "animateContentSize", "Landroidx/compose/ui/Modifier;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "finishedListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "alignment", "Landroidx/compose/ui/Alignment;", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationModifierKt {
    private static final long InvalidSize = 0;

    static {
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r0)
            androidx.compose.animation.AnimationModifierKt.InvalidSize = r0
            return
    }

    public static final androidx.compose.ui.Modifier animateContentSize(androidx.compose.ui.Modifier r1, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r2, androidx.compose.ui.Alignment r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r4) {
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.ClipKt.clipToBounds(r1)
            androidx.compose.animation.SizeAnimationModifierElement r0 = new androidx.compose.animation.SizeAnimationModifierElement
            r0.<init>(r2, r3, r4)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static final androidx.compose.ui.Modifier animateContentSize(androidx.compose.ui.Modifier r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r4) {
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.draw.ClipKt.clipToBounds(r2)
            androidx.compose.animation.SizeAnimationModifierElement r0 = new androidx.compose.animation.SizeAnimationModifierElement
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            r0.<init>(r3, r1, r4)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    public static /* synthetic */ androidx.compose.ui.Modifier animateContentSize$default(androidx.compose.ui.Modifier r3, androidx.compose.animation.core.FiniteAnimationSpec r4, androidx.compose.ui.Alignment r5, kotlin.jvm.functions.Function2 r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r4)
            androidx.compose.ui.unit.IntSize r4 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r8 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 1
            androidx.compose.animation.core.SpringSpec r4 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r8, r1, r4, r2, r0)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
        L19:
            r8 = r7 & 2
            if (r8 == 0) goto L23
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r5 = r5.getTopStart()
        L23:
            r7 = r7 & 4
            if (r7 == 0) goto L28
            r6 = r0
        L28:
            androidx.compose.ui.Modifier r3 = animateContentSize(r3, r4, r5, r6)
            return r3
    }

    public static /* synthetic */ androidx.compose.ui.Modifier animateContentSize$default(androidx.compose.ui.Modifier r3, androidx.compose.animation.core.FiniteAnimationSpec r4, kotlin.jvm.functions.Function2 r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L19
            androidx.compose.ui.unit.IntSize$Companion r4 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r4)
            androidx.compose.ui.unit.IntSize r4 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r7 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 1
            androidx.compose.animation.core.SpringSpec r4 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r7, r1, r4, r2, r0)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
        L19:
            r6 = r6 & 2
            if (r6 == 0) goto L1e
            r5 = r0
        L1e:
            androidx.compose.ui.Modifier r3 = animateContentSize(r3, r4, r5)
            return r3
    }

    public static final long getInvalidSize() {
            long r0 = androidx.compose.animation.AnimationModifierKt.InvalidSize
            return r0
    }

    /* renamed from: isValid-ozmzZPI  reason: not valid java name */
    public static final boolean m68isValidozmzZPI(long r2) {
            long r0 = androidx.compose.animation.AnimationModifierKt.InvalidSize
            boolean r2 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r2, r0)
            r2 = r2 ^ 1
            return r2
    }
}
