package androidx.compose.material3;
/* compiled from: RadioButton.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\tR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\r\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/RadioButtonColors;", "", "selectedColor", "Landroidx/compose/ui/graphics/Color;", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDisabledSelectedColor-0d7_KjU", "()J", "J", "getDisabledUnselectedColor-0d7_KjU", "getSelectedColor-0d7_KjU", "getUnselectedColor-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Landroidx/compose/material3/RadioButtonColors;", "equals", "", "other", "hashCode", "", "radioColor", "Landroidx/compose/runtime/State;", "enabled", "selected", "radioColor$material3_release", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RadioButtonColors {
    public static final int $stable = 0;
    private final long disabledSelectedColor;
    private final long disabledUnselectedColor;
    private final long selectedColor;
    private final long unselectedColor;

    static {
            return
    }

    private RadioButtonColors(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.selectedColor = r1
            r0.unselectedColor = r3
            r0.disabledSelectedColor = r5
            r0.disabledUnselectedColor = r7
            return
    }

    public /* synthetic */ RadioButtonColors(long r1, long r3, long r5, long r7, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7)
            return
    }

    /* renamed from: copy-jRlVdoo$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.RadioButtonColors m2068copyjRlVdoo$default(androidx.compose.material3.RadioButtonColors r9, long r10, long r12, long r14, long r16, int r18, java.lang.Object r19) {
            r0 = r9
            r1 = r18 & 1
            if (r1 == 0) goto L8
            long r1 = r0.selectedColor
            goto L9
        L8:
            r1 = r10
        L9:
            r3 = r18 & 2
            if (r3 == 0) goto L10
            long r3 = r0.unselectedColor
            goto L11
        L10:
            r3 = r12
        L11:
            r5 = r18 & 4
            if (r5 == 0) goto L18
            long r5 = r0.disabledSelectedColor
            goto L19
        L18:
            r5 = r14
        L19:
            r7 = r18 & 8
            if (r7 == 0) goto L20
            long r7 = r0.disabledUnselectedColor
            goto L22
        L20:
            r7 = r16
        L22:
            r10 = r1
            r12 = r3
            r14 = r5
            r16 = r7
            androidx.compose.material3.RadioButtonColors r0 = r9.m2069copyjRlVdoo(r10, r12, r14, r16)
            return r0
    }

    /* renamed from: copy-jRlVdoo  reason: not valid java name */
    public final androidx.compose.material3.RadioButtonColors m2069copyjRlVdoo(long r16, long r18, long r20, long r22) {
            r15 = this;
            r0 = r15
            r1 = 16
            int r3 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r3 == 0) goto La
            r6 = r16
            goto Ld
        La:
            long r3 = r0.selectedColor
            r6 = r3
        Ld:
            int r3 = (r18 > r1 ? 1 : (r18 == r1 ? 0 : -1))
            if (r3 == 0) goto L14
            r8 = r18
            goto L17
        L14:
            long r3 = r0.unselectedColor
            r8 = r3
        L17:
            int r3 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r3 == 0) goto L1e
            r10 = r20
            goto L21
        L1e:
            long r3 = r0.disabledSelectedColor
            r10 = r3
        L21:
            int r1 = (r22 > r1 ? 1 : (r22 == r1 ? 0 : -1))
            if (r1 == 0) goto L28
            r12 = r22
            goto L2b
        L28:
            long r1 = r0.disabledUnselectedColor
            r12 = r1
        L2b:
            androidx.compose.material3.RadioButtonColors r1 = new androidx.compose.material3.RadioButtonColors
            r14 = 0
            r5 = r1
            r5.<init>(r6, r8, r10, r12, r14)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3b
            boolean r2 = r7 instanceof androidx.compose.material3.RadioButtonColors
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            long r2 = r6.selectedColor
            androidx.compose.material3.RadioButtonColors r7 = (androidx.compose.material3.RadioButtonColors) r7
            long r4 = r7.selectedColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.unselectedColor
            long r4 = r7.unselectedColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.disabledSelectedColor
            long r4 = r7.disabledSelectedColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.disabledUnselectedColor
            long r4 = r7.disabledUnselectedColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    /* renamed from: getDisabledSelectedColor-0d7_KjU  reason: not valid java name */
    public final long m2070getDisabledSelectedColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledSelectedColor
            return r0
    }

    /* renamed from: getDisabledUnselectedColor-0d7_KjU  reason: not valid java name */
    public final long m2071getDisabledUnselectedColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledUnselectedColor
            return r0
    }

    /* renamed from: getSelectedColor-0d7_KjU  reason: not valid java name */
    public final long m2072getSelectedColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedColor
            return r0
    }

    /* renamed from: getUnselectedColor-0d7_KjU  reason: not valid java name */
    public final long m2073getUnselectedColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unselectedColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.selectedColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.unselectedColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSelectedColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledUnselectedColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> radioColor$material3_release(boolean r11, boolean r12, androidx.compose.runtime.Composer r13, int r14) {
            r10 = this;
            java.lang.String r0 = "C(radioColor):RadioButton.kt#uh7d8r"
            r1 = -1840145292(0xffffffff92519c74, float:-6.6141615E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.RadioButtonColors.radioColor (RadioButton.kt:228)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            if (r11 == 0) goto L1c
            if (r12 == 0) goto L1c
            long r0 = r10.selectedColor
        L1a:
            r2 = r0
            goto L2d
        L1c:
            if (r11 == 0) goto L23
            if (r12 != 0) goto L23
            long r0 = r10.unselectedColor
            goto L1a
        L23:
            if (r11 != 0) goto L2a
            if (r12 == 0) goto L2a
            long r0 = r10.disabledSelectedColor
            goto L1a
        L2a:
            long r0 = r10.disabledUnselectedColor
            goto L1a
        L2d:
            r12 = 0
            if (r11 == 0) goto L55
            r11 = 350067971(0x14dd9d03, float:2.2377227E-26)
            r13.startReplaceGroup(r11)
            java.lang.String r11 = "240@10272L75"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r11)
            r11 = 100
            r14 = 6
            r0 = 0
            androidx.compose.animation.core.TweenSpec r11 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r12, r0, r14, r0)
            r4 = r11
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r8 = 48
            r9 = 12
            r5 = 0
            r6 = 0
            r7 = r13
            androidx.compose.runtime.State r11 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r2, r4, r5, r6, r7, r8, r9)
            r13.endReplaceGroup()
            goto L6b
        L55:
            r11 = 350170674(0x14df2e32, float:2.2535467E-26)
            r13.startReplaceGroup(r11)
            java.lang.String r11 = "242@10377L28"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r11)
            androidx.compose.ui.graphics.Color r11 = androidx.compose.ui.graphics.Color.m3830boximpl(r2)
            androidx.compose.runtime.State r11 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r11, r13, r12)
            r13.endReplaceGroup()
        L6b:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L74
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L74:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r11
    }
}
