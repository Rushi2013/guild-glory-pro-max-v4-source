package androidx.compose.material3;
/* compiled from: Checkbox.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0004\b'\u0010%J\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0004\b)\u0010*J\u0088\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00100\u001a\u000201H\u0016R\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0019\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\r\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001d\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, d2 = {"Landroidx/compose/material3/CheckboxColors;", "", "checkedCheckmarkColor", "Landroidx/compose/ui/graphics/Color;", "uncheckedCheckmarkColor", "checkedBoxColor", "uncheckedBoxColor", "disabledCheckedBoxColor", "disabledUncheckedBoxColor", "disabledIndeterminateBoxColor", "checkedBorderColor", "uncheckedBorderColor", "disabledBorderColor", "disabledUncheckedBorderColor", "disabledIndeterminateBorderColor", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCheckedBorderColor-0d7_KjU", "()J", "J", "getCheckedBoxColor-0d7_KjU", "getCheckedCheckmarkColor-0d7_KjU", "getDisabledBorderColor-0d7_KjU", "getDisabledCheckedBoxColor-0d7_KjU", "getDisabledIndeterminateBorderColor-0d7_KjU", "getDisabledIndeterminateBoxColor-0d7_KjU", "getDisabledUncheckedBorderColor-0d7_KjU", "getDisabledUncheckedBoxColor-0d7_KjU", "getUncheckedBorderColor-0d7_KjU", "getUncheckedBoxColor-0d7_KjU", "getUncheckedCheckmarkColor-0d7_KjU", "borderColor", "Landroidx/compose/runtime/State;", "enabled", "", "state", "Landroidx/compose/ui/state/ToggleableState;", "borderColor$material3_release", "(ZLandroidx/compose/ui/state/ToggleableState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "boxColor", "boxColor$material3_release", "checkmarkColor", "checkmarkColor$material3_release", "(Landroidx/compose/ui/state/ToggleableState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "copy", "copy-2qZNXz8", "(JJJJJJJJJJJJ)Landroidx/compose/material3/CheckboxColors;", "equals", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CheckboxColors {
    public static final int $stable = 0;
    private final long checkedBorderColor;
    private final long checkedBoxColor;
    private final long checkedCheckmarkColor;
    private final long disabledBorderColor;
    private final long disabledCheckedBoxColor;
    private final long disabledIndeterminateBorderColor;
    private final long disabledIndeterminateBoxColor;
    private final long disabledUncheckedBorderColor;
    private final long disabledUncheckedBoxColor;
    private final long uncheckedBorderColor;
    private final long uncheckedBoxColor;
    private final long uncheckedCheckmarkColor;

    /* compiled from: Checkbox.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.state.ToggleableState[] r0 = androidx.compose.ui.state.ToggleableState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.On     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Indeterminate     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Off     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.material3.CheckboxColors.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    private CheckboxColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.checkedCheckmarkColor = r1
            r1 = r6
            r0.uncheckedCheckmarkColor = r1
            r1 = r8
            r0.checkedBoxColor = r1
            r1 = r10
            r0.uncheckedBoxColor = r1
            r1 = r12
            r0.disabledCheckedBoxColor = r1
            r1 = r14
            r0.disabledUncheckedBoxColor = r1
            r1 = r16
            r0.disabledIndeterminateBoxColor = r1
            r1 = r18
            r0.checkedBorderColor = r1
            r1 = r20
            r0.uncheckedBorderColor = r1
            r1 = r22
            r0.disabledBorderColor = r1
            r1 = r24
            r0.disabledUncheckedBorderColor = r1
            r1 = r26
            r0.disabledIndeterminateBorderColor = r1
            return
    }

    public /* synthetic */ CheckboxColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, kotlin.jvm.internal.DefaultConstructorMarker r25) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23)
            return
    }

    /* renamed from: copy-2qZNXz8$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.CheckboxColors m1514copy2qZNXz8$default(androidx.compose.material3.CheckboxColors r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, int r41, java.lang.Object r42) {
            r0 = r16
            r1 = r41
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.checkedCheckmarkColor
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.uncheckedCheckmarkColor
            goto L16
        L14:
            r4 = r19
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.checkedBoxColor
            goto L1f
        L1d:
            r6 = r21
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.uncheckedBoxColor
            goto L28
        L26:
            r8 = r23
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            long r10 = r0.disabledCheckedBoxColor
            goto L31
        L2f:
            r10 = r25
        L31:
            r12 = r1 & 32
            if (r12 == 0) goto L38
            long r12 = r0.disabledUncheckedBoxColor
            goto L3a
        L38:
            r12 = r27
        L3a:
            r14 = r1 & 64
            if (r14 == 0) goto L41
            long r14 = r0.disabledIndeterminateBoxColor
            goto L43
        L41:
            r14 = r29
        L43:
            r29 = r14
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4c
            long r14 = r0.checkedBorderColor
            goto L4e
        L4c:
            r14 = r31
        L4e:
            r31 = r14
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L57
            long r14 = r0.uncheckedBorderColor
            goto L59
        L57:
            r14 = r33
        L59:
            r33 = r14
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L62
            long r14 = r0.disabledBorderColor
            goto L64
        L62:
            r14 = r35
        L64:
            r35 = r14
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L6d
            long r14 = r0.disabledUncheckedBorderColor
            goto L6f
        L6d:
            r14 = r37
        L6f:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            r37 = r14
            if (r1 == 0) goto L78
            long r14 = r0.disabledIndeterminateBorderColor
            goto L7a
        L78:
            r14 = r39
        L7a:
            r17 = r2
            r19 = r4
            r21 = r6
            r23 = r8
            r25 = r10
            r27 = r12
            r39 = r14
            androidx.compose.material3.CheckboxColors r0 = r16.m1515copy2qZNXz8(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39)
            return r0
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> borderColor$material3_release(boolean r11, androidx.compose.ui.state.ToggleableState r12, androidx.compose.runtime.Composer r13, int r14) {
            r10 = this;
            java.lang.String r0 = "C(borderColor):Checkbox.kt#uh7d8r"
            r1 = 1009643462(0x3c2defc6, float:0.0106162485)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CheckboxColors.borderColor (Checkbox.kt:534)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            r14 = 3
            r0 = 2
            r1 = 1
            if (r11 == 0) goto L33
            int[] r2 = androidx.compose.material3.CheckboxColors.WhenMappings.$EnumSwitchMapping$0
            int r3 = r12.ordinal()
            r2 = r2[r3]
            if (r2 == r1) goto L30
            if (r2 == r0) goto L30
            if (r2 != r14) goto L2a
            long r0 = r10.uncheckedBorderColor
            goto L4f
        L2a:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L30:
            long r0 = r10.checkedBorderColor
            goto L4f
        L33:
            int[] r2 = androidx.compose.material3.CheckboxColors.WhenMappings.$EnumSwitchMapping$0
            int r3 = r12.ordinal()
            r2 = r2[r3]
            if (r2 == r1) goto L4d
            if (r2 == r0) goto L4a
            if (r2 != r14) goto L44
            long r0 = r10.disabledUncheckedBorderColor
            goto L4f
        L44:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L4a:
            long r0 = r10.disabledIndeterminateBorderColor
            goto L4f
        L4d:
            long r0 = r10.disabledBorderColor
        L4f:
            r2 = r0
            r14 = 0
            if (r11 == 0) goto L7e
            r11 = -1725816497(0xffffffff9922214f, float:-8.38193E-24)
            r13.startReplaceGroup(r11)
            java.lang.String r11 = "554@24267L61"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r11)
            androidx.compose.ui.state.ToggleableState r11 = androidx.compose.ui.state.ToggleableState.Off
            if (r12 != r11) goto L65
            r11 = 100
            goto L67
        L65:
            r11 = 50
        L67:
            r12 = 6
            r0 = 0
            androidx.compose.animation.core.TweenSpec r11 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r14, r0, r12, r0)
            r4 = r11
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r8 = 0
            r9 = 12
            r5 = 0
            r6 = 0
            r7 = r13
            androidx.compose.runtime.State r11 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r2, r4, r5, r6, r7, r8, r9)
            r13.endReplaceGroup()
            goto L94
        L7e:
            r11 = -1725635953(0xffffffff9924e28f, float:-8.5243544E-24)
            r13.startReplaceGroup(r11)
            java.lang.String r11 = "556@24358L28"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r11)
            androidx.compose.ui.graphics.Color r11 = androidx.compose.ui.graphics.Color.m3830boximpl(r2)
            androidx.compose.runtime.State r11 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r11, r13, r14)
            r13.endReplaceGroup()
        L94:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9d:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r11
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> boxColor$material3_release(boolean r11, androidx.compose.ui.state.ToggleableState r12, androidx.compose.runtime.Composer r13, int r14) {
            r10 = this;
            java.lang.String r0 = "C(boxColor):Checkbox.kt#uh7d8r"
            r1 = 360729865(0x15804d09, float:5.182033E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CheckboxColors.boxColor (Checkbox.kt:501)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            r14 = 3
            r0 = 2
            r1 = 1
            if (r11 == 0) goto L33
            int[] r2 = androidx.compose.material3.CheckboxColors.WhenMappings.$EnumSwitchMapping$0
            int r3 = r12.ordinal()
            r2 = r2[r3]
            if (r2 == r1) goto L30
            if (r2 == r0) goto L30
            if (r2 != r14) goto L2a
            long r0 = r10.uncheckedBoxColor
            goto L4f
        L2a:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L30:
            long r0 = r10.checkedBoxColor
            goto L4f
        L33:
            int[] r2 = androidx.compose.material3.CheckboxColors.WhenMappings.$EnumSwitchMapping$0
            int r3 = r12.ordinal()
            r2 = r2[r3]
            if (r2 == r1) goto L4d
            if (r2 == r0) goto L4a
            if (r2 != r14) goto L44
            long r0 = r10.disabledUncheckedBoxColor
            goto L4f
        L44:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L4a:
            long r0 = r10.disabledIndeterminateBoxColor
            goto L4f
        L4d:
            long r0 = r10.disabledCheckedBoxColor
        L4f:
            r2 = r0
            r14 = 0
            if (r11 == 0) goto L7e
            r11 = -392211906(0xffffffffe89f523e, float:-6.018987E24)
            r13.startReplaceGroup(r11)
            java.lang.String r11 = "521@22941L61"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r11)
            androidx.compose.ui.state.ToggleableState r11 = androidx.compose.ui.state.ToggleableState.Off
            if (r12 != r11) goto L65
            r11 = 100
            goto L67
        L65:
            r11 = 50
        L67:
            r12 = 6
            r0 = 0
            androidx.compose.animation.core.TweenSpec r11 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r14, r0, r12, r0)
            r4 = r11
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r8 = 0
            r9 = 12
            r5 = 0
            r6 = 0
            r7 = r13
            androidx.compose.runtime.State r11 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r2, r4, r5, r6, r7, r8, r9)
            r13.endReplaceGroup()
            goto L94
        L7e:
            r11 = -392031362(0xffffffffe8a2137e, float:-6.1230635E24)
            r13.startReplaceGroup(r11)
            java.lang.String r11 = "523@23032L28"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r11)
            androidx.compose.ui.graphics.Color r11 = androidx.compose.ui.graphics.Color.m3830boximpl(r2)
            androidx.compose.runtime.State r11 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r11, r13, r14)
            r13.endReplaceGroup()
        L94:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L9d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9d:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r11
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> checkmarkColor$material3_release(androidx.compose.ui.state.ToggleableState r11, androidx.compose.runtime.Composer r12, int r13) {
            r10 = this;
            java.lang.String r0 = "C(checkmarkColor)490@21677L61:Checkbox.kt#uh7d8r"
            r1 = -507585681(0xffffffffe1bedb6f, float:-4.4008665E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.CheckboxColors.checkmarkColor (Checkbox.kt:481)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r0, r2)
        L14:
            androidx.compose.ui.state.ToggleableState r13 = androidx.compose.ui.state.ToggleableState.Off
            if (r11 != r13) goto L1b
            long r0 = r10.uncheckedCheckmarkColor
            goto L1d
        L1b:
            long r0 = r10.checkedCheckmarkColor
        L1d:
            r2 = r0
            androidx.compose.ui.state.ToggleableState r13 = androidx.compose.ui.state.ToggleableState.Off
            if (r11 != r13) goto L25
            r11 = 100
            goto L27
        L25:
            r11 = 50
        L27:
            r13 = 0
            r0 = 6
            r1 = 0
            androidx.compose.animation.core.TweenSpec r11 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r13, r1, r0, r1)
            r4 = r11
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r8 = 0
            r9 = 12
            r5 = 0
            r6 = 0
            r7 = r12
            androidx.compose.runtime.State r11 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r2, r4, r5, r6, r7, r8, r9)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L44
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L44:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r11
    }

    /* renamed from: copy-2qZNXz8  reason: not valid java name */
    public final androidx.compose.material3.CheckboxColors m1515copy2qZNXz8(long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54) {
            r31 = this;
            r0 = r31
            r1 = 16
            int r3 = (r32 > r1 ? 1 : (r32 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r32
            goto Le
        Lb:
            long r3 = r0.checkedCheckmarkColor
            r6 = r3
        Le:
            int r3 = (r34 > r1 ? 1 : (r34 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r34
            goto L18
        L15:
            long r3 = r0.uncheckedCheckmarkColor
            r8 = r3
        L18:
            int r3 = (r36 > r1 ? 1 : (r36 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r36
            goto L22
        L1f:
            long r3 = r0.checkedBoxColor
            r10 = r3
        L22:
            int r3 = (r38 > r1 ? 1 : (r38 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r38
            goto L2c
        L29:
            long r3 = r0.uncheckedBoxColor
            r12 = r3
        L2c:
            int r3 = (r40 > r1 ? 1 : (r40 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r40
            goto L36
        L33:
            long r3 = r0.disabledCheckedBoxColor
            r14 = r3
        L36:
            int r3 = (r42 > r1 ? 1 : (r42 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r42
            goto L41
        L3d:
            long r3 = r0.disabledUncheckedBoxColor
            r16 = r3
        L41:
            int r3 = (r44 > r1 ? 1 : (r44 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r44
            goto L4c
        L48:
            long r3 = r0.disabledIndeterminateBoxColor
            r18 = r3
        L4c:
            int r3 = (r46 > r1 ? 1 : (r46 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r46
            goto L57
        L53:
            long r3 = r0.checkedBorderColor
            r20 = r3
        L57:
            int r3 = (r48 > r1 ? 1 : (r48 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r48
            goto L62
        L5e:
            long r3 = r0.uncheckedBorderColor
            r22 = r3
        L62:
            int r3 = (r50 > r1 ? 1 : (r50 == r1 ? 0 : -1))
            if (r3 == 0) goto L69
            r24 = r50
            goto L6d
        L69:
            long r3 = r0.disabledBorderColor
            r24 = r3
        L6d:
            int r3 = (r52 > r1 ? 1 : (r52 == r1 ? 0 : -1))
            if (r3 == 0) goto L74
            r26 = r52
            goto L78
        L74:
            long r3 = r0.disabledUncheckedBorderColor
            r26 = r3
        L78:
            int r1 = (r54 > r1 ? 1 : (r54 == r1 ? 0 : -1))
            if (r1 == 0) goto L7f
            r28 = r54
            goto L83
        L7f:
            long r1 = r0.disabledIndeterminateBorderColor
            r28 = r1
        L83:
            androidx.compose.material3.CheckboxColors r1 = new androidx.compose.material3.CheckboxColors
            r5 = r1
            r30 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30)
            return r1
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L94
            boolean r2 = r7 instanceof androidx.compose.material3.CheckboxColors
            if (r2 != 0) goto Ld
            goto L94
        Ld:
            long r2 = r6.checkedCheckmarkColor
            androidx.compose.material3.CheckboxColors r7 = (androidx.compose.material3.CheckboxColors) r7
            long r4 = r7.checkedCheckmarkColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1a
            return r1
        L1a:
            long r2 = r6.uncheckedCheckmarkColor
            long r4 = r7.uncheckedCheckmarkColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L25
            return r1
        L25:
            long r2 = r6.checkedBoxColor
            long r4 = r7.checkedBoxColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L30
            return r1
        L30:
            long r2 = r6.uncheckedBoxColor
            long r4 = r7.uncheckedBoxColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3b
            return r1
        L3b:
            long r2 = r6.disabledCheckedBoxColor
            long r4 = r7.disabledCheckedBoxColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L46
            return r1
        L46:
            long r2 = r6.disabledUncheckedBoxColor
            long r4 = r7.disabledUncheckedBoxColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L51
            return r1
        L51:
            long r2 = r6.disabledIndeterminateBoxColor
            long r4 = r7.disabledIndeterminateBoxColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            long r2 = r6.checkedBorderColor
            long r4 = r7.checkedBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L67
            return r1
        L67:
            long r2 = r6.uncheckedBorderColor
            long r4 = r7.uncheckedBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L72
            return r1
        L72:
            long r2 = r6.disabledBorderColor
            long r4 = r7.disabledBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L7d
            return r1
        L7d:
            long r2 = r6.disabledUncheckedBorderColor
            long r4 = r7.disabledUncheckedBorderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L88
            return r1
        L88:
            long r2 = r6.disabledIndeterminateBorderColor
            long r4 = r7.disabledIndeterminateBorderColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L93
            return r1
        L93:
            return r0
        L94:
            return r1
    }

    /* renamed from: getCheckedBorderColor-0d7_KjU  reason: not valid java name */
    public final long m1516getCheckedBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedBorderColor
            return r0
    }

    /* renamed from: getCheckedBoxColor-0d7_KjU  reason: not valid java name */
    public final long m1517getCheckedBoxColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedBoxColor
            return r0
    }

    /* renamed from: getCheckedCheckmarkColor-0d7_KjU  reason: not valid java name */
    public final long m1518getCheckedCheckmarkColor0d7_KjU() {
            r2 = this;
            long r0 = r2.checkedCheckmarkColor
            return r0
    }

    /* renamed from: getDisabledBorderColor-0d7_KjU  reason: not valid java name */
    public final long m1519getDisabledBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledBorderColor
            return r0
    }

    /* renamed from: getDisabledCheckedBoxColor-0d7_KjU  reason: not valid java name */
    public final long m1520getDisabledCheckedBoxColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledCheckedBoxColor
            return r0
    }

    /* renamed from: getDisabledIndeterminateBorderColor-0d7_KjU  reason: not valid java name */
    public final long m1521getDisabledIndeterminateBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledIndeterminateBorderColor
            return r0
    }

    /* renamed from: getDisabledIndeterminateBoxColor-0d7_KjU  reason: not valid java name */
    public final long m1522getDisabledIndeterminateBoxColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledIndeterminateBoxColor
            return r0
    }

    /* renamed from: getDisabledUncheckedBorderColor-0d7_KjU  reason: not valid java name */
    public final long m1523getDisabledUncheckedBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledUncheckedBorderColor
            return r0
    }

    /* renamed from: getDisabledUncheckedBoxColor-0d7_KjU  reason: not valid java name */
    public final long m1524getDisabledUncheckedBoxColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledUncheckedBoxColor
            return r0
    }

    /* renamed from: getUncheckedBorderColor-0d7_KjU  reason: not valid java name */
    public final long m1525getUncheckedBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.uncheckedBorderColor
            return r0
    }

    /* renamed from: getUncheckedBoxColor-0d7_KjU  reason: not valid java name */
    public final long m1526getUncheckedBoxColor0d7_KjU() {
            r2 = this;
            long r0 = r2.uncheckedBoxColor
            return r0
    }

    /* renamed from: getUncheckedCheckmarkColor-0d7_KjU  reason: not valid java name */
    public final long m1527getUncheckedCheckmarkColor0d7_KjU() {
            r2 = this;
            long r0 = r2.uncheckedCheckmarkColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.checkedCheckmarkColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.uncheckedCheckmarkColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.checkedBoxColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.uncheckedBoxColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledCheckedBoxColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledUncheckedBoxColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledIndeterminateBoxColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.checkedBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.uncheckedBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledUncheckedBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledIndeterminateBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }
}
