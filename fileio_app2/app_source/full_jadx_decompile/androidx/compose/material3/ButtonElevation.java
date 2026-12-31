package androidx.compose.material3;
/* compiled from: Button.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/ButtonElevation;", "", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "animateElevation", "Landroidx/compose/runtime/State;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "shadowElevation", "shadowElevation$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ButtonElevation {
    public static final int $stable = 0;
    private final float defaultElevation;
    private final float disabledElevation;
    private final float focusedElevation;
    private final float hoveredElevation;
    private final float pressedElevation;

    static {
            return
    }

    private ButtonElevation(float r1, float r2, float r3, float r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.defaultElevation = r1
            r0.pressedElevation = r2
            r0.focusedElevation = r3
            r0.hoveredElevation = r4
            r0.disabledElevation = r5
            return
    }

    public /* synthetic */ ButtonElevation(float r1, float r2, float r3, float r4, float r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ float access$getFocusedElevation$p(androidx.compose.material3.ButtonElevation r0) {
            float r0 = r0.focusedElevation
            return r0
    }

    public static final /* synthetic */ float access$getHoveredElevation$p(androidx.compose.material3.ButtonElevation r0) {
            float r0 = r0.hoveredElevation
            return r0
    }

    public static final /* synthetic */ float access$getPressedElevation$p(androidx.compose.material3.ButtonElevation r0) {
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
            java.lang.String r2 = "C(animateElevation)939@43442L46,940@43531L1077,940@43497L1111,982@45105L51,984@45189L863,984@45166L886:Button.kt#uh7d8r"
            r4 = -1312510462(0xffffffffb1c4ae02, float:-5.724133E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1e
            r2 = -1
            java.lang.String r5 = "androidx.compose.material3.ButtonElevation.animateElevation (Button.kt:938)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r5)
        L1e:
            r2 = -842871664(0xffffffffcdc2cc90, float:-4.0852326E8)
            java.lang.String r4 = "CC(remember):Button.kt#9igjgp"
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
            r5 = -842867785(0xffffffffcdc2dbb7, float:-4.086474E8)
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
            androidx.compose.material3.ButtonElevation$animateElevation$1$1 r5 = new androidx.compose.material3.ButtonElevation$animateElevation$1$1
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
            goto La8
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
            float r0 = r7.defaultElevation
            goto L8e
        La8:
            r0 = -842818443(0xffffffffcdc39c75, float:-4.1022634E8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r4)
            java.lang.Object r0 = r21.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto Ld3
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
        Ld3:
            r11 = r0
            androidx.compose.animation.core.Animatable r11 = (androidx.compose.animation.core.Animatable) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            androidx.compose.ui.unit.Dp r12 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            r0 = -842814943(0xffffffffcdc3aa21, float:-4.1033834E8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r4)
            boolean r0 = r8.changedInstance(r11)
            boolean r4 = r8.changed(r2)
            r0 = r0 | r4
            r4 = r1 & 14
            r4 = r4 ^ 6
            r6 = 4
            if (r4 <= r6) goto Lf9
            boolean r4 = r8.changed(r3)
            if (r4 != 0) goto Lfd
        Lf9:
            r4 = r1 & 6
            if (r4 != r6) goto Lff
        Lfd:
            r4 = r9
            goto L100
        Lff:
            r4 = r10
        L100:
            r0 = r0 | r4
            r4 = r1 & 896(0x380, float:1.256E-42)
            r4 = r4 ^ 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r4 <= r6) goto L10f
            boolean r4 = r8.changed(r7)
            if (r4 != 0) goto L115
        L10f:
            r1 = r1 & 384(0x180, float:5.38E-43)
            if (r1 != r6) goto L114
            goto L115
        L114:
            r9 = r10
        L115:
            r0 = r0 | r9
            boolean r1 = r8.changedInstance(r5)
            r0 = r0 | r1
            java.lang.Object r1 = r21.rememberedValue()
            if (r0 != 0) goto L129
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L13b
        L129:
            androidx.compose.material3.ButtonElevation$animateElevation$2$1 r9 = new androidx.compose.material3.ButtonElevation$animateElevation$2$1
            r6 = 0
            r0 = r9
            r1 = r11
            r3 = r19
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r9
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r8.updateRememberedValue(r1)
        L13b:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r12, r1, r8, r10)
            androidx.compose.runtime.State r0 = r11.asState()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L150
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L150:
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
            boolean r2 = r5 instanceof androidx.compose.material3.ButtonElevation
            if (r2 != 0) goto Lc
            goto L46
        Lc:
            float r2 = r4.defaultElevation
            androidx.compose.material3.ButtonElevation r5 = (androidx.compose.material3.ButtonElevation) r5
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
            java.lang.String r0 = "C(shadowElevation)931@43193L74:Button.kt#uh7d8r"
            r1 = -2045116089(0xffffffff861a0147, float:-2.896512E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.ButtonElevation.shadowElevation (Button.kt:930)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            r7 = r7 & 1022(0x3fe, float:1.432E-42)
            androidx.compose.runtime.State r4 = r3.animateElevation(r4, r5, r6, r7)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L23
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L23:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return r4
    }
}
