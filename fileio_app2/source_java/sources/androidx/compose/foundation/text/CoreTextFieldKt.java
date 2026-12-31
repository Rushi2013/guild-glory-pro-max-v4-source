package androidx.compose.foundation.text;
/* compiled from: CoreTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\u009a\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aî\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u001323\b\u0002\u0010\u001d\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u001e¢\u0006\u0002\b\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u001fH\u0001¢\u0006\u0002\u0010#\u001a0\u0010$\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&2\u0011\u0010'\u001a\r\u0012\u0004\u0012\u00020\u00010\u001e¢\u0006\u0002\b\u001fH\u0003¢\u0006\u0002\u0010(\u001a\u001d\u0010)\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010+\u001a\u0015\u0010,\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\u0010-\u001a\u0010\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u000200H\u0002\u001a \u00101\u001a\u00020\u00012\u0006\u0010/\u001a\u0002002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00102\u001a\u000203H\u0002\u001a0\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u0002062\u0006\u0010/\u001a\u0002002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0002\u001a \u00107\u001a\u00020\u00012\u0006\u0010/\u001a\u0002002\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0013H\u0002\u001a2\u0010;\u001a\u00020\u0001*\u00020<2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\r2\u0006\u00102\u001a\u000203H\u0080@¢\u0006\u0002\u0010@\u001a\u001c\u0010A\u001a\u00020\u0007*\u00020\u00072\u0006\u0010/\u001a\u0002002\u0006\u0010%\u001a\u00020&H\u0002¨\u0006B²\u0006\n\u0010C\u001a\u00020\u0013X\u008a\u0084\u0002"}, d2 = {"CoreTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "onTextLayout", "Landroidx/compose/ui/text/TextLayoutResult;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "softWrap", "", "maxLines", "", "minLines", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "enabled", "readOnly", "decorationBox", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ParameterName;", "name", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;ZIILandroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/text/KeyboardActions;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "CoreTextFieldRootBox", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "content", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SelectionToolbarAndHandles", "show", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;ZLandroidx/compose/runtime/Composer;I)V", "TextFieldCursorHandle", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/runtime/Composer;I)V", "endInputSession", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "notifyFocusedRect", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "startInputSession", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "tapToFocus", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "allowKeyboard", "bringSelectionEndIntoView", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "textDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "textLayoutResult", "(Landroidx/compose/foundation/relocation/BringIntoViewRequester;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previewKeyEventToDeselectOnBack", "foundation_release", "writeable"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CoreTextFieldKt {
    public static final void CoreTextField(androidx.compose.ui.text.input.TextFieldValue r53, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r54, androidx.compose.ui.Modifier r55, androidx.compose.ui.text.TextStyle r56, androidx.compose.ui.text.input.VisualTransformation r57, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r58, androidx.compose.foundation.interaction.MutableInteractionSource r59, androidx.compose.ui.graphics.Brush r60, boolean r61, int r62, int r63, androidx.compose.ui.text.input.ImeOptions r64, androidx.compose.foundation.text.KeyboardActions r65, boolean r66, boolean r67, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r68, androidx.compose.runtime.Composer r69, int r70, int r71, int r72) {
            r15 = r53
            r14 = r70
            r13 = r71
            r12 = r72
            r0 = -958708118(0xffffffffc6db466a, float:-28067.207)
            r1 = r69
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r0 = "C(CoreTextField)P(14,10,8,13,15,9,4!1,12,6,7,3,5,2,11)221@12329L29,222@12399L58,223@12503L72,228@12633L7,229@12694L7,230@12762L7,231@12827L7,232@12872L7,233@12941L7,241@13250L42,238@13157L135,244@13333L269,257@13907L21,258@13945L403,287@14747L26,290@14833L51,296@15136L7,297@15187L7,298@15244L7,303@15385L24,304@15443L37,311@15672L1487,352@17266L42,353@17334L970,353@17313L991,379@18375L28,380@18467L907,408@19636L516,425@20215L1473,462@21825L6646,616@28696L60,616@28670L86,620@28791L458,620@28762L487,647@29739L1132,694@31923L4765,694@31870L4818:CoreTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r0)
            r0 = r12 & 1
            if (r0 == 0) goto L1d
            r0 = r14 | 6
            goto L2d
        L1d:
            r0 = r14 & 6
            if (r0 != 0) goto L2c
            boolean r0 = r11.changed(r15)
            if (r0 == 0) goto L29
            r0 = 4
            goto L2a
        L29:
            r0 = 2
        L2a:
            r0 = r0 | r14
            goto L2d
        L2c:
            r0 = r14
        L2d:
            r3 = r12 & 2
            if (r3 == 0) goto L36
            r0 = r0 | 48
            r10 = r54
            goto L48
        L36:
            r3 = r14 & 48
            r10 = r54
            if (r3 != 0) goto L48
            boolean r3 = r11.changedInstance(r10)
            if (r3 == 0) goto L45
            r3 = 32
            goto L47
        L45:
            r3 = 16
        L47:
            r0 = r0 | r3
        L48:
            r3 = r12 & 4
            if (r3 == 0) goto L4f
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L62
            r8 = r55
            boolean r9 = r11.changed(r8)
            if (r9 == 0) goto L5e
            r9 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r9 = 128(0x80, float:1.8E-43)
        L60:
            r0 = r0 | r9
            goto L64
        L62:
            r8 = r55
        L64:
            r9 = r12 & 8
            r16 = 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L6d
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6d:
            r6 = r14 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L81
            r6 = r56
            boolean r18 = r11.changed(r6)
            if (r18 == 0) goto L7c
            r18 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r18 = r16
        L7e:
            r0 = r0 | r18
            goto L83
        L81:
            r6 = r56
        L83:
            r18 = r12 & 16
            r19 = 8192(0x2000, float:1.148E-41)
            if (r18 == 0) goto L8c
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            goto La0
        L8c:
            r1 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto La0
            r1 = r57
            boolean r22 = r11.changed(r1)
            if (r22 == 0) goto L9b
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L9d
        L9b:
            r22 = r19
        L9d:
            r0 = r0 | r22
            goto La2
        La0:
            r1 = r57
        La2:
            r22 = r12 & 32
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r22 == 0) goto Lad
            r0 = r0 | r23
            r5 = r58
            goto Lc0
        Lad:
            r24 = r14 & r23
            r5 = r58
            if (r24 != 0) goto Lc0
            boolean r25 = r11.changedInstance(r5)
            if (r25 == 0) goto Lbc
            r25 = 131072(0x20000, float:1.83671E-40)
            goto Lbe
        Lbc:
            r25 = 65536(0x10000, float:9.1835E-41)
        Lbe:
            r0 = r0 | r25
        Lc0:
            r25 = r12 & 64
            r26 = 1572864(0x180000, float:2.204052E-39)
            if (r25 == 0) goto Lcb
            r0 = r0 | r26
            r4 = r59
            goto Lde
        Lcb:
            r26 = r14 & r26
            r4 = r59
            if (r26 != 0) goto Lde
            boolean r27 = r11.changed(r4)
            if (r27 == 0) goto Lda
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Ldc
        Lda:
            r27 = 524288(0x80000, float:7.34684E-40)
        Ldc:
            r0 = r0 | r27
        Lde:
            r7 = r12 & 128(0x80, float:1.8E-43)
            r28 = 12582912(0xc00000, float:1.7632415E-38)
            if (r7 == 0) goto Le9
            r0 = r0 | r28
            r2 = r60
            goto Lfc
        Le9:
            r28 = r14 & r28
            r2 = r60
            if (r28 != 0) goto Lfc
            boolean r29 = r11.changed(r2)
            if (r29 == 0) goto Lf8
            r29 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfa
        Lf8:
            r29 = 4194304(0x400000, float:5.877472E-39)
        Lfa:
            r0 = r0 | r29
        Lfc:
            r1 = r12 & 256(0x100, float:3.59E-43)
            r29 = 100663296(0x6000000, float:2.4074124E-35)
            if (r1 == 0) goto L107
            r0 = r0 | r29
            r2 = r61
            goto L11a
        L107:
            r29 = r14 & r29
            r2 = r61
            if (r29 != 0) goto L11a
            boolean r29 = r11.changed(r2)
            if (r29 == 0) goto L116
            r29 = 67108864(0x4000000, float:1.5046328E-36)
            goto L118
        L116:
            r29 = 33554432(0x2000000, float:9.403955E-38)
        L118:
            r0 = r0 | r29
        L11a:
            r2 = r12 & 512(0x200, float:7.17E-43)
            r29 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L125
            r0 = r0 | r29
            r4 = r62
            goto L138
        L125:
            r29 = r14 & r29
            r4 = r62
            if (r29 != 0) goto L138
            boolean r29 = r11.changed(r4)
            if (r29 == 0) goto L134
            r29 = 536870912(0x20000000, float:1.0842022E-19)
            goto L136
        L134:
            r29 = 268435456(0x10000000, float:2.524355E-29)
        L136:
            r0 = r0 | r29
        L138:
            r4 = r12 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L141
            r29 = r13 | 6
            r5 = r63
            goto L157
        L141:
            r29 = r13 & 6
            r5 = r63
            if (r29 != 0) goto L155
            boolean r29 = r11.changed(r5)
            if (r29 == 0) goto L150
            r29 = 4
            goto L152
        L150:
            r29 = 2
        L152:
            r29 = r13 | r29
            goto L157
        L155:
            r29 = r13
        L157:
            r30 = r13 & 48
            if (r30 != 0) goto L171
            r5 = r12 & 2048(0x800, float:2.87E-42)
            if (r5 != 0) goto L16a
            r5 = r64
            boolean r30 = r11.changed(r5)
            if (r30 == 0) goto L16c
            r30 = 32
            goto L16e
        L16a:
            r5 = r64
        L16c:
            r30 = 16
        L16e:
            r29 = r29 | r30
            goto L173
        L171:
            r5 = r64
        L173:
            r5 = r29
            r6 = r12 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L17c
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L190
        L17c:
            r8 = r13 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L190
            r8 = r65
            boolean r29 = r11.changed(r8)
            if (r29 == 0) goto L18b
            r17 = 256(0x100, float:3.59E-43)
            goto L18d
        L18b:
            r17 = 128(0x80, float:1.8E-43)
        L18d:
            r5 = r5 | r17
            goto L192
        L190:
            r8 = r65
        L192:
            r8 = r12 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L199
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L1aa
        L199:
            r10 = r13 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L1aa
            r10 = r66
            boolean r17 = r11.changed(r10)
            if (r17 == 0) goto L1a7
            r16 = 2048(0x800, float:2.87E-42)
        L1a7:
            r5 = r5 | r16
            goto L1ac
        L1aa:
            r10 = r66
        L1ac:
            r10 = r12 & 16384(0x4000, float:2.2959E-41)
            if (r10 == 0) goto L1b3
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto L1c4
        L1b3:
            r15 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L1c4
            r15 = r67
            boolean r16 = r11.changed(r15)
            if (r16 == 0) goto L1c1
            r19 = 16384(0x4000, float:2.2959E-41)
        L1c1:
            r5 = r5 | r19
            goto L1c6
        L1c4:
            r15 = r67
        L1c6:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r12 & r16
            if (r16 == 0) goto L1d2
            r5 = r5 | r23
            r13 = r68
            goto L1e5
        L1d2:
            r17 = r13 & r23
            r13 = r68
            if (r17 != 0) goto L1e5
            boolean r17 = r11.changedInstance(r13)
            if (r17 == 0) goto L1e1
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L1e3
        L1e1:
            r17 = 65536(0x10000, float:9.1835E-41)
        L1e3:
            r5 = r5 | r17
        L1e5:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r0 & r17
            r15 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r15) goto L221
            r13 = 74899(0x12493, float:1.04956E-40)
            r13 = r13 & r5
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r13 != r15) goto L221
            boolean r13 = r11.getSkipping()
            if (r13 != 0) goto L1ff
            goto L221
        L1ff:
            r11.skipToGroupEnd()
            r3 = r55
            r4 = r56
            r5 = r57
            r6 = r58
            r7 = r59
            r8 = r60
            r9 = r61
            r10 = r62
            r12 = r64
            r13 = r65
            r14 = r66
            r15 = r67
            r16 = r68
            r2 = r11
            r11 = r63
            goto Lb6e
        L221:
            r11.startDefaults()
            r13 = r14 & 1
            if (r13 == 0) goto L256
            boolean r13 = r11.getDefaultsInvalid()
            if (r13 == 0) goto L22f
            goto L256
        L22f:
            r11.skipToGroupEnd()
            r1 = r12 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L238
            r5 = r5 & (-113(0xffffffffffffff8f, float:NaN))
        L238:
            r15 = r55
            r22 = r56
            r14 = r57
            r23 = r58
            r13 = r59
            r25 = r60
            r29 = r61
            r10 = r62
            r30 = r63
            r9 = r64
            r31 = r65
            r8 = r66
            r32 = r67
            r33 = r68
            goto L30c
        L256:
            if (r3 == 0) goto L25d
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            goto L25f
        L25d:
            r3 = r55
        L25f:
            if (r9 == 0) goto L268
            androidx.compose.ui.text.TextStyle$Companion r9 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r9 = r9.getDefault()
            goto L26a
        L268:
            r9 = r56
        L26a:
            if (r18 == 0) goto L273
            androidx.compose.ui.text.input.VisualTransformation$Companion r13 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r13 = r13.getNone()
            goto L275
        L273:
            r13 = r57
        L275:
            if (r22 == 0) goto L27c
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$1 r18 = androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$1.INSTANCE
            kotlin.jvm.functions.Function1 r18 = (kotlin.jvm.functions.Function1) r18
            goto L27e
        L27c:
            r18 = r58
        L27e:
            if (r25 == 0) goto L283
            r19 = 0
            goto L285
        L283:
            r19 = r59
        L285:
            if (r7 == 0) goto L298
            androidx.compose.ui.graphics.SolidColor r7 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.ui.graphics.Color$Companion r20 = androidx.compose.ui.graphics.Color.Companion
            r55 = r13
            long r13 = r20.m3876getUnspecified0d7_KjU()
            r15 = 0
            r7.<init>(r13, r15)
            androidx.compose.ui.graphics.Brush r7 = (androidx.compose.ui.graphics.Brush) r7
            goto L29c
        L298:
            r55 = r13
            r7 = r60
        L29c:
            if (r1 == 0) goto L2a0
            r1 = 1
            goto L2a2
        L2a0:
            r1 = r61
        L2a2:
            if (r2 == 0) goto L2a8
            r2 = 2147483647(0x7fffffff, float:NaN)
            goto L2aa
        L2a8:
            r2 = r62
        L2aa:
            if (r4 == 0) goto L2ae
            r4 = 1
            goto L2b0
        L2ae:
            r4 = r63
        L2b0:
            r13 = r12 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L2bd
            androidx.compose.ui.text.input.ImeOptions$Companion r13 = androidx.compose.ui.text.input.ImeOptions.Companion
            androidx.compose.ui.text.input.ImeOptions r13 = r13.getDefault()
            r5 = r5 & (-113(0xffffffffffffff8f, float:NaN))
            goto L2bf
        L2bd:
            r13 = r64
        L2bf:
            if (r6 == 0) goto L2c8
            androidx.compose.foundation.text.KeyboardActions$Companion r6 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r6 = r6.getDefault()
            goto L2ca
        L2c8:
            r6 = r65
        L2ca:
            if (r8 == 0) goto L2ce
            r8 = 1
            goto L2d0
        L2ce:
            r8 = r66
        L2d0:
            if (r10 == 0) goto L2d4
            r10 = 0
            goto L2d6
        L2d4:
            r10 = r67
        L2d6:
            if (r16 == 0) goto L2f5
            androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt r14 = androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.INSTANCE
            kotlin.jvm.functions.Function3 r14 = r14.m991getLambda1$foundation_release()
            r29 = r1
            r15 = r3
            r30 = r4
            r31 = r6
            r25 = r7
            r22 = r9
            r32 = r10
            r9 = r13
            r33 = r14
            r23 = r18
            r13 = r19
            r14 = r55
            goto L30b
        L2f5:
            r14 = r55
            r33 = r68
            r29 = r1
            r15 = r3
            r30 = r4
            r31 = r6
            r25 = r7
            r22 = r9
            r32 = r10
            r9 = r13
            r23 = r18
            r13 = r19
        L30b:
            r10 = r2
        L30c:
            r11.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L31d
            r1 = -958708118(0xffffffffc6db466a, float:-28067.207)
            java.lang.String r2 = "androidx.compose.foundation.text.CoreTextField (CoreTextField.kt:220)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r0, r5, r2)
        L31d:
            r1 = -1705356604(0xffffffff9a5a52c4, float:-4.51482E-23)
            java.lang.String r2 = "CC(remember):CoreTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r2)
            java.lang.Object r1 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r1 != r3) goto L339
            androidx.compose.ui.focus.FocusRequester r1 = new androidx.compose.ui.focus.FocusRequester
            r1.<init>()
            r11.updateRememberedValue(r1)
        L339:
            androidx.compose.ui.focus.FocusRequester r1 = (androidx.compose.ui.focus.FocusRequester) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r3 = -1705354335(0xffffffff9a5a5ba1, float:-4.515536E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r2)
            java.lang.Object r3 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r3 != r4) goto L357
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r3 = androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt.createLegacyPlatformTextInputServiceAdapter()
            r11.updateRememberedValue(r3)
        L357:
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r3 = (androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r4 = -1705350993(0xffffffff9a5a68af, float:-4.5165906E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r2)
            java.lang.Object r4 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r4 != r6) goto L379
            androidx.compose.ui.text.input.TextInputService r4 = new androidx.compose.ui.text.input.TextInputService
            r6 = r3
            androidx.compose.ui.text.input.PlatformTextInputService r6 = (androidx.compose.ui.text.input.PlatformTextInputService) r6
            r4.<init>(r6)
            r11.updateRememberedValue(r4)
        L379:
            androidx.compose.ui.text.input.TextInputService r4 = (androidx.compose.ui.text.input.TextInputService) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            r7 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r12 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r6 = r11.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r19 = r6
            androidx.compose.ui.unit.Density r19 = (androidx.compose.ui.unit.Density) r19
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFontFamilyResolver()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r6 = r11.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.text.font.FontFamily$Resolver r6 = (androidx.compose.ui.text.font.FontFamily.Resolver) r6
            androidx.compose.runtime.ProvidableCompositionLocal r16 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            r18 = r15
            r15 = r16
            androidx.compose.runtime.CompositionLocal r15 = (androidx.compose.runtime.CompositionLocal) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r15 = r11.consume(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.foundation.text.selection.TextSelectionColors r15 = (androidx.compose.foundation.text.selection.TextSelectionColors) r15
            long r15 = r15.m1409getBackgroundColor0d7_KjU()
            androidx.compose.runtime.ProvidableCompositionLocal r34 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()
            r67 = r3
            r3 = r34
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r3 = r11.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.focus.FocusManager r3 = (androidx.compose.ui.focus.FocusManager) r3
            androidx.compose.runtime.ProvidableCompositionLocal r34 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalWindowInfo()
            r68 = r13
            r13 = r34
            androidx.compose.runtime.CompositionLocal r13 = (androidx.compose.runtime.CompositionLocal) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r13 = r11.consume(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.platform.WindowInfo r13 = (androidx.compose.ui.platform.WindowInfo) r13
            androidx.compose.runtime.ProvidableCompositionLocal r34 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalSoftwareKeyboardController()
            r35 = r13
            r13 = r34
            androidx.compose.runtime.CompositionLocal r13 = (androidx.compose.runtime.CompositionLocal) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r13 = r11.consume(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.platform.SoftwareKeyboardController r13 = (androidx.compose.ui.platform.SoftwareKeyboardController) r13
            r7 = 1
            if (r10 != r7) goto L413
            if (r29 != 0) goto L413
            boolean r7 = r9.getSingleLine()
            if (r7 == 0) goto L413
            androidx.compose.foundation.gestures.Orientation r7 = androidx.compose.foundation.gestures.Orientation.Horizontal
            goto L415
        L413:
            androidx.compose.foundation.gestures.Orientation r7 = androidx.compose.foundation.gestures.Orientation.Vertical
        L415:
            java.lang.Object[] r36 = new java.lang.Object[]{r7}
            androidx.compose.foundation.text.TextFieldScrollerPosition$Companion r37 = androidx.compose.foundation.text.TextFieldScrollerPosition.Companion
            androidx.compose.runtime.saveable.Saver r37 = r37.getSaver()
            r38 = r10
            r10 = -1705327119(0xffffffff9a5ac5f1, float:-4.524124E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r10, r2)
            boolean r10 = r11.changed(r7)
            r39 = r9
            java.lang.Object r9 = r11.rememberedValue()
            if (r10 != 0) goto L43b
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto L445
        L43b:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1 r9 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$scrollerPosition$1$1
            r9.<init>(r7)
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r11.updateRememberedValue(r9)
        L445:
            r7 = r9
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r9 = 0
            r10 = 4
            r40 = 0
            r55 = r36
            r56 = r37
            r57 = r40
            r58 = r7
            r59 = r11
            r60 = r9
            r61 = r10
            java.lang.Object r7 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r55, r56, r57, r58, r59, r60, r61)
            androidx.compose.foundation.text.TextFieldScrollerPosition r7 = (androidx.compose.foundation.text.TextFieldScrollerPosition) r7
            r9 = -1705324236(0xffffffff9a5ad134, float:-4.5250336E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r9, r2)
            r9 = r0 & 14
            r10 = 4
            if (r9 != r10) goto L470
            r10 = 1
            goto L471
        L470:
            r10 = 0
        L471:
            r36 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r36
            r36 = r7
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r0 != r7) goto L47e
            r0 = 1
            goto L47f
        L47e:
            r0 = 0
        L47f:
            r0 = r0 | r10
            java.lang.Object r7 = r11.rememberedValue()
            if (r0 != 0) goto L492
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L48f
            goto L492
        L48f:
            r37 = r9
            goto L4b2
        L492:
            androidx.compose.ui.text.AnnotatedString r0 = r53.getAnnotatedString()
            androidx.compose.ui.text.input.TransformedText r0 = androidx.compose.foundation.text.ValidatingOffsetMappingKt.filterWithValidation(r14, r0)
            androidx.compose.ui.text.TextRange r7 = r53.m6030getCompositionMzsxiRA()
            r37 = r9
            if (r7 == 0) goto L4ae
            long r9 = r7.m5788unboximpl()
            androidx.compose.foundation.text.TextFieldDelegate$Companion r7 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            androidx.compose.ui.text.input.TransformedText r7 = r7.m1066applyCompositionDecoration72CqOWE(r9, r0)
            if (r7 != 0) goto L4af
        L4ae:
            r7 = r0
        L4af:
            r11.updateRememberedValue(r7)
        L4b2:
            r0 = r7
            androidx.compose.ui.text.input.TransformedText r0 = (androidx.compose.ui.text.input.TransformedText) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.text.AnnotatedString r7 = r0.getText()
            androidx.compose.ui.text.input.OffsetMapping r10 = r0.getOffsetMapping()
            r40 = r0
            r9 = 0
            androidx.compose.runtime.RecomposeScope r0 = androidx.compose.runtime.ComposablesKt.getCurrentRecomposeScope(r11, r9)
            r9 = -1705304518(0xffffffff9a5b1e3a, float:-4.5312555E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r9, r2)
            boolean r9 = r11.changed(r13)
            r41 = r4
            java.lang.Object r4 = r11.rememberedValue()
            if (r9 != 0) goto L4e1
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r4 != r9) goto L512
        L4e1:
            androidx.compose.foundation.text.LegacyTextFieldState r4 = new androidx.compose.foundation.text.LegacyTextFieldState
            androidx.compose.foundation.text.TextDelegate r9 = new androidx.compose.foundation.text.TextDelegate
            r42 = 300(0x12c, float:4.2E-43)
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r47 = 0
            r55 = r9
            r56 = r7
            r57 = r22
            r58 = r44
            r59 = r45
            r60 = r29
            r61 = r46
            r62 = r19
            r63 = r6
            r64 = r47
            r65 = r42
            r66 = r43
            r55.<init>(r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66)
            r4.<init>(r9, r0, r13)
            r11.updateRememberedValue(r4)
        L512:
            androidx.compose.foundation.text.LegacyTextFieldState r4 = (androidx.compose.foundation.text.LegacyTextFieldState) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.text.AnnotatedString r0 = r53.getAnnotatedString()
            r55 = r4
            r56 = r0
            r57 = r7
            r58 = r22
            r59 = r29
            r60 = r19
            r61 = r6
            r62 = r54
            r63 = r31
            r64 = r3
            r65 = r15
            r55.m1022updatefnh65Uc(r56, r57, r58, r59, r60, r61, r62, r63, r64, r65)
            androidx.compose.ui.text.input.EditProcessor r0 = r4.getProcessor()
            androidx.compose.ui.text.input.TextInputSession r6 = r4.getInputSession()
            r15 = r53
            r0.reset(r15, r6)
            r0 = -1705279231(0xffffffff9a5b8101, float:-4.5392347E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            java.lang.Object r0 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L55e
            androidx.compose.foundation.text.UndoManager r0 = new androidx.compose.foundation.text.UndoManager
            r6 = 0
            r7 = 0
            r9 = 1
            r0.<init>(r7, r9, r6)
            r11.updateRememberedValue(r0)
        L55e:
            androidx.compose.foundation.text.UndoManager r0 = (androidx.compose.foundation.text.UndoManager) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r6 = 2
            r7 = 0
            r42 = 0
            r55 = r0
            r56 = r53
            r57 = r42
            r59 = r6
            r60 = r7
            androidx.compose.foundation.text.UndoManager.snapshotIfNeeded$default(r55, r56, r57, r59, r60)
            r6 = -1705276454(0xffffffff9a5b8bda, float:-4.540111E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r2)
            java.lang.Object r6 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r6 != r7) goto L58e
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r6 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager
            r6.<init>(r0)
            r11.updateRememberedValue(r6)
        L58e:
            r13 = r6
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r13 = (androidx.compose.foundation.text.selection.TextFieldSelectionManager) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r13.setOffsetMapping$foundation_release(r10)
            r13.setVisualTransformation$foundation_release(r14)
            kotlin.jvm.functions.Function1 r6 = r4.getOnValueChange()
            r13.setOnValueChange$foundation_release(r6)
            r13.setState$foundation_release(r4)
            r13.setValue$foundation_release(r15)
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalClipboardManager()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            r7 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r6 = r11.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.platform.ClipboardManager r6 = (androidx.compose.ui.platform.ClipboardManager) r6
            r13.setClipboardManager$foundation_release(r6)
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalTextToolbar()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r6 = r11.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.platform.TextToolbar r6 = (androidx.compose.ui.platform.TextToolbar) r6
            r13.setTextToolbar(r6)
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalHapticFeedback()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r12)
            java.lang.Object r6 = r11.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.hapticfeedback.HapticFeedback r6 = (androidx.compose.ui.hapticfeedback.HapticFeedback) r6
            r13.setHapticFeedBack(r6)
            r13.setFocusRequester(r1)
            r6 = r32 ^ 1
            r13.setEditable(r6)
            r13.setEnabled(r8)
            r6 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r7 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            r6 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r7 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            java.lang.Object r6 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r6 != r7) goto L621
            kotlin.coroutines.EmptyCoroutineContext r6 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            kotlinx.coroutines.CoroutineScope r6 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r6, r11)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r7 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r7.<init>(r6)
            r11.updateRememberedValue(r7)
            r6 = r7
        L621:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r6 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            kotlinx.coroutines.CoroutineScope r6 = r6.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r7 = -1705256948(0xffffffff9a5bd80c, float:-4.546266E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r2)
            java.lang.Object r7 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r7 != r9) goto L646
            androidx.compose.foundation.relocation.BringIntoViewRequester r7 = androidx.compose.foundation.relocation.BringIntoViewRequesterKt.BringIntoViewRequester()
            r11.updateRememberedValue(r7)
        L646:
            r12 = r7
            androidx.compose.foundation.relocation.BringIntoViewRequester r12 = (androidx.compose.foundation.relocation.BringIntoViewRequester) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            r9 = -1705248170(0xffffffff9a5bfa56, float:-4.5490358E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r9, r2)
            boolean r9 = r11.changedInstance(r4)
            r66 = r3
            r3 = r5 & 7168(0x1c00, float:1.0045E-41)
            r16 = r0
            r0 = 2048(0x800, float:2.87E-42)
            if (r3 != r0) goto L666
            r0 = 1
            goto L667
        L666:
            r0 = 0
        L667:
            r0 = r0 | r9
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r5
            r34 = r14
            r14 = 16384(0x4000, float:2.2959E-41)
            if (r9 != r14) goto L674
            r14 = 1
            goto L675
        L674:
            r14 = 0
        L675:
            r0 = r0 | r14
            r14 = r41
            boolean r41 = r11.changedInstance(r14)
            r0 = r0 | r41
            r15 = r37
            r37 = r3
            r3 = 4
            if (r15 != r3) goto L687
            r3 = 1
            goto L688
        L687:
            r3 = 0
        L688:
            r0 = r0 | r3
            r3 = r5 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r41 = r15
            r15 = 32
            if (r3 <= r15) goto L6a1
            r15 = r39
            boolean r39 = r11.changed(r15)
            if (r39 != 0) goto L69c
            goto L6a3
        L69c:
            r42 = r5
            r39 = r9
            goto L6ad
        L6a1:
            r15 = r39
        L6a3:
            r39 = r9
            r9 = r5 & 48
            r42 = r5
            r5 = 32
            if (r9 != r5) goto L6af
        L6ad:
            r5 = 1
            goto L6b0
        L6af:
            r5 = 0
        L6b0:
            r0 = r0 | r5
            boolean r5 = r11.changedInstance(r10)
            r0 = r0 | r5
            boolean r5 = r11.changedInstance(r6)
            r0 = r0 | r5
            boolean r5 = r11.changedInstance(r12)
            r0 = r0 | r5
            boolean r5 = r11.changedInstance(r13)
            r0 = r0 | r5
            java.lang.Object r5 = r11.rememberedValue()
            if (r0 != 0) goto L6d3
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r5 != r0) goto L6f4
        L6d3:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1
            r55 = r0
            r56 = r4
            r57 = r8
            r58 = r32
            r59 = r14
            r60 = r53
            r61 = r15
            r62 = r10
            r63 = r13
            r64 = r6
            r65 = r12
            r55.<init>(r56, r57, r58, r59, r60, r61, r62, r63, r64, r65)
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r11.updateRememberedValue(r5)
        L6f4:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r9 = r68
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.TextFieldGestureModifiersKt.textFieldFocusModifier(r7, r8, r1, r9, r5)
            if (r8 == 0) goto L705
            if (r32 != 0) goto L705
            r5 = 1
            goto L706
        L705:
            r5 = 0
        L706:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6 = 0
            androidx.compose.runtime.State r5 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r5, r11, r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r7 = -1705195503(0xffffffff9a5cc811, float:-4.5656546E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r2)
            boolean r7 = r11.changed(r5)
            boolean r43 = r11.changedInstance(r4)
            r7 = r7 | r43
            boolean r43 = r11.changedInstance(r14)
            r7 = r7 | r43
            boolean r43 = r11.changedInstance(r13)
            r7 = r7 | r43
            r68 = r12
            r12 = 32
            if (r3 <= r12) goto L73d
            boolean r24 = r11.changed(r15)
            if (r24 != 0) goto L73a
            goto L73d
        L73a:
            r43 = r0
            goto L743
        L73d:
            r43 = r0
            r0 = r42 & 48
            if (r0 != r12) goto L745
        L743:
            r0 = 1
            goto L746
        L745:
            r0 = 0
        L746:
            r0 = r0 | r7
            java.lang.Object r7 = r11.rememberedValue()
            if (r0 != 0) goto L755
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L76f
        L755:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1
            r7 = 0
            r55 = r0
            r56 = r4
            r57 = r5
            r58 = r14
            r59 = r13
            r60 = r15
            r61 = r7
            r55.<init>(r56, r57, r58, r59, r60, r61)
            r7 = r0
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r11.updateRememberedValue(r7)
        L76f:
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r6, r7, r11, r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r6 = -1705163133(0xffffffff9a5d4683, float:-4.5758688E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r2)
            boolean r6 = r11.changedInstance(r4)
            java.lang.Object r7 = r11.rememberedValue()
            if (r6 != 0) goto L794
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L79f
        L794:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$1$1 r6 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$1$1
            r6.<init>(r4)
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r11.updateRememberedValue(r7)
        L79f:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.selection.SelectionGesturesKt.updateSelectionTouchMode(r0, r7)
            r6 = -1705159310(0xffffffff9a5d5572, float:-4.577075E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r2)
            boolean r6 = r11.changedInstance(r4)
            r7 = r39
            r12 = 16384(0x4000, float:2.2959E-41)
            if (r7 != r12) goto L7ba
            r12 = 1
            goto L7bb
        L7ba:
            r12 = 0
        L7bb:
            r6 = r6 | r12
            r12 = r37
            r37 = r5
            r5 = 2048(0x800, float:2.87E-42)
            if (r12 != r5) goto L7c6
            r5 = 1
            goto L7c7
        L7c6:
            r5 = 0
        L7c7:
            r5 = r5 | r6
            boolean r6 = r11.changedInstance(r10)
            r5 = r5 | r6
            boolean r6 = r11.changedInstance(r13)
            r5 = r5 | r6
            java.lang.Object r6 = r11.rememberedValue()
            if (r5 != 0) goto L7e0
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L7f9
        L7e0:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1 r5 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1
            r55 = r5
            r56 = r4
            r57 = r1
            r58 = r32
            r59 = r8
            r60 = r13
            r61 = r10
            r55.<init>(r56, r57, r58, r59, r60, r61)
            r6 = r5
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r11.updateRememberedValue(r6)
        L7f9:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.TextFieldPressGestureFilterKt.tapPressTextFieldModifier(r0, r9, r8, r6)
            androidx.compose.foundation.text.selection.MouseSelectionObserver r5 = r13.getMouseSelectionObserver$foundation_release()
            androidx.compose.foundation.text.TextDragObserver r6 = r13.getTouchSelectionObserver$foundation_release()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGestureInput(r0, r5, r6)
            androidx.compose.ui.input.pointer.PointerIcon r5 = androidx.compose.foundation.text.TextPointerIcon_androidKt.getTextPointerIcon()
            r21 = r9
            r39 = r14
            r6 = 0
            r9 = 2
            r14 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.input.pointer.PointerIconKt.pointerHoverIcon$default(r0, r5, r14, r9, r6)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r6 = -1705122293(0xffffffff9a5de60b, float:-4.5887556E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r2)
            boolean r6 = r11.changedInstance(r4)
            r9 = r41
            r14 = 4
            if (r9 != r14) goto L832
            r14 = 1
            goto L833
        L832:
            r14 = 0
        L833:
            r6 = r6 | r14
            boolean r14 = r11.changedInstance(r10)
            r6 = r6 | r14
            java.lang.Object r14 = r11.rememberedValue()
            if (r6 != 0) goto L84c
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r14 != r6) goto L848
            goto L84c
        L848:
            r6 = r14
            r14 = r53
            goto L858
        L84c:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1$1 r6 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$drawModifier$1$1
            r14 = r53
            r6.<init>(r4, r14, r10)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r11.updateRememberedValue(r6)
        L858:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r41 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r5, r6)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r6 = -1705102808(0xffffffff9a5e3228, float:-4.594904E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r2)
            boolean r6 = r11.changedInstance(r4)
            r69 = r0
            r0 = 2048(0x800, float:2.87E-42)
            if (r12 != r0) goto L877
            r0 = 1
            goto L878
        L877:
            r0 = 0
        L878:
            r0 = r0 | r6
            r6 = r35
            boolean r35 = r11.changed(r6)
            r0 = r0 | r35
            boolean r35 = r11.changedInstance(r13)
            r0 = r0 | r35
            r14 = 4
            if (r9 != r14) goto L88c
            r14 = 1
            goto L88d
        L88c:
            r14 = 0
        L88d:
            r0 = r0 | r14
            boolean r14 = r11.changedInstance(r10)
            r0 = r0 | r14
            java.lang.Object r14 = r11.rememberedValue()
            if (r0 != 0) goto L8a1
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r14 != r0) goto L8ba
        L8a1:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1
            r55 = r0
            r56 = r4
            r57 = r8
            r58 = r6
            r59 = r13
            r60 = r53
            r61 = r10
            r55.<init>(r56, r57, r58, r59, r60, r61)
            r14 = r0
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r11.updateRememberedValue(r14)
        L8ba:
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r5, r14)
            r5 = r34
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.PasswordVisualTransformation
            androidx.compose.ui.Modifier$Companion r34 = androidx.compose.ui.Modifier.Companion
            r35 = r5
            r5 = r34
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r34 = r14
            r14 = -1705046115(0xffffffff9a5f0f9d, float:-4.612793E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r14, r2)
            r14 = r40
            boolean r40 = r11.changedInstance(r14)
            r44 = r2
            r2 = 4
            if (r9 != r2) goto L8e4
            r2 = 1
            goto L8e5
        L8e4:
            r2 = 0
        L8e5:
            r2 = r40 | r2
            r40 = r9
            r9 = 2048(0x800, float:2.87E-42)
            if (r12 != r9) goto L8ef
            r9 = 1
            goto L8f0
        L8ef:
            r9 = 0
        L8f0:
            r2 = r2 | r9
            boolean r9 = r11.changed(r0)
            r2 = r2 | r9
            r9 = 16384(0x4000, float:2.2959E-41)
            if (r7 != r9) goto L8fc
            r7 = 1
            goto L8fd
        L8fc:
            r7 = 0
        L8fd:
            r2 = r2 | r7
            boolean r7 = r11.changedInstance(r4)
            r2 = r2 | r7
            boolean r7 = r11.changedInstance(r10)
            r2 = r2 | r7
            boolean r7 = r11.changedInstance(r13)
            r2 = r2 | r7
            r7 = 32
            if (r3 <= r7) goto L917
            boolean r9 = r11.changed(r15)
            if (r9 != 0) goto L91b
        L917:
            r9 = r42 & 48
            if (r9 != r7) goto L91d
        L91b:
            r7 = 1
            goto L91e
        L91d:
            r7 = 0
        L91e:
            r2 = r2 | r7
            java.lang.Object r7 = r11.rememberedValue()
            if (r2 != 0) goto L92d
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r7 != r2) goto L94e
        L92d:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1 r2 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1
            r55 = r2
            r56 = r14
            r57 = r53
            r58 = r8
            r59 = r0
            r60 = r32
            r61 = r15
            r62 = r4
            r63 = r10
            r64 = r13
            r65 = r1
            r55.<init>(r56, r57, r58, r59, r60, r61, r62, r63, r64, r65)
            r7 = r2
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r11.updateRememberedValue(r7)
        L94e:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r5, r0, r7)
            if (r8 == 0) goto L96a
            if (r32 != 0) goto L96a
            boolean r0 = r6.isWindowFocused()
            if (r0 == 0) goto L96a
            boolean r0 = r4.hasHighlight()
            if (r0 != 0) goto L96a
            r0 = 1
            goto L96b
        L96a:
            r0 = 0
        L96b:
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r55 = r5
            r56 = r4
            r57 = r53
            r58 = r10
            r59 = r25
            r60 = r0
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.text.TextFieldCursorKt.cursor(r55, r56, r57, r58, r59, r60)
            r0 = -1704832829(0xffffffff9a6250c3, float:-4.6800943E-23)
            r5 = r44
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r5)
            boolean r0 = r11.changedInstance(r13)
            java.lang.Object r7 = r11.rememberedValue()
            if (r0 != 0) goto L999
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L9a4
        L999:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$3$1
            r0.<init>(r13)
            r7 = r0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r11.updateRememberedValue(r7)
        L9a4:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r13, r7, r11, r0)
            r7 = -1704829391(0xffffffff9a625e31, float:-4.6811792E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r5)
            boolean r7 = r11.changedInstance(r4)
            r12 = r39
            boolean r14 = r11.changedInstance(r12)
            r7 = r7 | r14
            r14 = r40
            r0 = 4
            if (r14 != r0) goto L9c5
            r0 = 1
            goto L9c6
        L9c5:
            r0 = 0
        L9c6:
            r0 = r0 | r7
            r7 = 32
            if (r3 <= r7) goto L9d1
            boolean r14 = r11.changed(r15)
            if (r14 != 0) goto L9d5
        L9d1:
            r14 = r42 & 48
            if (r14 != r7) goto L9d7
        L9d5:
            r7 = 1
            goto L9d8
        L9d7:
            r7 = 0
        L9d8:
            r0 = r0 | r7
            java.lang.Object r7 = r11.rememberedValue()
            if (r0 != 0) goto L9eb
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L9e8
            goto L9eb
        L9e8:
            r14 = r53
            goto L9f8
        L9eb:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$4$1
            r14 = r53
            r0.<init>(r4, r12, r14, r15)
            r7 = r0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r11.updateRememberedValue(r7)
        L9f8:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            int r0 = r42 >> 3
            r0 = r0 & 14
            androidx.compose.runtime.EffectsKt.DisposableEffect(r15, r7, r11, r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            kotlin.jvm.functions.Function1 r7 = r4.getOnValueChange()
            r12 = r32 ^ 1
            r65 = r9
            r9 = r38
            r14 = 1
            if (r9 != r14) goto La18
            r20 = r14
            goto La1a
        La18:
            r20 = 0
        La1a:
            int r26 = r15.m5978getImeActioneUduSuo()
            r55 = r0
            r56 = r4
            r57 = r13
            r58 = r53
            r59 = r7
            r60 = r12
            r61 = r20
            r62 = r10
            r63 = r16
            r64 = r26
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.TextFieldKeyInputKt.m1076textFieldKeyInput2WJ9YEU(r55, r56, r57, r58, r59, r60, r61, r62, r63, r64)
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            boolean r12 = CoreTextField$lambda$11(r37)
            r14 = -1704798381(0xffffffff9a62d753, float:-4.6909642E-23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r14, r5)
            boolean r5 = r11.changedInstance(r4)
            r14 = 32
            if (r3 <= r14) goto La52
            boolean r3 = r11.changed(r15)
            if (r3 != 0) goto La56
        La52:
            r3 = r42 & 48
            if (r3 != r14) goto La58
        La56:
            r3 = 1
            goto La59
        La58:
            r3 = 0
        La59:
            r3 = r3 | r5
            r5 = r67
            boolean r14 = r11.changedInstance(r5)
            r3 = r3 | r14
            java.lang.Object r14 = r11.rememberedValue()
            if (r3 != 0) goto La6f
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r14 != r3) goto La7a
        La6f:
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$stylusHandwritingModifier$1$1 r3 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$stylusHandwritingModifier$1$1
            r3.<init>(r4, r1, r15, r5)
            r14 = r3
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            r11.updateRememberedValue(r14)
        La7a:
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.text.handwriting.StylusHandwritingKt.stylusHandwriting(r7, r12, r14)
            r14 = r18
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNodeKt.legacyTextInputAdapter(r14, r5, r4, r13)
            androidx.compose.ui.Modifier r1 = r3.then(r1)
            r3 = r43
            androidx.compose.ui.Modifier r1 = r1.then(r3)
            r3 = r66
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.text.TextFieldFocusModifier_androidKt.interceptDPadAndMoveFocus(r1, r4, r3)
            androidx.compose.ui.Modifier r1 = previewKeyEventToDeselectOnBack(r1, r4, r13)
            androidx.compose.ui.Modifier r0 = r1.then(r0)
            r12 = r21
            r7 = r36
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.TextFieldScrollKt.textFieldScrollable(r0, r7, r12, r8)
            r1 = r69
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            androidx.compose.ui.Modifier r0 = r0.then(r2)
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1 r1 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$decorationBoxModifier$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r0, r1)
            if (r8 == 0) goto Lad5
            boolean r0 = r4.getHasFocus()
            if (r0 == 0) goto Lad5
            boolean r0 = r4.isInTouchMode()
            if (r0 == 0) goto Lad5
            boolean r0 = r6.isWindowFocused()
            if (r0 == 0) goto Lad5
            r17 = 1
            goto Lad7
        Lad5:
            r17 = 0
        Lad7:
            if (r17 == 0) goto Lae2
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.textFieldMagnifier(r0, r13)
            goto Lae6
        Lae2:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        Lae6:
            r16 = r0
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5 r6 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
            r0 = r6
            r1 = r33
            r2 = r4
            r3 = r22
            r4 = r30
            r48 = r5
            r18 = r35
            r5 = r9
            r49 = r6
            r6 = r7
            r7 = r53
            r21 = r8
            r8 = r18
            r24 = r15
            r15 = r12
            r12 = r9
            r9 = r65
            r27 = r10
            r26 = r12
            r10 = r41
            r12 = r11
            r11 = r34
            r28 = r68
            r50 = r12
            r12 = r16
            r34 = r15
            r15 = r13
            r13 = r28
            r16 = r14
            r20 = r18
            r18 = 1
            r14 = r15
            r51 = r15
            r28 = r16
            r15 = r17
            r16 = r32
            r17 = r23
            r18 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = 54
            r1 = -374338080(0xffffffffe9b00de0, float:-2.6604558E25)
            r3 = r49
            r2 = r50
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r4, r3, r2, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 384(0x180, float:5.38E-43)
            r3 = r48
            r6 = r51
            CoreTextFieldRootBox(r3, r6, r0, r2, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb52
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb52:
            r5 = r20
            r14 = r21
            r4 = r22
            r6 = r23
            r12 = r24
            r8 = r25
            r10 = r26
            r3 = r28
            r9 = r29
            r11 = r30
            r13 = r31
            r15 = r32
            r16 = r33
            r7 = r34
        Lb6e:
            androidx.compose.runtime.ScopeUpdateScope r2 = r2.endRestartGroup()
            if (r2 == 0) goto Lb90
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$6 r20 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$6
            r0 = r20
            r1 = r53
            r52 = r2
            r2 = r54
            r17 = r70
            r18 = r71
            r19 = r72
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = r20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r52
            r1.updateScope(r0)
        Lb90:
            return
    }

    private static final boolean CoreTextField$lambda$11(androidx.compose.runtime.State<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void CoreTextFieldRootBox(androidx.compose.ui.Modifier r8, androidx.compose.foundation.text.selection.TextFieldSelectionManager r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12) {
            r0 = -20551815(0xfffffffffec66779, float:-1.318622E38)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(CoreTextFieldRootBox)P(2,1)802@36846L95:CoreTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r11.changed(r8)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r12
            goto L1c
        L1b:
            r1 = r12
        L1c:
            r2 = r12 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r11.changedInstance(r9)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r12 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r11.changedInstance(r10)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4e
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L49
            goto L4e
        L49:
            r11.skipToGroupEnd()
            goto L128
        L4e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5a
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.CoreTextFieldRootBox (CoreTextField.kt:801)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L5a:
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r2 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopStart()
            r2 = 1
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r0, r2)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r3)
            r2 = 0
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r2)
            androidx.compose.runtime.CompositionLocalMap r3 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            androidx.compose.runtime.Applier r6 = r11.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L9b
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L9b:
            r11.startReusableNode()
            boolean r6 = r11.getInserting()
            if (r6 == 0) goto La8
            r11.createNode(r5)
            goto Lab
        La8:
            r11.useNode()
        Lab:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetCompositeKeyHash()
            boolean r3 = r5.getInserting()
            if (r3 != 0) goto Ldb
            java.lang.Object r3 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 != 0) goto Le9
        Ldb:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r5.updateRememberedValue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.apply(r2, r0)
        Le9:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r0)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -1183915871(0xffffffffb96ee0a1, float:-2.278113E-4)
            java.lang.String r2 = "C803@36902L33:CoreTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            int r0 = r1 >> 3
            r0 = r0 & 126(0x7e, float:1.77E-43)
            androidx.compose.foundation.text.ContextMenu_androidKt.ContextMenuArea(r9, r10, r11, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r11.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L128
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L128:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L138
            androidx.compose.foundation.text.CoreTextFieldKt$CoreTextFieldRootBox$2 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$CoreTextFieldRootBox$2
            r0.<init>(r8, r9, r10, r12)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r11.updateScope(r0)
        L138:
            return
    }

    private static final void SelectionToolbarAndHandles(androidx.compose.foundation.text.selection.TextFieldSelectionManager r8, boolean r9, androidx.compose.runtime.Composer r10, int r11) {
            r0 = 626339208(0x25552d88, float:1.8490232E-16)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(SelectionToolbarAndHandles):CoreTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r10.changedInstance(r8)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r11
            goto L1c
        L1b:
            r1 = r11
        L1c:
            r2 = r11 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r10.changed(r9)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3e
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L39
            goto L3e
        L39:
            r10.skipToGroupEnd()
            goto L183
        L3e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L4a
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.SelectionToolbarAndHandles (CoreTextField.kt:1146)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L4a:
            if (r9 == 0) goto L16e
            r0 = -1286242594(0xffffffffb3557ede, float:-4.9708312E-8)
            r10.startReplaceGroup(r0)
            java.lang.String r0 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            androidx.compose.foundation.text.LegacyTextFieldState r2 = r8.getState$foundation_release()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L7a
            androidx.compose.foundation.text.TextLayoutResultProxy r2 = r2.getLayoutResult()
            if (r2 == 0) goto L7a
            androidx.compose.ui.text.TextLayoutResult r2 = r2.getValue()
            if (r2 == 0) goto L7a
            androidx.compose.foundation.text.LegacyTextFieldState r5 = r8.getState$foundation_release()
            if (r5 == 0) goto L76
            boolean r5 = r5.isLayoutResultStale()
            goto L77
        L76:
            r5 = r4
        L77:
            if (r5 != 0) goto L7a
            r3 = r2
        L7a:
            if (r3 != 0) goto L87
            r0 = -1285984396(0xffffffffb3596f74, float:-5.0625616E-8)
            r10.startReplaceGroup(r0)
        L82:
            r10.endReplaceGroup()
            goto L16a
        L87:
            r2 = -1285984395(0xffffffffb3596f75, float:-5.062562E-8)
            r10.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            androidx.compose.ui.text.input.TextFieldValue r2 = r8.getValue$foundation_release()
            long r5 = r2.m6031getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r5)
            r5 = 0
            if (r2 != 0) goto L13b
            r2 = -1680616096(0xffffffff9bd3d560, float:-3.5044912E-22)
            r10.startReplaceGroup(r2)
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            androidx.compose.ui.text.input.OffsetMapping r0 = r8.getOffsetMapping$foundation_release()
            androidx.compose.ui.text.input.TextFieldValue r2 = r8.getValue$foundation_release()
            long r6 = r2.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r6)
            int r0 = r0.originalToTransformed(r2)
            androidx.compose.ui.text.input.OffsetMapping r2 = r8.getOffsetMapping$foundation_release()
            androidx.compose.ui.text.input.TextFieldValue r6 = r8.getValue$foundation_release()
            long r6 = r6.m6031getSelectiond9O1mEE()
            int r6 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r6)
            int r2 = r2.originalToTransformed(r6)
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r3.getBidiRunDirection(r0)
            int r2 = r2 - r4
            int r2 = java.lang.Math.max(r2, r5)
            androidx.compose.ui.text.style.ResolvedTextDirection r2 = r3.getBidiRunDirection(r2)
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r8.getState$foundation_release()
            if (r3 == 0) goto L101
            boolean r3 = r3.getShowSelectionHandleStart()
            if (r3 != r4) goto L101
            r3 = -1680216289(0xffffffff9bd9ef1f, float:-3.6054167E-22)
            r10.startReplaceGroup(r3)
            java.lang.String r3 = "1158@51449L203"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            int r3 = r1 << 6
            r3 = r3 & 896(0x380, float:1.256E-42)
            r3 = r3 | 6
            androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.TextFieldSelectionHandle(r4, r0, r8, r10, r3)
            r10.endReplaceGroup()
            goto L10a
        L101:
            r0 = -1679975078(0xffffffff9bdd9d5a, float:-3.666307E-22)
            r10.startReplaceGroup(r0)
            r10.endReplaceGroup()
        L10a:
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r8.getState$foundation_release()
            if (r0 == 0) goto L12e
            boolean r0 = r0.getShowSelectionHandleEnd()
            if (r0 != r4) goto L12e
            r0 = -1679895904(0xffffffff9bded2a0, float:-3.6862932E-22)
            r10.startReplaceGroup(r0)
            java.lang.String r0 = "1165@51772L202"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r0)
            int r0 = r1 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 6
            androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.TextFieldSelectionHandle(r5, r2, r8, r10, r0)
            r10.endReplaceGroup()
            goto L137
        L12e:
            r0 = -1679655654(0xffffffff9be27d1a, float:-3.7469409E-22)
            r10.startReplaceGroup(r0)
            r10.endReplaceGroup()
        L137:
            r10.endReplaceGroup()
            goto L144
        L13b:
            r0 = -1679637798(0xffffffff9be2c2da, float:-3.7514484E-22)
            r10.startReplaceGroup(r0)
            r10.endReplaceGroup()
        L144:
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r8.getState$foundation_release()
            if (r0 == 0) goto L82
            boolean r1 = r8.isTextChanged$foundation_release()
            if (r1 == 0) goto L153
            r0.setShowFloatingToolbar(r5)
        L153:
            boolean r1 = r0.getHasFocus()
            if (r1 == 0) goto L166
            boolean r0 = r0.getShowFloatingToolbar()
            if (r0 == 0) goto L163
            r8.showSelectionToolbar$foundation_release()
            goto L166
        L163:
            r8.hideSelectionToolbar$foundation_release()
        L166:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L82
        L16a:
            r10.endReplaceGroup()
            goto L17a
        L16e:
            r0 = 651305535(0x26d2223f, float:1.458096E-15)
            r10.startReplaceGroup(r0)
            r10.endReplaceGroup()
            r8.hideSelectionToolbar$foundation_release()
        L17a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L183
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L183:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto L193
            androidx.compose.foundation.text.CoreTextFieldKt$SelectionToolbarAndHandles$2 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$SelectionToolbarAndHandles$2
            r0.<init>(r8, r9, r11)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r10.updateScope(r0)
        L193:
            return
    }

    public static final void TextFieldCursorHandle(androidx.compose.foundation.text.selection.TextFieldSelectionManager r10, androidx.compose.runtime.Composer r11, int r12) {
            r0 = -1436003720(0xffffffffaa685278, float:-2.0634351E-13)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(TextFieldCursorHandle):CoreTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r11.changedInstance(r10)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r12
            goto L1d
        L1c:
            r1 = r12
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L28
            goto L2d
        L28:
            r11.skipToGroupEnd()
            goto L14b
        L2d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L39
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.TextFieldCursorHandle (CoreTextField.kt:1189)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L39:
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r10.getState$foundation_release()
            if (r0 == 0) goto L139
            boolean r0 = r0.getShowCursorHandle()
            r1 = 1
            if (r0 != r1) goto L139
            androidx.compose.ui.text.AnnotatedString r0 = r10.getTransformedText$foundation_release()
            if (r0 == 0) goto L139
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L139
            r0 = -285446808(0xffffffffeefc6d68, float:-3.9061243E28)
            r11.startReplaceGroup(r0)
            java.lang.String r0 = "1191@52866L50,1192@52979L7,1194@53039L12,1196@53125L601,1208@53754L309,1193@52996L1077"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r0)
            r0 = -424850346(0xffffffffe6ad4c56, float:-4.0918878E23)
            java.lang.String r2 = "CC(remember):CoreTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            boolean r0 = r11.changed(r10)
            java.lang.Object r3 = r11.rememberedValue()
            if (r0 != 0) goto L79
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L80
        L79:
            androidx.compose.foundation.text.TextDragObserver r3 = r10.cursorDragObserver$foundation_release()
            r11.updateRememberedValue(r3)
        L80:
            androidx.compose.foundation.text.TextDragObserver r3 = (androidx.compose.foundation.text.TextDragObserver) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r5 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r5)
            java.lang.Object r0 = r11.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            long r4 = r10.m1401getCursorPositiontuRUvjQ$foundation_release(r0)
            r0 = -424844848(0xffffffffe6ad61d0, float:-4.0938686E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            boolean r0 = r11.changed(r4)
            java.lang.Object r6 = r11.rememberedValue()
            if (r0 != 0) goto Lb8
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r6 != r0) goto Lc3
        Lb8:
            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1
            r0.<init>(r4)
            r6 = r0
            androidx.compose.foundation.text.selection.OffsetProvider r6 = (androidx.compose.foundation.text.selection.OffsetProvider) r6
            r11.updateRememberedValue(r6)
        Lc3:
            r0 = r6
            androidx.compose.foundation.text.selection.OffsetProvider r0 = (androidx.compose.foundation.text.selection.OffsetProvider) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            r7 = -424841507(0xffffffffe6ad6edd, float:-4.0950723E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r7, r2)
            boolean r7 = r11.changedInstance(r3)
            boolean r8 = r11.changedInstance(r10)
            r7 = r7 | r8
            java.lang.Object r8 = r11.rememberedValue()
            r9 = 0
            if (r7 != 0) goto Leb
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto Lf6
        Leb:
            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1 r7 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$2$1
            r7.<init>(r3, r10, r9)
            r8 = r7
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r11.updateRememberedValue(r8)
        Lf6:
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r6, r3, r8)
            r6 = -424821671(0xffffffffe6adbc59, float:-4.102219E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r2)
            boolean r2 = r11.changed(r4)
            java.lang.Object r6 = r11.rememberedValue()
            if (r2 != 0) goto L117
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r6 != r2) goto L122
        L117:
            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$3$1 r2 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$3$1
            r2.<init>(r4)
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r11.updateRememberedValue(r6)
        L122:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r2 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r3, r2, r6, r1, r9)
            r6 = 0
            r7 = 4
            r3 = 0
            r1 = r0
            r5 = r11
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt.m967CursorHandleUSBMPiE(r1, r2, r3, r5, r6, r7)
            r11.endReplaceGroup()
            goto L142
        L139:
            r0 = -284257090(0xffffffffef0e94be, float:-4.412669E28)
            r11.startReplaceGroup(r0)
            r11.endReplaceGroup()
        L142:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L14b:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L15b
            androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$4 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$4
            r0.<init>(r10, r12)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r11.updateScope(r0)
        L15b:
            return
    }

    public static final /* synthetic */ boolean access$CoreTextField$lambda$11(androidx.compose.runtime.State r0) {
            boolean r0 = CoreTextField$lambda$11(r0)
            return r0
    }

    public static final /* synthetic */ void access$CoreTextFieldRootBox(androidx.compose.ui.Modifier r0, androidx.compose.foundation.text.selection.TextFieldSelectionManager r1, kotlin.jvm.functions.Function2 r2, androidx.compose.runtime.Composer r3, int r4) {
            CoreTextFieldRootBox(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$SelectionToolbarAndHandles(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, boolean r1, androidx.compose.runtime.Composer r2, int r3) {
            SelectionToolbarAndHandles(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$endInputSession(androidx.compose.foundation.text.LegacyTextFieldState r0) {
            endInputSession(r0)
            return
    }

    public static final /* synthetic */ void access$notifyFocusedRect(androidx.compose.foundation.text.LegacyTextFieldState r0, androidx.compose.ui.text.input.TextFieldValue r1, androidx.compose.ui.text.input.OffsetMapping r2) {
            notifyFocusedRect(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$startInputSession(androidx.compose.ui.text.input.TextInputService r0, androidx.compose.foundation.text.LegacyTextFieldState r1, androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.ImeOptions r3, androidx.compose.ui.text.input.OffsetMapping r4) {
            startInputSession(r0, r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$tapToFocus(androidx.compose.foundation.text.LegacyTextFieldState r0, androidx.compose.ui.focus.FocusRequester r1, boolean r2) {
            tapToFocus(r0, r1, r2)
            return
    }

    public static final java.lang.Object bringSelectionEndIntoView(androidx.compose.foundation.relocation.BringIntoViewRequester r7, androidx.compose.ui.text.input.TextFieldValue r8, androidx.compose.foundation.text.TextDelegate r9, androidx.compose.ui.text.TextLayoutResult r10, androidx.compose.ui.text.input.OffsetMapping r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            long r0 = r8.m6031getSelectiond9O1mEE()
            int r8 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            int r8 = r11.originalToTransformed(r8)
            androidx.compose.ui.text.TextLayoutInput r11 = r10.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r11 = r11.getText()
            int r11 = r11.length()
            if (r8 >= r11) goto L1f
            androidx.compose.ui.geometry.Rect r8 = r10.getBoundingBox(r8)
            goto L4b
        L1f:
            if (r8 == 0) goto L28
            int r8 = r8 + (-1)
            androidx.compose.ui.geometry.Rect r8 = r10.getBoundingBox(r8)
            goto L4b
        L28:
            androidx.compose.ui.text.TextStyle r0 = r9.getStyle()
            androidx.compose.ui.unit.Density r1 = r9.getDensity()
            androidx.compose.ui.text.font.FontFamily$Resolver r2 = r9.getFontFamilyResolver()
            r5 = 24
            r6 = 0
            r3 = 0
            r4 = 0
            long r8 = androidx.compose.foundation.text.TextFieldDelegateKt.computeSizeForDefaultText$default(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.geometry.Rect r10 = new androidx.compose.ui.geometry.Rect
            int r8 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r8)
            float r8 = (float) r8
            r9 = 0
            r11 = 1065353216(0x3f800000, float:1.0)
            r10.<init>(r9, r9, r11, r8)
            r8 = r10
        L4b:
            java.lang.Object r7 = r7.bringIntoView(r8, r12)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L56
            return r7
        L56:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    private static final void endInputSession(androidx.compose.foundation.text.LegacyTextFieldState r4) {
            androidx.compose.ui.text.input.TextInputSession r0 = r4.getInputSession()
            if (r0 == 0) goto L13
            androidx.compose.foundation.text.TextFieldDelegate$Companion r1 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            androidx.compose.ui.text.input.EditProcessor r2 = r4.getProcessor()
            kotlin.jvm.functions.Function1 r3 = r4.getOnValueChange()
            r1.onBlur$foundation_release(r0, r2, r3)
        L13:
            r0 = 0
            r4.setInputSession(r0)
            return
    }

    private static final void notifyFocusedRect(androidx.compose.foundation.text.LegacyTextFieldState r13, androidx.compose.ui.text.input.TextFieldValue r14, androidx.compose.ui.text.input.OffsetMapping r15) {
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            androidx.compose.foundation.text.TextLayoutResultProxy r4 = r13.getLayoutResult()     // Catch: java.lang.Throwable -> L49
            if (r4 != 0) goto L1c
            r0.restoreNonObservable(r1, r3, r2)
            return
        L1c:
            androidx.compose.ui.text.input.TextInputSession r10 = r13.getInputSession()     // Catch: java.lang.Throwable -> L49
            if (r10 != 0) goto L26
            r0.restoreNonObservable(r1, r3, r2)
            return
        L26:
            androidx.compose.ui.layout.LayoutCoordinates r9 = r13.getLayoutCoordinates()     // Catch: java.lang.Throwable -> L49
            if (r9 != 0) goto L30
            r0.restoreNonObservable(r1, r3, r2)
            return
        L30:
            androidx.compose.foundation.text.TextFieldDelegate$Companion r5 = androidx.compose.foundation.text.TextFieldDelegate.Companion     // Catch: java.lang.Throwable -> L49
            androidx.compose.foundation.text.TextDelegate r7 = r13.getTextDelegate()     // Catch: java.lang.Throwable -> L49
            androidx.compose.ui.text.TextLayoutResult r8 = r4.getValue()     // Catch: java.lang.Throwable -> L49
            boolean r11 = r13.getHasFocus()     // Catch: java.lang.Throwable -> L49
            r6 = r14
            r12 = r15
            r5.notifyFocusedRect$foundation_release(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L49
            kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L49
            r0.restoreNonObservable(r1, r3, r2)
            return
        L49:
            r13 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r13
    }

    private static final androidx.compose.ui.Modifier previewKeyEventToDeselectOnBack(androidx.compose.ui.Modifier r1, androidx.compose.foundation.text.LegacyTextFieldState r2, androidx.compose.foundation.text.selection.TextFieldSelectionManager r3) {
            androidx.compose.foundation.text.CoreTextFieldKt$previewKeyEventToDeselectOnBack$1 r0 = new androidx.compose.foundation.text.CoreTextFieldKt$previewKeyEventToDeselectOnBack$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.key.KeyInputModifierKt.onPreviewKeyEvent(r1, r0)
            return r1
    }

    private static final void startInputSession(androidx.compose.ui.text.input.TextInputService r7, androidx.compose.foundation.text.LegacyTextFieldState r8, androidx.compose.ui.text.input.TextFieldValue r9, androidx.compose.ui.text.input.ImeOptions r10, androidx.compose.ui.text.input.OffsetMapping r11) {
            androidx.compose.foundation.text.TextFieldDelegate$Companion r0 = androidx.compose.foundation.text.TextFieldDelegate.Companion
            androidx.compose.ui.text.input.EditProcessor r3 = r8.getProcessor()
            kotlin.jvm.functions.Function1 r5 = r8.getOnValueChange()
            kotlin.jvm.functions.Function1 r6 = r8.getOnImeActionPerformed()
            r1 = r7
            r2 = r9
            r4 = r10
            androidx.compose.ui.text.input.TextInputSession r7 = r0.onFocus$foundation_release(r1, r2, r3, r4, r5, r6)
            r8.setInputSession(r7)
            notifyFocusedRect(r8, r9, r11)
            return
    }

    private static final void tapToFocus(androidx.compose.foundation.text.LegacyTextFieldState r1, androidx.compose.ui.focus.FocusRequester r2, boolean r3) {
            boolean r0 = r1.getHasFocus()
            if (r0 != 0) goto La
            r2.requestFocus()
            goto L15
        La:
            if (r3 == 0) goto L15
            androidx.compose.ui.platform.SoftwareKeyboardController r1 = r1.getKeyboardController()
            if (r1 == 0) goto L15
            r1.show()
        L15:
            return
    }
}
