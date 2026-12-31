package androidx.compose.foundation.text;
/* compiled from: BasicTextField.kt */
@kotlin.Metadata(d1 = {"\u0000Ê\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÛ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u001728\b\u0002\u0010\u0018\u001a2\u0012\u0004\u0012\u00020\u001a\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0002\b 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010(\u001a\u00020)H\u0007¢\u0006\u0002\u0010*\u001añ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u001728\b\u0002\u0010\u0018\u001a2\u0012\u0004\u0012\u00020\u001a\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0019¢\u0006\u0002\b 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010-\u001a\u00020\fH\u0001¢\u0006\u0002\u0010.\u001aâ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u0002002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010=\u001aî\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u0002002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010>\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010?\u001aâ\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020@2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010A\u001aî\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020@2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0006022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010>\u001a\u0002072\b\b\u0002\u00108\u001a\u0002092\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0006022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010#\u001a\u00020$23\b\u0002\u0010:\u001a-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b;¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u000602¢\u0006\u0002\b;H\u0007¢\u0006\u0002\u0010B\u001a\u0015\u0010C\u001a\u00020\u00062\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\u0010F\u001a\u0015\u0010G\u001a\u00020\u00062\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\u0010F\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006H²\u0006\n\u0010I\u001a\u00020JX\u008a\u0084\u0002²\u0006\n\u0010K\u001a\u00020JX\u008a\u0084\u0002²\u0006\n\u0010L\u001a\u00020JX\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u0010N\u001a\u00020@X\u008a\u008e\u0002"}, d2 = {"DefaultTextFieldDecorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "MinTouchTargetSizeForHandles", "Landroidx/compose/ui/unit/DpSize;", "J", "BasicTextField", "", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "onKeyboardAction", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "lineLimits", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "name", "getResult", "Lkotlin/ExtensionFunctionType;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "decorator", "scrollState", "Landroidx/compose/foundation/ScrollState;", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/input/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "isPassword", "(Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Landroidx/compose/foundation/text/input/TextFieldLineLimits;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/internal/CodepointTransformation;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/text/input/TextFieldDecorator;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/runtime/Composer;III)V", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "decorationBox", "Landroidx/compose/runtime/Composable;", "innerTextField", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "minLines", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "TextFieldCursorHandle", "selectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/runtime/Composer;I)V", "TextFieldSelectionHandles", "foundation_release", "cursorHandleState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "startHandleState", "endHandleState", "textFieldValueState", "lastTextValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BasicTextFieldKt {
    private static final androidx.compose.foundation.text.input.TextFieldDecorator DefaultTextFieldDecorator = null;
    private static final long MinTouchTargetSizeForHandles = 0;

    static {
            androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1 r0 = androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1.INSTANCE
            androidx.compose.foundation.text.input.TextFieldDecorator r0 = (androidx.compose.foundation.text.input.TextFieldDecorator) r0
            androidx.compose.foundation.text.BasicTextFieldKt.DefaultTextFieldDecorator = r0
            r0 = 40
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            long r0 = androidx.compose.ui.unit.DpKt.m6321DpSizeYgX7TsA(r1, r0)
            androidx.compose.foundation.text.BasicTextFieldKt.MinTouchTargetSizeForHandles = r0
            return
    }

    public static final void BasicTextField(androidx.compose.foundation.text.input.TextFieldState r41, androidx.compose.ui.Modifier r42, boolean r43, boolean r44, androidx.compose.foundation.text.input.InputTransformation r45, androidx.compose.ui.text.TextStyle r46, androidx.compose.foundation.text.KeyboardOptions r47, androidx.compose.foundation.text.input.KeyboardActionHandler r48, androidx.compose.foundation.text.input.TextFieldLineLimits r49, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r50, androidx.compose.foundation.interaction.MutableInteractionSource r51, androidx.compose.ui.graphics.Brush r52, androidx.compose.foundation.text.input.OutputTransformation r53, androidx.compose.foundation.text.input.TextFieldDecorator r54, androidx.compose.foundation.ScrollState r55, androidx.compose.runtime.Composer r56, int r57, int r58, int r59) {
            r0 = r54
            r15 = r57
            r14 = r58
            r13 = r59
            r1 = 469439921(0x1bfb15b1, float:4.1538484E-22)
            r2 = r56
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r1)
            java.lang.String r3 = "C(BasicTextField)P(13,7,2,11,3,14,5,8,6,9,4!1,10)184@10988L21,188@11134L610:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r13 & 1
            if (r3 == 0) goto L20
            r3 = r15 | 6
            r6 = r3
            r3 = r41
            goto L34
        L20:
            r3 = r15 & 6
            if (r3 != 0) goto L31
            r3 = r41
            boolean r6 = r2.changed(r3)
            if (r6 == 0) goto L2e
            r6 = 4
            goto L2f
        L2e:
            r6 = 2
        L2f:
            r6 = r6 | r15
            goto L34
        L31:
            r3 = r41
            r6 = r15
        L34:
            r7 = r13 & 2
            if (r7 == 0) goto L3b
            r6 = r6 | 48
            goto L4e
        L3b:
            r10 = r15 & 48
            if (r10 != 0) goto L4e
            r10 = r42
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
            r10 = r42
        L50:
            r11 = r13 & 4
            r16 = 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L59
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L6d
        L59:
            r4 = r15 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L6d
            r4 = r43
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
            r4 = r43
        L6f:
            r17 = r13 & 8
            r18 = 2048(0x800, float:2.87E-42)
            r19 = 1024(0x400, float:1.435E-42)
            if (r17 == 0) goto L7a
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L8e
        L7a:
            r5 = r15 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L8e
            r5 = r44
            boolean r21 = r2.changed(r5)
            if (r21 == 0) goto L89
            r21 = r18
            goto L8b
        L89:
            r21 = r19
        L8b:
            r6 = r6 | r21
            goto L90
        L8e:
            r5 = r44
        L90:
            r21 = r13 & 16
            r22 = 8192(0x2000, float:1.148E-41)
            r23 = 16384(0x4000, float:2.2959E-41)
            if (r21 == 0) goto L9b
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
            goto Laf
        L9b:
            r8 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto Laf
            r8 = r45
            boolean r25 = r2.changed(r8)
            if (r25 == 0) goto Laa
            r25 = r23
            goto Lac
        Laa:
            r25 = r22
        Lac:
            r6 = r6 | r25
            goto Lb1
        Laf:
            r8 = r45
        Lb1:
            r25 = r13 & 32
            r26 = 196608(0x30000, float:2.75506E-40)
            if (r25 == 0) goto Lbc
            r6 = r6 | r26
            r9 = r46
            goto Lcf
        Lbc:
            r26 = r15 & r26
            r9 = r46
            if (r26 != 0) goto Lcf
            boolean r27 = r2.changed(r9)
            if (r27 == 0) goto Lcb
            r27 = 131072(0x20000, float:1.83671E-40)
            goto Lcd
        Lcb:
            r27 = 65536(0x10000, float:9.1835E-41)
        Lcd:
            r6 = r6 | r27
        Lcf:
            r27 = r13 & 64
            r28 = 1572864(0x180000, float:2.204052E-39)
            if (r27 == 0) goto Lda
            r6 = r6 | r28
            r12 = r47
            goto Led
        Lda:
            r28 = r15 & r28
            r12 = r47
            if (r28 != 0) goto Led
            boolean r29 = r2.changed(r12)
            if (r29 == 0) goto Le9
            r29 = 1048576(0x100000, float:1.469368E-39)
            goto Leb
        Le9:
            r29 = 524288(0x80000, float:7.34684E-40)
        Leb:
            r6 = r6 | r29
        Led:
            r1 = r13 & 128(0x80, float:1.8E-43)
            r30 = 12582912(0xc00000, float:1.7632415E-38)
            if (r1 == 0) goto Lf8
            r6 = r6 | r30
            r3 = r48
            goto L10b
        Lf8:
            r30 = r15 & r30
            r3 = r48
            if (r30 != 0) goto L10b
            boolean r30 = r2.changed(r3)
            if (r30 == 0) goto L107
            r30 = 8388608(0x800000, float:1.1754944E-38)
            goto L109
        L107:
            r30 = 4194304(0x400000, float:5.877472E-39)
        L109:
            r6 = r6 | r30
        L10b:
            r3 = r13 & 256(0x100, float:3.59E-43)
            r30 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto L116
            r6 = r6 | r30
            r4 = r49
            goto L129
        L116:
            r30 = r15 & r30
            r4 = r49
            if (r30 != 0) goto L129
            boolean r30 = r2.changed(r4)
            if (r30 == 0) goto L125
            r30 = 67108864(0x4000000, float:1.5046328E-36)
            goto L127
        L125:
            r30 = 33554432(0x2000000, float:9.403955E-38)
        L127:
            r6 = r6 | r30
        L129:
            r4 = r13 & 512(0x200, float:7.17E-43)
            r30 = 805306368(0x30000000, float:4.656613E-10)
            if (r4 == 0) goto L134
            r6 = r6 | r30
            r5 = r50
            goto L147
        L134:
            r30 = r15 & r30
            r5 = r50
            if (r30 != 0) goto L147
            boolean r30 = r2.changedInstance(r5)
            if (r30 == 0) goto L143
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            goto L145
        L143:
            r30 = 268435456(0x10000000, float:2.524355E-29)
        L145:
            r6 = r6 | r30
        L147:
            r5 = r13 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L150
            r20 = r14 | 6
            r8 = r51
            goto L166
        L150:
            r30 = r14 & 6
            r8 = r51
            if (r30 != 0) goto L164
            boolean r30 = r2.changed(r8)
            if (r30 == 0) goto L15f
            r20 = 4
            goto L161
        L15f:
            r20 = 2
        L161:
            r20 = r14 | r20
            goto L166
        L164:
            r20 = r14
        L166:
            r8 = r13 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L16d
            r20 = r20 | 48
            goto L180
        L16d:
            r30 = r14 & 48
            r9 = r52
            if (r30 != 0) goto L180
            boolean r30 = r2.changed(r9)
            if (r30 == 0) goto L17c
            r24 = 32
            goto L17e
        L17c:
            r24 = 16
        L17e:
            r20 = r20 | r24
        L180:
            r9 = r20
            r10 = r13 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto L189
            r9 = r9 | 384(0x180, float:5.38E-43)
            goto L19a
        L189:
            r12 = r14 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L19a
            r12 = r53
            boolean r20 = r2.changed(r12)
            if (r20 == 0) goto L197
            r16 = 256(0x100, float:3.59E-43)
        L197:
            r9 = r9 | r16
            goto L19c
        L19a:
            r12 = r53
        L19c:
            r12 = r13 & 8192(0x2000, float:1.148E-41)
            if (r12 == 0) goto L1a5
            r9 = r9 | 3072(0xc00, float:4.305E-42)
            r16 = r12
            goto L1bf
        L1a5:
            r16 = r12
            r12 = r14 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L1bf
            r12 = r14 & 4096(0x1000, float:5.74E-42)
            if (r12 != 0) goto L1b4
            boolean r12 = r2.changed(r0)
            goto L1b8
        L1b4:
            boolean r12 = r2.changedInstance(r0)
        L1b8:
            if (r12 == 0) goto L1bb
            goto L1bd
        L1bb:
            r18 = r19
        L1bd:
            r9 = r9 | r18
        L1bf:
            r12 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L1d7
            r12 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r12 != 0) goto L1d2
            r12 = r55
            boolean r18 = r2.changed(r12)
            if (r18 == 0) goto L1d4
            r22 = r23
            goto L1d4
        L1d2:
            r12 = r55
        L1d4:
            r9 = r9 | r22
            goto L1d9
        L1d7:
            r12 = r55
        L1d9:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r6 & r18
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r12) goto L211
            r0 = r9 & 9363(0x2493, float:1.312E-41)
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r12) goto L211
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L1f0
            goto L211
        L1f0:
            r2.skipToGroupEnd()
            r3 = r42
            r11 = r43
            r4 = r44
            r5 = r45
            r6 = r46
            r7 = r47
            r8 = r48
            r9 = r49
            r10 = r50
            r12 = r51
            r13 = r52
            r37 = r53
            r14 = r54
            r15 = r55
            goto L357
        L211:
            r2.startDefaults()
            r0 = r15 & 1
            if (r0 == 0) goto L249
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto L21f
            goto L249
        L21f:
            r2.skipToGroupEnd()
            r0 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L22a
            r0 = -57345(0xffffffffffff1fff, float:NaN)
            r9 = r9 & r0
        L22a:
            r0 = r42
            r11 = r43
            r1 = r44
            r3 = r45
            r4 = r46
            r5 = r47
            r7 = r48
            r8 = r49
            r10 = r51
            r12 = r52
            r37 = r53
            r38 = r54
            r39 = r55
            r13 = r9
            r9 = r50
            goto L2eb
        L249:
            if (r7 == 0) goto L250
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L252
        L250:
            r0 = r42
        L252:
            r7 = 1
            if (r11 == 0) goto L257
            r11 = r7
            goto L259
        L257:
            r11 = r43
        L259:
            r12 = 0
            if (r17 == 0) goto L25f
            r17 = r12
            goto L261
        L25f:
            r17 = r44
        L261:
            r18 = 0
            if (r21 == 0) goto L268
            r19 = r18
            goto L26a
        L268:
            r19 = r45
        L26a:
            if (r25 == 0) goto L273
            androidx.compose.ui.text.TextStyle$Companion r20 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r20 = r20.getDefault()
            goto L275
        L273:
            r20 = r46
        L275:
            if (r27 == 0) goto L27e
            androidx.compose.foundation.text.KeyboardOptions$Companion r21 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r21 = r21.getDefault()
            goto L280
        L27e:
            r21 = r47
        L280:
            if (r1 == 0) goto L285
            r1 = r18
            goto L287
        L285:
            r1 = r48
        L287:
            if (r3 == 0) goto L290
            androidx.compose.foundation.text.input.TextFieldLineLimits$Companion r3 = androidx.compose.foundation.text.input.TextFieldLineLimits.Companion
            androidx.compose.foundation.text.input.TextFieldLineLimits r3 = r3.getDefault()
            goto L292
        L290:
            r3 = r49
        L292:
            if (r4 == 0) goto L297
            r4 = r18
            goto L299
        L297:
            r4 = r50
        L299:
            if (r5 == 0) goto L29e
            r5 = r18
            goto L2a0
        L29e:
            r5 = r51
        L2a0:
            if (r8 == 0) goto L2ab
            androidx.compose.foundation.text.BasicTextFieldDefaults r8 = androidx.compose.foundation.text.BasicTextFieldDefaults.INSTANCE
            androidx.compose.ui.graphics.SolidColor r8 = r8.getCursorBrush()
            androidx.compose.ui.graphics.Brush r8 = (androidx.compose.ui.graphics.Brush) r8
            goto L2ad
        L2ab:
            r8 = r52
        L2ad:
            if (r10 == 0) goto L2b2
            r10 = r18
            goto L2b4
        L2b2:
            r10 = r53
        L2b4:
            if (r16 == 0) goto L2b7
            goto L2b9
        L2b7:
            r18 = r54
        L2b9:
            r42 = r0
            r0 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L2d5
            androidx.compose.foundation.ScrollState r0 = androidx.compose.foundation.ScrollKt.rememberScrollState(r12, r2, r12, r7)
            r7 = -57345(0xffffffffffff1fff, float:NaN)
            r9 = r9 & r7
            r39 = r0
            r7 = r1
            r12 = r8
            r13 = r9
            r37 = r10
            r1 = r17
            r38 = r18
            r0 = r42
            goto L2e2
        L2d5:
            r0 = r42
            r39 = r55
            r7 = r1
            r12 = r8
            r13 = r9
            r37 = r10
            r1 = r17
            r38 = r18
        L2e2:
            r8 = r3
            r9 = r4
            r10 = r5
            r3 = r19
            r4 = r20
            r5 = r21
        L2eb:
            r2.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L2fc
            java.lang.String r14 = "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:187)"
            r15 = 469439921(0x1bfb15b1, float:4.1538484E-22)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r6, r13, r14)
        L2fc:
            r14 = 2147483646(0x7ffffffe, float:NaN)
            r34 = r6 & r14
            r6 = r13 & 14
            r6 = r6 | 384(0x180, float:5.38E-43)
            r14 = r13 & 112(0x70, float:1.57E-43)
            r6 = r6 | r14
            int r13 = r13 << 3
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r13
            r6 = r6 | r14
            r14 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r14
            r35 = r6 | r13
            r36 = 65536(0x10000, float:9.1835E-41)
            r28 = 0
            r32 = 0
            r16 = r41
            r17 = r0
            r18 = r11
            r19 = r1
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r12
            r29 = r37
            r30 = r38
            r31 = r39
            r33 = r2
            BasicTextField(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L349
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L349:
            r6 = r4
            r13 = r12
            r14 = r38
            r15 = r39
            r4 = r1
            r12 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r5
            r5 = r3
            r3 = r0
        L357:
            androidx.compose.runtime.ScopeUpdateScope r2 = r2.endRestartGroup()
            if (r2 == 0) goto L37d
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$1 r19 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$1
            r0 = r19
            r1 = r41
            r40 = r2
            r2 = r3
            r3 = r11
            r11 = r12
            r12 = r13
            r13 = r37
            r16 = r57
            r17 = r58
            r18 = r59
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = r19
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r40
            r1.updateScope(r0)
        L37d:
            return
    }

    public static final void BasicTextField(androidx.compose.foundation.text.input.TextFieldState r50, androidx.compose.ui.Modifier r51, boolean r52, boolean r53, androidx.compose.foundation.text.input.InputTransformation r54, androidx.compose.ui.text.TextStyle r55, androidx.compose.foundation.text.KeyboardOptions r56, androidx.compose.foundation.text.input.KeyboardActionHandler r57, androidx.compose.foundation.text.input.TextFieldLineLimits r58, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r59, androidx.compose.foundation.interaction.MutableInteractionSource r60, androidx.compose.ui.graphics.Brush r61, androidx.compose.foundation.text.input.internal.CodepointTransformation r62, androidx.compose.foundation.text.input.OutputTransformation r63, androidx.compose.foundation.text.input.TextFieldDecorator r64, androidx.compose.foundation.ScrollState r65, boolean r66, androidx.compose.runtime.Composer r67, int r68, int r69, int r70) {
            r1 = r50
            r0 = r64
            r15 = r68
            r14 = r69
            r13 = r70
            r2 = 965149429(0x398702f5, float:2.575141E-4)
            r3 = r67
            androidx.compose.runtime.Composer r2 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(BasicTextField)P(15,9,3,13,4,16,7,10,8,11,5,1!1,12!1,14)234@12943L21,239@13149L7,240@13204L7,241@13249L7,247@13619L25,248@13693L25,251@13806L797,271@14801L48,273@14885L357,284@15295L7,285@15359L7,286@15413L7,287@15436L520,287@15425L531,303@16004L83,303@15962L125,342@17504L3096:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r13 & 1
            if (r3 == 0) goto L1f
            r3 = r15 | 6
            goto L2f
        L1f:
            r3 = r15 & 6
            if (r3 != 0) goto L2e
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L2b
            r3 = 4
            goto L2c
        L2b:
            r3 = 2
        L2c:
            r3 = r3 | r15
            goto L2f
        L2e:
            r3 = r15
        L2f:
            r6 = r13 & 2
            if (r6 == 0) goto L36
            r3 = r3 | 48
            goto L49
        L36:
            r9 = r15 & 48
            if (r9 != 0) goto L49
            r9 = r51
            boolean r10 = r2.changed(r9)
            if (r10 == 0) goto L45
            r10 = 32
            goto L47
        L45:
            r10 = 16
        L47:
            r3 = r3 | r10
            goto L4b
        L49:
            r9 = r51
        L4b:
            r10 = r13 & 4
            if (r10 == 0) goto L52
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L52:
            r7 = r15 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r52
            boolean r16 = r2.changed(r7)
            if (r16 == 0) goto L61
            r16 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r16 = 128(0x80, float:1.8E-43)
        L63:
            r3 = r3 | r16
            goto L68
        L66:
            r7 = r52
        L68:
            r16 = r13 & 8
            r17 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L71
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L85
        L71:
            r11 = r15 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L85
            r11 = r53
            boolean r20 = r2.changed(r11)
            if (r20 == 0) goto L80
            r20 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r20 = r17
        L82:
            r3 = r3 | r20
            goto L87
        L85:
            r11 = r53
        L87:
            r20 = r13 & 16
            if (r20 == 0) goto L8e
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto La2
        L8e:
            r5 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto La2
            r5 = r54
            boolean r22 = r2.changed(r5)
            if (r22 == 0) goto L9d
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L9f
        L9d:
            r22 = 8192(0x2000, float:1.148E-41)
        L9f:
            r3 = r3 | r22
            goto La4
        La2:
            r5 = r54
        La4:
            r22 = r13 & 32
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r22 == 0) goto Laf
            r3 = r3 | r23
            r8 = r55
            goto Lc2
        Laf:
            r23 = r15 & r23
            r8 = r55
            if (r23 != 0) goto Lc2
            boolean r24 = r2.changed(r8)
            if (r24 == 0) goto Lbe
            r24 = 131072(0x20000, float:1.83671E-40)
            goto Lc0
        Lbe:
            r24 = 65536(0x10000, float:9.1835E-41)
        Lc0:
            r3 = r3 | r24
        Lc2:
            r24 = r13 & 64
            r25 = 1572864(0x180000, float:2.204052E-39)
            if (r24 == 0) goto Lcd
            r3 = r3 | r25
            r12 = r56
            goto Le0
        Lcd:
            r26 = r15 & r25
            r12 = r56
            if (r26 != 0) goto Le0
            boolean r27 = r2.changed(r12)
            if (r27 == 0) goto Ldc
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Lde
        Ldc:
            r27 = 524288(0x80000, float:7.34684E-40)
        Lde:
            r3 = r3 | r27
        Le0:
            r4 = r13 & 128(0x80, float:1.8E-43)
            r28 = 12582912(0xc00000, float:1.7632415E-38)
            if (r4 == 0) goto Leb
            r3 = r3 | r28
            r5 = r57
            goto Lfe
        Leb:
            r28 = r15 & r28
            r5 = r57
            if (r28 != 0) goto Lfe
            boolean r28 = r2.changed(r5)
            if (r28 == 0) goto Lfa
            r28 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfc
        Lfa:
            r28 = 4194304(0x400000, float:5.877472E-39)
        Lfc:
            r3 = r3 | r28
        Lfe:
            r5 = r13 & 256(0x100, float:3.59E-43)
            r28 = 100663296(0x6000000, float:2.4074124E-35)
            if (r5 == 0) goto L109
            r3 = r3 | r28
            r7 = r58
            goto L11c
        L109:
            r28 = r15 & r28
            r7 = r58
            if (r28 != 0) goto L11c
            boolean r28 = r2.changed(r7)
            if (r28 == 0) goto L118
            r28 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11a
        L118:
            r28 = 33554432(0x2000000, float:9.403955E-38)
        L11a:
            r3 = r3 | r28
        L11c:
            r7 = r13 & 512(0x200, float:7.17E-43)
            r28 = 805306368(0x30000000, float:4.656613E-10)
            if (r7 == 0) goto L127
            r3 = r3 | r28
            r8 = r59
            goto L13a
        L127:
            r28 = r15 & r28
            r8 = r59
            if (r28 != 0) goto L13a
            boolean r28 = r2.changedInstance(r8)
            if (r28 == 0) goto L136
            r28 = 536870912(0x20000000, float:1.0842022E-19)
            goto L138
        L136:
            r28 = 268435456(0x10000000, float:2.524355E-29)
        L138:
            r3 = r3 | r28
        L13a:
            r8 = r13 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L143
            r28 = r14 | 6
            r9 = r60
            goto L159
        L143:
            r28 = r14 & 6
            r9 = r60
            if (r28 != 0) goto L157
            boolean r28 = r2.changed(r9)
            if (r28 == 0) goto L152
            r28 = 4
            goto L154
        L152:
            r28 = 2
        L154:
            r28 = r14 | r28
            goto L159
        L157:
            r28 = r14
        L159:
            r9 = r13 & 2048(0x800, float:2.87E-42)
            if (r9 == 0) goto L160
            r28 = r28 | 48
            goto L173
        L160:
            r29 = r14 & 48
            r11 = r61
            if (r29 != 0) goto L173
            boolean r29 = r2.changed(r11)
            if (r29 == 0) goto L16f
            r18 = 32
            goto L171
        L16f:
            r18 = 16
        L171:
            r28 = r28 | r18
        L173:
            r11 = r28
            r12 = r13 & 4096(0x1000, float:5.74E-42)
            if (r12 == 0) goto L17c
            r11 = r11 | 384(0x180, float:5.38E-43)
            goto L190
        L17c:
            r1 = r14 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L190
            r1 = r62
            boolean r18 = r2.changed(r1)
            if (r18 == 0) goto L18b
            r19 = 256(0x100, float:3.59E-43)
            goto L18d
        L18b:
            r19 = 128(0x80, float:1.8E-43)
        L18d:
            r11 = r11 | r19
            goto L192
        L190:
            r1 = r62
        L192:
            r1 = r13 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L19b
            r11 = r11 | 3072(0xc00, float:4.305E-42)
            r18 = r1
            goto L1ae
        L19b:
            r18 = r1
            r1 = r14 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L1ae
            r1 = r63
            boolean r19 = r2.changed(r1)
            if (r19 == 0) goto L1ab
            r17 = 2048(0x800, float:2.87E-42)
        L1ab:
            r11 = r11 | r17
            goto L1b0
        L1ae:
            r1 = r63
        L1b0:
            r1 = r13 & 16384(0x4000, float:2.2959E-41)
            r17 = 32768(0x8000, float:4.5918E-41)
            if (r1 == 0) goto L1bc
            r11 = r11 | 24576(0x6000, float:3.4438E-41)
            r19 = r1
            goto L1d7
        L1bc:
            r19 = r1
            r1 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L1d7
            r1 = r14 & r17
            if (r1 != 0) goto L1cb
            boolean r1 = r2.changed(r0)
            goto L1cf
        L1cb:
            boolean r1 = r2.changedInstance(r0)
        L1cf:
            if (r1 == 0) goto L1d4
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L1d6
        L1d4:
            r1 = 8192(0x2000, float:1.148E-41)
        L1d6:
            r11 = r11 | r1
        L1d7:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r14
            if (r1 != 0) goto L1f2
            r1 = r13 & r17
            if (r1 != 0) goto L1eb
            r1 = r65
            boolean r28 = r2.changed(r1)
            if (r28 == 0) goto L1ed
            r28 = 131072(0x20000, float:1.83671E-40)
            goto L1ef
        L1eb:
            r1 = r65
        L1ed:
            r28 = 65536(0x10000, float:9.1835E-41)
        L1ef:
            r11 = r11 | r28
            goto L1f4
        L1f2:
            r1 = r65
        L1f4:
            r28 = 65536(0x10000, float:9.1835E-41)
            r28 = r13 & r28
            if (r28 == 0) goto L1ff
            r11 = r11 | r25
            r0 = r66
            goto L212
        L1ff:
            r25 = r14 & r25
            r0 = r66
            if (r25 != 0) goto L212
            boolean r25 = r2.changed(r0)
            if (r25 == 0) goto L20e
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto L210
        L20e:
            r25 = 524288(0x80000, float:7.34684E-40)
        L210:
            r11 = r11 | r25
        L212:
            r25 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r3 & r25
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto L251
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r11
            r1 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r1) goto L251
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L22c
            goto L251
        L22c:
            r2.skipToGroupEnd()
            r5 = r51
            r3 = r52
            r4 = r53
            r6 = r54
            r20 = r55
            r7 = r56
            r8 = r57
            r9 = r58
            r10 = r59
            r11 = r60
            r12 = r61
            r13 = r62
            r14 = r63
            r15 = r64
            r16 = r65
            r17 = r66
            goto L714
        L251:
            r2.startDefaults()
            r0 = r15 & 1
            r1 = 1
            if (r0 == 0) goto L28e
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto L260
            goto L28e
        L260:
            r2.skipToGroupEnd()
            r0 = r13 & r17
            if (r0 == 0) goto L26b
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r11 = r11 & r0
        L26b:
            r0 = r51
            r6 = r52
            r10 = r53
            r4 = r54
            r20 = r55
            r22 = r56
            r5 = r57
            r7 = r58
            r8 = r59
            r9 = r60
            r12 = r62
            r1 = r63
            r19 = r64
            r17 = r65
            r18 = r66
            r13 = r11
            r11 = r61
            goto L323
        L28e:
            if (r6 == 0) goto L295
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L297
        L295:
            r0 = r51
        L297:
            if (r10 == 0) goto L29b
            r6 = r1
            goto L29d
        L29b:
            r6 = r52
        L29d:
            if (r16 == 0) goto L2a1
            r10 = 0
            goto L2a3
        L2a1:
            r10 = r53
        L2a3:
            if (r20 == 0) goto L2a8
            r16 = 0
            goto L2aa
        L2a8:
            r16 = r54
        L2aa:
            if (r22 == 0) goto L2b3
            androidx.compose.ui.text.TextStyle$Companion r20 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r20 = r20.getDefault()
            goto L2b5
        L2b3:
            r20 = r55
        L2b5:
            if (r24 == 0) goto L2be
            androidx.compose.foundation.text.KeyboardOptions$Companion r22 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r22 = r22.getDefault()
            goto L2c0
        L2be:
            r22 = r56
        L2c0:
            if (r4 == 0) goto L2c4
            r4 = 0
            goto L2c6
        L2c4:
            r4 = r57
        L2c6:
            if (r5 == 0) goto L2cf
            androidx.compose.foundation.text.input.TextFieldLineLimits$Companion r5 = androidx.compose.foundation.text.input.TextFieldLineLimits.Companion
            androidx.compose.foundation.text.input.TextFieldLineLimits r5 = r5.getDefault()
            goto L2d1
        L2cf:
            r5 = r58
        L2d1:
            if (r7 == 0) goto L2d5
            r7 = 0
            goto L2d7
        L2d5:
            r7 = r59
        L2d7:
            if (r8 == 0) goto L2db
            r8 = 0
            goto L2dd
        L2db:
            r8 = r60
        L2dd:
            if (r9 == 0) goto L2e8
            androidx.compose.foundation.text.BasicTextFieldDefaults r9 = androidx.compose.foundation.text.BasicTextFieldDefaults.INSTANCE
            androidx.compose.ui.graphics.SolidColor r9 = r9.getCursorBrush()
            androidx.compose.ui.graphics.Brush r9 = (androidx.compose.ui.graphics.Brush) r9
            goto L2ea
        L2e8:
            r9 = r61
        L2ea:
            if (r12 == 0) goto L2ee
            r12 = 0
            goto L2f0
        L2ee:
            r12 = r62
        L2f0:
            if (r18 == 0) goto L2f5
            r18 = 0
            goto L2f7
        L2f5:
            r18 = r63
        L2f7:
            if (r19 == 0) goto L2fc
            r19 = 0
            goto L2fe
        L2fc:
            r19 = r64
        L2fe:
            r17 = r13 & r17
            r51 = r0
            if (r17 == 0) goto L30e
            r0 = 0
            androidx.compose.foundation.ScrollState r17 = androidx.compose.foundation.ScrollKt.rememberScrollState(r0, r2, r0, r1)
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r11 = r11 & r0
            goto L310
        L30e:
            r17 = r65
        L310:
            r0 = r51
            r13 = r11
            r1 = r18
            if (r28 == 0) goto L31a
            r18 = 0
            goto L31c
        L31a:
            r18 = r66
        L31c:
            r11 = r9
            r9 = r8
            r8 = r7
            r7 = r5
            r5 = r4
            r4 = r16
        L323:
            r2.endDefaults()
            boolean r24 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r24 == 0) goto L334
            r14 = 965149429(0x398702f5, float:2.575141E-4)
            java.lang.String r15 = "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:238)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r3, r13, r15)
        L334:
            androidx.compose.runtime.ProvidableCompositionLocal r14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r14 = (androidx.compose.runtime.CompositionLocal) r14
            r15 = 2023513938(0x789c5f52, float:2.5372864E34)
            r62 = r8
            java.lang.String r8 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r15, r8)
            java.lang.Object r14 = r2.consume(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.Density r14 = (androidx.compose.ui.unit.Density) r14
            androidx.compose.runtime.ProvidableCompositionLocal r24 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            r63 = r11
            r11 = r24
            androidx.compose.runtime.CompositionLocal r11 = (androidx.compose.runtime.CompositionLocal) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r15, r8)
            java.lang.Object r11 = r2.consume(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.unit.LayoutDirection r11 = (androidx.compose.ui.unit.LayoutDirection) r11
            androidx.compose.runtime.ProvidableCompositionLocal r24 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalWindowInfo()
            r64 = r11
            r11 = r24
            androidx.compose.runtime.CompositionLocal r11 = (androidx.compose.runtime.CompositionLocal) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r15, r8)
            java.lang.Object r11 = r2.consume(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.platform.WindowInfo r11 = (androidx.compose.ui.platform.WindowInfo) r11
            androidx.compose.foundation.text.input.TextFieldLineLimits$SingleLine r15 = androidx.compose.foundation.text.input.TextFieldLineLimits.SingleLine.INSTANCE
            boolean r43 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r15)
            java.lang.String r15 = "CC(remember):BasicTextField.kt#9igjgp"
            if (r9 != 0) goto L3b1
            r65 = r9
            r9 = 96938805(0x5c72b35, float:1.8729742E-35)
            r2.startReplaceGroup(r9)
            java.lang.String r9 = "245@13454L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r9)
            r9 = -1243798931(0xffffffffb5dd226d, float:-1.6475802E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r15)
            java.lang.Object r9 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r24 = androidx.compose.runtime.Composer.Companion
            r66 = r7
            java.lang.Object r7 = r24.getEmpty()
            if (r9 != r7) goto L3ab
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r2.updateRememberedValue(r9)
        L3ab:
            androidx.compose.foundation.interaction.MutableInteractionSource r9 = (androidx.compose.foundation.interaction.MutableInteractionSource) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            goto L3bb
        L3b1:
            r66 = r7
            r65 = r9
            r7 = -1243799582(0xffffffffb5dd1fe2, float:-1.6475062E-6)
            r2.startReplaceGroup(r7)
        L3bb:
            r2.endReplaceGroup()
            if (r43 == 0) goto L3c3
            androidx.compose.foundation.gestures.Orientation r7 = androidx.compose.foundation.gestures.Orientation.Horizontal
            goto L3c5
        L3c3:
            androidx.compose.foundation.gestures.Orientation r7 = androidx.compose.foundation.gestures.Orientation.Vertical
        L3c5:
            r24 = r7
            r7 = r9
            androidx.compose.foundation.interaction.InteractionSource r7 = (androidx.compose.foundation.interaction.InteractionSource) r7
            r45 = r0
            r0 = 0
            androidx.compose.runtime.State r25 = androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState(r7, r2, r0)
            java.lang.Object r25 = r25.getValue()
            java.lang.Boolean r25 = (java.lang.Boolean) r25
            boolean r37 = r25.booleanValue()
            androidx.compose.runtime.State r7 = androidx.compose.foundation.interaction.HoverInteractionKt.collectIsHoveredAsState(r7, r2, r0)
            java.lang.Object r0 = r7.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            boolean r7 = r11.isWindowFocused()
            r11 = -1243786909(0xffffffffb5dd5163, float:-1.648947E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r11, r15)
            r11 = r3 & 14
            r38 = r0
            r0 = 4
            if (r11 != r0) goto L3fc
            r0 = 1
            goto L3fd
        L3fc:
            r0 = 0
        L3fd:
            r11 = r13 & 896(0x380, float:1.256E-42)
            r27 = r9
            r9 = 256(0x100, float:3.59E-43)
            if (r11 != r9) goto L407
            r9 = 1
            goto L408
        L407:
            r9 = 0
        L408:
            r0 = r0 | r9
            r9 = r13 & 7168(0x1c00, float:1.0045E-41)
            r11 = 2048(0x800, float:2.87E-42)
            if (r9 != r11) goto L411
            r9 = 1
            goto L412
        L411:
            r9 = 0
        L412:
            r0 = r0 | r9
            java.lang.Object r9 = r2.rememberedValue()
            if (r0 != 0) goto L425
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r9 != r0) goto L422
            goto L425
        L422:
            r11 = r50
            goto L43b
        L425:
            if (r12 != 0) goto L430
            androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation r0 = androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation.INSTANCE
            if (r43 == 0) goto L42c
            goto L42d
        L42c:
            r0 = 0
        L42d:
            androidx.compose.foundation.text.input.internal.CodepointTransformation r0 = (androidx.compose.foundation.text.input.internal.CodepointTransformation) r0
            goto L431
        L430:
            r0 = r12
        L431:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r9 = new androidx.compose.foundation.text.input.internal.TransformedTextFieldState
            r11 = r50
            r9.<init>(r11, r4, r0, r1)
            r2.updateRememberedValue(r9)
        L43b:
            r0 = r9
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = (androidx.compose.foundation.text.input.internal.TransformedTextFieldState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r9 = -1243755818(0xffffffffb5ddcad6, float:-1.6524816E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r15)
            boolean r9 = r2.changed(r0)
            r46 = r1
            java.lang.Object r1 = r2.rememberedValue()
            if (r9 != 0) goto L45b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r1 != r9) goto L463
        L45b:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = new androidx.compose.foundation.text.input.internal.TextLayoutState
            r1.<init>()
            r2.updateRememberedValue(r1)
        L463:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = (androidx.compose.foundation.text.input.internal.TextLayoutState) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r9 = -1243752821(0xffffffffb5ddd68b, float:-1.6528223E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r15)
            boolean r9 = r2.changed(r0)
            java.lang.Object r11 = r2.rememberedValue()
            if (r9 != 0) goto L480
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r11 != r9) goto L49f
        L480:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r11 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState
            if (r37 == 0) goto L488
            if (r7 == 0) goto L488
            r9 = 1
            goto L489
        L488:
            r9 = 0
        L489:
            r51 = r11
            r52 = r0
            r53 = r1
            r54 = r14
            r55 = r6
            r56 = r10
            r57 = r9
            r58 = r18
            r51.<init>(r52, r53, r54, r55, r56, r57, r58)
            r2.updateRememberedValue(r11)
        L49f:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r11 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ProvidableCompositionLocal r9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalHapticFeedback()
            androidx.compose.runtime.CompositionLocal r9 = (androidx.compose.runtime.CompositionLocal) r9
            r47 = r12
            r12 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r8)
            java.lang.Object r9 = r2.consume(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.hapticfeedback.HapticFeedback r9 = (androidx.compose.ui.hapticfeedback.HapticFeedback) r9
            androidx.compose.runtime.ProvidableCompositionLocal r28 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalClipboardManager()
            r39 = r7
            r7 = r28
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r8)
            java.lang.Object r7 = r2.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.platform.ClipboardManager r7 = (androidx.compose.ui.platform.ClipboardManager) r7
            androidx.compose.runtime.ProvidableCompositionLocal r28 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalTextToolbar()
            r48 = r5
            r5 = r28
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r8)
            java.lang.Object r5 = r2.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.ui.platform.TextToolbar r5 = (androidx.compose.ui.platform.TextToolbar) r5
            r8 = -1243735026(0xffffffffb5de1c0e, float:-1.6548454E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r15)
            boolean r8 = r2.changed(r0)
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r3
            r40 = r1
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r12 != r1) goto L4fd
            r1 = 1
            goto L4fe
        L4fd:
            r1 = 0
        L4fe:
            r1 = r1 | r8
            boolean r8 = r2.changedInstance(r11)
            r1 = r1 | r8
            boolean r8 = r2.changedInstance(r9)
            r1 = r1 | r8
            boolean r8 = r2.changedInstance(r7)
            r1 = r1 | r8
            boolean r8 = r2.changedInstance(r5)
            r1 = r1 | r8
            boolean r8 = r2.changed(r14)
            r1 = r1 | r8
            r8 = r3 & 896(0x380, float:1.256E-42)
            r12 = 256(0x100, float:3.59E-43)
            if (r8 != r12) goto L520
            r8 = 1
            goto L521
        L520:
            r8 = 0
        L521:
            r1 = r1 | r8
            r8 = r3 & 7168(0x1c00, float:1.0045E-41)
            r12 = 2048(0x800, float:2.87E-42)
            if (r8 != r12) goto L52a
            r8 = 1
            goto L52b
        L52a:
            r8 = 0
        L52b:
            r1 = r1 | r8
            r8 = 3670016(0x380000, float:5.142788E-39)
            r8 = r8 & r13
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r8 != r12) goto L535
            r8 = 1
            goto L536
        L535:
            r8 = 0
        L536:
            r1 = r1 | r8
            java.lang.Object r8 = r2.rememberedValue()
            if (r1 != 0) goto L545
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r8 != r1) goto L566
        L545:
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$2$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$2$1
            r51 = r1
            r52 = r0
            r53 = r4
            r54 = r11
            r55 = r9
            r56 = r7
            r57 = r5
            r58 = r14
            r59 = r6
            r60 = r10
            r61 = r18
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61)
            r8 = r1
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            r2.updateRememberedValue(r8)
        L566:
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r1 = 0
            androidx.compose.runtime.EffectsKt.SideEffect(r8, r2, r1)
            r1 = -1243717287(0xffffffffb5de6159, float:-1.6568621E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r15)
            boolean r1 = r2.changedInstance(r11)
            java.lang.Object r5 = r2.rememberedValue()
            if (r1 != 0) goto L587
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L592
        L587:
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$3$1
            r1.<init>(r11)
            r5 = r1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r2.updateRememberedValue(r5)
        L592:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r1 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r11, r5, r2, r1)
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier
            r51 = r1
            r52 = r0
            r53 = r40
            r54 = r11
            r55 = r4
            r56 = r6
            r57 = r10
            r58 = r22
            r59 = r48
            r60 = r43
            r61 = r27
            r51.<init>(r52, r53, r54, r55, r56, r57, r58, r59, r60, r61)
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r5 = r45
            androidx.compose.ui.Modifier r1 = r5.then(r1)
            r9 = r27
            androidx.compose.ui.Modifier r28 = androidx.compose.foundation.FocusableKt.focusable(r1, r6, r9)
            r29 = r17
            androidx.compose.foundation.gestures.ScrollableState r29 = (androidx.compose.foundation.gestures.ScrollableState) r29
            if (r6 == 0) goto L5d5
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r1 = r11.getDirectDragGestureInitiator()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r7 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
            if (r1 != r7) goto L5d5
            r31 = 1
            goto L5d7
        L5d5:
            r31 = 0
        L5d7:
            androidx.compose.foundation.gestures.ScrollableDefaults r1 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            r7 = r64
            r8 = r24
            r12 = 0
            boolean r32 = r1.reverseDirection(r7, r8, r12)
            r35 = 16
            r36 = 0
            r33 = 0
            r30 = r8
            r34 = r9
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(r28, r29, r30, r31, r32, r33, r34, r35, r36)
            androidx.compose.ui.input.pointer.PointerIcon r7 = androidx.compose.foundation.text.TextPointerIcon_androidKt.getTextPointerIcon()
            r9 = 2
            r12 = 0
            r13 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.PointerIconKt.pointerHoverIcon$default(r1, r7, r13, r9, r12)
            r7 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r9 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r7, r9)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getTopStart()
            r9 = 1
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r9)
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r12 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r9, r12)
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r13)
            androidx.compose.runtime.CompositionLocalMap r12 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r14, r15)
            androidx.compose.runtime.Applier r14 = r2.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto L63b
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L63b:
            r2.startReusableNode()
            boolean r14 = r2.getInserting()
            if (r14 == 0) goto L648
            r2.createNode(r13)
            goto L64b
        L648:
            r2.useNode()
        L64b:
            androidx.compose.runtime.Composer r13 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r7, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r12, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r12 = r13.getInserting()
            if (r12 != 0) goto L67b
            java.lang.Object r12 = r13.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r9)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r14)
            if (r12 != 0) goto L689
        L67b:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            r13.updateRememberedValue(r12)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r13.apply(r9, r7)
        L689:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r1, r7)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r7 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r7)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            r1 = 1236622543(0x49b55ccf, float:1485721.9)
            java.lang.String r7 = "C343@17621L2973,343@17571L3023:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r7)
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$4$1
            r28 = r1
            r29 = r19
            r30 = r66
            r31 = r40
            r32 = r20
            r33 = r37
            r34 = r39
            r35 = r38
            r36 = r0
            r37 = r11
            r38 = r63
            r39 = r6
            r40 = r10
            r41 = r17
            r42 = r8
            r44 = r62
            r28.<init>(r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44)
            r0 = 54
            r7 = -673241599(0xffffffffd7df2601, float:-4.9070864E14)
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r8, r1, r2, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r1 = r3 >> 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | 384(0x180, float:5.38E-43)
            androidx.compose.foundation.text.ContextMenu_androidKt.ContextMenuArea(r11, r6, r0, r2, r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L6fb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6fb:
            r12 = r63
            r11 = r65
            r9 = r66
            r3 = r6
            r16 = r17
            r17 = r18
            r15 = r19
            r7 = r22
            r14 = r46
            r13 = r47
            r8 = r48
            r6 = r4
            r4 = r10
            r10 = r62
        L714:
            androidx.compose.runtime.ScopeUpdateScope r2 = r2.endRestartGroup()
            if (r2 == 0) goto L738
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$5 r21 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$5
            r0 = r21
            r1 = r50
            r49 = r2
            r2 = r5
            r5 = r6
            r6 = r20
            r18 = r68
            r19 = r69
            r20 = r70
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r0 = r21
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r49
            r1.updateScope(r0)
        L738:
            return
    }

    public static final void BasicTextField(androidx.compose.ui.text.input.TextFieldValue r36, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r37, androidx.compose.ui.Modifier r38, boolean r39, boolean r40, androidx.compose.ui.text.TextStyle r41, androidx.compose.foundation.text.KeyboardOptions r42, androidx.compose.foundation.text.KeyboardActions r43, boolean r44, int r45, int r46, androidx.compose.ui.text.input.VisualTransformation r47, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r48, androidx.compose.foundation.interaction.MutableInteractionSource r49, androidx.compose.ui.graphics.Brush r50, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, androidx.compose.runtime.Composer r52, int r53, int r54, int r55) {
            r15 = r36
            r14 = r37
            r13 = r53
            r12 = r54
            r11 = r55
            r0 = 1804514146(0x6b8eb362, float:3.4502916E26)
            r1 = r52
            androidx.compose.runtime.Composer r10 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(BasicTextField)P(14,10,8,2,11,13,5,4,12,6,7,15,9,3)766@39969L90,764@39907L740:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 1
            if (r1 == 0) goto L1f
            r1 = r13 | 6
            goto L2f
        L1f:
            r1 = r13 & 6
            if (r1 != 0) goto L2e
            boolean r1 = r10.changed(r15)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r13
            goto L2f
        L2e:
            r1 = r13
        L2f:
            r4 = r11 & 2
            if (r4 == 0) goto L36
            r1 = r1 | 48
            goto L46
        L36:
            r4 = r13 & 48
            if (r4 != 0) goto L46
            boolean r4 = r10.changedInstance(r14)
            if (r4 == 0) goto L43
            r4 = 32
            goto L45
        L43:
            r4 = 16
        L45:
            r1 = r1 | r4
        L46:
            r4 = r11 & 4
            if (r4 == 0) goto L4d
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L61
        L4d:
            r9 = r13 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L61
            r9 = r38
            boolean r16 = r10.changed(r9)
            if (r16 == 0) goto L5c
            r16 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r16 = 128(0x80, float:1.8E-43)
        L5e:
            r1 = r1 | r16
            goto L63
        L61:
            r9 = r38
        L63:
            r16 = r11 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L6e
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6e:
            r2 = r13 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L82
            r2 = r39
            boolean r19 = r10.changed(r2)
            if (r19 == 0) goto L7d
            r19 = r17
            goto L7f
        L7d:
            r19 = r18
        L7f:
            r1 = r1 | r19
            goto L84
        L82:
            r2 = r39
        L84:
            r19 = r11 & 16
            r20 = 16384(0x4000, float:2.2959E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r19 == 0) goto L8f
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto La3
        L8f:
            r5 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto La3
            r5 = r40
            boolean r23 = r10.changed(r5)
            if (r23 == 0) goto L9e
            r23 = r20
            goto La0
        L9e:
            r23 = r21
        La0:
            r1 = r1 | r23
            goto La5
        La3:
            r5 = r40
        La5:
            r23 = r11 & 32
            r24 = 65536(0x10000, float:9.1835E-41)
            r25 = 196608(0x30000, float:2.75506E-40)
            if (r23 == 0) goto Lb2
            r1 = r1 | r25
            r7 = r41
            goto Lc5
        Lb2:
            r26 = r13 & r25
            r7 = r41
            if (r26 != 0) goto Lc5
            boolean r27 = r10.changed(r7)
            if (r27 == 0) goto Lc1
            r27 = 131072(0x20000, float:1.83671E-40)
            goto Lc3
        Lc1:
            r27 = r24
        Lc3:
            r1 = r1 | r27
        Lc5:
            r27 = r11 & 64
            r28 = 1572864(0x180000, float:2.204052E-39)
            if (r27 == 0) goto Ld0
            r1 = r1 | r28
            r8 = r42
            goto Le3
        Ld0:
            r28 = r13 & r28
            r8 = r42
            if (r28 != 0) goto Le3
            boolean r29 = r10.changed(r8)
            if (r29 == 0) goto Ldf
            r29 = 1048576(0x100000, float:1.469368E-39)
            goto Le1
        Ldf:
            r29 = 524288(0x80000, float:7.34684E-40)
        Le1:
            r1 = r1 | r29
        Le3:
            r6 = r11 & 128(0x80, float:1.8E-43)
            r30 = 12582912(0xc00000, float:1.7632415E-38)
            if (r6 == 0) goto Lee
            r1 = r1 | r30
            r3 = r43
            goto L101
        Lee:
            r30 = r13 & r30
            r3 = r43
            if (r30 != 0) goto L101
            boolean r31 = r10.changed(r3)
            if (r31 == 0) goto Lfd
            r31 = 8388608(0x800000, float:1.1754944E-38)
            goto Lff
        Lfd:
            r31 = 4194304(0x400000, float:5.877472E-39)
        Lff:
            r1 = r1 | r31
        L101:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r32 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L10c
            r1 = r1 | r32
            r2 = r44
            goto L11f
        L10c:
            r32 = r13 & r32
            r2 = r44
            if (r32 != 0) goto L11f
            boolean r32 = r10.changed(r2)
            if (r32 == 0) goto L11b
            r32 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11d
        L11b:
            r32 = 33554432(0x2000000, float:9.403955E-38)
        L11d:
            r1 = r1 | r32
        L11f:
            r32 = 805306368(0x30000000, float:4.656613E-10)
            r32 = r13 & r32
            if (r32 != 0) goto L13b
            r2 = r11 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L134
            r2 = r45
            boolean r32 = r10.changed(r2)
            if (r32 == 0) goto L136
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto L138
        L134:
            r2 = r45
        L136:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        L138:
            r1 = r1 | r32
            goto L13d
        L13b:
            r2 = r45
        L13d:
            r2 = r11 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L146
            r32 = r12 | 6
            r3 = r46
            goto L15c
        L146:
            r32 = r12 & 6
            r3 = r46
            if (r32 != 0) goto L15a
            boolean r32 = r10.changed(r3)
            if (r32 == 0) goto L155
            r32 = 4
            goto L157
        L155:
            r32 = 2
        L157:
            r32 = r12 | r32
            goto L15c
        L15a:
            r32 = r12
        L15c:
            r3 = r11 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L163
            r32 = r32 | 48
            goto L176
        L163:
            r33 = r12 & 48
            r5 = r47
            if (r33 != 0) goto L176
            boolean r33 = r10.changed(r5)
            if (r33 == 0) goto L172
            r22 = 32
            goto L174
        L172:
            r22 = 16
        L174:
            r32 = r32 | r22
        L176:
            r5 = r32
            r7 = r11 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L17f
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L193
        L17f:
            r8 = r12 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L193
            r8 = r48
            boolean r22 = r10.changedInstance(r8)
            if (r22 == 0) goto L18e
            r28 = 256(0x100, float:3.59E-43)
            goto L190
        L18e:
            r28 = 128(0x80, float:1.8E-43)
        L190:
            r5 = r5 | r28
            goto L195
        L193:
            r8 = r48
        L195:
            r8 = r11 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L19c
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L1ae
        L19c:
            r9 = r12 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L1ae
            r9 = r49
            boolean r22 = r10.changed(r9)
            if (r22 == 0) goto L1a9
            goto L1ab
        L1a9:
            r17 = r18
        L1ab:
            r5 = r5 | r17
            goto L1b0
        L1ae:
            r9 = r49
        L1b0:
            r9 = r11 & 16384(0x4000, float:2.2959E-41)
            if (r9 == 0) goto L1b7
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto L1c9
        L1b7:
            r14 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L1c9
            r14 = r50
            boolean r17 = r10.changed(r14)
            if (r17 == 0) goto L1c4
            goto L1c6
        L1c4:
            r20 = r21
        L1c6:
            r5 = r5 | r20
            goto L1cb
        L1c9:
            r14 = r50
        L1cb:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r11 & r17
            if (r17 == 0) goto L1d7
            r5 = r5 | r25
            r12 = r51
            goto L1e7
        L1d7:
            r18 = r12 & r25
            r12 = r51
            if (r18 != 0) goto L1e7
            boolean r18 = r10.changedInstance(r12)
            if (r18 == 0) goto L1e5
            r24 = 131072(0x20000, float:1.83671E-40)
        L1e5:
            r5 = r5 | r24
        L1e7:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r12 = r1 & r18
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r12 != r14) goto L224
            r12 = 74899(0x12493, float:1.04956E-40)
            r12 = r12 & r5
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r12 != r14) goto L224
            boolean r12 = r10.getSkipping()
            if (r12 != 0) goto L201
            goto L224
        L201:
            r10.skipToGroupEnd()
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r11 = r46
            r12 = r47
            r13 = r48
            r14 = r49
            r15 = r50
            r16 = r51
            r29 = r10
            r10 = r45
            goto L3fc
        L224:
            r10.startDefaults()
            r12 = r13 & 1
            r18 = 1
            if (r12 == 0) goto L25e
            boolean r12 = r10.getDefaultsInvalid()
            if (r12 == 0) goto L234
            goto L25e
        L234:
            r10.skipToGroupEnd()
            r0 = r11 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L23f
            r0 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r0
        L23f:
            r20 = r38
            r21 = r39
            r22 = r40
            r23 = r41
            r14 = r42
            r24 = r43
            r12 = r44
            r25 = r45
            r26 = r46
            r27 = r47
            r28 = r48
            r32 = r49
            r33 = r50
            r34 = r51
            r0 = r1
            goto L31e
        L25e:
            if (r4 == 0) goto L265
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L267
        L265:
            r4 = r38
        L267:
            if (r16 == 0) goto L26c
            r12 = r18
            goto L26e
        L26c:
            r12 = r39
        L26e:
            if (r19 == 0) goto L273
            r16 = 0
            goto L275
        L273:
            r16 = r40
        L275:
            if (r23 == 0) goto L27e
            androidx.compose.ui.text.TextStyle$Companion r19 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r19 = r19.getDefault()
            goto L280
        L27e:
            r19 = r41
        L280:
            if (r27 == 0) goto L289
            androidx.compose.foundation.text.KeyboardOptions$Companion r20 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r20 = r20.getDefault()
            goto L28b
        L289:
            r20 = r42
        L28b:
            if (r6 == 0) goto L294
            androidx.compose.foundation.text.KeyboardActions$Companion r6 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r6 = r6.getDefault()
            goto L296
        L294:
            r6 = r43
        L296:
            if (r0 == 0) goto L29a
            r0 = 0
            goto L29c
        L29a:
            r0 = r44
        L29c:
            r14 = r11 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L2ae
            if (r0 == 0) goto L2a5
            r14 = r18
            goto L2a8
        L2a5:
            r14 = 2147483647(0x7fffffff, float:NaN)
        L2a8:
            r21 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r21
            goto L2b0
        L2ae:
            r14 = r45
        L2b0:
            if (r2 == 0) goto L2b5
            r2 = r18
            goto L2b7
        L2b5:
            r2 = r46
        L2b7:
            if (r3 == 0) goto L2c0
            androidx.compose.ui.text.input.VisualTransformation$Companion r3 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r3 = r3.getNone()
            goto L2c2
        L2c0:
            r3 = r47
        L2c2:
            if (r7 == 0) goto L2c9
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$10 r7 = androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$10.INSTANCE
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            goto L2cb
        L2c9:
            r7 = r48
        L2cb:
            if (r8 == 0) goto L2cf
            r8 = 0
            goto L2d1
        L2cf:
            r8 = r49
        L2d1:
            if (r9 == 0) goto L2e9
            androidx.compose.ui.graphics.SolidColor r9 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.ui.graphics.Color$Companion r21 = androidx.compose.ui.graphics.Color.Companion
            r38 = r0
            r39 = r1
            long r0 = r21.m3866getBlack0d7_KjU()
            r40 = r2
            r2 = 0
            r9.<init>(r0, r2)
            r0 = r9
            androidx.compose.ui.graphics.Brush r0 = (androidx.compose.ui.graphics.Brush) r0
            goto L2f1
        L2e9:
            r38 = r0
            r39 = r1
            r40 = r2
            r0 = r50
        L2f1:
            if (r17 == 0) goto L300
            androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt r1 = androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.INSTANCE
            kotlin.jvm.functions.Function3 r1 = r1.m988getLambda2$foundation_release()
            r26 = r40
            r33 = r0
            r34 = r1
            goto L306
        L300:
            r26 = r40
            r34 = r51
            r33 = r0
        L306:
            r27 = r3
            r24 = r6
            r28 = r7
            r32 = r8
            r21 = r12
            r25 = r14
            r22 = r16
            r23 = r19
            r14 = r20
            r12 = r38
            r0 = r39
            r20 = r4
        L31e:
            r10.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L32f
            java.lang.String r1 = "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:763)"
            r2 = 1804514146(0x6b8eb362, float:3.4502916E26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r5, r1)
        L32f:
            androidx.compose.ui.text.input.ImeOptions r16 = r14.toImeOptions$foundation_release(r12)
            r8 = r12 ^ 1
            if (r12 == 0) goto L33a
            r31 = r18
            goto L33c
        L33a:
            r31 = r26
        L33c:
            if (r12 == 0) goto L341
            r9 = r18
            goto L343
        L341:
            r9 = r25
        L343:
            r1 = -1242950400(0xffffffffb5ea1500, float:-1.744047E-6)
            java.lang.String r2 = "CC(remember):BasicTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r2)
            r1 = r0 & 14
            r2 = 4
            if (r1 != r2) goto L353
            r1 = r18
            goto L354
        L353:
            r1 = 0
        L354:
            r2 = r0 & 112(0x70, float:1.57E-43)
            r3 = 32
            if (r2 != r3) goto L35b
            goto L35d
        L35b:
            r18 = 0
        L35d:
            r1 = r1 | r18
            java.lang.Object r2 = r10.rememberedValue()
            if (r1 != 0) goto L371
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L36e
            goto L371
        L36e:
            r7 = r37
            goto L37e
        L371:
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$11$1
            r7 = r37
            r1.<init>(r15, r7)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r10.updateRememberedValue(r2)
        L37e:
            r1 = r2
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r2 = r0 & 910(0x38e, float:1.275E-42)
            int r3 = r0 >> 6
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r3
            int r3 = r5 << 9
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r3
            r2 = r2 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r3
            r2 = r2 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r3
            r2 = r2 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r3 & r4
            r17 = r2 | r3
            int r2 = r0 >> 15
            r2 = r2 & 896(0x380, float:1.256E-42)
            r3 = r0 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r3
            r0 = r0 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r5
            r18 = r0 | r2
            r19 = 0
            r0 = r36
            r2 = r20
            r3 = r23
            r4 = r27
            r5 = r28
            r6 = r32
            r7 = r33
            r29 = r10
            r10 = r31
            r11 = r16
            r30 = r12
            r12 = r24
            r13 = r21
            r31 = r14
            r14 = r22
            r15 = r34
            r16 = r29
            androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3e0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3e0:
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r8 = r24
            r10 = r25
            r11 = r26
            r12 = r27
            r13 = r28
            r9 = r30
            r7 = r31
            r14 = r32
            r15 = r33
            r16 = r34
        L3fc:
            androidx.compose.runtime.ScopeUpdateScope r2 = r29.endRestartGroup()
            if (r2 == 0) goto L41e
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$12 r20 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$12
            r0 = r20
            r1 = r36
            r35 = r2
            r2 = r37
            r17 = r53
            r18 = r54
            r19 = r55
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = r20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r35
            r1.updateScope(r0)
        L41e:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ void BasicTextField(androidx.compose.ui.text.input.TextFieldValue r40, kotlin.jvm.functions.Function1 r41, androidx.compose.ui.Modifier r42, boolean r43, boolean r44, androidx.compose.ui.text.TextStyle r45, androidx.compose.foundation.text.KeyboardOptions r46, androidx.compose.foundation.text.KeyboardActions r47, boolean r48, int r49, androidx.compose.ui.text.input.VisualTransformation r50, kotlin.jvm.functions.Function1 r51, androidx.compose.foundation.interaction.MutableInteractionSource r52, androidx.compose.ui.graphics.Brush r53, kotlin.jvm.functions.Function3 r54, androidx.compose.runtime.Composer r55, int r56, int r57, int r58) {
            r15 = r56
            r14 = r57
            r13 = r58
            r0 = -560482651(0xffffffffde97b6a5, float:-5.4660533E18)
            r1 = r55
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BasicTextField)P(13,9,7,2,10,12,5,4,11,6,14,8,3)843@42862L39,848@43102L579:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1e
            r2 = r15 | 6
            r5 = r2
            r2 = r40
            goto L32
        L1e:
            r2 = r15 & 6
            if (r2 != 0) goto L2f
            r2 = r40
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r15
            goto L32
        L2f:
            r2 = r40
            r5 = r15
        L32:
            r6 = r13 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r6 = r15 & 48
            if (r6 != 0) goto L4c
            r6 = r41
            boolean r9 = r1.changedInstance(r6)
            if (r9 == 0) goto L48
            r9 = 32
            goto L4a
        L48:
            r9 = 16
        L4a:
            r5 = r5 | r9
            goto L4e
        L4c:
            r6 = r41
        L4e:
            r9 = r13 & 4
            if (r9 == 0) goto L55
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L69
        L55:
            r12 = r15 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L69
            r12 = r42
            boolean r16 = r1.changed(r12)
            if (r16 == 0) goto L64
            r16 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r16 = 128(0x80, float:1.8E-43)
        L66:
            r5 = r5 | r16
            goto L6b
        L69:
            r12 = r42
        L6b:
            r16 = r13 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L76
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L8a
        L76:
            r3 = r15 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L8a
            r3 = r43
            boolean r19 = r1.changed(r3)
            if (r19 == 0) goto L85
            r19 = r17
            goto L87
        L85:
            r19 = r18
        L87:
            r5 = r5 | r19
            goto L8c
        L8a:
            r3 = r43
        L8c:
            r19 = r13 & 16
            r20 = 16384(0x4000, float:2.2959E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r19 == 0) goto L97
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto Lab
        L97:
            r4 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto Lab
            r4 = r44
            boolean r23 = r1.changed(r4)
            if (r23 == 0) goto La6
            r23 = r20
            goto La8
        La6:
            r23 = r21
        La8:
            r5 = r5 | r23
            goto Lad
        Lab:
            r4 = r44
        Lad:
            r23 = r13 & 32
            r24 = 196608(0x30000, float:2.75506E-40)
            if (r23 == 0) goto Lb8
            r5 = r5 | r24
            r7 = r45
            goto Lcb
        Lb8:
            r24 = r15 & r24
            r7 = r45
            if (r24 != 0) goto Lcb
            boolean r25 = r1.changed(r7)
            if (r25 == 0) goto Lc7
            r25 = 131072(0x20000, float:1.83671E-40)
            goto Lc9
        Lc7:
            r25 = 65536(0x10000, float:9.1835E-41)
        Lc9:
            r5 = r5 | r25
        Lcb:
            r25 = r13 & 64
            r26 = 1572864(0x180000, float:2.204052E-39)
            if (r25 == 0) goto Ld6
            r5 = r5 | r26
            r8 = r46
            goto Le9
        Ld6:
            r26 = r15 & r26
            r8 = r46
            if (r26 != 0) goto Le9
            boolean r27 = r1.changed(r8)
            if (r27 == 0) goto Le5
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Le7
        Le5:
            r27 = 524288(0x80000, float:7.34684E-40)
        Le7:
            r5 = r5 | r27
        Le9:
            r10 = r13 & 128(0x80, float:1.8E-43)
            r28 = 12582912(0xc00000, float:1.7632415E-38)
            if (r10 == 0) goto Lf4
            r5 = r5 | r28
            r11 = r47
            goto L107
        Lf4:
            r28 = r15 & r28
            r11 = r47
            if (r28 != 0) goto L107
            boolean r29 = r1.changed(r11)
            if (r29 == 0) goto L103
            r29 = 8388608(0x800000, float:1.1754944E-38)
            goto L105
        L103:
            r29 = 4194304(0x400000, float:5.877472E-39)
        L105:
            r5 = r5 | r29
        L107:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r30 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L112
            r5 = r5 | r30
            r2 = r48
            goto L125
        L112:
            r30 = r15 & r30
            r2 = r48
            if (r30 != 0) goto L125
            boolean r30 = r1.changed(r2)
            if (r30 == 0) goto L121
            r30 = 67108864(0x4000000, float:1.5046328E-36)
            goto L123
        L121:
            r30 = 33554432(0x2000000, float:9.403955E-38)
        L123:
            r5 = r5 | r30
        L125:
            r2 = r13 & 512(0x200, float:7.17E-43)
            r30 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L130
            r5 = r5 | r30
            r3 = r49
            goto L143
        L130:
            r30 = r15 & r30
            r3 = r49
            if (r30 != 0) goto L143
            boolean r30 = r1.changed(r3)
            if (r30 == 0) goto L13f
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            goto L141
        L13f:
            r30 = 268435456(0x10000000, float:2.524355E-29)
        L141:
            r5 = r5 | r30
        L143:
            r3 = r13 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L14c
            r22 = r14 | 6
            r4 = r50
            goto L162
        L14c:
            r30 = r14 & 6
            r4 = r50
            if (r30 != 0) goto L160
            boolean r30 = r1.changed(r4)
            if (r30 == 0) goto L15b
            r22 = 4
            goto L15d
        L15b:
            r22 = 2
        L15d:
            r22 = r14 | r22
            goto L162
        L160:
            r22 = r14
        L162:
            r4 = r13 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L169
            r22 = r22 | 48
            goto L17c
        L169:
            r30 = r14 & 48
            r6 = r51
            if (r30 != 0) goto L17c
            boolean r30 = r1.changedInstance(r6)
            if (r30 == 0) goto L178
            r24 = 32
            goto L17a
        L178:
            r24 = 16
        L17a:
            r22 = r22 | r24
        L17c:
            r6 = r22
            r7 = r13 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L185
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L199
        L185:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L199
            r8 = r52
            boolean r22 = r1.changed(r8)
            if (r22 == 0) goto L194
            r27 = 256(0x100, float:3.59E-43)
            goto L196
        L194:
            r27 = 128(0x80, float:1.8E-43)
        L196:
            r6 = r6 | r27
            goto L19b
        L199:
            r8 = r52
        L19b:
            r8 = r13 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L1a2
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L1b4
        L1a2:
            r11 = r14 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b4
            r11 = r53
            boolean r22 = r1.changed(r11)
            if (r22 == 0) goto L1af
            goto L1b1
        L1af:
            r17 = r18
        L1b1:
            r6 = r6 | r17
            goto L1b6
        L1b4:
            r11 = r53
        L1b6:
            r11 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1bd
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
            goto L1cf
        L1bd:
            r12 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L1cf
            r12 = r54
            boolean r17 = r1.changedInstance(r12)
            if (r17 == 0) goto L1ca
            goto L1cc
        L1ca:
            r20 = r21
        L1cc:
            r6 = r6 | r20
            goto L1d1
        L1cf:
            r12 = r54
        L1d1:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r12 = r5 & r17
            r13 = 306783378(0x12492492, float:6.3469493E-28)
            if (r12 != r13) goto L209
            r12 = r6 & 9363(0x2493, float:1.312E-41)
            r13 = 9362(0x2492, float:1.3119E-41)
            if (r12 != r13) goto L209
            boolean r12 = r1.getSkipping()
            if (r12 != 0) goto L1e8
            goto L209
        L1e8:
            r1.skipToGroupEnd()
            r3 = r42
            r4 = r43
            r5 = r44
            r6 = r45
            r7 = r46
            r8 = r47
            r9 = r48
            r10 = r49
            r11 = r50
            r12 = r51
            r13 = r52
            r14 = r53
            r15 = r54
            r55 = r1
            goto L318
        L209:
            if (r9 == 0) goto L210
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            goto L212
        L210:
            r9 = r42
        L212:
            if (r16 == 0) goto L216
            r12 = 1
            goto L218
        L216:
            r12 = r43
        L218:
            if (r19 == 0) goto L21c
            r13 = 0
            goto L21e
        L21c:
            r13 = r44
        L21e:
            if (r23 == 0) goto L229
            androidx.compose.ui.text.TextStyle$Companion r16 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r16 = r16.getDefault()
            r36 = r16
            goto L22b
        L229:
            r36 = r45
        L22b:
            if (r25 == 0) goto L236
            androidx.compose.foundation.text.KeyboardOptions$Companion r16 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r16 = r16.getDefault()
            r37 = r16
            goto L238
        L236:
            r37 = r46
        L238:
            if (r10 == 0) goto L241
            androidx.compose.foundation.text.KeyboardActions$Companion r10 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r10 = r10.getDefault()
            goto L243
        L241:
            r10 = r47
        L243:
            if (r0 == 0) goto L247
            r0 = 0
            goto L249
        L247:
            r0 = r48
        L249:
            if (r2 == 0) goto L24f
            r2 = 2147483647(0x7fffffff, float:NaN)
            goto L251
        L24f:
            r2 = r49
        L251:
            if (r3 == 0) goto L25a
            androidx.compose.ui.text.input.VisualTransformation$Companion r3 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r3 = r3.getNone()
            goto L25c
        L25a:
            r3 = r50
        L25c:
            if (r4 == 0) goto L263
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$16 r4 = androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$16.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            goto L265
        L263:
            r4 = r51
        L265:
            if (r7 == 0) goto L288
            r7 = -1242857875(0xffffffffb5eb7e6d, float:-1.7545659E-6)
            java.lang.String r14 = "CC(remember):BasicTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r14)
            java.lang.Object r7 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r7 != r14) goto L282
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r7)
        L282:
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = (androidx.compose.foundation.interaction.MutableInteractionSource) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            goto L28a
        L288:
            r7 = r52
        L28a:
            if (r8 == 0) goto L29e
            androidx.compose.ui.graphics.SolidColor r8 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.ui.graphics.Color$Companion r14 = androidx.compose.ui.graphics.Color.Companion
            long r14 = r14.m3866getBlack0d7_KjU()
            r55 = r1
            r1 = 0
            r8.<init>(r14, r1)
            r1 = r8
            androidx.compose.ui.graphics.Brush r1 = (androidx.compose.ui.graphics.Brush) r1
            goto L2a2
        L29e:
            r55 = r1
            r1 = r53
        L2a2:
            if (r11 == 0) goto L2ab
            androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt r8 = androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.INSTANCE
            kotlin.jvm.functions.Function3 r8 = r8.m990getLambda4$foundation_release()
            goto L2ad
        L2ab:
            r8 = r54
        L2ad:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L2bb
            java.lang.String r11 = "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:847)"
            r14 = -560482651(0xffffffffde97b6a5, float:-5.4660533E18)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r5, r6, r11)
        L2bb:
            r11 = 2147483646(0x7ffffffe, float:NaN)
            r33 = r5 & r11
            int r5 = r6 << 3
            r6 = r5 & 112(0x70, float:1.57E-43)
            r6 = r6 | 6
            r11 = r5 & 896(0x380, float:1.256E-42)
            r6 = r6 | r11
            r11 = r5 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r5
            r6 = r6 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r11
            r34 = r6 | r5
            r35 = 0
            r26 = 1
            r16 = r40
            r17 = r41
            r18 = r9
            r19 = r12
            r20 = r13
            r21 = r36
            r22 = r37
            r23 = r10
            r24 = r0
            r25 = r2
            r27 = r3
            r28 = r4
            r29 = r7
            r30 = r1
            r31 = r8
            r32 = r55
            BasicTextField(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L306
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L306:
            r14 = r1
            r11 = r3
            r15 = r8
            r3 = r9
            r8 = r10
            r5 = r13
            r6 = r36
            r9 = r0
            r10 = r2
            r13 = r7
            r7 = r37
            r39 = r12
            r12 = r4
            r4 = r39
        L318:
            androidx.compose.runtime.ScopeUpdateScope r2 = r55.endRestartGroup()
            if (r2 == 0) goto L33a
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$18 r19 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$18
            r0 = r19
            r1 = r40
            r38 = r2
            r2 = r41
            r16 = r56
            r17 = r57
            r18 = r58
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = r19
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r38
            r1.updateScope(r0)
        L33a:
            return
    }

    public static final void BasicTextField(java.lang.String r40, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r41, androidx.compose.ui.Modifier r42, boolean r43, boolean r44, androidx.compose.ui.text.TextStyle r45, androidx.compose.foundation.text.KeyboardOptions r46, androidx.compose.foundation.text.KeyboardActions r47, boolean r48, int r49, int r50, androidx.compose.ui.text.input.VisualTransformation r51, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit> r52, androidx.compose.foundation.interaction.MutableInteractionSource r53, androidx.compose.ui.graphics.Brush r54, kotlin.jvm.functions.Function3<? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r55, androidx.compose.runtime.Composer r56, int r57, int r58, int r59) {
            r1 = r40
            r2 = r41
            r15 = r57
            r14 = r58
            r13 = r59
            r0 = 945255183(0x3857730f, float:5.136715E-5)
            r3 = r56
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(BasicTextField)P(14,10,8,2,11,13,5,4,12,6,7,15,9,3)614@31167L57,620@31520L216,620@31509L227,629@32057L41,633@32175L373,631@32104L1032:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r13 & 1
            if (r4 == 0) goto L1f
            r4 = r15 | 6
            goto L2f
        L1f:
            r4 = r15 & 6
            if (r4 != 0) goto L2e
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L2b
            r4 = 4
            goto L2c
        L2b:
            r4 = 2
        L2c:
            r4 = r4 | r15
            goto L2f
        L2e:
            r4 = r15
        L2f:
            r7 = r13 & 2
            if (r7 == 0) goto L36
            r4 = r4 | 48
            goto L46
        L36:
            r7 = r15 & 48
            if (r7 != 0) goto L46
            boolean r7 = r3.changedInstance(r2)
            if (r7 == 0) goto L43
            r7 = 32
            goto L45
        L43:
            r7 = 16
        L45:
            r4 = r4 | r7
        L46:
            r7 = r13 & 4
            if (r7 == 0) goto L4d
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L61
        L4d:
            r12 = r15 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L61
            r12 = r42
            boolean r16 = r3.changed(r12)
            if (r16 == 0) goto L5c
            r16 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r16 = 128(0x80, float:1.8E-43)
        L5e:
            r4 = r4 | r16
            goto L63
        L61:
            r12 = r42
        L63:
            r16 = r13 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L6e
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6e:
            r8 = r15 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L82
            r8 = r43
            boolean r19 = r3.changed(r8)
            if (r19 == 0) goto L7d
            r19 = r17
            goto L7f
        L7d:
            r19 = r18
        L7f:
            r4 = r4 | r19
            goto L84
        L82:
            r8 = r43
        L84:
            r19 = r13 & 16
            r20 = 16384(0x4000, float:2.2959E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r19 == 0) goto L8f
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto La3
        L8f:
            r10 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto La3
            r10 = r44
            boolean r23 = r3.changed(r10)
            if (r23 == 0) goto L9e
            r23 = r20
            goto La0
        L9e:
            r23 = r21
        La0:
            r4 = r4 | r23
            goto La5
        La3:
            r10 = r44
        La5:
            r23 = r13 & 32
            r24 = 196608(0x30000, float:2.75506E-40)
            if (r23 == 0) goto Lb0
            r4 = r4 | r24
            r11 = r45
            goto Lc3
        Lb0:
            r25 = r15 & r24
            r11 = r45
            if (r25 != 0) goto Lc3
            boolean r26 = r3.changed(r11)
            if (r26 == 0) goto Lbf
            r26 = 131072(0x20000, float:1.83671E-40)
            goto Lc1
        Lbf:
            r26 = 65536(0x10000, float:9.1835E-41)
        Lc1:
            r4 = r4 | r26
        Lc3:
            r26 = r13 & 64
            r27 = 1572864(0x180000, float:2.204052E-39)
            if (r26 == 0) goto Lce
            r4 = r4 | r27
            r9 = r46
            goto Le1
        Lce:
            r27 = r15 & r27
            r9 = r46
            if (r27 != 0) goto Le1
            boolean r28 = r3.changed(r9)
            if (r28 == 0) goto Ldd
            r28 = 1048576(0x100000, float:1.469368E-39)
            goto Ldf
        Ldd:
            r28 = 524288(0x80000, float:7.34684E-40)
        Ldf:
            r4 = r4 | r28
        Le1:
            r5 = r13 & 128(0x80, float:1.8E-43)
            r29 = 12582912(0xc00000, float:1.7632415E-38)
            if (r5 == 0) goto Lec
            r4 = r4 | r29
            r6 = r47
            goto Lff
        Lec:
            r29 = r15 & r29
            r6 = r47
            if (r29 != 0) goto Lff
            boolean r30 = r3.changed(r6)
            if (r30 == 0) goto Lfb
            r30 = 8388608(0x800000, float:1.1754944E-38)
            goto Lfd
        Lfb:
            r30 = 4194304(0x400000, float:5.877472E-39)
        Lfd:
            r4 = r4 | r30
        Lff:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r31 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L10a
            r4 = r4 | r31
            r6 = r48
            goto L11d
        L10a:
            r31 = r15 & r31
            r6 = r48
            if (r31 != 0) goto L11d
            boolean r31 = r3.changed(r6)
            if (r31 == 0) goto L119
            r31 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11b
        L119:
            r31 = 33554432(0x2000000, float:9.403955E-38)
        L11b:
            r4 = r4 | r31
        L11d:
            r31 = 805306368(0x30000000, float:4.656613E-10)
            r31 = r15 & r31
            if (r31 != 0) goto L139
            r6 = r13 & 512(0x200, float:7.17E-43)
            if (r6 != 0) goto L132
            r6 = r49
            boolean r31 = r3.changed(r6)
            if (r31 == 0) goto L134
            r31 = 536870912(0x20000000, float:1.0842022E-19)
            goto L136
        L132:
            r6 = r49
        L134:
            r31 = 268435456(0x10000000, float:2.524355E-29)
        L136:
            r4 = r4 | r31
            goto L13b
        L139:
            r6 = r49
        L13b:
            r6 = r13 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L144
            r31 = r14 | 6
            r8 = r50
            goto L15a
        L144:
            r31 = r14 & 6
            r8 = r50
            if (r31 != 0) goto L158
            boolean r31 = r3.changed(r8)
            if (r31 == 0) goto L153
            r31 = 4
            goto L155
        L153:
            r31 = 2
        L155:
            r31 = r14 | r31
            goto L15a
        L158:
            r31 = r14
        L15a:
            r8 = r13 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L161
            r31 = r31 | 48
            goto L174
        L161:
            r32 = r14 & 48
            r9 = r51
            if (r32 != 0) goto L174
            boolean r32 = r3.changed(r9)
            if (r32 == 0) goto L170
            r32 = 32
            goto L172
        L170:
            r32 = 16
        L172:
            r31 = r31 | r32
        L174:
            r9 = r31
            r10 = r13 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto L17d
            r9 = r9 | 384(0x180, float:5.38E-43)
            goto L191
        L17d:
            r11 = r14 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L191
            r11 = r52
            boolean r31 = r3.changedInstance(r11)
            if (r31 == 0) goto L18c
            r22 = 256(0x100, float:3.59E-43)
            goto L18e
        L18c:
            r22 = 128(0x80, float:1.8E-43)
        L18e:
            r9 = r9 | r22
            goto L193
        L191:
            r11 = r52
        L193:
            r11 = r13 & 8192(0x2000, float:1.148E-41)
            if (r11 == 0) goto L19a
            r9 = r9 | 3072(0xc00, float:4.305E-42)
            goto L1ac
        L19a:
            r12 = r14 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L1ac
            r12 = r53
            boolean r22 = r3.changed(r12)
            if (r22 == 0) goto L1a7
            goto L1a9
        L1a7:
            r17 = r18
        L1a9:
            r9 = r9 | r17
            goto L1ae
        L1ac:
            r12 = r53
        L1ae:
            r12 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r12 == 0) goto L1b5
            r9 = r9 | 24576(0x6000, float:3.4438E-41)
            goto L1c7
        L1b5:
            r2 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L1c7
            r2 = r54
            boolean r17 = r3.changed(r2)
            if (r17 == 0) goto L1c2
            goto L1c4
        L1c2:
            r20 = r21
        L1c4:
            r9 = r9 | r20
            goto L1c9
        L1c7:
            r2 = r54
        L1c9:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r13 & r17
            if (r17 == 0) goto L1d5
            r9 = r9 | r24
            r2 = r55
            goto L1e8
        L1d5:
            r18 = r14 & r24
            r2 = r55
            if (r18 != 0) goto L1e8
            boolean r18 = r3.changedInstance(r2)
            if (r18 == 0) goto L1e4
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L1e6
        L1e4:
            r18 = 65536(0x10000, float:9.1835E-41)
        L1e6:
            r9 = r9 | r18
        L1e8:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r4 & r18
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r14) goto L225
            r2 = 74899(0x12493, float:1.04956E-40)
            r2 = r2 & r9
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r2 != r14) goto L225
            boolean r2 = r3.getSkipping()
            if (r2 != 0) goto L202
            goto L225
        L202:
            r3.skipToGroupEnd()
            r5 = r41
            r4 = r42
            r6 = r43
            r7 = r44
            r8 = r45
            r9 = r46
            r10 = r47
            r11 = r48
            r12 = r49
            r13 = r50
            r14 = r51
            r15 = r52
            r36 = r53
            r37 = r54
            r16 = r55
            goto L494
        L225:
            r3.startDefaults()
            r2 = r15 & 1
            r18 = 1
            if (r2 == 0) goto L25f
            boolean r2 = r3.getDefaultsInvalid()
            if (r2 == 0) goto L235
            goto L25f
        L235:
            r3.skipToGroupEnd()
            r0 = r13 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L240
            r0 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r4 = r4 & r0
        L240:
            r2 = r42
            r7 = r43
            r0 = r44
            r5 = r46
            r6 = r47
            r8 = r48
            r14 = r49
            r49 = r50
            r11 = r51
            r12 = r52
            r36 = r53
            r37 = r54
            r38 = r55
            r10 = r4
            r4 = r45
            goto L315
        L25f:
            if (r7 == 0) goto L266
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L268
        L266:
            r2 = r42
        L268:
            if (r16 == 0) goto L26d
            r7 = r18
            goto L26f
        L26d:
            r7 = r43
        L26f:
            if (r19 == 0) goto L274
            r16 = 0
            goto L276
        L274:
            r16 = r44
        L276:
            if (r23 == 0) goto L27f
            androidx.compose.ui.text.TextStyle$Companion r19 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r19 = r19.getDefault()
            goto L281
        L27f:
            r19 = r45
        L281:
            if (r26 == 0) goto L28a
            androidx.compose.foundation.text.KeyboardOptions$Companion r20 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r20 = r20.getDefault()
            goto L28c
        L28a:
            r20 = r46
        L28c:
            if (r5 == 0) goto L295
            androidx.compose.foundation.text.KeyboardActions$Companion r5 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r5 = r5.getDefault()
            goto L297
        L295:
            r5 = r47
        L297:
            if (r0 == 0) goto L29b
            r0 = 0
            goto L29d
        L29b:
            r0 = r48
        L29d:
            r14 = r13 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L2af
            if (r0 == 0) goto L2a6
            r14 = r18
            goto L2a9
        L2a6:
            r14 = 2147483647(0x7fffffff, float:NaN)
        L2a9:
            r22 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r4 = r4 & r22
            goto L2b1
        L2af:
            r14 = r49
        L2b1:
            if (r6 == 0) goto L2b6
            r6 = r18
            goto L2b8
        L2b6:
            r6 = r50
        L2b8:
            if (r8 == 0) goto L2c1
            androidx.compose.ui.text.input.VisualTransformation$Companion r8 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r8 = r8.getNone()
            goto L2c3
        L2c1:
            r8 = r51
        L2c3:
            if (r10 == 0) goto L2ca
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$6 r10 = androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$6.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            goto L2cc
        L2ca:
            r10 = r52
        L2cc:
            if (r11 == 0) goto L2d0
            r11 = 0
            goto L2d2
        L2d0:
            r11 = r53
        L2d2:
            if (r12 == 0) goto L2ea
            androidx.compose.ui.graphics.SolidColor r12 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.ui.graphics.Color$Companion r22 = androidx.compose.ui.graphics.Color.Companion
            r43 = r4
            r42 = r5
            long r4 = r22.m3866getBlack0d7_KjU()
            r44 = r0
            r0 = 0
            r12.<init>(r4, r0)
            r0 = r12
            androidx.compose.ui.graphics.Brush r0 = (androidx.compose.ui.graphics.Brush) r0
            goto L2f2
        L2ea:
            r44 = r0
            r43 = r4
            r42 = r5
            r0 = r54
        L2f2:
            if (r17 == 0) goto L2ff
            androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt r4 = androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r4.m987getLambda1$foundation_release()
            r37 = r0
            r38 = r4
            goto L303
        L2ff:
            r38 = r55
            r37 = r0
        L303:
            r49 = r6
            r12 = r10
            r36 = r11
            r0 = r16
            r4 = r19
            r5 = r20
            r6 = r42
            r10 = r43
            r11 = r8
            r8 = r44
        L315:
            r3.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L329
            java.lang.String r13 = "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:611)"
            r50 = r14
            r14 = 945255183(0x3857730f, float:5.136715E-5)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r10, r9, r13)
            goto L32b
        L329:
            r50 = r14
        L32b:
            r13 = -1243232097(0xffffffffb5e5c89f, float:-1.7120218E-6)
            java.lang.String r14 = "CC(remember):BasicTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r13, r14)
            java.lang.Object r13 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r16.getEmpty()
            if (r13 != r15) goto L363
            androidx.compose.ui.text.input.TextFieldValue r13 = new androidx.compose.ui.text.input.TextFieldValue
            r15 = 6
            r16 = 0
            r19 = 0
            r17 = 0
            r42 = r13
            r43 = r40
            r44 = r19
            r46 = r17
            r47 = r15
            r48 = r16
            r42.<init>(r43, r44, r46, r47, r48)
            r51 = r0
            r0 = 0
            r15 = 2
            androidx.compose.runtime.MutableState r13 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r13, r0, r15, r0)
            r3.updateRememberedValue(r13)
            goto L365
        L363:
            r51 = r0
        L365:
            androidx.compose.runtime.MutableState r13 = (androidx.compose.runtime.MutableState) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.text.input.TextFieldValue r0 = BasicTextField$lambda$21(r13)
            r15 = 6
            r16 = 0
            r19 = 0
            r17 = 0
            r42 = r0
            r43 = r40
            r44 = r19
            r46 = r17
            r47 = r15
            r48 = r16
            androidx.compose.ui.text.input.TextFieldValue r0 = androidx.compose.ui.text.input.TextFieldValue.m6027copy3r_uNRQ$default(r42, r43, r44, r46, r47, r48)
            r15 = -1243220642(0xffffffffb5e5f55e, float:-1.7133241E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r15, r14)
            boolean r15 = r3.changed(r0)
            r42 = r7
            java.lang.Object r7 = r3.rememberedValue()
            if (r15 != 0) goto L39f
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r7 != r15) goto L3a9
        L39f:
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$7$1 r7 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$7$1
            r7.<init>(r0, r13)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r3.updateRememberedValue(r7)
        L3a9:
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r15 = 0
            androidx.compose.runtime.EffectsKt.SideEffect(r7, r3, r15)
            r7 = -1243203633(0xffffffffb5e637cf, float:-1.7152578E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r7, r14)
            r7 = r10 & 14
            r15 = 4
            if (r7 != r15) goto L3c0
            r7 = r18
            goto L3c1
        L3c0:
            r7 = 0
        L3c1:
            java.lang.Object r15 = r3.rememberedValue()
            if (r7 != 0) goto L3cf
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r15 != r7) goto L3d8
        L3cf:
            r7 = 2
            r15 = 0
            androidx.compose.runtime.MutableState r15 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r15, r7, r15)
            r3.updateRememberedValue(r15)
        L3d8:
            androidx.compose.runtime.MutableState r15 = (androidx.compose.runtime.MutableState) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.text.input.ImeOptions r7 = r5.toImeOptions$foundation_release(r8)
            r24 = r8 ^ 1
            if (r8 == 0) goto L3e8
            r26 = r18
            goto L3ea
        L3e8:
            r26 = r49
        L3ea:
            if (r8 == 0) goto L3ef
            r25 = r18
            goto L3f1
        L3ef:
            r25 = r50
        L3f1:
            r1 = -1243199525(0xffffffffb5e647db, float:-1.7157248E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r14)
            boolean r1 = r3.changed(r15)
            r14 = r10 & 112(0x70, float:1.57E-43)
            r43 = r5
            r5 = 32
            if (r14 != r5) goto L406
            r14 = r18
            goto L407
        L406:
            r14 = 0
        L407:
            r1 = r1 | r14
            java.lang.Object r5 = r3.rememberedValue()
            if (r1 != 0) goto L41b
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L417
            goto L41b
        L417:
            r1 = r5
            r5 = r41
            goto L427
        L41b:
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$8$1
            r5 = r41
            r1.<init>(r5, r13, r15)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r3.updateRememberedValue(r1)
        L427:
            r17 = r1
            kotlin.jvm.functions.Function1 r17 = (kotlin.jvm.functions.Function1) r17
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r1 = r10 & 896(0x380, float:1.256E-42)
            int r13 = r10 >> 6
            r13 = r13 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r13
            int r13 = r9 << 9
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r13
            r1 = r1 | r14
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r13
            r1 = r1 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r14 & r13
            r1 = r1 | r14
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r14
            r33 = r1 | r13
            int r1 = r10 >> 15
            r1 = r1 & 896(0x380, float:1.256E-42)
            r13 = r10 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r13
            r1 = r1 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r10
            r34 = r1 | r9
            r35 = 0
            r16 = r0
            r18 = r2
            r19 = r4
            r20 = r11
            r21 = r12
            r22 = r36
            r23 = r37
            r27 = r7
            r28 = r6
            r29 = r42
            r30 = r51
            r31 = r38
            r32 = r3
            androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L482
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L482:
            r9 = r43
            r13 = r49
            r7 = r51
            r10 = r6
            r14 = r11
            r15 = r12
            r16 = r38
            r6 = r42
            r12 = r50
            r11 = r8
            r8 = r4
            r4 = r2
        L494:
            androidx.compose.runtime.ScopeUpdateScope r3 = r3.endRestartGroup()
            if (r3 == 0) goto L4d0
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$9 r20 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$9
            r0 = r20
            r1 = r40
            r2 = r41
            r5 = r3
            r3 = r4
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r8
            r8 = r10
            r10 = r9
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r11
            r11 = r13
            r13 = r12
            r12 = r14
            r14 = r13
            r13 = r15
            r15 = r14
            r14 = r36
            r39 = r15
            r15 = r37
            r17 = r57
            r18 = r58
            r19 = r59
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = r20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r39
            r1.updateScope(r0)
        L4d0:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public static final /* synthetic */ void BasicTextField(java.lang.String r40, kotlin.jvm.functions.Function1 r41, androidx.compose.ui.Modifier r42, boolean r43, boolean r44, androidx.compose.ui.text.TextStyle r45, androidx.compose.foundation.text.KeyboardOptions r46, androidx.compose.foundation.text.KeyboardActions r47, boolean r48, int r49, androidx.compose.ui.text.input.VisualTransformation r50, kotlin.jvm.functions.Function1 r51, androidx.compose.foundation.interaction.MutableInteractionSource r52, androidx.compose.ui.graphics.Brush r53, kotlin.jvm.functions.Function3 r54, androidx.compose.runtime.Composer r55, int r56, int r57, int r58) {
            r15 = r56
            r14 = r57
            r13 = r58
            r0 = -454732590(0xffffffffe4e554d2, float:-3.384333E22)
            r1 = r55
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BasicTextField)P(13,9,7,2,10,12,5,4,11,6,14,8,3)803@41337L39,808@41577L579:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1e
            r2 = r15 | 6
            r5 = r2
            r2 = r40
            goto L32
        L1e:
            r2 = r15 & 6
            if (r2 != 0) goto L2f
            r2 = r40
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2c
            r5 = 4
            goto L2d
        L2c:
            r5 = 2
        L2d:
            r5 = r5 | r15
            goto L32
        L2f:
            r2 = r40
            r5 = r15
        L32:
            r6 = r13 & 2
            if (r6 == 0) goto L39
            r5 = r5 | 48
            goto L4c
        L39:
            r6 = r15 & 48
            if (r6 != 0) goto L4c
            r6 = r41
            boolean r9 = r1.changedInstance(r6)
            if (r9 == 0) goto L48
            r9 = 32
            goto L4a
        L48:
            r9 = 16
        L4a:
            r5 = r5 | r9
            goto L4e
        L4c:
            r6 = r41
        L4e:
            r9 = r13 & 4
            if (r9 == 0) goto L55
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L69
        L55:
            r12 = r15 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L69
            r12 = r42
            boolean r16 = r1.changed(r12)
            if (r16 == 0) goto L64
            r16 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r16 = 128(0x80, float:1.8E-43)
        L66:
            r5 = r5 | r16
            goto L6b
        L69:
            r12 = r42
        L6b:
            r16 = r13 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L76
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L8a
        L76:
            r3 = r15 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L8a
            r3 = r43
            boolean r19 = r1.changed(r3)
            if (r19 == 0) goto L85
            r19 = r17
            goto L87
        L85:
            r19 = r18
        L87:
            r5 = r5 | r19
            goto L8c
        L8a:
            r3 = r43
        L8c:
            r19 = r13 & 16
            r20 = 16384(0x4000, float:2.2959E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r19 == 0) goto L97
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            goto Lab
        L97:
            r4 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto Lab
            r4 = r44
            boolean r23 = r1.changed(r4)
            if (r23 == 0) goto La6
            r23 = r20
            goto La8
        La6:
            r23 = r21
        La8:
            r5 = r5 | r23
            goto Lad
        Lab:
            r4 = r44
        Lad:
            r23 = r13 & 32
            r24 = 196608(0x30000, float:2.75506E-40)
            if (r23 == 0) goto Lb8
            r5 = r5 | r24
            r7 = r45
            goto Lcb
        Lb8:
            r24 = r15 & r24
            r7 = r45
            if (r24 != 0) goto Lcb
            boolean r25 = r1.changed(r7)
            if (r25 == 0) goto Lc7
            r25 = 131072(0x20000, float:1.83671E-40)
            goto Lc9
        Lc7:
            r25 = 65536(0x10000, float:9.1835E-41)
        Lc9:
            r5 = r5 | r25
        Lcb:
            r25 = r13 & 64
            r26 = 1572864(0x180000, float:2.204052E-39)
            if (r25 == 0) goto Ld6
            r5 = r5 | r26
            r8 = r46
            goto Le9
        Ld6:
            r26 = r15 & r26
            r8 = r46
            if (r26 != 0) goto Le9
            boolean r27 = r1.changed(r8)
            if (r27 == 0) goto Le5
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Le7
        Le5:
            r27 = 524288(0x80000, float:7.34684E-40)
        Le7:
            r5 = r5 | r27
        Le9:
            r10 = r13 & 128(0x80, float:1.8E-43)
            r28 = 12582912(0xc00000, float:1.7632415E-38)
            if (r10 == 0) goto Lf4
            r5 = r5 | r28
            r11 = r47
            goto L107
        Lf4:
            r28 = r15 & r28
            r11 = r47
            if (r28 != 0) goto L107
            boolean r29 = r1.changed(r11)
            if (r29 == 0) goto L103
            r29 = 8388608(0x800000, float:1.1754944E-38)
            goto L105
        L103:
            r29 = 4194304(0x400000, float:5.877472E-39)
        L105:
            r5 = r5 | r29
        L107:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r30 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L112
            r5 = r5 | r30
            r2 = r48
            goto L125
        L112:
            r30 = r15 & r30
            r2 = r48
            if (r30 != 0) goto L125
            boolean r30 = r1.changed(r2)
            if (r30 == 0) goto L121
            r30 = 67108864(0x4000000, float:1.5046328E-36)
            goto L123
        L121:
            r30 = 33554432(0x2000000, float:9.403955E-38)
        L123:
            r5 = r5 | r30
        L125:
            r2 = r13 & 512(0x200, float:7.17E-43)
            r30 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L130
            r5 = r5 | r30
            r3 = r49
            goto L143
        L130:
            r30 = r15 & r30
            r3 = r49
            if (r30 != 0) goto L143
            boolean r30 = r1.changed(r3)
            if (r30 == 0) goto L13f
            r30 = 536870912(0x20000000, float:1.0842022E-19)
            goto L141
        L13f:
            r30 = 268435456(0x10000000, float:2.524355E-29)
        L141:
            r5 = r5 | r30
        L143:
            r3 = r13 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L14c
            r22 = r14 | 6
            r4 = r50
            goto L162
        L14c:
            r30 = r14 & 6
            r4 = r50
            if (r30 != 0) goto L160
            boolean r30 = r1.changed(r4)
            if (r30 == 0) goto L15b
            r22 = 4
            goto L15d
        L15b:
            r22 = 2
        L15d:
            r22 = r14 | r22
            goto L162
        L160:
            r22 = r14
        L162:
            r4 = r13 & 2048(0x800, float:2.87E-42)
            if (r4 == 0) goto L169
            r22 = r22 | 48
            goto L17c
        L169:
            r30 = r14 & 48
            r6 = r51
            if (r30 != 0) goto L17c
            boolean r30 = r1.changedInstance(r6)
            if (r30 == 0) goto L178
            r24 = 32
            goto L17a
        L178:
            r24 = 16
        L17a:
            r22 = r22 | r24
        L17c:
            r6 = r22
            r7 = r13 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L185
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L199
        L185:
            r8 = r14 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L199
            r8 = r52
            boolean r22 = r1.changed(r8)
            if (r22 == 0) goto L194
            r27 = 256(0x100, float:3.59E-43)
            goto L196
        L194:
            r27 = 128(0x80, float:1.8E-43)
        L196:
            r6 = r6 | r27
            goto L19b
        L199:
            r8 = r52
        L19b:
            r8 = r13 & 8192(0x2000, float:1.148E-41)
            if (r8 == 0) goto L1a2
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L1b4
        L1a2:
            r11 = r14 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b4
            r11 = r53
            boolean r22 = r1.changed(r11)
            if (r22 == 0) goto L1af
            goto L1b1
        L1af:
            r17 = r18
        L1b1:
            r6 = r6 | r17
            goto L1b6
        L1b4:
            r11 = r53
        L1b6:
            r11 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1bd
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
            goto L1cf
        L1bd:
            r12 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L1cf
            r12 = r54
            boolean r17 = r1.changedInstance(r12)
            if (r17 == 0) goto L1ca
            goto L1cc
        L1ca:
            r20 = r21
        L1cc:
            r6 = r6 | r20
            goto L1d1
        L1cf:
            r12 = r54
        L1d1:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r12 = r5 & r17
            r13 = 306783378(0x12492492, float:6.3469493E-28)
            if (r12 != r13) goto L209
            r12 = r6 & 9363(0x2493, float:1.312E-41)
            r13 = 9362(0x2492, float:1.3119E-41)
            if (r12 != r13) goto L209
            boolean r12 = r1.getSkipping()
            if (r12 != 0) goto L1e8
            goto L209
        L1e8:
            r1.skipToGroupEnd()
            r3 = r42
            r4 = r43
            r5 = r44
            r6 = r45
            r7 = r46
            r8 = r47
            r9 = r48
            r10 = r49
            r11 = r50
            r12 = r51
            r13 = r52
            r14 = r53
            r15 = r54
            r55 = r1
            goto L318
        L209:
            if (r9 == 0) goto L210
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            goto L212
        L210:
            r9 = r42
        L212:
            if (r16 == 0) goto L216
            r12 = 1
            goto L218
        L216:
            r12 = r43
        L218:
            if (r19 == 0) goto L21c
            r13 = 0
            goto L21e
        L21c:
            r13 = r44
        L21e:
            if (r23 == 0) goto L229
            androidx.compose.ui.text.TextStyle$Companion r16 = androidx.compose.ui.text.TextStyle.Companion
            androidx.compose.ui.text.TextStyle r16 = r16.getDefault()
            r36 = r16
            goto L22b
        L229:
            r36 = r45
        L22b:
            if (r25 == 0) goto L236
            androidx.compose.foundation.text.KeyboardOptions$Companion r16 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r16 = r16.getDefault()
            r37 = r16
            goto L238
        L236:
            r37 = r46
        L238:
            if (r10 == 0) goto L241
            androidx.compose.foundation.text.KeyboardActions$Companion r10 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r10 = r10.getDefault()
            goto L243
        L241:
            r10 = r47
        L243:
            if (r0 == 0) goto L247
            r0 = 0
            goto L249
        L247:
            r0 = r48
        L249:
            if (r2 == 0) goto L24f
            r2 = 2147483647(0x7fffffff, float:NaN)
            goto L251
        L24f:
            r2 = r49
        L251:
            if (r3 == 0) goto L25a
            androidx.compose.ui.text.input.VisualTransformation$Companion r3 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r3 = r3.getNone()
            goto L25c
        L25a:
            r3 = r50
        L25c:
            if (r4 == 0) goto L263
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13 r4 = androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$13.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            goto L265
        L263:
            r4 = r51
        L265:
            if (r7 == 0) goto L288
            r7 = -1242906675(0xffffffffb5eabfcd, float:-1.749018E-6)
            java.lang.String r14 = "CC(remember):BasicTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r14)
            java.lang.Object r7 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r7 != r14) goto L282
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r7)
        L282:
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = (androidx.compose.foundation.interaction.MutableInteractionSource) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            goto L28a
        L288:
            r7 = r52
        L28a:
            if (r8 == 0) goto L29e
            androidx.compose.ui.graphics.SolidColor r8 = new androidx.compose.ui.graphics.SolidColor
            androidx.compose.ui.graphics.Color$Companion r14 = androidx.compose.ui.graphics.Color.Companion
            long r14 = r14.m3866getBlack0d7_KjU()
            r55 = r1
            r1 = 0
            r8.<init>(r14, r1)
            r1 = r8
            androidx.compose.ui.graphics.Brush r1 = (androidx.compose.ui.graphics.Brush) r1
            goto L2a2
        L29e:
            r55 = r1
            r1 = r53
        L2a2:
            if (r11 == 0) goto L2ab
            androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt r8 = androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.INSTANCE
            kotlin.jvm.functions.Function3 r8 = r8.m989getLambda3$foundation_release()
            goto L2ad
        L2ab:
            r8 = r54
        L2ad:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L2bb
            java.lang.String r11 = "androidx.compose.foundation.text.BasicTextField (BasicTextField.kt:807)"
            r14 = -454732590(0xffffffffe4e554d2, float:-3.384333E22)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r5, r6, r11)
        L2bb:
            r11 = 2147483646(0x7ffffffe, float:NaN)
            r33 = r5 & r11
            int r5 = r6 << 3
            r6 = r5 & 112(0x70, float:1.57E-43)
            r6 = r6 | 6
            r11 = r5 & 896(0x380, float:1.256E-42)
            r6 = r6 | r11
            r11 = r5 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r5
            r6 = r6 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r11
            r34 = r6 | r5
            r35 = 0
            r26 = 1
            r16 = r40
            r17 = r41
            r18 = r9
            r19 = r12
            r20 = r13
            r21 = r36
            r22 = r37
            r23 = r10
            r24 = r0
            r25 = r2
            r27 = r3
            r28 = r4
            r29 = r7
            r30 = r1
            r31 = r8
            r32 = r55
            BasicTextField(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L306
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L306:
            r14 = r1
            r11 = r3
            r15 = r8
            r3 = r9
            r8 = r10
            r5 = r13
            r6 = r36
            r9 = r0
            r10 = r2
            r13 = r7
            r7 = r37
            r39 = r12
            r12 = r4
            r4 = r39
        L318:
            androidx.compose.runtime.ScopeUpdateScope r2 = r55.endRestartGroup()
            if (r2 == 0) goto L33a
            androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$15 r19 = new androidx.compose.foundation.text.BasicTextFieldKt$BasicTextField$15
            r0 = r19
            r1 = r40
            r38 = r2
            r2 = r41
            r16 = r56
            r17 = r57
            r18 = r58
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = r19
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r38
            r1.updateScope(r0)
        L33a:
            return
    }

    private static final androidx.compose.ui.text.input.TextFieldValue BasicTextField$lambda$21(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.input.TextFieldValue r0 = (androidx.compose.ui.text.input.TextFieldValue) r0
            return r0
    }

    private static final void BasicTextField$lambda$22(androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            r0.setValue(r1)
            return
    }

    private static final java.lang.String BasicTextField$lambda$25(androidx.compose.runtime.MutableState<java.lang.String> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    private static final void BasicTextField$lambda$26(androidx.compose.runtime.MutableState<java.lang.String> r0, java.lang.String r1) {
            r0.setValue(r1)
            return
    }

    public static final void TextFieldCursorHandle(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r8, androidx.compose.runtime.Composer r9, int r10) {
            r0 = 1991581797(0x76b52065, float:1.8368413E33)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            java.lang.String r1 = "C(TextFieldCursorHandle)416@20789L124:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r10 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r9.changedInstance(r8)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r10
            goto L1d
        L1c:
            r1 = r10
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto L28
            goto L2d
        L28:
            r9.skipToGroupEnd()
            goto Lef
        L2d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L39
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.TextFieldCursorHandle (BasicTextField.kt:414)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L39:
            r0 = -425876736(0xffffffffe69da300, float:-3.7220918E23)
            java.lang.String r1 = "CC(remember):BasicTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L5b
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$cursorHandleState$2$1 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$cursorHandleState$2$1
            r0.<init>(r8)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0)
            r9.updateRememberedValue(r0)
        L5b:
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = TextFieldCursorHandle$lambda$9(r0)
            boolean r0 = r0.getVisible()
            if (r0 == 0) goto Ldd
            r0 = -317108348(0xffffffffed194f84, float:-2.9654584E27)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "423@21002L142,429@21224L87,422@20959L426"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            r0 = -425869902(0xffffffffe69dbdb2, float:-3.724554E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            boolean r0 = r9.changedInstance(r8)
            java.lang.Object r2 = r9.rememberedValue()
            if (r0 != 0) goto L8d
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L98
        L8d:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$1$1 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$1$1
            r0.<init>(r8)
            r2 = r0
            androidx.compose.foundation.text.selection.OffsetProvider r2 = (androidx.compose.foundation.text.selection.OffsetProvider) r2
            r9.updateRememberedValue(r2)
        L98:
            r0 = r2
            androidx.compose.foundation.text.selection.OffsetProvider r0 = (androidx.compose.foundation.text.selection.OffsetProvider) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r3 = -425862853(0xffffffffe69dd93b, float:-3.7270937E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r1)
            boolean r1 = r9.changedInstance(r8)
            java.lang.Object r3 = r9.rememberedValue()
            if (r1 != 0) goto Lba
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto Lc6
        Lba:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$2$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$2$1
            r3 = 0
            r1.<init>(r8, r3)
            r3 = r1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r9.updateRememberedValue(r3)
        Lc6:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r2, r8, r3)
            long r3 = androidx.compose.foundation.text.BasicTextFieldKt.MinTouchTargetSizeForHandles
            r6 = 384(0x180, float:5.38E-43)
            r7 = 0
            r1 = r0
            r5 = r9
            androidx.compose.foundation.text.AndroidCursorHandle_androidKt.m967CursorHandleUSBMPiE(r1, r2, r3, r5, r6, r7)
            r9.endReplaceGroup()
            goto Le6
        Ldd:
            r0 = -316683586(0xffffffffed1fcabe, float:-3.090826E27)
            r9.startReplaceGroup(r0)
            r9.endReplaceGroup()
        Le6:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lef
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lef:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto Lff
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$3 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldCursorHandle$3
            r0.<init>(r8, r10)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.updateScope(r0)
        Lff:
            return
    }

    private static final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState TextFieldCursorHandle$lambda$9(androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState> r0) {
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState) r0
            return r0
    }

    public static final void TextFieldSelectionHandles(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r13, androidx.compose.runtime.Composer r14, int r15) {
            r0 = 2025287684(0x78b77004, float:2.9764446E34)
            androidx.compose.runtime.Composer r14 = r14.startRestartGroup(r0)
            java.lang.String r1 = "C(TextFieldSelectionHandles)442@21589L149,465@22467L150:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r15 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r14.changedInstance(r13)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r15
            goto L1d
        L1c:
            r1 = r15
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r2 = r14.getSkipping()
            if (r2 != 0) goto L28
            goto L2d
        L28:
            r14.skipToGroupEnd()
            goto L1b9
        L2d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L39
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.TextFieldSelectionHandles (BasicTextField.kt:440)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L39:
            r0 = -1983345958(0xffffffff89c88ada, float:-4.8278824E-33)
            java.lang.String r11 = "CC(remember):BasicTextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r11)
            java.lang.Object r0 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L5b
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$startHandleState$2$1 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$startHandleState$2$1
            r0.<init>(r13)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0)
            r14.updateRememberedValue(r0)
        L5b:
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r1 = TextFieldSelectionHandles$lambda$13(r0)
            boolean r1 = r1.getVisible()
            r12 = 0
            if (r1 == 0) goto Led
            r1 = -1353986043(0xffffffffaf4bd005, float:-1.8536646E-10)
            r14.startReplaceGroup(r1)
            java.lang.String r1 = "449@21829L167,457@22207L86,448@21783L584"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = -1983338260(0xffffffff89c8a8ec, float:-4.8307102E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r11)
            boolean r1 = r14.changedInstance(r13)
            java.lang.Object r2 = r14.rememberedValue()
            if (r1 != 0) goto L8e
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L99
        L8e:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$1$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$1$1
            r1.<init>(r13)
            r2 = r1
            androidx.compose.foundation.text.selection.OffsetProvider r2 = (androidx.compose.foundation.text.selection.OffsetProvider) r2
            r14.updateRememberedValue(r2)
        L99:
            r1 = r2
            androidx.compose.foundation.text.selection.OffsetProvider r1 = (androidx.compose.foundation.text.selection.OffsetProvider) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r2 = TextFieldSelectionHandles$lambda$13(r0)
            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r2.getDirection()
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = TextFieldSelectionHandles$lambda$13(r0)
            boolean r4 = r0.getHandlesCrossed()
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r2 = -1983326245(0xffffffff89c8d7db, float:-4.8351238E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r11)
            boolean r2 = r14.changedInstance(r13)
            java.lang.Object r5 = r14.rememberedValue()
            if (r2 != 0) goto Lcb
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r5 != r2) goto Ld6
        Lcb:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$2$1 r2 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$2$1
            r2.<init>(r13, r12)
            r5 = r2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r14.updateRememberedValue(r5)
        Ld6:
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r0, r13, r5)
            long r5 = androidx.compose.foundation.text.BasicTextFieldKt.MinTouchTargetSizeForHandles
            r9 = 24624(0x6030, float:3.4506E-41)
            r10 = 0
            r2 = 1
            r8 = r14
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.m1323SelectionHandlepzduO1o(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            r14.endReplaceGroup()
            goto Lf6
        Led:
            r0 = -1353409443(0xffffffffaf549c5d, float:-1.9336839E-10)
            r14.startReplaceGroup(r0)
            r14.endReplaceGroup()
        Lf6:
            r0 = -1983317861(0xffffffff89c8f89b, float:-4.8382036E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r11)
            java.lang.Object r0 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L116
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$endHandleState$2$1 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$endHandleState$2$1
            r0.<init>(r13)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0)
            r14.updateRememberedValue(r0)
        L116:
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r1 = TextFieldSelectionHandles$lambda$17(r0)
            boolean r1 = r1.getVisible()
            if (r1 == 0) goto L1a7
            r1 = -1353116090(0xffffffffaf591646, float:-1.9743948E-10)
            r14.startReplaceGroup(r1)
            java.lang.String r1 = "472@22706L168,480@23082L87,471@22660L583"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = -1983310195(0xffffffff89c9168d, float:-4.8410197E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r11)
            boolean r1 = r14.changedInstance(r13)
            java.lang.Object r2 = r14.rememberedValue()
            if (r1 != 0) goto L148
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L153
        L148:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$3$1 r1 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$3$1
            r1.<init>(r13)
            r2 = r1
            androidx.compose.foundation.text.selection.OffsetProvider r2 = (androidx.compose.foundation.text.selection.OffsetProvider) r2
            r14.updateRememberedValue(r2)
        L153:
            r1 = r2
            androidx.compose.foundation.text.selection.OffsetProvider r1 = (androidx.compose.foundation.text.selection.OffsetProvider) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r2 = TextFieldSelectionHandles$lambda$17(r0)
            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r2.getDirection()
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = TextFieldSelectionHandles$lambda$17(r0)
            boolean r4 = r0.getHandlesCrossed()
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r2 = -1983298244(0xffffffff89c9453c, float:-4.8454098E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r11)
            boolean r2 = r14.changedInstance(r13)
            java.lang.Object r5 = r14.rememberedValue()
            if (r2 != 0) goto L185
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r5 != r2) goto L190
        L185:
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$4$1 r2 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$4$1
            r2.<init>(r13, r12)
            r5 = r2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r14.updateRememberedValue(r5)
        L190:
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r0, r13, r5)
            long r5 = androidx.compose.foundation.text.BasicTextFieldKt.MinTouchTargetSizeForHandles
            r9 = 24624(0x6030, float:3.4506E-41)
            r10 = 0
            r2 = 0
            r8 = r14
            androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt.m1323SelectionHandlepzduO1o(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            r14.endReplaceGroup()
            goto L1b0
        L1a7:
            r0 = -1352540451(0xffffffffaf61dedd, float:-2.0542808E-10)
            r14.startReplaceGroup(r0)
            r14.endReplaceGroup()
        L1b0:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1b9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b9:
            androidx.compose.runtime.ScopeUpdateScope r14 = r14.endRestartGroup()
            if (r14 == 0) goto L1c9
            androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$5 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$TextFieldSelectionHandles$5
            r0.<init>(r13, r15)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L1c9:
            return
    }

    private static final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState TextFieldSelectionHandles$lambda$13(androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState> r0) {
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState) r0
            return r0
    }

    private static final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState TextFieldSelectionHandles$lambda$17(androidx.compose.runtime.State<androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState> r0) {
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState) r0
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.input.TextFieldValue access$BasicTextField$lambda$21(androidx.compose.runtime.MutableState r0) {
            androidx.compose.ui.text.input.TextFieldValue r0 = BasicTextField$lambda$21(r0)
            return r0
    }

    public static final /* synthetic */ void access$BasicTextField$lambda$22(androidx.compose.runtime.MutableState r0, androidx.compose.ui.text.input.TextFieldValue r1) {
            BasicTextField$lambda$22(r0, r1)
            return
    }

    public static final /* synthetic */ java.lang.String access$BasicTextField$lambda$25(androidx.compose.runtime.MutableState r0) {
            java.lang.String r0 = BasicTextField$lambda$25(r0)
            return r0
    }

    public static final /* synthetic */ void access$BasicTextField$lambda$26(androidx.compose.runtime.MutableState r0, java.lang.String r1) {
            BasicTextField$lambda$26(r0, r1)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.TextFieldDecorator access$getDefaultTextFieldDecorator$p() {
            androidx.compose.foundation.text.input.TextFieldDecorator r0 = androidx.compose.foundation.text.BasicTextFieldKt.DefaultTextFieldDecorator
            return r0
    }
}
