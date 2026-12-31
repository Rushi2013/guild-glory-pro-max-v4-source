package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001e\u0010\u0018R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f²\u0006\f\u0010 \u001a\u0004\u0018\u00010!X\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/material3/SelectableChipElevation;", "", "elevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDisabledElevation-D9Ej5fM", "()F", "F", "getDraggedElevation-D9Ej5fM", "getElevation-D9Ej5fM", "getFocusedElevation-D9Ej5fM", "getHoveredElevation-D9Ej5fM", "getPressedElevation-D9Ej5fM", "animateElevation", "Landroidx/compose/runtime/State;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "shadowElevation", "shadowElevation$material3_release", "material3_release", "lastInteraction", "Landroidx/compose/foundation/interaction/Interaction;"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectableChipElevation {
    public static final int $stable = 0;
    private final float disabledElevation;
    private final float draggedElevation;
    private final float elevation;
    private final float focusedElevation;
    private final float hoveredElevation;
    private final float pressedElevation;

    static {
            return
    }

    private SelectableChipElevation(float r1, float r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.elevation = r1
            r0.pressedElevation = r2
            r0.focusedElevation = r3
            r0.hoveredElevation = r4
            r0.draggedElevation = r5
            r0.disabledElevation = r6
            return
    }

    public /* synthetic */ SelectableChipElevation(float r1, float r2, float r3, float r4, float r5, float r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.interaction.Interaction access$animateElevation$lambda$2(androidx.compose.runtime.MutableState r0) {
            androidx.compose.foundation.interaction.Interaction r0 = animateElevation$lambda$2(r0)
            return r0
    }

    public static final /* synthetic */ void access$animateElevation$lambda$3(androidx.compose.runtime.MutableState r0, androidx.compose.foundation.interaction.Interaction r1) {
            animateElevation$lambda$3(r0, r1)
            return
    }

    private final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> animateElevation(boolean r21, androidx.compose.foundation.interaction.InteractionSource r22, androidx.compose.runtime.Composer r23, int r24) {
            r20 = this;
            r0 = r20
            r4 = r21
            r1 = r22
            r8 = r23
            r2 = r24
            java.lang.String r3 = "C(animateElevation)2319@110330L46,2320@110408L47,2321@110498L1473,2321@110464L1507,2373@112526L51,2375@112610L514,2375@112587L537:Chip.kt#uh7d8r"
            r5 = 664514136(0x279bae58, float:4.3210166E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1e
            r3 = -1
            java.lang.String r6 = "androidx.compose.material3.SelectableChipElevation.animateElevation (Chip.kt:2318)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r2, r3, r6)
        L1e:
            r3 = -208085728(0xfffffffff398dd20, float:-2.422223E31)
            java.lang.String r5 = "CC(remember):Chip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r3, r5)
            java.lang.Object r3 = r23.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r3 != r6) goto L39
            androidx.compose.runtime.snapshots.SnapshotStateList r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r8.updateRememberedValue(r3)
        L39:
            androidx.compose.runtime.snapshots.SnapshotStateList r3 = (androidx.compose.runtime.snapshots.SnapshotStateList) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            r6 = -208083231(0xfffffffff398e6e1, float:-2.4228269E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r6, r5)
            java.lang.Object r6 = r23.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            r9 = 0
            if (r6 != r7) goto L59
            r6 = 2
            androidx.compose.runtime.MutableState r6 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r9, r9, r6, r9)
            r8.updateRememberedValue(r6)
        L59:
            androidx.compose.runtime.MutableState r6 = (androidx.compose.runtime.MutableState) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            r7 = -208078925(0xfffffffff398f7b3, float:-2.423868E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r5)
            r7 = r2 & 112(0x70, float:1.57E-43)
            r7 = r7 ^ 48
            r10 = 1
            r11 = 32
            r12 = 0
            if (r7 <= r11) goto L74
            boolean r7 = r8.changed(r1)
            if (r7 != 0) goto L78
        L74:
            r7 = r2 & 48
            if (r7 != r11) goto L7a
        L78:
            r7 = r10
            goto L7b
        L7a:
            r7 = r12
        L7b:
            java.lang.Object r11 = r23.rememberedValue()
            if (r7 != 0) goto L89
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r11 != r7) goto L94
        L89:
            androidx.compose.material3.SelectableChipElevation$animateElevation$1$1 r7 = new androidx.compose.material3.SelectableChipElevation$animateElevation$1$1
            r7.<init>(r1, r3, r9)
            r11 = r7
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r8.updateRememberedValue(r11)
        L94:
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            int r7 = r2 >> 3
            r7 = r7 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r1, r11, r8, r7)
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r1 = kotlin.collections.CollectionsKt.lastOrNull(r3)
            r7 = r1
            androidx.compose.foundation.interaction.Interaction r7 = (androidx.compose.foundation.interaction.Interaction) r7
            if (r4 != 0) goto Laf
            float r1 = r0.disabledElevation
        Lad:
            r3 = r1
            goto Lce
        Laf:
            boolean r1 = r7 instanceof androidx.compose.foundation.interaction.PressInteraction.Press
            if (r1 == 0) goto Lb6
            float r1 = r0.pressedElevation
            goto Lad
        Lb6:
            boolean r1 = r7 instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter
            if (r1 == 0) goto Lbd
            float r1 = r0.hoveredElevation
            goto Lad
        Lbd:
            boolean r1 = r7 instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus
            if (r1 == 0) goto Lc4
            float r1 = r0.focusedElevation
            goto Lad
        Lc4:
            boolean r1 = r7 instanceof androidx.compose.foundation.interaction.DragInteraction.Start
            if (r1 == 0) goto Lcb
            float r1 = r0.draggedElevation
            goto Lad
        Lcb:
            float r1 = r0.elevation
            goto Lad
        Lce:
            r1 = -208015451(0xfffffffff399efa5, float:-2.439215E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r5)
            java.lang.Object r1 = r23.rememberedValue()
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r1 != r9) goto Lfb
            androidx.compose.animation.core.Animatable r1 = new androidx.compose.animation.core.Animatable
            androidx.compose.ui.unit.Dp r14 = androidx.compose.ui.unit.Dp.m6297boximpl(r3)
            androidx.compose.ui.unit.Dp$Companion r9 = androidx.compose.ui.unit.Dp.Companion
            androidx.compose.animation.core.TwoWayConverter r15 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r9)
            r18 = 12
            r19 = 0
            r16 = 0
            r17 = 0
            r13 = r1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r8.updateRememberedValue(r1)
        Lfb:
            r9 = r1
            androidx.compose.animation.core.Animatable r9 = (androidx.compose.animation.core.Animatable) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            androidx.compose.ui.unit.Dp r11 = androidx.compose.ui.unit.Dp.m6297boximpl(r3)
            r1 = -208012300(0xfffffffff399fbf4, float:-2.439977E31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r5)
            boolean r1 = r8.changedInstance(r9)
            boolean r5 = r8.changed(r3)
            r1 = r1 | r5
            r5 = r2 & 14
            r5 = r5 ^ 6
            r13 = 4
            if (r5 <= r13) goto L121
            boolean r5 = r8.changed(r4)
            if (r5 != 0) goto L127
        L121:
            r2 = r2 & 6
            if (r2 != r13) goto L126
            goto L127
        L126:
            r10 = r12
        L127:
            r1 = r1 | r10
            boolean r2 = r8.changedInstance(r7)
            r1 = r1 | r2
            java.lang.Object r2 = r23.rememberedValue()
            if (r1 != 0) goto L13b
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L14d
        L13b:
            androidx.compose.material3.SelectableChipElevation$animateElevation$2$1 r10 = new androidx.compose.material3.SelectableChipElevation$animateElevation$2$1
            r13 = 0
            r1 = r10
            r2 = r9
            r4 = r21
            r5 = r7
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r2 = r10
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r8.updateRememberedValue(r2)
        L14d:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r11, r2, r8, r12)
            androidx.compose.runtime.State r1 = r9.asState()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L162
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L162:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r23)
            return r1
    }

    private static final androidx.compose.foundation.interaction.Interaction animateElevation$lambda$2(androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.Interaction> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.interaction.Interaction r0 = (androidx.compose.foundation.interaction.Interaction) r0
            return r0
    }

    private static final void animateElevation$lambda$3(androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.Interaction> r0, androidx.compose.foundation.interaction.Interaction r1) {
            r0.setValue(r1)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L46
            boolean r2 = r5 instanceof androidx.compose.material3.SelectableChipElevation
            if (r2 != 0) goto Lc
            goto L46
        Lc:
            float r2 = r4.elevation
            androidx.compose.material3.SelectableChipElevation r5 = (androidx.compose.material3.SelectableChipElevation) r5
            float r3 = r5.elevation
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

    /* renamed from: getDisabledElevation-D9Ej5fM  reason: not valid java name */
    public final float m2144getDisabledElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.disabledElevation
            return r0
    }

    /* renamed from: getDraggedElevation-D9Ej5fM  reason: not valid java name */
    public final float m2145getDraggedElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.draggedElevation
            return r0
    }

    /* renamed from: getElevation-D9Ej5fM  reason: not valid java name */
    public final float m2146getElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.elevation
            return r0
    }

    /* renamed from: getFocusedElevation-D9Ej5fM  reason: not valid java name */
    public final float m2147getFocusedElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.focusedElevation
            return r0
    }

    /* renamed from: getHoveredElevation-D9Ej5fM  reason: not valid java name */
    public final float m2148getHoveredElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.hoveredElevation
            return r0
    }

    /* renamed from: getPressedElevation-D9Ej5fM  reason: not valid java name */
    public final float m2149getPressedElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.pressedElevation
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.elevation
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
            java.lang.String r0 = "C(shadowElevation)2311@110081L74:Chip.kt#uh7d8r"
            r1 = -1888175651(0xffffffff8f74b9dd, float:-1.2065925E-29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SelectableChipElevation.shadowElevation (Chip.kt:2310)"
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
