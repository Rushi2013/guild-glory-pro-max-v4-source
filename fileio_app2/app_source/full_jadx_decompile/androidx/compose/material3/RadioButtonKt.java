package androidx.compose.material3;
/* compiled from: RadioButton.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aO\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006\u0015"}, d2 = {"RadioAnimationDuration", "", "RadioButtonDotSize", "Landroidx/compose/ui/unit/Dp;", "F", "RadioButtonPadding", "RadioStrokeWidth", "RadioButton", "", "selected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "colors", "Landroidx/compose/material3/RadioButtonColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/RadioButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RadioButtonKt {
    private static final int RadioAnimationDuration = 100;
    private static final float RadioButtonDotSize = 0.0f;
    private static final float RadioButtonPadding = 0.0f;
    private static final float RadioStrokeWidth = 0.0f;

    static {
            r0 = 2
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.RadioButtonKt.RadioButtonPadding = r1
            r1 = 12
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.RadioButtonKt.RadioButtonDotSize = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.RadioButtonKt.RadioStrokeWidth = r0
            return
    }

    public static final void RadioButton(boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.ui.Modifier r24, boolean r25, androidx.compose.material3.RadioButtonColors r26, androidx.compose.foundation.interaction.MutableInteractionSource r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r7 = r22
            r8 = r23
            r9 = r29
            r0 = 408580840(0x185a72e8, float:2.8233852E-24)
            r1 = r28
            androidx.compose.runtime.Composer r6 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(RadioButton)P(5,4,3,1)80@3770L8,84@3868L176,88@4073L29,119@5097L415,106@4679L833:RadioButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r30 & 1
            r5 = 2
            if (r1 == 0) goto L1c
            r1 = r9 | 6
            goto L2c
        L1c:
            r1 = r9 & 6
            if (r1 != 0) goto L2b
            boolean r1 = r6.changed(r7)
            if (r1 == 0) goto L28
            r1 = 4
            goto L29
        L28:
            r1 = r5
        L29:
            r1 = r1 | r9
            goto L2c
        L2b:
            r1 = r9
        L2c:
            r2 = r30 & 2
            if (r2 == 0) goto L33
            r1 = r1 | 48
            goto L43
        L33:
            r2 = r9 & 48
            if (r2 != 0) goto L43
            boolean r2 = r6.changedInstance(r8)
            if (r2 == 0) goto L40
            r2 = 32
            goto L42
        L40:
            r2 = 16
        L42:
            r1 = r1 | r2
        L43:
            r2 = r30 & 4
            if (r2 == 0) goto L4a
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5d
        L4a:
            r3 = r9 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L5d
            r3 = r24
            boolean r4 = r6.changed(r3)
            if (r4 == 0) goto L59
            r4 = 256(0x100, float:3.59E-43)
            goto L5b
        L59:
            r4 = 128(0x80, float:1.8E-43)
        L5b:
            r1 = r1 | r4
            goto L5f
        L5d:
            r3 = r24
        L5f:
            r4 = r30 & 8
            if (r4 == 0) goto L66
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L79
        L66:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L79
            r10 = r25
            boolean r11 = r6.changed(r10)
            if (r11 == 0) goto L75
            r11 = 2048(0x800, float:2.87E-42)
            goto L77
        L75:
            r11 = 1024(0x400, float:1.435E-42)
        L77:
            r1 = r1 | r11
            goto L7b
        L79:
            r10 = r25
        L7b:
            r11 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L94
            r11 = r30 & 16
            if (r11 != 0) goto L8e
            r11 = r26
            boolean r12 = r6.changed(r11)
            if (r12 == 0) goto L90
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L92
        L8e:
            r11 = r26
        L90:
            r12 = 8192(0x2000, float:1.148E-41)
        L92:
            r1 = r1 | r12
            goto L96
        L94:
            r11 = r26
        L96:
            r12 = r30 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto L9e
            r1 = r1 | r13
            goto Lb0
        L9e:
            r13 = r13 & r9
            if (r13 != 0) goto Lb0
            r13 = r27
            boolean r14 = r6.changed(r13)
            if (r14 == 0) goto Lac
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lae
        Lac:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lae:
            r1 = r1 | r14
            goto Lb2
        Lb0:
            r13 = r27
        Lb2:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r1
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r14 != r15) goto Lcb
            boolean r14 = r6.getSkipping()
            if (r14 != 0) goto Lc2
            goto Lcb
        Lc2:
            r6.skipToGroupEnd()
            r12 = r6
            r4 = r10
            r5 = r11
            r6 = r13
            goto L22f
        Lcb:
            r6.startDefaults()
            r14 = r9 & 1
            r15 = -57345(0xffffffffffff1fff, float:NaN)
            r13 = 6
            if (r14 == 0) goto Leb
            boolean r14 = r6.getDefaultsInvalid()
            if (r14 == 0) goto Ldd
            goto Leb
        Ldd:
            r6.skipToGroupEnd()
            r2 = r30 & 16
            if (r2 == 0) goto Le5
            r1 = r1 & r15
        Le5:
            r17 = r27
            r4 = r3
        Le8:
            r3 = r10
            r2 = r11
            goto L10f
        Leb:
            if (r2 == 0) goto Lf2
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lf3
        Lf2:
            r2 = r3
        Lf3:
            if (r4 == 0) goto Lf7
            r3 = 1
            r10 = r3
        Lf7:
            r3 = r30 & 16
            if (r3 == 0) goto L103
            androidx.compose.material3.RadioButtonDefaults r3 = androidx.compose.material3.RadioButtonDefaults.INSTANCE
            androidx.compose.material3.RadioButtonColors r3 = r3.colors(r6, r13)
            r1 = r1 & r15
            r11 = r3
        L103:
            if (r12 == 0) goto L10b
            r4 = r2
            r3 = r10
            r2 = r11
            r17 = 0
            goto L10f
        L10b:
            r17 = r27
            r4 = r2
            goto Le8
        L10f:
            r6.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L11e
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.RadioButton (RadioButton.kt:82)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r10, r11)
        L11e:
            r0 = 0
            if (r7 == 0) goto L12a
            float r10 = androidx.compose.material3.RadioButtonKt.RadioButtonDotSize
            float r11 = (float) r5
            float r10 = r10 / r11
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            goto L12f
        L12a:
            float r10 = (float) r0
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
        L12f:
            r11 = 100
            r14 = 0
            androidx.compose.animation.core.TweenSpec r11 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r0, r14, r13, r14)
            androidx.compose.animation.core.AnimationSpec r11 = (androidx.compose.animation.core.AnimationSpec) r11
            r15 = 48
            r16 = 12
            r12 = 0
            r18 = 0
            r19 = r13
            r13 = r18
            r14 = r6
            androidx.compose.runtime.State r15 = androidx.compose.animation.core.AnimateAsStateKt.m128animateDpAsStateAjpBEmI(r10, r11, r12, r13, r14, r15, r16)
            int r10 = r1 >> 9
            r10 = r10 & 14
            int r11 = r1 << 3
            r11 = r11 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            int r1 = r1 >> 6
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r10
            androidx.compose.runtime.State r1 = r2.radioColor$material3_release(r3, r7, r6, r1)
            r10 = 1327106656(0x4f1a0a60, float:2.5843712E9)
            r6.startReplaceGroup(r10)
            java.lang.String r10 = "98@4448L164"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r10)
            if (r8 == 0) goto L1ab
            androidx.compose.ui.Modifier$Companion r18 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.semantics.Role$Companion r10 = androidx.compose.ui.semantics.Role.Companion
            int r19 = r10.m5598getRadioButtono7Vup1c()
            androidx.compose.material3.tokens.RadioButtonTokens r10 = androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE
            float r10 = r10.m3150getStateLayerSizeD9Ej5fM()
            float r11 = (float) r5
            float r10 = r10 / r11
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            r16 = 54
            r20 = 4
            r10 = 0
            r12 = 0
            r14 = r6
            r21 = r15
            r15 = r16
            r16 = r20
            androidx.compose.foundation.Indication r10 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r10, r11, r12, r14, r15, r16)
            r11 = r18
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            androidx.compose.ui.semantics.Role r12 = androidx.compose.ui.semantics.Role.m5587boximpl(r19)
            r13 = r0
            r0 = r11
            r11 = r1
            r1 = r22
            r14 = r2
            r2 = r17
            r15 = r3
            r3 = r10
            r10 = r4
            r4 = r15
            r7 = r5
            r5 = r12
            r12 = r6
            r6 = r23
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.selection.SelectableKt.m932selectableO2vRcR0(r0, r1, r2, r3, r4, r5, r6)
            goto L1b8
        L1ab:
            r13 = r0
            r11 = r1
            r14 = r2
            r10 = r4
            r7 = r5
            r12 = r6
            r21 = r15
            r15 = r3
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        L1b8:
            r12.endReplaceGroup()
            if (r8 == 0) goto L1c6
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r1 = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(r1)
            goto L1ca
        L1c6:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        L1ca:
            androidx.compose.ui.Modifier r1 = r10.then(r1)
            androidx.compose.ui.Modifier r0 = r1.then(r0)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            r2 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(r0, r1, r13, r7, r2)
            float r1 = androidx.compose.material3.RadioButtonKt.RadioButtonPadding
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r0, r1)
            androidx.compose.material3.tokens.RadioButtonTokens r1 = androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE
            float r1 = r1.m3149getIconSizeD9Ej5fM()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m718requiredSize3ABfNKs(r0, r1)
            r1 = 1327137161(0x4f1a8189, float:2.5921805E9)
            java.lang.String r2 = "CC(remember):RadioButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r2)
            boolean r1 = r12.changed(r11)
            r2 = r21
            boolean r3 = r12.changed(r2)
            r1 = r1 | r3
            java.lang.Object r3 = r12.rememberedValue()
            if (r1 != 0) goto L20e
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L219
        L20e:
            androidx.compose.material3.RadioButtonKt$RadioButton$1$1 r1 = new androidx.compose.material3.RadioButtonKt$RadioButton$1$1
            r1.<init>(r11, r2)
            r3 = r1
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r12.updateRememberedValue(r3)
        L219:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.foundation.CanvasKt.Canvas(r0, r3, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L22a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22a:
            r3 = r10
            r5 = r14
            r4 = r15
            r6 = r17
        L22f:
            androidx.compose.runtime.ScopeUpdateScope r10 = r12.endRestartGroup()
            if (r10 == 0) goto L248
            androidx.compose.material3.RadioButtonKt$RadioButton$2 r11 = new androidx.compose.material3.RadioButtonKt$RadioButton$2
            r0 = r11
            r1 = r22
            r2 = r23
            r7 = r29
            r8 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L248:
            return
    }

    public static final /* synthetic */ float access$getRadioStrokeWidth$p() {
            float r0 = androidx.compose.material3.RadioButtonKt.RadioStrokeWidth
            return r0
    }
}
