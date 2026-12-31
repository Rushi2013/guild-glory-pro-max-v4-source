package androidx.compose.material3;
/* compiled from: Checkbox.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001a-\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\u001b\u001aO\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001a2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0002\u0010 \u001a6\u0010!\u001a\u00020\u000b*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a>\u0010+\u001a\u00020\u000b*\u00020\"2\u0006\u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020'2\u0006\u00100\u001a\u000201H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, d2 = {"BoxInDuration", "", "BoxOutDuration", "CheckAnimationDuration", "CheckboxDefaultPadding", "Landroidx/compose/ui/unit/Dp;", "F", "CheckboxSize", "RadiusSize", "StrokeWidth", "Checkbox", "", "checked", "", "onCheckedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "colors", "Landroidx/compose/material3/CheckboxColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/CheckboxColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "CheckboxImpl", "value", "Landroidx/compose/ui/state/ToggleableState;", "(ZLandroidx/compose/ui/state/ToggleableState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/CheckboxColors;Landroidx/compose/runtime/Composer;I)V", "TriStateCheckbox", "state", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/state/ToggleableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/CheckboxColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "drawBox", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "boxColor", "Landroidx/compose/ui/graphics/Color;", "borderColor", "radius", "", "strokeWidth", "drawBox-1wkBAMs", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFF)V", "drawCheck", "checkColor", "checkFraction", "crossCenterGravitation", "strokeWidthPx", "drawingCache", "Landroidx/compose/material3/CheckDrawingCache;", "drawCheck-3IgeMak", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFFFLandroidx/compose/material3/CheckDrawingCache;)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CheckboxKt {
    private static final int BoxInDuration = 50;
    private static final int BoxOutDuration = 100;
    private static final int CheckAnimationDuration = 100;
    private static final float CheckboxDefaultPadding = 0.0f;
    private static final float CheckboxSize = 0.0f;
    private static final float RadiusSize = 0.0f;
    private static final float StrokeWidth = 0.0f;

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
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Off     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.state.ToggleableState r1 = androidx.compose.ui.state.ToggleableState.Indeterminate     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.material3.CheckboxKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            r0 = 2
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.CheckboxKt.CheckboxDefaultPadding = r1
            r1 = 20
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.CheckboxKt.CheckboxSize = r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.CheckboxKt.StrokeWidth = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.CheckboxKt.RadiusSize = r0
            return
    }

    public static final void Checkbox(boolean r20, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r21, androidx.compose.ui.Modifier r22, boolean r23, androidx.compose.material3.CheckboxColors r24, androidx.compose.foundation.interaction.MutableInteractionSource r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r1 = r20
            r2 = r21
            r7 = r27
            r0 = -1406741137(0xffffffffac26d56f, float:-2.3708498E-12)
            r3 = r26
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(Checkbox)P(!1,5,4,2)96@4296L8,99@4370L356:Checkbox.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r28 & 1
            if (r4 == 0) goto L1b
            r4 = r7 | 6
            goto L2b
        L1b:
            r4 = r7 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r7
            goto L2b
        L2a:
            r4 = r7
        L2b:
            r6 = r28 & 2
            r8 = 32
            if (r6 == 0) goto L34
            r4 = r4 | 48
            goto L43
        L34:
            r6 = r7 & 48
            if (r6 != 0) goto L43
            boolean r6 = r3.changedInstance(r2)
            if (r6 == 0) goto L40
            r6 = r8
            goto L42
        L40:
            r6 = 16
        L42:
            r4 = r4 | r6
        L43:
            r6 = r28 & 4
            if (r6 == 0) goto L4a
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L5d
        L4a:
            r9 = r7 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L5d
            r9 = r22
            boolean r10 = r3.changed(r9)
            if (r10 == 0) goto L59
            r10 = 256(0x100, float:3.59E-43)
            goto L5b
        L59:
            r10 = 128(0x80, float:1.8E-43)
        L5b:
            r4 = r4 | r10
            goto L5f
        L5d:
            r9 = r22
        L5f:
            r10 = r28 & 8
            if (r10 == 0) goto L66
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L79
        L66:
            r11 = r7 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L79
            r11 = r23
            boolean r12 = r3.changed(r11)
            if (r12 == 0) goto L75
            r12 = 2048(0x800, float:2.87E-42)
            goto L77
        L75:
            r12 = 1024(0x400, float:1.435E-42)
        L77:
            r4 = r4 | r12
            goto L7b
        L79:
            r11 = r23
        L7b:
            r12 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L94
            r12 = r28 & 16
            if (r12 != 0) goto L8e
            r12 = r24
            boolean r13 = r3.changed(r12)
            if (r13 == 0) goto L90
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L92
        L8e:
            r12 = r24
        L90:
            r13 = 8192(0x2000, float:1.148E-41)
        L92:
            r4 = r4 | r13
            goto L96
        L94:
            r12 = r24
        L96:
            r13 = r28 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto L9e
            r4 = r4 | r14
            goto Lb0
        L9e:
            r14 = r14 & r7
            if (r14 != 0) goto Lb0
            r14 = r25
            boolean r15 = r3.changed(r14)
            if (r15 == 0) goto Lac
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lae
        Lac:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lae:
            r4 = r4 | r15
            goto Lb2
        Lb0:
            r14 = r25
        Lb2:
            r15 = 74899(0x12493, float:1.04956E-40)
            r15 = r15 & r4
            r5 = 74898(0x12492, float:1.04954E-40)
            if (r15 != r5) goto Lca
            boolean r5 = r3.getSkipping()
            if (r5 != 0) goto Lc2
            goto Lca
        Lc2:
            r3.skipToGroupEnd()
            r4 = r11
            r5 = r12
            r6 = r14
            goto L18f
        Lca:
            r3.startDefaults()
            r5 = r7 & 1
            r15 = 0
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            r17 = 1
            if (r5 == 0) goto Lf1
            boolean r5 = r3.getDefaultsInvalid()
            if (r5 == 0) goto Lde
            goto Lf1
        Lde:
            r3.skipToGroupEnd()
            r5 = r28 & 16
            if (r5 == 0) goto Le7
            r4 = r4 & r16
        Le7:
            r5 = r11
            r6 = r12
            r18 = r14
        Leb:
            r19 = r9
            r9 = r4
            r4 = r19
            goto L111
        Lf1:
            if (r6 == 0) goto Lf8
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r9 = r5
        Lf8:
            if (r10 == 0) goto Lfc
            r11 = r17
        Lfc:
            r5 = r28 & 16
            if (r5 == 0) goto L10a
            androidx.compose.material3.CheckboxDefaults r5 = androidx.compose.material3.CheckboxDefaults.INSTANCE
            r6 = 6
            androidx.compose.material3.CheckboxColors r5 = r5.colors(r3, r6)
            r4 = r4 & r16
            r12 = r5
        L10a:
            if (r13 == 0) goto Le7
            r5 = r11
            r6 = r12
            r18 = r15
            goto Leb
        L111:
            r3.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L120
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.Checkbox (Checkbox.kt:98)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r10, r11)
        L120:
            androidx.compose.ui.state.ToggleableState r0 = androidx.compose.ui.state.ToggleableStateKt.ToggleableState(r20)
            r10 = 1046936362(0x3e66fb2a, float:0.22556749)
            r3.startReplaceGroup(r10)
            java.lang.String r10 = "103@4507L29"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r10)
            if (r2 == 0) goto L16b
            r10 = 1046937763(0x3e6700a3, float:0.22558837)
            java.lang.String r11 = "CC(remember):Checkbox.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r11)
            r10 = r9 & 112(0x70, float:1.57E-43)
            r11 = 0
            if (r10 != r8) goto L141
            r8 = r17
            goto L142
        L141:
            r8 = r11
        L142:
            r10 = r9 & 14
            r12 = 4
            if (r10 != r12) goto L148
            goto L14a
        L148:
            r17 = r11
        L14a:
            r8 = r8 | r17
            java.lang.Object r10 = r3.rememberedValue()
            if (r8 != 0) goto L15a
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r10 != r8) goto L165
        L15a:
            androidx.compose.material3.CheckboxKt$Checkbox$1$1 r8 = new androidx.compose.material3.CheckboxKt$Checkbox$1$1
            r8.<init>(r2, r1)
            r10 = r8
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r3.updateRememberedValue(r10)
        L165:
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            goto L16c
        L16b:
            r10 = r15
        L16c:
            r3.endReplaceGroup()
            r8 = 524160(0x7ff80, float:7.34505E-40)
            r15 = r9 & r8
            r16 = 0
            r8 = r0
            r9 = r10
            r10 = r4
            r11 = r5
            r12 = r6
            r13 = r18
            r14 = r3
            TriStateCheckbox(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L18a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L18a:
            r9 = r4
            r4 = r5
            r5 = r6
            r6 = r18
        L18f:
            androidx.compose.runtime.ScopeUpdateScope r10 = r3.endRestartGroup()
            if (r10 == 0) goto L1a9
            androidx.compose.material3.CheckboxKt$Checkbox$2 r11 = new androidx.compose.material3.CheckboxKt$Checkbox$2
            r0 = r11
            r1 = r20
            r2 = r21
            r3 = r9
            r7 = r27
            r8 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1a9:
            return
    }

    private static final void CheckboxImpl(boolean r35, androidx.compose.ui.state.ToggleableState r36, androidx.compose.ui.Modifier r37, androidx.compose.material3.CheckboxColors r38, androidx.compose.runtime.Composer r39, int r40) {
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r40
            r0 = 2007131616(0x77a265e0, float:6.5876434E33)
            r6 = r39
            androidx.compose.runtime.Composer r14 = r6.startRestartGroup(r0)
            java.lang.String r6 = "C(CheckboxImpl)P(1,3,2)272@12420L23,274@12491L499,291@13057L514,306@13593L32,307@13654L21,308@13702L24,309@13756L27,310@13866L538,310@13788L616:Checkbox.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r6)
            r6 = r5 & 6
            r15 = 2
            if (r6 != 0) goto L28
            boolean r6 = r14.changed(r1)
            if (r6 == 0) goto L25
            r6 = 4
            goto L26
        L25:
            r6 = r15
        L26:
            r6 = r6 | r5
            goto L29
        L28:
            r6 = r5
        L29:
            r7 = r5 & 48
            if (r7 != 0) goto L39
            boolean r7 = r14.changed(r2)
            if (r7 == 0) goto L36
            r7 = 32
            goto L38
        L36:
            r7 = 16
        L38:
            r6 = r6 | r7
        L39:
            r7 = r5 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L49
            boolean r7 = r14.changed(r3)
            if (r7 == 0) goto L46
            r7 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r7 = 128(0x80, float:1.8E-43)
        L48:
            r6 = r6 | r7
        L49:
            r7 = r5 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L59
            boolean r7 = r14.changed(r4)
            if (r7 == 0) goto L56
            r7 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r7 = 1024(0x400, float:1.435E-42)
        L58:
            r6 = r6 | r7
        L59:
            r13 = r6
            r6 = r13 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r6 != r7) goto L6d
            boolean r6 = r14.getSkipping()
            if (r6 != 0) goto L67
            goto L6d
        L67:
            r14.skipToGroupEnd()
            r10 = r3
            goto L2d6
        L6d:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r12 = -1
            if (r6 == 0) goto L79
            java.lang.String r6 = "androidx.compose.material3.CheckboxImpl (Checkbox.kt:271)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r12, r6)
        L79:
            int r0 = r13 >> 3
            r11 = r0 & 14
            r10 = 0
            androidx.compose.animation.core.Transition r16 = androidx.compose.animation.core.TransitionKt.updateTransition(r2, r10, r14, r11, r15)
            androidx.compose.material3.CheckboxKt$CheckboxImpl$checkDrawFraction$1 r6 = androidx.compose.material3.CheckboxKt$CheckboxImpl$checkDrawFraction$1.INSTANCE
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r9 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r8 = "CC(animateFloat)P(2)1966@80444L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r8)
            kotlin.jvm.internal.FloatCompanionObject r7 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r17 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r7)
            r7 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            r39 = r13
            java.lang.String r13 = "CC(animateValue)P(3,2)1883@77007L32,1884@77062L31,1885@77118L23,1887@77154L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r13)
            java.lang.Object r18 = r16.getCurrentState()
            androidx.compose.ui.state.ToggleableState r18 = (androidx.compose.ui.state.ToggleableState) r18
            r7 = 1800065638(0x6b4ad266, float:2.451966E26)
            r14.startReplaceGroup(r7)
            r20 = r13
            java.lang.String r13 = "C:Checkbox.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r13)
            boolean r21 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r9 = "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:283)"
            r15 = 0
            if (r21 == 0) goto Lbd
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r15, r12, r9)
        Lbd:
            int[] r21 = androidx.compose.material3.CheckboxKt.WhenMappings.$EnumSwitchMapping$0
            int r18 = r18.ordinal()
            r10 = r21[r18]
            r12 = 1
            r15 = 3
            r23 = 0
            r24 = 1065353216(0x3f800000, float:1.0)
            if (r10 == r12) goto Ldc
            r12 = 2
            if (r10 == r12) goto Ld9
            if (r10 != r15) goto Ld3
            goto Ldc
        Ld3:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        Ld9:
            r10 = r23
            goto Lde
        Ldc:
            r10 = r24
        Lde:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto Le7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le7:
            r14.endReplaceGroup()
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            java.lang.Object r12 = r16.getTargetState()
            androidx.compose.ui.state.ToggleableState r12 = (androidx.compose.ui.state.ToggleableState) r12
            r14.startReplaceGroup(r7)
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r13)
            boolean r26 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r5 = -1
            if (r26 == 0) goto L105
            r15 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r15, r5, r9)
        L105:
            int[] r7 = androidx.compose.material3.CheckboxKt.WhenMappings.$EnumSwitchMapping$0
            int r9 = r12.ordinal()
            r7 = r7[r9]
            r12 = 1
            if (r7 == r12) goto L120
            r9 = 2
            if (r7 == r9) goto L11d
            r9 = 3
            if (r7 != r9) goto L117
            goto L120
        L117:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L11d:
            r7 = r23
            goto L122
        L120:
            r7 = r24
        L122:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L12b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L12b:
            r14.endReplaceGroup()
            java.lang.Float r9 = java.lang.Float.valueOf(r7)
            androidx.compose.animation.core.Transition$Segment r7 = r16.getSegment()
            r15 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r15)
            java.lang.Object r5 = r6.invoke(r7, r14, r5)
            androidx.compose.animation.core.FiniteAnimationSpec r5 = (androidx.compose.animation.core.FiniteAnimationSpec) r5
            java.lang.String r15 = "FloatAnimation"
            r25 = 0
            r6 = r16
            r7 = r10
            r10 = r8
            r8 = r9
            r9 = r5
            r5 = r10
            r10 = r17
            r17 = r11
            r11 = r15
            r15 = -1
            r12 = r14
            r19 = r39
            r3 = r13
            r15 = r20
            r13 = r25
            androidx.compose.runtime.State r13 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.material3.CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1 r6 = androidx.compose.material3.CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$1.INSTANCE
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r7 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r5)
            kotlin.jvm.internal.FloatCompanionObject r5 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r10 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r5)
            r5 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r5, r15)
            java.lang.Object r5 = r16.getCurrentState()
            androidx.compose.ui.state.ToggleableState r5 = (androidx.compose.ui.state.ToggleableState) r5
            r7 = -1426969489(0xffffffffaaf22c6f, float:-4.3018668E-13)
            r14.startReplaceGroup(r7)
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r3)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r9 = "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:300)"
            if (r8 == 0) goto L196
            r8 = 0
            r11 = -1
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r8, r11, r9)
        L196:
            int[] r8 = androidx.compose.material3.CheckboxKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r8[r5]
            r8 = 1
            if (r5 == r8) goto L1b0
            r8 = 2
            if (r5 == r8) goto L1b0
            r8 = 3
            if (r5 != r8) goto L1aa
            r5 = r24
            goto L1b2
        L1aa:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1b0:
            r5 = r23
        L1b2:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L1bb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1bb:
            r14.endReplaceGroup()
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Object r8 = r16.getTargetState()
            androidx.compose.ui.state.ToggleableState r8 = (androidx.compose.ui.state.ToggleableState) r8
            r14.startReplaceGroup(r7)
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1d9
            r3 = 0
            r11 = -1
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r3, r11, r9)
        L1d9:
            int[] r3 = androidx.compose.material3.CheckboxKt.WhenMappings.$EnumSwitchMapping$0
            int r7 = r8.ordinal()
            r3 = r3[r7]
            r7 = 1
            if (r3 == r7) goto L1f3
            r7 = 2
            if (r3 == r7) goto L1f3
            r7 = 3
            if (r3 != r7) goto L1ed
            r23 = r24
            goto L1f3
        L1ed:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1f3:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1fc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1fc:
            r14.endReplaceGroup()
            java.lang.Float r8 = java.lang.Float.valueOf(r23)
            androidx.compose.animation.core.Transition$Segment r3 = r16.getSegment()
            r7 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            java.lang.Object r3 = r6.invoke(r3, r14, r9)
            r9 = r3
            androidx.compose.animation.core.FiniteAnimationSpec r9 = (androidx.compose.animation.core.FiniteAnimationSpec) r9
            java.lang.String r11 = "FloatAnimation"
            r6 = r16
            r7 = r5
            r12 = r14
            r3 = r13
            r13 = r25
            androidx.compose.runtime.State r5 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r6, r7, r8, r9, r10, r11, r12, r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r6 = 974828454(0x3a1ab3a6, float:5.9014035E-4)
            java.lang.String r7 = "CC(remember):Checkbox.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r7)
            java.lang.Object r6 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r6 != r8) goto L24e
            androidx.compose.material3.CheckDrawingCache r6 = new androidx.compose.material3.CheckDrawingCache
            r26 = 7
            r27 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r22 = r6
            r22.<init>(r23, r24, r25, r26, r27)
            r14.updateRememberedValue(r6)
        L24e:
            r34 = r6
            androidx.compose.material3.CheckDrawingCache r34 = (androidx.compose.material3.CheckDrawingCache) r34
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            int r6 = r19 >> 6
            r6 = r6 & 112(0x70, float:1.57E-43)
            r6 = r17 | r6
            androidx.compose.runtime.State r6 = r4.checkmarkColor$material3_release(r2, r14, r6)
            r8 = r19 & 126(0x7e, float:1.77E-43)
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r8
            androidx.compose.runtime.State r8 = r4.boxColor$material3_release(r1, r2, r14, r0)
            androidx.compose.runtime.State r0 = r4.borderColor$material3_release(r1, r2, r14, r0)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getCenter()
            r10 = r37
            r11 = 0
            r12 = 0
            r13 = 2
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(r10, r9, r12, r13, r11)
            float r11 = androidx.compose.material3.CheckboxKt.CheckboxSize
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.m718requiredSize3ABfNKs(r9, r11)
            r11 = 974837696(0x3a1ad7c0, float:5.906783E-4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r11, r7)
            boolean r7 = r14.changed(r8)
            boolean r11 = r14.changed(r0)
            r7 = r7 | r11
            boolean r11 = r14.changed(r6)
            r7 = r7 | r11
            boolean r11 = r14.changed(r3)
            r7 = r7 | r11
            boolean r11 = r14.changed(r5)
            r7 = r7 | r11
            java.lang.Object r11 = r14.rememberedValue()
            if (r7 != 0) goto L2ad
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r11 != r7) goto L2c4
        L2ad:
            androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1 r7 = new androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1
            r28 = r7
            r29 = r8
            r30 = r0
            r31 = r6
            r32 = r3
            r33 = r5
            r28.<init>(r29, r30, r31, r32, r33, r34)
            r11 = r7
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r14.updateRememberedValue(r11)
        L2c4:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r0 = 0
            androidx.compose.foundation.CanvasKt.Canvas(r9, r11, r14, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2d6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2d6:
            androidx.compose.runtime.ScopeUpdateScope r6 = r14.endRestartGroup()
            if (r6 == 0) goto L2f1
            androidx.compose.material3.CheckboxKt$CheckboxImpl$2 r7 = new androidx.compose.material3.CheckboxKt$CheckboxImpl$2
            r0 = r7
            r1 = r35
            r2 = r36
            r3 = r37
            r4 = r38
            r5 = r40
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r6.updateScope(r7)
        L2f1:
            return
    }

    public static final void TriStateCheckbox(androidx.compose.ui.state.ToggleableState r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, androidx.compose.ui.Modifier r21, boolean r22, androidx.compose.material3.CheckboxColors r23, androidx.compose.foundation.interaction.MutableInteractionSource r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r7 = r20
            r8 = r26
            r0 = -1608358065(0xffffffffa022674f, float:-1.3756116E-19)
            r1 = r25
            androidx.compose.runtime.Composer r6 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(TriStateCheckbox)P(5,4,3,1)149@6731L8,169@7373L460:Checkbox.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r27 & 1
            r2 = 2
            if (r1 == 0) goto L1c
            r1 = r8 | 6
            r5 = r19
            goto L2e
        L1c:
            r1 = r8 & 6
            r5 = r19
            if (r1 != 0) goto L2d
            boolean r1 = r6.changed(r5)
            if (r1 == 0) goto L2a
            r1 = 4
            goto L2b
        L2a:
            r1 = r2
        L2b:
            r1 = r1 | r8
            goto L2e
        L2d:
            r1 = r8
        L2e:
            r3 = r27 & 2
            if (r3 == 0) goto L35
            r1 = r1 | 48
            goto L45
        L35:
            r3 = r8 & 48
            if (r3 != 0) goto L45
            boolean r3 = r6.changedInstance(r7)
            if (r3 == 0) goto L42
            r3 = 32
            goto L44
        L42:
            r3 = 16
        L44:
            r1 = r1 | r3
        L45:
            r3 = r27 & 4
            if (r3 == 0) goto L4c
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5f
        L4c:
            r4 = r8 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L5f
            r4 = r21
            boolean r9 = r6.changed(r4)
            if (r9 == 0) goto L5b
            r9 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r9 = 128(0x80, float:1.8E-43)
        L5d:
            r1 = r1 | r9
            goto L61
        L5f:
            r4 = r21
        L61:
            r9 = r27 & 8
            if (r9 == 0) goto L68
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L68:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7b
            r10 = r22
            boolean r11 = r6.changed(r10)
            if (r11 == 0) goto L77
            r11 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r11 = 1024(0x400, float:1.435E-42)
        L79:
            r1 = r1 | r11
            goto L7d
        L7b:
            r10 = r22
        L7d:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L96
            r11 = r27 & 16
            if (r11 != 0) goto L90
            r11 = r23
            boolean r12 = r6.changed(r11)
            if (r12 == 0) goto L92
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L90:
            r11 = r23
        L92:
            r12 = 8192(0x2000, float:1.148E-41)
        L94:
            r1 = r1 | r12
            goto L98
        L96:
            r11 = r23
        L98:
            r12 = r27 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La0
            r1 = r1 | r13
            goto Lb2
        La0:
            r13 = r13 & r8
            if (r13 != 0) goto Lb2
            r13 = r24
            boolean r14 = r6.changed(r13)
            if (r14 == 0) goto Lae
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r1 = r1 | r14
            goto Lb4
        Lb2:
            r13 = r24
        Lb4:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r1
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r14 != r15) goto Lce
            boolean r14 = r6.getSkipping()
            if (r14 != 0) goto Lc4
            goto Lce
        Lc4:
            r6.skipToGroupEnd()
            r3 = r4
            r4 = r10
            r5 = r11
            r10 = r6
            r6 = r13
            goto L1be
        Lce:
            r6.startDefaults()
            r14 = r8 & 1
            r15 = -57345(0xffffffffffff1fff, float:NaN)
            if (r14 == 0) goto Lef
            boolean r14 = r6.getDefaultsInvalid()
            if (r14 == 0) goto Ldf
            goto Lef
        Ldf:
            r6.skipToGroupEnd()
            r3 = r27 & 16
            if (r3 == 0) goto Le7
            r1 = r1 & r15
        Le7:
            r3 = r1
            r16 = r10
            r17 = r11
            r18 = r13
            goto L11b
        Lef:
            if (r3 == 0) goto Lf6
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            goto Lf7
        Lf6:
            r3 = r4
        Lf7:
            if (r9 == 0) goto Lfb
            r4 = 1
            r10 = r4
        Lfb:
            r4 = r27 & 16
            if (r4 == 0) goto L108
            androidx.compose.material3.CheckboxDefaults r4 = androidx.compose.material3.CheckboxDefaults.INSTANCE
            r9 = 6
            androidx.compose.material3.CheckboxColors r4 = r4.colors(r6, r9)
            r1 = r1 & r15
            r11 = r4
        L108:
            if (r12 == 0) goto L113
            r4 = 0
            r18 = r4
            r16 = r10
            r17 = r11
            r4 = r3
            goto L11a
        L113:
            r4 = r3
            r16 = r10
            r17 = r11
            r18 = r13
        L11a:
            r3 = r1
        L11b:
            r6.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L12a
            r1 = -1
            java.lang.String r9 = "androidx.compose.material3.TriStateCheckbox (Checkbox.kt:151)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r1, r9)
        L12a:
            r0 = -97239746(0xfffffffffa343d3e, float:-2.339639E35)
            r6.startReplaceGroup(r0)
            java.lang.String r0 = "161@7145L161"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r0)
            if (r7 == 0) goto L16e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.semantics.Role$Companion r1 = androidx.compose.ui.semantics.Role.Companion
            int r1 = r1.m5595getCheckboxo7Vup1c()
            androidx.compose.material3.tokens.CheckboxTokens r9 = androidx.compose.material3.tokens.CheckboxTokens.INSTANCE
            float r9 = r9.m2709getStateLayerSizeD9Ej5fM()
            float r2 = (float) r2
            float r9 = r9 / r2
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            r14 = 54
            r15 = 4
            r9 = 0
            r11 = 0
            r13 = r6
            androidx.compose.foundation.Indication r9 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r9, r10, r11, r13, r14, r15)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.semantics.Role r10 = androidx.compose.ui.semantics.Role.m5587boximpl(r1)
            r1 = r19
            r2 = r18
            r11 = r3
            r3 = r9
            r9 = r4
            r4 = r16
            r5 = r10
            r10 = r6
            r6 = r20
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.selection.ToggleableKt.m941triStateToggleableO2vRcR0(r0, r1, r2, r3, r4, r5, r6)
            goto L175
        L16e:
            r11 = r3
            r9 = r4
            r10 = r6
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        L175:
            r10.endReplaceGroup()
            if (r7 == 0) goto L183
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r1 = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(r1)
            goto L187
        L183:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        L187:
            androidx.compose.ui.Modifier r1 = r9.then(r1)
            androidx.compose.ui.Modifier r0 = r1.then(r0)
            float r1 = androidx.compose.material3.CheckboxKt.CheckboxDefaultPadding
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r0, r1)
            int r0 = r11 >> 9
            r0 = r0 & 14
            int r1 = r11 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            int r1 = r11 >> 3
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r0 | r1
            r1 = r16
            r2 = r19
            r4 = r17
            r5 = r10
            CheckboxImpl(r1, r2, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1b7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b7:
            r3 = r9
            r4 = r16
            r5 = r17
            r6 = r18
        L1be:
            androidx.compose.runtime.ScopeUpdateScope r9 = r10.endRestartGroup()
            if (r9 == 0) goto L1d7
            androidx.compose.material3.CheckboxKt$TriStateCheckbox$1 r10 = new androidx.compose.material3.CheckboxKt$TriStateCheckbox$1
            r0 = r10
            r1 = r19
            r2 = r20
            r7 = r26
            r8 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L1d7:
            return
    }

    public static final /* synthetic */ void access$CheckboxImpl(boolean r0, androidx.compose.ui.state.ToggleableState r1, androidx.compose.ui.Modifier r2, androidx.compose.material3.CheckboxColors r3, androidx.compose.runtime.Composer r4, int r5) {
            CheckboxImpl(r0, r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: access$drawBox-1wkBAMs  reason: not valid java name */
    public static final /* synthetic */ void m1529access$drawBox1wkBAMs(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, long r3, float r5, float r6) {
            m1531drawBox1wkBAMs(r0, r1, r3, r5, r6)
            return
    }

    /* renamed from: access$drawCheck-3IgeMak  reason: not valid java name */
    public static final /* synthetic */ void m1530access$drawCheck3IgeMak(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, float r3, float r4, float r5, androidx.compose.material3.CheckDrawingCache r6) {
            m1532drawCheck3IgeMak(r0, r1, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ float access$getRadiusSize$p() {
            float r0 = androidx.compose.material3.CheckboxKt.RadiusSize
            return r0
    }

    public static final /* synthetic */ float access$getStrokeWidth$p() {
            float r0 = androidx.compose.material3.CheckboxKt.StrokeWidth
            return r0
    }

    /* renamed from: drawBox-1wkBAMs  reason: not valid java name */
    private static final void m1531drawBox1wkBAMs(androidx.compose.ui.graphics.drawscope.DrawScope r42, long r43, long r45, float r47, float r48) {
            r0 = r47
            r9 = r48
            r1 = 1073741824(0x40000000, float:2.0)
            float r10 = r9 / r1
            androidx.compose.ui.graphics.drawscope.Stroke r11 = new androidx.compose.ui.graphics.drawscope.Stroke
            r7 = 30
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r11
            r2 = r48
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            long r1 = r42.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r43, r45)
            r3 = 0
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L4a
            long r17 = androidx.compose.ui.geometry.SizeKt.Size(r1, r1)
            long r19 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r0, r4, r5, r3)
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            r21 = r0
            androidx.compose.ui.graphics.drawscope.DrawStyle r21 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r21
            r25 = 226(0xe2, float:3.17E-43)
            r26 = 0
            r15 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r12 = r42
            r13 = r43
            androidx.compose.ui.graphics.drawscope.DrawScope.m4392drawRoundRectuAw5IA$default(r12, r13, r15, r17, r19, r21, r22, r23, r24, r25, r26)
            goto L9a
        L4a:
            long r30 = androidx.compose.ui.geometry.OffsetKt.Offset(r9, r9)
            float r2 = (float) r5
            float r2 = r2 * r9
            float r2 = r1 - r2
            long r32 = androidx.compose.ui.geometry.SizeKt.Size(r2, r2)
            float r2 = r0 - r9
            float r2 = java.lang.Math.max(r4, r2)
            long r34 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r2, r4, r5, r3)
            androidx.compose.ui.graphics.drawscope.Fill r2 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            r36 = r2
            androidx.compose.ui.graphics.drawscope.DrawStyle r36 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r36
            r40 = 224(0xe0, float:3.14E-43)
            r41 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r27 = r42
            r28 = r43
            androidx.compose.ui.graphics.drawscope.DrawScope.m4392drawRoundRectuAw5IA$default(r27, r28, r30, r32, r34, r36, r37, r38, r39, r40, r41)
            long r15 = androidx.compose.ui.geometry.OffsetKt.Offset(r10, r10)
            float r1 = r1 - r9
            long r17 = androidx.compose.ui.geometry.SizeKt.Size(r1, r1)
            float r0 = r0 - r10
            long r19 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r0, r4, r5, r3)
            r21 = r11
            androidx.compose.ui.graphics.drawscope.DrawStyle r21 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r21
            r25 = 224(0xe0, float:3.14E-43)
            r26 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r12 = r42
            r13 = r45
            androidx.compose.ui.graphics.drawscope.DrawScope.m4392drawRoundRectuAw5IA$default(r12, r13, r15, r17, r19, r21, r22, r23, r24, r25, r26)
        L9a:
            return
    }

    /* renamed from: drawCheck-3IgeMak  reason: not valid java name */
    private static final void m1532drawCheck3IgeMak(androidx.compose.ui.graphics.drawscope.DrawScope r20, long r21, float r23, float r24, float r25, androidx.compose.material3.CheckDrawingCache r26) {
            r0 = r24
            androidx.compose.ui.graphics.drawscope.Stroke r9 = new androidx.compose.ui.graphics.drawscope.Stroke
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r4 = r1.m4195getSquareKaPHkGw()
            r7 = 26
            r8 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            long r1 = r20.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            r2 = 1053609165(0x3ecccccd, float:0.4)
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r0)
            r4 = 1060320051(0x3f333333, float:0.7)
            float r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r4, r3, r0)
            float r5 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r3, r0)
            r6 = 1050253722(0x3e99999a, float:0.3)
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r6, r3, r0)
            androidx.compose.ui.graphics.Path r3 = r26.getCheckPath()
            r3.reset()
            androidx.compose.ui.graphics.Path r3 = r26.getCheckPath()
            r6 = 1045220557(0x3e4ccccd, float:0.2)
            float r6 = r6 * r1
            float r5 = r5 * r1
            r3.moveTo(r6, r5)
            androidx.compose.ui.graphics.Path r3 = r26.getCheckPath()
            float r2 = r2 * r1
            float r4 = r4 * r1
            r3.lineTo(r2, r4)
            androidx.compose.ui.graphics.Path r2 = r26.getCheckPath()
            r3 = 1061997773(0x3f4ccccd, float:0.8)
            float r3 = r3 * r1
            float r1 = r1 * r0
            r2.lineTo(r3, r1)
            androidx.compose.ui.graphics.PathMeasure r0 = r26.getPathMeasure()
            androidx.compose.ui.graphics.Path r1 = r26.getCheckPath()
            r2 = 0
            r0.setPath(r1, r2)
            androidx.compose.ui.graphics.Path r0 = r26.getPathToDraw()
            r0.reset()
            androidx.compose.ui.graphics.PathMeasure r0 = r26.getPathMeasure()
            androidx.compose.ui.graphics.PathMeasure r1 = r26.getPathMeasure()
            float r1 = r1.getLength()
            float r1 = r1 * r23
            androidx.compose.ui.graphics.Path r2 = r26.getPathToDraw()
            r3 = 1
            r4 = 0
            r0.getSegment(r4, r1, r2, r3)
            androidx.compose.ui.graphics.Path r11 = r26.getPathToDraw()
            r15 = r9
            androidx.compose.ui.graphics.drawscope.DrawStyle r15 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r15
            r18 = 52
            r19 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r10 = r20
            r12 = r21
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r10, r11, r12, r14, r15, r16, r17, r18, r19)
            return
    }
}
