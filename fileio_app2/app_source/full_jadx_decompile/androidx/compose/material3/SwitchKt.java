package androidx.compose.material3;
/* compiled from: Switch.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001al\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0018¢\u0006\u0002\b\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0002\u0010\u001f\u001aR\u0010 \u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0006\u0010\u001d\u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0003¢\u0006\u0002\u0010$\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0010\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0016\u0010\t\u001a\u00020\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\n\u0010\u000b\"\u0010\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u0016\u0010\r\u001a\u00020\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000e\u0010\u000b¨\u0006%"}, d2 = {"AnimationSpec", "Landroidx/compose/animation/core/TweenSpec;", "", "SnapSpec", "Landroidx/compose/animation/core/SnapSpec;", "SwitchHeight", "Landroidx/compose/ui/unit/Dp;", "F", "SwitchWidth", "ThumbDiameter", "getThumbDiameter", "()F", "ThumbPadding", "UncheckedThumbDiameter", "getUncheckedThumbDiameter", "Switch", "", "checked", "", "onCheckedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "thumbContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "enabled", "colors", "Landroidx/compose/material3/SwitchColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/SwitchColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "SwitchImpl", "Landroidx/compose/foundation/interaction/InteractionSource;", "thumbShape", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/material3/SwitchColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SwitchKt {
    private static final androidx.compose.animation.core.TweenSpec<java.lang.Float> AnimationSpec = null;
    private static final androidx.compose.animation.core.SnapSpec<java.lang.Float> SnapSpec = null;
    private static final float SwitchHeight = 0.0f;
    private static final float SwitchWidth = 0.0f;
    private static final float ThumbDiameter = 0.0f;
    private static final float ThumbPadding = 0.0f;
    private static final float UncheckedThumbDiameter = 0.0f;

    static {
            androidx.compose.material3.tokens.SwitchTokens r0 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r0 = r0.m3201getSelectedHandleWidthD9Ej5fM()
            androidx.compose.material3.SwitchKt.ThumbDiameter = r0
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r1 = r1.m3208getUnselectedHandleWidthD9Ej5fM()
            androidx.compose.material3.SwitchKt.UncheckedThumbDiameter = r1
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r1 = r1.m3206getTrackWidthD9Ej5fM()
            androidx.compose.material3.SwitchKt.SwitchWidth = r1
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r1 = r1.m3204getTrackHeightD9Ej5fM()
            androidx.compose.material3.SwitchKt.SwitchHeight = r1
            float r1 = r1 - r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SwitchKt.ThumbPadding = r0
            androidx.compose.animation.core.SnapSpec r0 = new androidx.compose.animation.core.SnapSpec
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            androidx.compose.material3.SwitchKt.SnapSpec = r0
            androidx.compose.animation.core.TweenSpec r0 = new androidx.compose.animation.core.TweenSpec
            r8 = 6
            r9 = 0
            r5 = 100
            r6 = 0
            r7 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            androidx.compose.material3.SwitchKt.AnimationSpec = r0
            return
    }

    public static final void Switch(boolean r22, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r23, androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, boolean r26, androidx.compose.material3.SwitchColors r27, androidx.compose.foundation.interaction.MutableInteractionSource r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
            r7 = r23
            r8 = r30
            r0 = 1580463220(0x5e33f474, float:3.2417792E18)
            r1 = r29
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Switch)P(!1,5,4,6,2)97@4514L8,129@5619L5,119@5244L424:Switch.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r31 & 1
            if (r1 == 0) goto L1b
            r1 = r8 | 6
            r14 = r22
            goto L2d
        L1b:
            r1 = r8 & 6
            r14 = r22
            if (r1 != 0) goto L2c
            boolean r1 = r15.changed(r14)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r8
            goto L2d
        L2c:
            r1 = r8
        L2d:
            r2 = r31 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L44
        L34:
            r2 = r8 & 48
            if (r2 != 0) goto L44
            boolean r2 = r15.changedInstance(r7)
            if (r2 == 0) goto L41
            r2 = 32
            goto L43
        L41:
            r2 = 16
        L43:
            r1 = r1 | r2
        L44:
            r2 = r31 & 4
            if (r2 == 0) goto L4b
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5e
        L4b:
            r3 = r8 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L5e
            r3 = r24
            boolean r4 = r15.changed(r3)
            if (r4 == 0) goto L5a
            r4 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r4 = 128(0x80, float:1.8E-43)
        L5c:
            r1 = r1 | r4
            goto L60
        L5e:
            r3 = r24
        L60:
            r4 = r31 & 8
            if (r4 == 0) goto L67
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7a
        L67:
            r5 = r8 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7a
            r5 = r25
            boolean r6 = r15.changedInstance(r5)
            if (r6 == 0) goto L76
            r6 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r6 = 1024(0x400, float:1.435E-42)
        L78:
            r1 = r1 | r6
            goto L7c
        L7a:
            r5 = r25
        L7c:
            r6 = r31 & 16
            if (r6 == 0) goto L83
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L96
        L83:
            r10 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L96
            r10 = r26
            boolean r11 = r15.changed(r10)
            if (r11 == 0) goto L92
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L92:
            r11 = 8192(0x2000, float:1.148E-41)
        L94:
            r1 = r1 | r11
            goto L98
        L96:
            r10 = r26
        L98:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r8
            if (r11 != 0) goto Lb2
            r11 = r31 & 32
            if (r11 != 0) goto Lac
            r11 = r27
            boolean r12 = r15.changed(r11)
            if (r12 == 0) goto Lae
            r12 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lac:
            r11 = r27
        Lae:
            r12 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r1 = r1 | r12
            goto Lb4
        Lb2:
            r11 = r27
        Lb4:
            r12 = r31 & 64
            r13 = 1572864(0x180000, float:2.204052E-39)
            if (r12 == 0) goto Lbc
            r1 = r1 | r13
            goto Lcf
        Lbc:
            r13 = r13 & r8
            if (r13 != 0) goto Lcf
            r13 = r28
            boolean r16 = r15.changed(r13)
            if (r16 == 0) goto Lca
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcc
        Lca:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcc:
            r1 = r1 | r16
            goto Ld1
        Lcf:
            r13 = r28
        Ld1:
            r16 = 599187(0x92493, float:8.3964E-40)
            r9 = r1 & r16
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r9 != r0) goto Leb
            boolean r0 = r15.getSkipping()
            if (r0 != 0) goto Le2
            goto Leb
        Le2:
            r15.skipToGroupEnd()
            r4 = r5
            r5 = r10
            r6 = r11
            r2 = r15
            goto L20f
        Leb:
            r15.startDefaults()
            r0 = r8 & 1
            r9 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = 6
            if (r0 == 0) goto L111
            boolean r0 = r15.getDefaultsInvalid()
            if (r0 == 0) goto Lfd
            goto L111
        Lfd:
            r15.skipToGroupEnd()
            r0 = r31 & 32
            if (r0 == 0) goto L105
            r1 = r1 & r9
        L105:
            r9 = r1
            r18 = r5
            r19 = r10
            r20 = r11
            r21 = r13
            r13 = r24
            goto L144
        L111:
            if (r2 == 0) goto L118
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L11a
        L118:
            r0 = r24
        L11a:
            if (r4 == 0) goto L11d
            r5 = 0
        L11d:
            if (r6 == 0) goto L121
            r2 = 1
            r10 = r2
        L121:
            r2 = r31 & 32
            if (r2 == 0) goto L12d
            androidx.compose.material3.SwitchDefaults r2 = androidx.compose.material3.SwitchDefaults.INSTANCE
            androidx.compose.material3.SwitchColors r2 = r2.colors(r15, r3)
            r1 = r1 & r9
            r11 = r2
        L12d:
            if (r12 == 0) goto L13a
            r13 = r0
            r9 = r1
            r18 = r5
            r19 = r10
            r20 = r11
            r21 = 0
            goto L144
        L13a:
            r9 = r1
            r18 = r5
            r19 = r10
            r20 = r11
            r21 = r13
            r13 = r0
        L144:
            r15.endDefaults()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L156
            r0 = -1
            java.lang.String r1 = "androidx.compose.material3.Switch (Switch.kt:99)"
            r2 = 1580463220(0x5e33f474, float:3.2417792E18)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r9, r0, r1)
        L156:
            r0 = 783532531(0x2eb3c1f3, float:8.17443E-11)
            r15.startReplaceGroup(r0)
            java.lang.String r0 = "101@4666L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            if (r21 != 0) goto L185
            r0 = 783533182(0x2eb3c47e, float:8.1748816E-11)
            java.lang.String r1 = "CC(remember):Switch.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            java.lang.Object r0 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L17e
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r15.updateRememberedValue(r0)
        L17e:
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = (androidx.compose.foundation.interaction.MutableInteractionSource) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r10 = r0
            goto L187
        L185:
            r10 = r21
        L187:
            r15.endReplaceGroup()
            if (r7 == 0) goto L1ae
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r0 = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(r0)
            androidx.compose.ui.semantics.Role$Companion r1 = androidx.compose.ui.semantics.Role.Companion
            int r1 = r1.m5599getSwitcho7Vup1c()
            r4 = 0
            androidx.compose.ui.semantics.Role r5 = androidx.compose.ui.semantics.Role.m5587boximpl(r1)
            r1 = r22
            r2 = r10
            r12 = r3
            r11 = 0
            r3 = r4
            r4 = r19
            r6 = r23
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.selection.ToggleableKt.m937toggleableO2vRcR0(r0, r1, r2, r3, r4, r5, r6)
            goto L1b4
        L1ae:
            r12 = r3
            r11 = 0
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        L1b4:
            androidx.compose.ui.Modifier r0 = r13.then(r0)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            r2 = 0
            r3 = 2
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(r0, r1, r2, r3, r11)
            float r1 = androidx.compose.material3.SwitchKt.SwitchWidth
            float r2 = androidx.compose.material3.SwitchKt.SwitchHeight
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m720requiredSizeVpY3zN4(r0, r1, r2)
            androidx.compose.material3.tokens.SwitchTokens r1 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r1 = r1.getHandleShape()
            androidx.compose.ui.graphics.Shape r1 = androidx.compose.material3.ShapesKt.getValue(r1, r15, r12)
            r2 = r10
            androidx.compose.foundation.interaction.InteractionSource r2 = (androidx.compose.foundation.interaction.InteractionSource) r2
            int r3 = r9 << 3
            r4 = r3 & 112(0x70, float:1.57E-43)
            int r5 = r9 >> 6
            r6 = r5 & 896(0x380, float:1.256E-42)
            r4 = r4 | r6
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r5
            r17 = r4 | r3
            r9 = r0
            r10 = r22
            r11 = r19
            r12 = r20
            r0 = r13
            r13 = r18
            r14 = r2
            r2 = r15
            r15 = r1
            r16 = r2
            SwitchImpl(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L206
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L206:
            r3 = r0
            r4 = r18
            r5 = r19
            r6 = r20
            r13 = r21
        L20f:
            androidx.compose.runtime.ScopeUpdateScope r10 = r2.endRestartGroup()
            if (r10 == 0) goto L229
            androidx.compose.material3.SwitchKt$Switch$1 r11 = new androidx.compose.material3.SwitchKt$Switch$1
            r0 = r11
            r1 = r22
            r2 = r23
            r7 = r13
            r8 = r30
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L229:
            return
    }

    private static final void SwitchImpl(androidx.compose.ui.Modifier r28, boolean r29, boolean r30, androidx.compose.material3.SwitchColors r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.foundation.interaction.InteractionSource r33, androidx.compose.ui.graphics.Shape r34, androidx.compose.runtime.Composer r35, int r36) {
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r6 = r33
            r7 = r34
            r8 = r36
            r0 = -1594099146(0xffffffffa0fbfa36, float:-4.268663E-19)
            r9 = r35
            androidx.compose.runtime.Composer r15 = r9.startRestartGroup(r0)
            java.lang.String r9 = "C(SwitchImpl)P(4!1,2!1,5)147@6165L5,149@6176L1114:Switch.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r9)
            r9 = r8 & 6
            if (r9 != 0) goto L2d
            boolean r9 = r15.changed(r1)
            if (r9 == 0) goto L2a
            r9 = 4
            goto L2b
        L2a:
            r9 = 2
        L2b:
            r9 = r9 | r8
            goto L2e
        L2d:
            r9 = r8
        L2e:
            r11 = r8 & 48
            if (r11 != 0) goto L3e
            boolean r11 = r15.changed(r2)
            if (r11 == 0) goto L3b
            r11 = 32
            goto L3d
        L3b:
            r11 = 16
        L3d:
            r9 = r9 | r11
        L3e:
            r11 = r8 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L4e
            boolean r11 = r15.changed(r3)
            if (r11 == 0) goto L4b
            r11 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r11 = 128(0x80, float:1.8E-43)
        L4d:
            r9 = r9 | r11
        L4e:
            r11 = r8 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L5e
            boolean r11 = r15.changed(r4)
            if (r11 == 0) goto L5b
            r11 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r11 = 1024(0x400, float:1.435E-42)
        L5d:
            r9 = r9 | r11
        L5e:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L6e
            boolean r11 = r15.changedInstance(r5)
            if (r11 == 0) goto L6b
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L6d
        L6b:
            r11 = 8192(0x2000, float:1.148E-41)
        L6d:
            r9 = r9 | r11
        L6e:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r8
            if (r11 != 0) goto L7f
            boolean r11 = r15.changed(r6)
            if (r11 == 0) goto L7c
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L7e
        L7c:
            r11 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r9 = r9 | r11
        L7f:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r8
            if (r11 != 0) goto L90
            boolean r11 = r15.changed(r7)
            if (r11 == 0) goto L8d
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r11 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r9 = r9 | r11
        L90:
            r14 = r9
            r9 = 599187(0x92493, float:8.3964E-40)
            r9 = r9 & r14
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r9 != r11) goto La7
            boolean r9 = r15.getSkipping()
            if (r9 != 0) goto La1
            goto La7
        La1:
            r15.skipToGroupEnd()
            r0 = r15
            goto L2da
        La7:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lb3
            r9 = -1
            java.lang.String r11 = "androidx.compose.material3.SwitchImpl (Switch.kt:144)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r14, r9, r11)
        Lb3:
            long r11 = r4.m2254trackColorWaAFU9c$material3_release(r3, r2)
            long r9 = r4.m2253thumbColorWaAFU9c$material3_release(r3, r2)
            androidx.compose.material3.tokens.SwitchTokens r0 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r0 = r0.getTrackShape()
            r13 = 6
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.material3.ShapesKt.getValue(r0, r15, r13)
            androidx.compose.material3.tokens.SwitchTokens r13 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r13 = r13.m3205getTrackOutlineWidthD9Ej5fM()
            r16 = r9
            long r8 = r4.m2234borderColorWaAFU9c$material3_release(r3, r2)
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r1, r13, r8, r0)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r8, r11, r0)
            r8 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r13 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r13)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
            r11 = 0
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r11)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r10 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r12, r10)
            int r18 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r11)
            androidx.compose.runtime.CompositionLocalMap r11 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r19 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r19.getConstructor()
            r8 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r20 = r14
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r14)
            androidx.compose.runtime.Applier r8 = r15.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L11c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L11c:
            r15.startReusableNode()
            boolean r8 = r15.getInserting()
            if (r8 == 0) goto L129
            r15.createNode(r12)
            goto L12c
        L129:
            r15.useNode()
        L12c:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r9, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r11, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r11 = r8.getInserting()
            if (r11 != 0) goto L15c
            java.lang.Object r11 = r8.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r18)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r12)
            if (r11 != 0) goto L16a
        L15c:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r18)
            r8.updateRememberedValue(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r18)
            r8.apply(r11, r9)
        L16a:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r0, r9)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r8 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r9 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r9 = (androidx.compose.foundation.layout.BoxScope) r9
            r11 = -249502072(0xfffffffff120e688, float:-7.9674075E29)
            java.lang.String r12 = "C161@6662L183,154@6351L933:Switch.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r11, r12)
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            androidx.compose.ui.Alignment$Companion r12 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r12 = r12.getCenterStart()
            androidx.compose.ui.Modifier r9 = r9.align(r11, r12)
            androidx.compose.material3.ThumbElement r11 = new androidx.compose.material3.ThumbElement
            r11.<init>(r6, r2)
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            androidx.compose.ui.Modifier r11 = r9.then(r11)
            androidx.compose.material3.tokens.SwitchTokens r9 = androidx.compose.material3.tokens.SwitchTokens.INSTANCE
            float r9 = r9.m3203getStateLayerSizeD9Ej5fM()
            r12 = 2
            float r12 = (float) r12
            float r9 = r9 / r12
            float r12 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            r18 = 54
            r21 = 4
            r9 = 0
            r22 = 0
            r0 = r16
            r24 = r10
            r10 = r12
            r25 = r11
            r11 = r22
            r26 = r13
            r13 = r15
            r27 = r14
            r16 = r20
            r14 = r18
            r2 = r15
            r15 = r21
            androidx.compose.foundation.Indication r9 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r9, r10, r11, r13, r14, r15)
            r10 = r25
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.IndicationKt.indication(r10, r6, r9)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r9, r0, r7)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            r9 = r26
            r10 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r9)
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r9)
            r10 = r24
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r10)
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r9)
            androidx.compose.runtime.CompositionLocalMap r10 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = r27
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r12)
            androidx.compose.runtime.Applier r12 = r2.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L217
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L217:
            r2.startReusableNode()
            boolean r12 = r2.getInserting()
            if (r12 == 0) goto L224
            r2.createNode(r11)
            goto L227
        L224:
            r2.useNode()
        L227:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r1, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r10, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r10 = r11.getInserting()
            if (r10 != 0) goto L257
            java.lang.Object r10 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L265
        L257:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r11.updateRememberedValue(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r11.apply(r9, r1)
        L265:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1707453249(0x65c5ab41, float:1.1668316E23)
            java.lang.String r1 = "C:Switch.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r1)
            r0 = 1163457794(0x4558f502, float:3471.313)
            r2.startReplaceGroup(r0)
            java.lang.String r0 = "171@7116L144"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r0)
            r0 = r2
            r2 = r29
            if (r5 == 0) goto L2aa
            long r8 = r4.m2252iconColorWaAFU9c$material3_release(r3, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r8 = androidx.compose.ui.graphics.Color.m3830boximpl(r8)
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r8)
            int r8 = androidx.compose.runtime.ProvidedValue.$stable
            int r9 = r16 >> 9
            r9 = r9 & 112(0x70, float:1.57E-43)
            r8 = r8 | r9
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r1, r5, r0, r8)
        L2aa:
            r0.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r0.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r0.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2da
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2da:
            androidx.compose.runtime.ScopeUpdateScope r9 = r0.endRestartGroup()
            if (r9 == 0) goto L2fb
            androidx.compose.material3.SwitchKt$SwitchImpl$2 r10 = new androidx.compose.material3.SwitchKt$SwitchImpl$2
            r0 = r10
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r6 = r33
            r7 = r34
            r8 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L2fb:
            return
    }

    public static final /* synthetic */ void access$SwitchImpl(androidx.compose.ui.Modifier r0, boolean r1, boolean r2, androidx.compose.material3.SwitchColors r3, kotlin.jvm.functions.Function2 r4, androidx.compose.foundation.interaction.InteractionSource r5, androidx.compose.ui.graphics.Shape r6, androidx.compose.runtime.Composer r7, int r8) {
            SwitchImpl(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.TweenSpec access$getAnimationSpec$p() {
            androidx.compose.animation.core.TweenSpec<java.lang.Float> r0 = androidx.compose.material3.SwitchKt.AnimationSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.SnapSpec access$getSnapSpec$p() {
            androidx.compose.animation.core.SnapSpec<java.lang.Float> r0 = androidx.compose.material3.SwitchKt.SnapSpec
            return r0
    }

    public static final /* synthetic */ float access$getSwitchHeight$p() {
            float r0 = androidx.compose.material3.SwitchKt.SwitchHeight
            return r0
    }

    public static final /* synthetic */ float access$getSwitchWidth$p() {
            float r0 = androidx.compose.material3.SwitchKt.SwitchWidth
            return r0
    }

    public static final /* synthetic */ float access$getThumbPadding$p() {
            float r0 = androidx.compose.material3.SwitchKt.ThumbPadding
            return r0
    }

    public static final float getThumbDiameter() {
            float r0 = androidx.compose.material3.SwitchKt.ThumbDiameter
            return r0
    }

    public static final float getUncheckedThumbDiameter() {
            float r0 = androidx.compose.material3.SwitchKt.UncheckedThumbDiameter
            return r0
    }
}
