package androidx.compose.material3;
/* compiled from: Card.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u0017\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u0016\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u0016\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/CardElevation;", "", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "animateElevation", "Landroidx/compose/runtime/State;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "shadowElevation", "shadowElevation$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CardElevation {
    public static final int $stable = 0;
    private final float defaultElevation;
    private final float disabledElevation;
    private final float draggedElevation;
    private final float focusedElevation;
    private final float hoveredElevation;
    private final float pressedElevation;

    static {
            return
    }

    private CardElevation(float r1, float r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.defaultElevation = r1
            r0.pressedElevation = r2
            r0.focusedElevation = r3
            r0.hoveredElevation = r4
            r0.draggedElevation = r5
            r0.disabledElevation = r6
            return
    }

    public /* synthetic */ CardElevation(float r1, float r2, float r3, float r4, float r5, float r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ float access$getDraggedElevation$p(androidx.compose.material3.CardElevation r0) {
            float r0 = r0.draggedElevation
            return r0
    }

    public static final /* synthetic */ float access$getFocusedElevation$p(androidx.compose.material3.CardElevation r0) {
            float r0 = r0.focusedElevation
            return r0
    }

    public static final /* synthetic */ float access$getHoveredElevation$p(androidx.compose.material3.CardElevation r0) {
            float r0 = r0.hoveredElevation
            return r0
    }

    public static final /* synthetic */ float access$getPressedElevation$p(androidx.compose.material3.CardElevation r0) {
            float r0 = r0.pressedElevation
            return r0
    }

    private final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> animateElevation(boolean r19, androidx.compose.foundation.interaction.InteractionSource r20, androidx.compose.runtime.Composer r21, int r22) {
            r18 = this;
            r7 = r18
            r3 = r19
            r0 = r20
            r8 = r21
            r1 = r22
            java.lang.String r2 = "C(animateElevation)671@30002L46,672@30091L1473,672@30057L1507,724@32126L51,726@32210L936,726@32187L959:Card.kt#uh7d8r"
            r4 = -1421890746(0xffffffffab3fab46, float:-6.809452E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1e
            r2 = -1
            java.lang.String r5 = "androidx.compose.material3.CardElevation.animateElevation (Card.kt:670)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r5)
        L1e:
            r2 = -1719589842(0xffffffff9981242e, float:-1.33529E-23)
            java.lang.String r4 = "CC(remember):Card.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r4)
            java.lang.Object r2 = r21.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r2 != r5) goto L39
            androidx.compose.runtime.snapshots.SnapshotStateList r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r8.updateRememberedValue(r2)
        L39:
            androidx.compose.runtime.snapshots.SnapshotStateList r2 = (androidx.compose.runtime.snapshots.SnapshotStateList) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            r5 = -1719585567(0xffffffff998134e1, float:-1.3359645E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r4)
            r5 = r1 & 112(0x70, float:1.57E-43)
            r5 = r5 ^ 48
            r6 = 32
            r9 = 1
            r10 = 0
            if (r5 <= r6) goto L54
            boolean r5 = r8.changed(r0)
            if (r5 != 0) goto L58
        L54:
            r5 = r1 & 48
            if (r5 != r6) goto L5a
        L58:
            r5 = r9
            goto L5b
        L5a:
            r5 = r10
        L5b:
            java.lang.Object r6 = r21.rememberedValue()
            if (r5 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L75
        L69:
            androidx.compose.material3.CardElevation$animateElevation$1$1 r5 = new androidx.compose.material3.CardElevation$animateElevation$1$1
            r6 = 0
            r5.<init>(r0, r2, r6)
            r6 = r5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r8.updateRememberedValue(r6)
        L75:
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            int r5 = r1 >> 3
            r5 = r5 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r6, r8, r5)
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r0 = kotlin.collections.CollectionsKt.lastOrNull(r2)
            r5 = r0
            androidx.compose.foundation.interaction.Interaction r5 = (androidx.compose.foundation.interaction.Interaction) r5
            if (r3 != 0) goto L90
            float r0 = r7.disabledElevation
        L8e:
            r2 = r0
            goto Laf
        L90:
            boolean r0 = r5 instanceof androidx.compose.foundation.interaction.PressInteraction.Press
            if (r0 == 0) goto L97
            float r0 = r7.pressedElevation
            goto L8e
        L97:
            boolean r0 = r5 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            if (r0 == 0) goto L9e
            float r0 = r7.hoveredElevation
            goto L8e
        L9e:
            boolean r0 = r5 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r0 == 0) goto La5
            float r0 = r7.focusedElevation
            goto L8e
        La5:
            boolean r0 = r5 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r0 == 0) goto Lac
            float r0 = r7.draggedElevation
            goto L8e
        Lac:
            float r0 = r7.defaultElevation
            goto L8e
        Laf:
            r0 = -1719521869(0xffffffff99822db3, float:-1.3460143E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r4)
            java.lang.Object r0 = r21.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto Lda
            androidx.compose.animation.core.Animatable r0 = new androidx.compose.animation.core.Animatable
            androidx.compose.ui.unit.Dp r12 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            androidx.compose.ui.unit.Dp$Companion r6 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r13 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r6)
            r16 = 12
            r17 = 0
            r14 = 0
            r15 = 0
            r11 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r8.updateRememberedValue(r0)
        Lda:
            r11 = r0
            androidx.compose.animation.core.Animatable r11 = (androidx.compose.animation.core.Animatable) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            androidx.compose.ui.unit.Dp r12 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            r0 = -1719518296(0xffffffff99823ba8, float:-1.346578E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r4)
            boolean r0 = r8.changedInstance(r11)
            boolean r4 = r8.changed(r2)
            r0 = r0 | r4
            r4 = r1 & 14
            r4 = r4 ^ 6
            r6 = 4
            if (r4 <= r6) goto L100
            boolean r4 = r8.changed(r3)
            if (r4 != 0) goto L104
        L100:
            r4 = r1 & 6
            if (r4 != r6) goto L106
        L104:
            r4 = r9
            goto L107
        L106:
            r4 = r10
        L107:
            r0 = r0 | r4
            r4 = r1 & 896(0x380, float:1.256E-42)
            r4 = r4 ^ 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r4 <= r6) goto L116
            boolean r4 = r8.changed(r7)
            if (r4 != 0) goto L11c
        L116:
            r1 = r1 & 384(0x180, float:5.38E-43)
            if (r1 != r6) goto L11b
            goto L11c
        L11b:
            r9 = r10
        L11c:
            r0 = r0 | r9
            boolean r1 = r8.changedInstance(r5)
            r0 = r0 | r1
            java.lang.Object r1 = r21.rememberedValue()
            if (r0 != 0) goto L130
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L142
        L130:
            androidx.compose.material3.CardElevation$animateElevation$2$1 r9 = new androidx.compose.material3.CardElevation$animateElevation$2$1
            r6 = 0
            r0 = r9
            r1 = r11
            r3 = r19
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r9
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r8.updateRememberedValue(r1)
        L142:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r12, r1, r8, r10)
            androidx.compose.runtime.State r0 = r11.asState()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L157
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L157:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L46
            boolean r2 = r5 instanceof androidx.compose.material3.CardElevation
            if (r2 != 0) goto Lc
            goto L46
        Lc:
            float r2 = r4.defaultElevation
            androidx.compose.material3.CardElevation r5 = (androidx.compose.material3.CardElevation) r5
            float r3 = r5.defaultElevation
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 != 0) goto L19
            return r1
        L19:
            float r2 = r4.pressedElevation
            float r3 = r5.pressedElevation
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 != 0) goto L24
            return r1
        L24:
            float r2 = r4.focusedElevation
            float r3 = r5.focusedElevation
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            float r2 = r4.hoveredElevation
            float r3 = r5.hoveredElevation
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            float r2 = r4.disabledElevation
            float r5 = r5.disabledElevation
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r5)
            if (r5 != 0) goto L45
            return r1
        L45:
            return r0
        L46:
            return r1
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.defaultElevation
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            float r1 = r2.pressedElevation
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.focusedElevation
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.hoveredElevation
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.disabledElevation
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> shadowElevation$material3_release(boolean r4, androidx.compose.foundation.interaction.InteractionSource r5, androidx.compose.runtime.Composer r6, int r7) {
            r3 = this;
            r0 = -1763481333(0xffffffff96e3690b, float:-3.674012E-25)
            r6.startReplaceGroup(r0)
            java.lang.String r1 = "C(shadowElevation)663@29753L74:Card.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.CardElevation.shadowElevation (Card.kt:659)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r1, r2)
        L17:
            r0 = -734838460(0xffffffffd4334144, float:-3.0795765E12)
            r6.startReplaceGroup(r0)
            java.lang.String r0 = "661@29682L45"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r0)
            if (r5 != 0) goto L5e
            r4 = -734836858(0xffffffffd4334786, float:-3.0799964E12)
            java.lang.String r5 = "CC(remember):Card.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r4, r5)
            java.lang.Object r4 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L47
            float r4 = r3.defaultElevation
            androidx.compose.ui.unit.Dp r4 = androidx.compose.ui.unit.Dp.m6297boximpl(r4)
            r5 = 2
            r7 = 0
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r7, r5, r7)
            r6.updateRememberedValue(r4)
        L47:
            androidx.compose.runtime.MutableState r4 = (androidx.compose.runtime.MutableState) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r6.endReplaceGroup()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L58
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L58:
            r6.endReplaceGroup()
            androidx.compose.runtime.State r4 = (androidx.compose.runtime.State) r4
            return r4
        L5e:
            r6.endReplaceGroup()
            r7 = r7 & 1022(0x3fe, float:1.432E-42)
            androidx.compose.runtime.State r4 = r3.animateElevation(r4, r5, r6, r7)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L70
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L70:
            r6.endReplaceGroup()
            return r4
    }
}
