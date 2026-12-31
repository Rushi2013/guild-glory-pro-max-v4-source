package androidx.compose.material3;
/* compiled from: FloatingActionButton.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u0003H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/FloatingActionButtonElevation;", "", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "animateElevation", "Landroidx/compose/runtime/State;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "", "other", "hashCode", "", "shadowElevation", "shadowElevation$material3_release", "tonalElevation", "tonalElevation-D9Ej5fM$material3_release", "()F", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class FloatingActionButtonElevation {
    public static final int $stable = 0;
    private final float defaultElevation;
    private final float focusedElevation;
    private final float hoveredElevation;
    private final float pressedElevation;

    static {
            return
    }

    private FloatingActionButtonElevation(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.defaultElevation = r1
            r0.pressedElevation = r2
            r0.focusedElevation = r3
            r0.hoveredElevation = r4
            return
    }

    public /* synthetic */ FloatingActionButtonElevation(float r1, float r2, float r3, float r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ float access$getDefaultElevation$p(androidx.compose.material3.FloatingActionButtonElevation r0) {
            float r0 = r0.defaultElevation
            return r0
    }

    public static final /* synthetic */ float access$getFocusedElevation$p(androidx.compose.material3.FloatingActionButtonElevation r0) {
            float r0 = r0.focusedElevation
            return r0
    }

    public static final /* synthetic */ float access$getHoveredElevation$p(androidx.compose.material3.FloatingActionButtonElevation r0) {
            float r0 = r0.hoveredElevation
            return r0
    }

    public static final /* synthetic */ float access$getPressedElevation$p(androidx.compose.material3.FloatingActionButtonElevation r0) {
            float r0 = r0.pressedElevation
            return r0
    }

    private final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> animateElevation(androidx.compose.foundation.interaction.InteractionSource r19, androidx.compose.runtime.Composer r20, int r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            java.lang.String r4 = "C(animateElevation)527@24330L345,536@24706L276,536@24685L297,545@25026L1282,545@24992L1316:FloatingActionButton.kt#uh7d8r"
            r5 = -1845106002(0xffffffff9205eaae, float:-4.2256665E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r4)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L1c
            r4 = -1
            java.lang.String r6 = "androidx.compose.material3.FloatingActionButtonElevation.animateElevation (FloatingActionButton.kt:525)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r3, r4, r6)
        L1c:
            r4 = 1492982391(0x58fd1a77, float:2.2263209E15)
            java.lang.String r5 = "CC(remember):FloatingActionButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r5)
            r4 = r3 & 14
            r6 = r4 ^ 6
            r7 = 0
            r8 = 1
            r9 = 4
            if (r6 <= r9) goto L33
            boolean r10 = r2.changed(r1)
            if (r10 != 0) goto L37
        L33:
            r10 = r3 & 6
            if (r10 != r9) goto L39
        L37:
            r10 = r8
            goto L3a
        L39:
            r10 = r7
        L3a:
            java.lang.Object r11 = r20.rememberedValue()
            if (r10 != 0) goto L48
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L5d
        L48:
            androidx.compose.material3.FloatingActionButtonElevationAnimatable r11 = new androidx.compose.material3.FloatingActionButtonElevationAnimatable
            float r13 = r0.defaultElevation
            float r14 = r0.pressedElevation
            float r15 = r0.hoveredElevation
            float r10 = r0.focusedElevation
            r17 = 0
            r12 = r11
            r16 = r10
            r12.<init>(r13, r14, r15, r16, r17)
            r2.updateRememberedValue(r11)
        L5d:
            androidx.compose.material3.FloatingActionButtonElevationAnimatable r11 = (androidx.compose.material3.FloatingActionButtonElevationAnimatable) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            r10 = 1492994354(0x58fd4932, float:2.2279265E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r5)
            boolean r10 = r2.changedInstance(r11)
            r12 = r3 & 112(0x70, float:1.57E-43)
            r12 = r12 ^ 48
            r13 = 32
            if (r12 <= r13) goto L7a
            boolean r12 = r2.changed(r0)
            if (r12 != 0) goto L7e
        L7a:
            r12 = r3 & 48
            if (r12 != r13) goto L80
        L7e:
            r12 = r8
            goto L81
        L80:
            r12 = r7
        L81:
            r10 = r10 | r12
            java.lang.Object r12 = r20.rememberedValue()
            r13 = 0
            if (r10 != 0) goto L91
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r12 != r10) goto L9c
        L91:
            androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1 r10 = new androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1
            r10.<init>(r11, r0, r13)
            r12 = r10
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r2.updateRememberedValue(r12)
        L9c:
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            int r10 = r3 >> 3
            r10 = r10 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r12, r2, r10)
            r10 = 1493005600(0x58fd7520, float:2.2294359E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r5)
            if (r6 <= r9) goto Lb6
            boolean r5 = r2.changed(r1)
            if (r5 != 0) goto Lba
        Lb6:
            r3 = r3 & 6
            if (r3 != r9) goto Lbb
        Lba:
            r7 = r8
        Lbb:
            boolean r3 = r2.changedInstance(r11)
            r3 = r3 | r7
            java.lang.Object r5 = r20.rememberedValue()
            if (r3 != 0) goto Lce
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto Ld9
        Lce:
            androidx.compose.material3.FloatingActionButtonElevation$animateElevation$2$1 r3 = new androidx.compose.material3.FloatingActionButtonElevation$animateElevation$2$1
            r3.<init>(r1, r11, r13)
            r5 = r3
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r2.updateRememberedValue(r5)
        Ld9:
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r1, r5, r2, r4)
            androidx.compose.runtime.State r1 = r11.asState()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lee
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lee:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            return r1
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r4 = 1
            return r4
        L4:
            r0 = 0
            if (r4 == 0) goto L38
            boolean r1 = r4 instanceof androidx.compose.material3.FloatingActionButtonElevation
            if (r1 != 0) goto Lc
            goto L38
        Lc:
            float r1 = r3.defaultElevation
            androidx.compose.material3.FloatingActionButtonElevation r4 = (androidx.compose.material3.FloatingActionButtonElevation) r4
            float r2 = r4.defaultElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 != 0) goto L19
            return r0
        L19:
            float r1 = r3.pressedElevation
            float r2 = r4.pressedElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 != 0) goto L24
            return r0
        L24:
            float r1 = r3.focusedElevation
            float r2 = r4.focusedElevation
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r2)
            if (r1 != 0) goto L2f
            return r0
        L2f:
            float r0 = r3.hoveredElevation
            float r4 = r4.hoveredElevation
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r4)
            return r4
        L38:
            return r0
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
            return r0
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> shadowElevation$material3_release(androidx.compose.foundation.interaction.InteractionSource r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            java.lang.String r0 = "C(shadowElevation)517@24051L55:FloatingActionButton.kt#uh7d8r"
            r1 = -424810125(0xffffffffe6ade973, float:-4.106379E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FloatingActionButtonElevation.shadowElevation (FloatingActionButton.kt:516)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r6 = r6 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.State r4 = r3.animateElevation(r4, r5, r6)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L23
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L23:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r4
    }

    /* renamed from: tonalElevation-D9Ej5fM$material3_release  reason: not valid java name */
    public final float m1800tonalElevationD9Ej5fM$material3_release() {
            r1 = this;
            float r0 = r1.defaultElevation
            return r0
    }
}
