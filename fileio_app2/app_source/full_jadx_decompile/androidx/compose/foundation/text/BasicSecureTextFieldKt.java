package androidx.compose.foundation.text;
/* compiled from: BasicSecureTextField.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÊ\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u001328\b\u0002\u0010\u0014\u001a2\u0012\u0004\u0012\u00020\u0016\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015¢\u0006\u0002\b\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a \u0010(\u001a\u00020\u00052\u0011\u0010)\u001a\r\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\u0002\b*H\u0003¢\u0006\u0002\u0010+\u001a\u001a\u0010,\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\r2\b\u0010-\u001a\u0004\u0018\u00010\rH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"DefaultObfuscationCharacter", "", "LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS", "", "BasicSecureTextField", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "name", "getResult", "Lkotlin/ExtensionFunctionType;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "decorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "textObfuscationMode", "Landroidx/compose/foundation/text/input/TextObfuscationMode;", "textObfuscationCharacter", "BasicSecureTextField-Jb9bMDk", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICLandroidx/compose/runtime/Composer;III)V", "DisableCutCopy", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "then", "next", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BasicSecureTextFieldKt {
    private static final char DefaultObfuscationCharacter = 8226;
    private static final long LAST_TYPED_CHARACTER_REVEAL_DURATION_MILLIS = 1500;

    /* renamed from: $r8$lambda$ShVNXLfYsIg4yN1T-sRtbIu2dBU  reason: not valid java name */
    public static /* synthetic */ int m968$r8$lambda$ShVNXLfYsIg4yN1TsRtbIu2dBU(androidx.compose.runtime.State r0, int r1, int r2) {
            int r0 = BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(r0, r1, r2)
            return r0
    }

    /* renamed from: BasicSecureTextField-Jb9bMDk  reason: not valid java name */
    public static final void m969BasicSecureTextFieldJb9bMDk(androidx.compose.foundation.text.input.TextFieldState r36, androidx.compose.ui.Modifier r37, boolean r38, androidx.compose.foundation.text.input.InputTransformation r39, androidx.compose.ui.text.TextStyle r40, androidx.compose.foundation.text.KeyboardOptions r41, androidx.compose.foundation.text.input.KeyboardActionHandler r42, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r43, androidx.compose.foundation.interaction.MutableInteractionSource r44, androidx.compose.ui.graphics.Brush r45, androidx.compose.foundation.text.input.TextFieldDecorator r46, int r47, char r48, androidx.compose.runtime.Composer r49, int r50, int r51, int r52) {
            r0 = r46
            r14 = r50
            r15 = r51
            r13 = r52
            r1 = 1399310985(0x5367ca89, float:9.955354E11)
            r2 = r49
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r1)
            java.lang.String r3 = "C(BasicSecureTextField)P(9,6,2,3,12,5,7,8,4!2,11:c#foundation.text.input.TextObfuscationMode)131@7694L46,132@7777L60,133@7884L130,133@7842L172,144@8392L129,144@8353L168,150@8557L384,176@9335L825,176@9320L840:BasicSecureTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r13 & 1
            if (r3 == 0) goto L20
            r3 = r14 | 6
            r6 = r3
            r3 = r36
            goto L34
        L20:
            r3 = r14 & 6
            if (r3 != 0) goto L31
            r3 = r36
            boolean r6 = r2.changed(r3)
            if (r6 == 0) goto L2e
            r6 = 4
            goto L2f
        L2e:
            r6 = 2
        L2f:
            r6 = r6 | r14
            goto L34
        L31:
            r3 = r36
            r6 = r14
        L34:
            r7 = r13 & 2
            if (r7 == 0) goto L3b
            r6 = r6 | 48
            goto L4e
        L3b:
            r10 = r14 & 48
            if (r10 != 0) goto L4e
            r10 = r37
            boolean r11 = r2.changed(r10)
            if (r11 == 0) goto L4a
            r11 = 32
            goto L4c
        L4a:
            r11 = 16
        L4c:
            r6 = r6 | r11
            goto L50
        L4e:
            r10 = r37
        L50:
            r11 = r13 & 4
            r16 = 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L59
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L6d
        L59:
            r4 = r14 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L6d
            r4 = r38
            boolean r17 = r2.changed(r4)
            if (r17 == 0) goto L68
            r17 = 256(0x100, float:3.59E-43)
            goto L6a
        L68:
            r17 = r16
        L6a:
            r6 = r6 | r17
            goto L6f
        L6d:
            r4 = r38
        L6f:
            r17 = r13 & 8
            if (r17 == 0) goto L76
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L8a
        L76:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L8a
            r5 = r39
            boolean r19 = r2.changed(r5)
            if (r19 == 0) goto L85
            r19 = 2048(0x800, float:2.87E-42)
            goto L87
        L85:
            r19 = 1024(0x400, float:1.435E-42)
        L87:
            r6 = r6 | r19
            goto L8c
        L8a:
            r5 = r39
        L8c:
            r19 = r13 & 16
            if (r19 == 0) goto L93
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
            goto La7
        L93:
            r8 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto La7
            r8 = r40
            boolean r21 = r2.changed(r8)
            if (r21 == 0) goto La2
            r21 = 16384(0x4000, float:2.2959E-41)
            goto La4
        La2:
            r21 = 8192(0x2000, float:1.148E-41)
        La4:
            r6 = r6 | r21
            goto La9
        La7:
            r8 = r40
        La9:
            r21 = r13 & 32
            r22 = 196608(0x30000, float:2.75506E-40)
            if (r21 == 0) goto Lb4
            r6 = r6 | r22
            r12 = r41
            goto Lc7
        Lb4:
            r22 = r14 & r22
            r12 = r41
            if (r22 != 0) goto Lc7
            boolean r23 = r2.changed(r12)
            if (r23 == 0) goto Lc3
            r23 = 131072(0x20000, float:1.83671E-40)
            goto Lc5
        Lc3:
            r23 = 65536(0x10000, float:9.1835E-41)
        Lc5:
            r6 = r6 | r23
        Lc7:
            r23 = r13 & 64
            r24 = 1572864(0x180000, float:2.204052E-39)
            if (r23 == 0) goto Ld2
            r6 = r6 | r24
            r9 = r42
            goto Le5
        Ld2:
            r24 = r14 & r24
            r9 = r42
            if (r24 != 0) goto Le5
            boolean r25 = r2.changed(r9)
            if (r25 == 0) goto Le1
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto Le3
        Le1:
            r25 = 524288(0x80000, float:7.34684E-40)
        Le3:
            r6 = r6 | r25
        Le5:
            r1 = r13 & 128(0x80, float:1.8E-43)
            r26 = 12582912(0xc00000, float:1.7632415E-38)
            if (r1 == 0) goto Lf0
            r6 = r6 | r26
            r3 = r43
            goto L103
        Lf0:
            r26 = r14 & r26
            r3 = r43
            if (r26 != 0) goto L103
            boolean r26 = r2.changedInstance(r3)
            if (r26 == 0) goto Lff
            r26 = 8388608(0x800000, float:1.1754944E-38)
            goto L101
        Lff:
            r26 = 4194304(0x400000, float:5.877472E-39)
        L101:
            r6 = r6 | r26
        L103:
            r3 = r13 & 256(0x100, float:3.59E-43)
            r26 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto L10e
            r6 = r6 | r26
            r4 = r44
            goto L121
        L10e:
            r26 = r14 & r26
            r4 = r44
            if (r26 != 0) goto L121
            boolean r26 = r2.changed(r4)
            if (r26 == 0) goto L11d
            r26 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11f
        L11d:
            r26 = 33554432(0x2000000, float:9.403955E-38)
        L11f:
            r6 = r6 | r26
        L121:
            r4 = r13 & 512(0x200, float:7.17E-43)
            r26 = 805306368(0x30000000, float:4.656613E-10)
            if (r4 == 0) goto L12c
            r6 = r6 | r26
            r5 = r45
            goto L13f
        L12c:
            r26 = r14 & r26
            r5 = r45
            if (r26 != 0) goto L13f
            boolean r26 = r2.changed(r5)
            if (r26 == 0) goto L13b
            r26 = 536870912(0x20000000, float:1.0842022E-19)
            goto L13d
        L13b:
            r26 = 268435456(0x10000000, float:2.524355E-29)
        L13d:
            r6 = r6 | r26
        L13f:
            r5 = r13 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L146
            r18 = r15 | 6
            goto L163
        L146:
            r26 = r15 & 6
            if (r26 != 0) goto L161
            r26 = r15 & 8
            if (r26 != 0) goto L153
            boolean r26 = r2.changed(r0)
            goto L157
        L153:
            boolean r26 = r2.changedInstance(r0)
        L157:
            if (r26 == 0) goto L15c
            r18 = 4
            goto L15e
        L15c:
            r18 = 2
        L15e:
            r18 = r15 | r18
            goto L163
        L161:
            r18 = r15
        L163:
            r0 = r13 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L16a
            r18 = r18 | 48
            goto L17d
        L16a:
            r26 = r15 & 48
            r8 = r47
            if (r26 != 0) goto L17d
            boolean r26 = r2.changed(r8)
            if (r26 == 0) goto L179
            r20 = 32
            goto L17b
        L179:
            r20 = 16
        L17b:
            r18 = r18 | r20
        L17d:
            r8 = r18
            r9 = r13 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L186
            r8 = r8 | 384(0x180, float:5.38E-43)
            goto L197
        L186:
            r10 = r15 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L197
            r10 = r48
            boolean r18 = r2.changed(r10)
            if (r18 == 0) goto L194
            r16 = 256(0x100, float:3.59E-43)
        L194:
            r8 = r8 | r16
            goto L199
        L197:
            r10 = r48
        L199:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r10 = r6 & r16
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r10 != r12) goto L1cd
            r10 = r8 & 147(0x93, float:2.06E-43)
            r12 = 146(0x92, float:2.05E-43)
            if (r10 != r12) goto L1cd
            boolean r10 = r2.getSkipping()
            if (r10 != 0) goto L1b0
            goto L1cd
        L1b0:
            r2.skipToGroupEnd()
            r7 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r34 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r46
            r12 = r47
            r13 = r48
            goto L395
        L1cd:
            if (r7 == 0) goto L1d4
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            goto L1d6
        L1d4:
            r7 = r37
        L1d6:
            if (r11 == 0) goto L1da
            r11 = 1
            goto L1dc
        L1da:
            r11 = r38
        L1dc:
            r12 = 0
            if (r17 == 0) goto L1e2
            r31 = r12
            goto L1e4
        L1e2:
            r31 = r39
        L1e4:
            if (r19 == 0) goto L1ef
            androidx.compose.ui.text.TextStyle$Companion r16 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r16 = r16.getDefault()
            r32 = r16
            goto L1f1
        L1ef:
            r32 = r40
        L1f1:
            if (r21 == 0) goto L1fc
            androidx.compose.foundation.text.KeyboardOptions$Companion r16 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r16 = r16.getSecureTextField$foundation_release()
            r33 = r16
            goto L1fe
        L1fc:
            r33 = r41
        L1fe:
            if (r23 == 0) goto L203
            r34 = r12
            goto L205
        L203:
            r34 = r42
        L205:
            if (r1 == 0) goto L209
            r1 = r12
            goto L20b
        L209:
            r1 = r43
        L20b:
            if (r3 == 0) goto L20f
            r3 = r12
            goto L211
        L20f:
            r3 = r44
        L211:
            if (r4 == 0) goto L223
            androidx.compose.ui.graphics.SolidColor r4 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.ui.graphics.Color$Companion r16 = androidx.compose.ui.graphics.Color.Companion
            r38 = r11
            long r10 = r16.m3866getBlack0d7_KjU()
            r4.<init>(r10, r12)
            androidx.compose.ui.graphics.Brush r4 = (androidx.compose.ui.graphics.Brush) r4
            goto L227
        L223:
            r38 = r11
            r4 = r45
        L227:
            if (r5 == 0) goto L22b
            r5 = r12
            goto L22d
        L22b:
            r5 = r46
        L22d:
            if (r0 == 0) goto L236
            androidx.compose.foundation.text.input.TextObfuscationMode$Companion r0 = androidx.compose.foundation.text.input.TextObfuscationMode.Companion
            int r0 = r0.m1130getRevealLastTypedvTwcZD0()
            goto L238
        L236:
            r0 = r47
        L238:
            if (r9 == 0) goto L23d
            r9 = 8226(0x2022, float:1.1527E-41)
            goto L23f
        L23d:
            r9 = r48
        L23f:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L24d
            java.lang.String r10 = "androidx.compose.foundation.text.BasicSecureTextField (BasicSecureTextField.kt:130)"
            r11 = 1399310985(0x5367ca89, float:9.955354E11)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r6, r8, r10)
        L24d:
            java.lang.Character r6 = java.lang.Character.valueOf(r9)
            int r10 = r8 >> 6
            r10 = r10 & 14
            androidx.compose.runtime.State r6 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r6, r2, r10)
            r10 = 120982059(0x7360a2b, float:1.3695146E-34)
            java.lang.String r11 = "CC(remember):BasicSecureTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r10, r11)
            java.lang.Object r10 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r16.getEmpty()
            if (r10 != r12) goto L275
            androidx.compose.foundation.text.SecureTextFieldController r10 = new androidx.compose.foundation.text.SecureTextFieldController
            r10.<init>(r6)
            r2.updateRememberedValue(r10)
        L275:
            androidx.compose.foundation.text.SecureTextFieldController r10 = (androidx.compose.foundation.text.SecureTextFieldController) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r12 = 120985553(0x73617d1, float:1.3699157E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r11)
            boolean r12 = r2.changedInstance(r10)
            r39 = r9
            java.lang.Object r9 = r2.rememberedValue()
            if (r12 != 0) goto L294
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r9 != r12) goto L29f
        L294:
            androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$1$1 r9 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$1$1
            r12 = 0
            r9.<init>(r10, r12)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r2.updateRememberedValue(r9)
        L29f:
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r12 = 0
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r10, r9, r2, r12)
            androidx.compose.foundation.text.input.TextObfuscationMode$Companion r9 = androidx.compose.foundation.text.input.TextObfuscationMode.Companion
            int r9 = r9.m1130getRevealLastTypedvTwcZD0()
            boolean r9 = androidx.compose.foundation.text.input.TextObfuscationMode.m1125equalsimpl0(r0, r9)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r9)
            r13 = 121001808(0x7365750, float:1.3717817E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r11)
            boolean r13 = r2.changed(r9)
            boolean r16 = r2.changedInstance(r10)
            r13 = r13 | r16
            java.lang.Object r14 = r2.rememberedValue()
            if (r13 != 0) goto L2d8
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto L2d5
            goto L2d8
        L2d5:
            r13 = r14
            r14 = 0
            goto L2e3
        L2d8:
            androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1 r13 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1
            r14 = 0
            r13.<init>(r9, r10, r14)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r2.updateRememberedValue(r13)
        L2e3:
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r14 = 0
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r12, r13, r2, r14)
            r12 = 121007343(0x7366cef, float:1.3724171E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r11)
            r8 = r8 & 112(0x70, float:1.57E-43)
            r11 = 32
            if (r8 != r11) goto L2f9
            r14 = 1
        L2f9:
            java.lang.Object r8 = r2.rememberedValue()
            if (r14 != 0) goto L307
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r8 != r11) goto L32f
        L307:
            androidx.compose.foundation.text.input.TextObfuscationMode$Companion r8 = androidx.compose.foundation.text.input.TextObfuscationMode.Companion
            int r8 = r8.m1130getRevealLastTypedvTwcZD0()
            boolean r8 = androidx.compose.foundation.text.input.TextObfuscationMode.m1125equalsimpl0(r0, r8)
            if (r8 == 0) goto L318
            androidx.compose.foundation.text.input.internal.CodepointTransformation r12 = r10.getCodepointTransformation()
            goto L32b
        L318:
            androidx.compose.foundation.text.input.TextObfuscationMode$Companion r8 = androidx.compose.foundation.text.input.TextObfuscationMode.Companion
            int r8 = r8.m1129getHiddenvTwcZD0()
            boolean r8 = androidx.compose.foundation.text.input.TextObfuscationMode.m1125equalsimpl0(r0, r8)
            if (r8 == 0) goto L32a
            androidx.compose.foundation.text.BasicSecureTextFieldKt$$ExternalSyntheticLambda0 r12 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$$ExternalSyntheticLambda0
            r12.<init>(r6)
            goto L32b
        L32a:
            r12 = 0
        L32b:
            r2.updateRememberedValue(r12)
            r8 = r12
        L32f:
            r29 = r8
            androidx.compose.foundation.text.input.internal.CodepointTransformation r29 = (androidx.compose.foundation.text.input.internal.CodepointTransformation) r29
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1 r6 = androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$secureTextFieldModifier$1.INSTANCE
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r8 = 1
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r7, r8, r6)
            if (r9 == 0) goto L346
            androidx.compose.ui.Modifier r8 = r10.getFocusChangeModifier()
            goto L34a
        L346:
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L34a:
            androidx.compose.ui.Modifier r18 = r6.then(r8)
            androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3 r6 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$3
            r16 = r6
            r17 = r36
            r19 = r38
            r20 = r9
            r21 = r31
            r22 = r10
            r23 = r32
            r24 = r33
            r25 = r34
            r26 = r1
            r27 = r3
            r28 = r4
            r30 = r5
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r8 = 54
            r9 = 2023988909(0x78a39ead, float:2.6548835E34)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r10, r6, r2, r8)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r8 = 6
            DisableCutCopy(r6, r2, r8)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L386
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L386:
            r13 = r39
            r12 = r0
            r8 = r1
            r9 = r3
            r10 = r4
            r11 = r5
            r4 = r31
            r5 = r32
            r6 = r33
            r3 = r38
        L395:
            androidx.compose.runtime.ScopeUpdateScope r14 = r2.endRestartGroup()
            if (r14 == 0) goto L3b8
            androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4 r17 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$4
            r0 = r17
            r1 = r36
            r2 = r7
            r7 = r34
            r35 = r14
            r14 = r50
            r15 = r51
            r16 = r52
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r17
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r35
            r1.updateScope(r0)
        L3b8:
            return
    }

    private static final int BasicSecureTextField_Jb9bMDk$lambda$4$lambda$3(androidx.compose.runtime.State r0, int r1, int r2) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            return r0
    }

    private static final void DisableCutCopy(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5, androidx.compose.runtime.Composer r6, int r7) {
            r0 = -1085555050(0xffffffffbf4bbe96, float:-0.79587686)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            java.lang.String r1 = "C(DisableCutCopy)311@13911L7,312@13949L680,331@14706L361,331@14634L433:BasicSecureTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r7 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r6.changedInstance(r5)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r7
            goto L1d
        L1c:
            r1 = r7
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r2 = r6.getSkipping()
            if (r2 != 0) goto L28
            goto L2c
        L28:
            r6.skipToGroupEnd()
            goto L9f
        L2c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L38
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.DisableCutCopy (BasicSecureTextField.kt:310)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L38:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalTextToolbar()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r2)
            java.lang.Object r0 = r6.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.ui.platform.TextToolbar r0 = (androidx.compose.ui.platform.TextToolbar) r0
            r1 = -1202776994(0xffffffffb84f145e, float:-4.9371614E-5)
            java.lang.String r2 = "CC(remember):BasicSecureTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r2)
            boolean r1 = r6.changed(r0)
            java.lang.Object r2 = r6.rememberedValue()
            if (r1 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L71
        L69:
            androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1 r2 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1
            r2.<init>(r0)
            r6.updateRememberedValue(r2)
        L71:
            androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1 r2 = (androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalTextToolbar()
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r2)
            androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$1 r1 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$1
            r1.<init>(r5)
            r2 = 54
            r3 = -1448819882(0xffffffffa9a4c356, float:-7.3169484E-14)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r4, r1, r6, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r1, r6, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9f:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto Laf
            androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$2 r0 = new androidx.compose.foundation.text.BasicSecureTextFieldKt$DisableCutCopy$2
            r0.<init>(r5, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateScope(r0)
        Laf:
            return
    }

    public static final /* synthetic */ void access$DisableCutCopy(kotlin.jvm.functions.Function2 r0, androidx.compose.runtime.Composer r1, int r2) {
            DisableCutCopy(r0, r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.InputTransformation access$then(androidx.compose.foundation.text.input.InputTransformation r0, androidx.compose.foundation.text.input.InputTransformation r1) {
            androidx.compose.foundation.text.input.InputTransformation r0 = then(r0, r1)
            return r0
    }

    private static final androidx.compose.foundation.text.input.InputTransformation then(androidx.compose.foundation.text.input.InputTransformation r0, androidx.compose.foundation.text.input.InputTransformation r1) {
            if (r0 != 0) goto L4
            r0 = r1
            goto Lb
        L4:
            if (r1 != 0) goto L7
            goto Lb
        L7:
            androidx.compose.foundation.text.input.InputTransformation r0 = androidx.compose.foundation.text.input.InputTransformationKt.then(r0, r1)
        Lb:
            return r0
    }
}
