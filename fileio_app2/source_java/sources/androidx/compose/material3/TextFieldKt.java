package androidx.compose.material3;
/* compiled from: TextField.kt */
@kotlin.Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u001aØ\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+H\u0007¢\u0006\u0002\u0010,\u001aØ\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020-2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020$2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020+H\u0007¢\u0006\u0002\u0010.\u001aì\u0001\u0010/\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0011\u00100\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\u00142\u0013\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0019\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\u0002\b\u00142\u0013\u00101\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0013\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0013\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0006\u0010\"\u001a\u00020\u000e2\u0006\u00103\u001a\u0002042\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\u00142\u0013\u00106\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0013¢\u0006\u0002\b\u00142\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\u00109\u001ar\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u00020$2\u0006\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020$2\u0006\u00103\u001a\u0002042\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u0002042\u0006\u00107\u001a\u000208H\u0002ø\u0001\u0000¢\u0006\u0004\bF\u0010G\u001aR\u0010H\u001a\u00020$2\u0006\u0010I\u001a\u00020$2\u0006\u0010J\u001a\u00020$2\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020$2\u0006\u0010M\u001a\u00020$2\u0006\u0010N\u001a\u00020$2\u0006\u0010O\u001a\u00020$2\u0006\u0010C\u001a\u00020DH\u0002ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\u001a\u001a\u0010R\u001a\u00020\f*\u00020\f2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020U0TH\u0000\u001a\u009a\u0001\u0010V\u001a\u00020\u0006*\u00020W2\u0006\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020$2\u0006\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010]\u001a\u0004\u0018\u00010[2\b\u0010^\u001a\u0004\u0018\u00010[2\b\u0010_\u001a\u0004\u0018\u00010[2\b\u0010`\u001a\u0004\u0018\u00010[2\b\u0010a\u001a\u0004\u0018\u00010[2\u0006\u0010b\u001a\u00020[2\b\u0010c\u001a\u0004\u0018\u00010[2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020$2\u0006\u0010e\u001a\u00020$2\u0006\u00103\u001a\u0002042\u0006\u0010E\u001a\u000204H\u0002\u001a\u0080\u0001\u0010f\u001a\u00020\u0006*\u00020W2\u0006\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020$2\u0006\u0010g\u001a\u00020[2\b\u0010]\u001a\u0004\u0018\u00010[2\b\u0010^\u001a\u0004\u0018\u00010[2\b\u0010_\u001a\u0004\u0018\u00010[2\b\u0010`\u001a\u0004\u0018\u00010[2\b\u0010a\u001a\u0004\u0018\u00010[2\u0006\u0010b\u001a\u00020[2\b\u0010c\u001a\u0004\u0018\u00010[2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010E\u001a\u0002042\u0006\u00107\u001a\u000208H\u0002\u001a\u0014\u0010h\u001a\u00020$*\u00020$2\u0006\u0010i\u001a\u00020$H\u0002\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006j"}, d2 = {"TextFieldWithLabelVerticalPadding", "Landroidx/compose/ui/unit/Dp;", "getTextFieldWithLabelVerticalPadding", "()F", "F", "TextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "minLines", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/TextFieldColors;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V", "TextFieldLayout", "textField", "leading", "trailing", "animationProgress", "", "container", "supporting", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "calculateHeight", "textFieldHeight", "labelHeight", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "placeholderHeight", "supportingHeight", "constraints", "Landroidx/compose/ui/unit/Constraints;", "density", "calculateHeight-mKXJcVc", "(IIIIIIIIFJFLandroidx/compose/foundation/layout/PaddingValues;)I", "calculateWidth", "leadingWidth", "trailingWidth", "prefixWidth", "suffixWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "calculateWidth-yeHjK3Y", "(IIIIIIIJ)I", "drawIndicatorLine", "indicatorBorder", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", "placeWithLabel", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "width", "totalHeight", "textfieldPlaceable", "Landroidx/compose/ui/layout/Placeable;", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "containerPlaceable", "supportingPlaceable", "labelEndPosition", "textPosition", "placeWithoutLabel", "textPlaceable", "substractConstraintSafely", "from", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldKt {
    private static final float TextFieldWithLabelVerticalPadding = 0.0f;

    static {
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TextFieldKt.TextFieldWithLabelVerticalPadding = r0
            return
    }

    public static final void TextField(androidx.compose.ui.text.input.TextFieldValue r80, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r81, androidx.compose.ui.Modifier r82, boolean r83, boolean r84, androidx.compose.ui.text.TextStyle r85, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r86, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r87, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r88, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r89, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r90, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r91, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r92, boolean r93, androidx.compose.ui.text.input.VisualTransformation r94, androidx.compose.foundation.text.KeyboardOptions r95, androidx.compose.foundation.text.KeyboardActions r96, boolean r97, int r98, int r99, androidx.compose.foundation.interaction.MutableInteractionSource r100, androidx.compose.ui.graphics.Shape r101, androidx.compose.material3.TextFieldColors r102, androidx.compose.runtime.Composer r103, int r104, int r105, int r106, int r107) {
            r15 = r104
            r14 = r105
            r13 = r106
            r12 = r107
            r0 = -1268528240(0xffffffffb463cb90, float:-2.1215078E-7)
            r1 = r103
            androidx.compose.runtime.Composer r0 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(TextField)P(21,11,10,1,14,19,6,12,7,20,13,17,18,3,22,5,4,16,8,9,2,15)357@19138L7,373@19934L5,374@19989L8,386@20569L1961,386@20482L2048:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L20
            r1 = r15 | 6
            r4 = r1
            r1 = r80
            goto L34
        L20:
            r1 = r15 & 6
            if (r1 != 0) goto L31
            r1 = r80
            boolean r4 = r0.changed(r1)
            if (r4 == 0) goto L2e
            r4 = 4
            goto L2f
        L2e:
            r4 = 2
        L2f:
            r4 = r4 | r15
            goto L34
        L31:
            r1 = r80
            r4 = r15
        L34:
            r5 = r12 & 2
            if (r5 == 0) goto L3b
            r4 = r4 | 48
            goto L4e
        L3b:
            r5 = r15 & 48
            if (r5 != 0) goto L4e
            r5 = r81
            boolean r8 = r0.changedInstance(r5)
            if (r8 == 0) goto L4a
            r8 = 32
            goto L4c
        L4a:
            r8 = 16
        L4c:
            r4 = r4 | r8
            goto L50
        L4e:
            r5 = r81
        L50:
            r8 = r12 & 4
            if (r8 == 0) goto L57
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L6b
        L57:
            r11 = r15 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L6b
            r11 = r82
            boolean r16 = r0.changed(r11)
            if (r16 == 0) goto L66
            r16 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r16 = 128(0x80, float:1.8E-43)
        L68:
            r4 = r4 | r16
            goto L6d
        L6b:
            r11 = r82
        L6d:
            r16 = r12 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L78
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L8c
        L78:
            r2 = r15 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L8c
            r2 = r83
            boolean r19 = r0.changed(r2)
            if (r19 == 0) goto L87
            r19 = r17
            goto L89
        L87:
            r19 = r18
        L89:
            r4 = r4 | r19
            goto L8e
        L8c:
            r2 = r83
        L8e:
            r19 = r12 & 16
            r20 = 8192(0x2000, float:1.148E-41)
            if (r19 == 0) goto L97
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto Lab
        L97:
            r3 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto Lab
            r3 = r84
            boolean r22 = r0.changed(r3)
            if (r22 == 0) goto La6
            r22 = 16384(0x4000, float:2.2959E-41)
            goto La8
        La6:
            r22 = r20
        La8:
            r4 = r4 | r22
            goto Lad
        Lab:
            r3 = r84
        Lad:
            r22 = 196608(0x30000, float:2.75506E-40)
            r23 = r15 & r22
            if (r23 != 0) goto Lc7
            r23 = r12 & 32
            r6 = r85
            if (r23 != 0) goto Lc2
            boolean r24 = r0.changed(r6)
            if (r24 == 0) goto Lc2
            r24 = 131072(0x20000, float:1.83671E-40)
            goto Lc4
        Lc2:
            r24 = 65536(0x10000, float:9.1835E-41)
        Lc4:
            r4 = r4 | r24
            goto Lc9
        Lc7:
            r6 = r85
        Lc9:
            r24 = r12 & 64
            r25 = 1572864(0x180000, float:2.204052E-39)
            if (r24 == 0) goto Ld4
            r4 = r4 | r25
            r7 = r86
            goto Le7
        Ld4:
            r26 = r15 & r25
            r7 = r86
            if (r26 != 0) goto Le7
            boolean r27 = r0.changedInstance(r7)
            if (r27 == 0) goto Le3
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Le5
        Le3:
            r27 = 524288(0x80000, float:7.34684E-40)
        Le5:
            r4 = r4 | r27
        Le7:
            r9 = r12 & 128(0x80, float:1.8E-43)
            r28 = 4194304(0x400000, float:5.877472E-39)
            r29 = 12582912(0xc00000, float:1.7632415E-38)
            if (r9 == 0) goto Lf4
            r4 = r4 | r29
            r10 = r87
            goto L107
        Lf4:
            r30 = r15 & r29
            r10 = r87
            if (r30 != 0) goto L107
            boolean r31 = r0.changedInstance(r10)
            if (r31 == 0) goto L103
            r31 = 8388608(0x800000, float:1.1754944E-38)
            goto L105
        L103:
            r31 = r28
        L105:
            r4 = r4 | r31
        L107:
            r1 = r12 & 256(0x100, float:3.59E-43)
            r31 = 100663296(0x6000000, float:2.4074124E-35)
            if (r1 == 0) goto L112
            r4 = r4 | r31
            r2 = r88
            goto L125
        L112:
            r31 = r15 & r31
            r2 = r88
            if (r31 != 0) goto L125
            boolean r31 = r0.changedInstance(r2)
            if (r31 == 0) goto L121
            r31 = 67108864(0x4000000, float:1.5046328E-36)
            goto L123
        L121:
            r31 = 33554432(0x2000000, float:9.403955E-38)
        L123:
            r4 = r4 | r31
        L125:
            r2 = r12 & 512(0x200, float:7.17E-43)
            r31 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L130
            r4 = r4 | r31
            r3 = r89
            goto L143
        L130:
            r32 = r15 & r31
            r3 = r89
            if (r32 != 0) goto L143
            boolean r32 = r0.changedInstance(r3)
            if (r32 == 0) goto L13f
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto L141
        L13f:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        L141:
            r4 = r4 | r32
        L143:
            r3 = r12 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L14c
            r32 = r14 | 6
            r5 = r90
            goto L162
        L14c:
            r32 = r14 & 6
            r5 = r90
            if (r32 != 0) goto L160
            boolean r32 = r0.changedInstance(r5)
            if (r32 == 0) goto L15b
            r32 = 4
            goto L15d
        L15b:
            r32 = 2
        L15d:
            r32 = r14 | r32
            goto L162
        L160:
            r32 = r14
        L162:
            r5 = r12 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L169
            r32 = r32 | 48
            goto L17c
        L169:
            r33 = r14 & 48
            r6 = r91
            if (r33 != 0) goto L17c
            boolean r33 = r0.changedInstance(r6)
            if (r33 == 0) goto L178
            r33 = 32
            goto L17a
        L178:
            r33 = 16
        L17a:
            r32 = r32 | r33
        L17c:
            r6 = r32
            r7 = r12 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L185
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L199
        L185:
            r10 = r14 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L199
            r10 = r92
            boolean r32 = r0.changedInstance(r10)
            if (r32 == 0) goto L194
            r32 = 256(0x100, float:3.59E-43)
            goto L196
        L194:
            r32 = 128(0x80, float:1.8E-43)
        L196:
            r6 = r6 | r32
            goto L19b
        L199:
            r10 = r92
        L19b:
            r10 = r12 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto L1a2
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L1b4
        L1a2:
            r11 = r14 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b4
            r11 = r93
            boolean r32 = r0.changed(r11)
            if (r32 == 0) goto L1af
            goto L1b1
        L1af:
            r17 = r18
        L1b1:
            r6 = r6 | r17
            goto L1b6
        L1b4:
            r11 = r93
        L1b6:
            r11 = r12 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1bf
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
            r17 = r11
            goto L1d2
        L1bf:
            r17 = r11
            r11 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L1d2
            r11 = r94
            boolean r18 = r0.changed(r11)
            if (r18 == 0) goto L1cf
            r20 = 16384(0x4000, float:2.2959E-41)
        L1cf:
            r6 = r6 | r20
            goto L1d4
        L1d2:
            r11 = r94
        L1d4:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r12 & r18
            if (r18 == 0) goto L1e0
            r6 = r6 | r22
            r11 = r95
            goto L1f3
        L1e0:
            r20 = r14 & r22
            r11 = r95
            if (r20 != 0) goto L1f3
            boolean r20 = r0.changed(r11)
            if (r20 == 0) goto L1ef
            r20 = 131072(0x20000, float:1.83671E-40)
            goto L1f1
        L1ef:
            r20 = 65536(0x10000, float:9.1835E-41)
        L1f1:
            r6 = r6 | r20
        L1f3:
            r20 = 65536(0x10000, float:9.1835E-41)
            r20 = r12 & r20
            if (r20 == 0) goto L1fe
            r6 = r6 | r25
            r11 = r96
            goto L211
        L1fe:
            r22 = r14 & r25
            r11 = r96
            if (r22 != 0) goto L211
            boolean r22 = r0.changed(r11)
            if (r22 == 0) goto L20d
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto L20f
        L20d:
            r22 = 524288(0x80000, float:7.34684E-40)
        L20f:
            r6 = r6 | r22
        L211:
            r22 = 131072(0x20000, float:1.83671E-40)
            r22 = r12 & r22
            if (r22 == 0) goto L21c
            r6 = r6 | r29
            r11 = r97
            goto L22f
        L21c:
            r25 = r14 & r29
            r11 = r97
            if (r25 != 0) goto L22f
            boolean r25 = r0.changed(r11)
            if (r25 == 0) goto L22b
            r25 = 8388608(0x800000, float:1.1754944E-38)
            goto L22d
        L22b:
            r25 = r28
        L22d:
            r6 = r6 | r25
        L22f:
            r25 = 100663296(0x6000000, float:2.4074124E-35)
            r25 = r14 & r25
            if (r25 != 0) goto L24b
            r25 = 262144(0x40000, float:3.67342E-40)
            r25 = r12 & r25
            r11 = r98
            if (r25 != 0) goto L246
            boolean r25 = r0.changed(r11)
            if (r25 == 0) goto L246
            r25 = 67108864(0x4000000, float:1.5046328E-36)
            goto L248
        L246:
            r25 = 33554432(0x2000000, float:9.403955E-38)
        L248:
            r6 = r6 | r25
            goto L24d
        L24b:
            r11 = r98
        L24d:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r12 & r25
            if (r25 == 0) goto L258
            r6 = r6 | r31
            r11 = r99
            goto L26b
        L258:
            r29 = r14 & r31
            r11 = r99
            if (r29 != 0) goto L26b
            boolean r29 = r0.changed(r11)
            if (r29 == 0) goto L267
            r29 = 536870912(0x20000000, float:1.0842022E-19)
            goto L269
        L267:
            r29 = 268435456(0x10000000, float:2.524355E-29)
        L269:
            r6 = r6 | r29
        L26b:
            r29 = 1048576(0x100000, float:1.469368E-39)
            r29 = r12 & r29
            if (r29 == 0) goto L276
            r21 = r13 | 6
            r11 = r100
            goto L28c
        L276:
            r31 = r13 & 6
            r11 = r100
            if (r31 != 0) goto L28a
            boolean r31 = r0.changed(r11)
            if (r31 == 0) goto L285
            r21 = 4
            goto L287
        L285:
            r21 = 2
        L287:
            r21 = r13 | r21
            goto L28c
        L28a:
            r21 = r13
        L28c:
            r31 = r13 & 48
            if (r31 != 0) goto L2a6
            r31 = 2097152(0x200000, float:2.938736E-39)
            r31 = r12 & r31
            r11 = r101
            if (r31 != 0) goto L2a1
            boolean r31 = r0.changed(r11)
            if (r31 == 0) goto L2a1
            r23 = 32
            goto L2a3
        L2a1:
            r23 = 16
        L2a3:
            r21 = r21 | r23
            goto L2a8
        L2a6:
            r11 = r101
        L2a8:
            r11 = r13 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L2c2
            r11 = r12 & r28
            if (r11 != 0) goto L2bb
            r11 = r102
            boolean r23 = r0.changed(r11)
            if (r23 == 0) goto L2bd
            r27 = 256(0x100, float:3.59E-43)
            goto L2bf
        L2bb:
            r11 = r102
        L2bd:
            r27 = 128(0x80, float:1.8E-43)
        L2bf:
            r21 = r21 | r27
            goto L2c4
        L2c2:
            r11 = r102
        L2c4:
            r11 = r21
            r21 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r4 & r21
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r14) goto L315
            r13 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r13 & r6
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r14) goto L315
            r11 = r11 & 147(0x93, float:2.06E-43)
            r13 = 146(0x92, float:2.05E-43)
            if (r11 != r13) goto L315
            boolean r11 = r0.getSkipping()
            if (r11 != 0) goto L2e6
            goto L315
        L2e6:
            r0.skipToGroupEnd()
            r3 = r82
            r4 = r83
            r5 = r84
            r6 = r85
            r7 = r86
            r8 = r87
            r9 = r88
            r10 = r89
            r11 = r90
            r12 = r91
            r13 = r92
            r14 = r93
            r15 = r94
            r16 = r95
            r17 = r96
            r18 = r97
            r19 = r98
            r20 = r99
            r21 = r100
            r22 = r101
            r23 = r102
            goto L5b4
        L315:
            r0.startDefaults()
            r11 = r15 & 1
            if (r11 == 0) goto L365
            boolean r11 = r0.getDefaultsInvalid()
            if (r11 == 0) goto L323
            goto L365
        L323:
            r0.skipToGroupEnd()
            r1 = r12 & 32
            if (r1 == 0) goto L32e
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r1
        L32e:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r12
            if (r1 == 0) goto L337
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r6 = r6 & r1
        L337:
            r1 = r82
            r11 = r83
            r2 = r84
            r8 = r85
            r14 = r86
            r9 = r87
            r3 = r88
            r5 = r90
            r82 = r92
            r10 = r93
            r13 = r94
            r40 = r95
            r41 = r96
            r42 = r97
            r43 = r98
            r44 = r99
            r45 = r100
            r46 = r101
            r12 = r102
            r15 = r4
            r7 = r6
            r4 = r89
            r6 = r91
            goto L479
        L365:
            if (r8 == 0) goto L36c
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            goto L36e
        L36c:
            r8 = r82
        L36e:
            if (r16 == 0) goto L372
            r11 = 1
            goto L374
        L372:
            r11 = r83
        L374:
            if (r19 == 0) goto L379
            r16 = 0
            goto L37b
        L379:
            r16 = r84
        L37b:
            r19 = r12 & 32
            if (r19 == 0) goto L39f
            androidx.compose.runtime.ProvidableCompositionLocal r19 = androidx.compose.material3.TextKt.getLocalTextStyle()
            r14 = r19
            androidx.compose.runtime.CompositionLocal r14 = (androidx.compose.runtime.CompositionLocal) r14
            r13 = 2023513938(0x789c5f52, float:2.5372864E34)
            r82 = r8
            java.lang.String r8 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r13, r8)
            java.lang.Object r8 = r0.consume(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.text.TextStyle r8 = (androidx.compose.ui.text.TextStyle) r8
            r13 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r13
            goto L3a3
        L39f:
            r82 = r8
            r8 = r85
        L3a3:
            r13 = 0
            if (r24 == 0) goto L3a8
            r14 = r13
            goto L3aa
        L3a8:
            r14 = r86
        L3aa:
            if (r9 == 0) goto L3ae
            r9 = r13
            goto L3b0
        L3ae:
            r9 = r87
        L3b0:
            if (r1 == 0) goto L3b4
            r1 = r13
            goto L3b6
        L3b4:
            r1 = r88
        L3b6:
            if (r2 == 0) goto L3ba
            r2 = r13
            goto L3bc
        L3ba:
            r2 = r89
        L3bc:
            if (r3 == 0) goto L3c0
            r3 = r13
            goto L3c2
        L3c0:
            r3 = r90
        L3c2:
            if (r5 == 0) goto L3c6
            r5 = r13
            goto L3c8
        L3c6:
            r5 = r91
        L3c8:
            if (r7 == 0) goto L3cc
            r7 = r13
            goto L3ce
        L3cc:
            r7 = r92
        L3ce:
            if (r10 == 0) goto L3d2
            r10 = 0
            goto L3d4
        L3d2:
            r10 = r93
        L3d4:
            if (r17 == 0) goto L3dd
            androidx.compose.ui.text.input.VisualTransformation$Companion r17 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r17 = r17.getNone()
            goto L3df
        L3dd:
            r17 = r94
        L3df:
            if (r18 == 0) goto L3e8
            androidx.compose.foundation.text.KeyboardOptions$Companion r18 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r18 = r18.getDefault()
            goto L3ea
        L3e8:
            r18 = r95
        L3ea:
            if (r20 == 0) goto L3f3
            androidx.compose.foundation.text.KeyboardActions$Companion r20 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r20 = r20.getDefault()
            goto L3f5
        L3f3:
            r20 = r96
        L3f5:
            if (r22 == 0) goto L3fa
            r21 = 0
            goto L3fc
        L3fa:
            r21 = r97
        L3fc:
            r22 = 262144(0x40000, float:3.67342E-40)
            r22 = r12 & r22
            if (r22 == 0) goto L410
            if (r21 == 0) goto L407
            r22 = 1
            goto L40a
        L407:
            r22 = 2147483647(0x7fffffff, float:NaN)
        L40a:
            r23 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r6 = r6 & r23
            goto L412
        L410:
            r22 = r98
        L412:
            if (r25 == 0) goto L417
            r23 = 1
            goto L419
        L417:
            r23 = r99
        L419:
            if (r29 == 0) goto L41c
            goto L41e
        L41c:
            r13 = r100
        L41e:
            r24 = 2097152(0x200000, float:2.938736E-39)
            r24 = r12 & r24
            r83 = r1
            r1 = 6
            r84 = r2
            if (r24 == 0) goto L430
            androidx.compose.material3.TextFieldDefaults r2 = androidx.compose.material3.TextFieldDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r0, r1)
            goto L432
        L430:
            r2 = r101
        L432:
            r24 = r12 & r28
            r85 = r2
            if (r24 == 0) goto L459
            androidx.compose.material3.TextFieldDefaults r2 = androidx.compose.material3.TextFieldDefaults.INSTANCE
            androidx.compose.material3.TextFieldColors r1 = r2.colors(r0, r1)
            r46 = r85
            r12 = r1
            r15 = r4
            r45 = r13
            r2 = r16
            r13 = r17
            r40 = r18
            r41 = r20
            r42 = r21
            r43 = r22
            r44 = r23
            r1 = r82
            r4 = r84
            r82 = r7
            goto L474
        L459:
            r1 = r82
            r46 = r85
            r12 = r102
            r15 = r4
            r82 = r7
            r45 = r13
            r2 = r16
            r13 = r17
            r40 = r18
            r41 = r20
            r42 = r21
            r43 = r22
            r44 = r23
            r4 = r84
        L474:
            r7 = r6
            r6 = r5
            r5 = r3
            r3 = r83
        L479:
            r0.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L48f
            r83 = r6
            r6 = -1268528240(0xffffffffb463cb90, float:-2.1215078E-7)
            r84 = r5
            java.lang.String r5 = "androidx.compose.material3.TextField (TextField.kt:375)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r15, r7, r5)
            goto L493
        L48f:
            r84 = r5
            r83 = r6
        L493:
            r5 = -508241210(0xffffffffe1b4dac6, float:-4.1702228E20)
            r0.startReplaceGroup(r5)
            java.lang.String r5 = "377@20083L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r5)
            if (r45 != 0) goto L4c3
            r5 = -508240559(0xffffffffe1b4dd51, float:-4.170452E20)
            java.lang.String r6 = "CC(remember):TextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r6)
            java.lang.Object r5 = r0.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r5 != r6) goto L4bb
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r0.updateRememberedValue(r5)
        L4bb:
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = (androidx.compose.foundation.interaction.MutableInteractionSource) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r31 = r5
            goto L4c5
        L4c3:
            r31 = r45
        L4c5:
            r0.endReplaceGroup()
            r5 = -508235100(0xffffffffe1b4f2a4, float:-4.1723725E20)
            r0.startReplaceGroup(r5)
            java.lang.String r5 = "*381@20307L25"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r5)
            long r5 = r8.m5814getColor0d7_KjU()
            r15 = 16
            int r7 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r7 == 0) goto L4de
            goto L4f5
        L4de:
            r5 = r31
            androidx.compose.foundation.interaction.InteractionSource r5 = (androidx.compose.foundation.interaction.InteractionSource) r5
            r6 = 0
            androidx.compose.runtime.State r5 = androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState(r5, r0, r6)
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            long r5 = r12.m2342textColorXeAY9LY$material3_release(r11, r10, r5)
        L4f5:
            r48 = r5
            r0.endReplaceGroup()
            androidx.compose.ui.text.TextStyle r5 = new androidx.compose.ui.text.TextStyle
            r47 = r5
            r77 = 16777214(0xfffffe, float:2.3509884E-38)
            r78 = 0
            r50 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r47.<init>(r48, r50, r52, r53, r54, r55, r56, r57, r59, r60, r61, r62, r64, r65, r66, r67, r68, r69, r71, r72, r73, r74, r75, r76, r77, r78)
            androidx.compose.ui.text.TextStyle r24 = r8.merge(r5)
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.foundation.text.selection.TextSelectionColors r6 = r12.getTextSelectionColors()
            androidx.compose.runtime.ProvidedValue r5 = r5.provides(r6)
            androidx.compose.material3.TextFieldKt$TextField$3 r6 = new androidx.compose.material3.TextFieldKt$TextField$3
            r16 = r6
            r17 = r1
            r18 = r10
            r19 = r12
            r20 = r80
            r21 = r81
            r22 = r11
            r23 = r2
            r25 = r40
            r26 = r41
            r27 = r42
            r28 = r43
            r29 = r44
            r30 = r13
            r32 = r14
            r33 = r9
            r34 = r3
            r35 = r4
            r36 = r84
            r37 = r83
            r38 = r82
            r39 = r46
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            r7 = 54
            r15 = -1163788208(0xffffffffbaa20050, float:-0.0012359712)
            r85 = r1
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r1, r6, r0, r7)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r6 = androidx.compose.runtime.ProvidedValue.$stable
            r6 = r6 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r5, r1, r0, r6)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L593
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L593:
            r5 = r2
            r6 = r8
            r8 = r9
            r23 = r12
            r15 = r13
            r7 = r14
            r16 = r40
            r17 = r41
            r18 = r42
            r19 = r43
            r20 = r44
            r21 = r45
            r22 = r46
            r13 = r82
            r12 = r83
            r9 = r3
            r14 = r10
            r3 = r85
            r10 = r4
            r4 = r11
            r11 = r84
        L5b4:
            androidx.compose.runtime.ScopeUpdateScope r2 = r0.endRestartGroup()
            if (r2 == 0) goto L5d8
            androidx.compose.material3.TextFieldKt$TextField$4 r28 = new androidx.compose.material3.TextFieldKt$TextField$4
            r0 = r28
            r1 = r80
            r79 = r2
            r2 = r81
            r24 = r104
            r25 = r105
            r26 = r106
            r27 = r107
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r0 = r28
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r79
            r1.updateScope(r0)
        L5d8:
            return
    }

    public static final void TextField(java.lang.String r80, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r81, androidx.compose.ui.Modifier r82, boolean r83, boolean r84, androidx.compose.ui.text.TextStyle r85, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r86, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r87, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r88, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r89, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r90, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r91, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r92, boolean r93, androidx.compose.ui.text.input.VisualTransformation r94, androidx.compose.foundation.text.KeyboardOptions r95, androidx.compose.foundation.text.KeyboardActions r96, boolean r97, int r98, int r99, androidx.compose.foundation.interaction.MutableInteractionSource r100, androidx.compose.ui.graphics.Shape r101, androidx.compose.material3.TextFieldColors r102, androidx.compose.runtime.Composer r103, int r104, int r105, int r106, int r107) {
            r15 = r104
            r14 = r105
            r13 = r106
            r12 = r107
            r0 = -676242365(0xffffffffd7b15c43, float:-3.9001964E14)
            r1 = r103
            androidx.compose.runtime.Composer r0 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(TextField)P(21,11,10,1,14,19,6,12,7,20,13,17,18,3,22,5,4,16,8,9,2,15)201@10573L7,217@11369L5,218@11424L8,230@12004L1956,230@11917L2043:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L20
            r1 = r15 | 6
            r4 = r1
            r1 = r80
            goto L34
        L20:
            r1 = r15 & 6
            if (r1 != 0) goto L31
            r1 = r80
            boolean r4 = r0.changed(r1)
            if (r4 == 0) goto L2e
            r4 = 4
            goto L2f
        L2e:
            r4 = 2
        L2f:
            r4 = r4 | r15
            goto L34
        L31:
            r1 = r80
            r4 = r15
        L34:
            r5 = r12 & 2
            if (r5 == 0) goto L3b
            r4 = r4 | 48
            goto L4e
        L3b:
            r5 = r15 & 48
            if (r5 != 0) goto L4e
            r5 = r81
            boolean r8 = r0.changedInstance(r5)
            if (r8 == 0) goto L4a
            r8 = 32
            goto L4c
        L4a:
            r8 = 16
        L4c:
            r4 = r4 | r8
            goto L50
        L4e:
            r5 = r81
        L50:
            r8 = r12 & 4
            if (r8 == 0) goto L57
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L6b
        L57:
            r11 = r15 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L6b
            r11 = r82
            boolean r16 = r0.changed(r11)
            if (r16 == 0) goto L66
            r16 = 256(0x100, float:3.59E-43)
            goto L68
        L66:
            r16 = 128(0x80, float:1.8E-43)
        L68:
            r4 = r4 | r16
            goto L6d
        L6b:
            r11 = r82
        L6d:
            r16 = r12 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L78
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L8c
        L78:
            r2 = r15 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L8c
            r2 = r83
            boolean r19 = r0.changed(r2)
            if (r19 == 0) goto L87
            r19 = r17
            goto L89
        L87:
            r19 = r18
        L89:
            r4 = r4 | r19
            goto L8e
        L8c:
            r2 = r83
        L8e:
            r19 = r12 & 16
            r20 = 8192(0x2000, float:1.148E-41)
            if (r19 == 0) goto L97
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto Lab
        L97:
            r3 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto Lab
            r3 = r84
            boolean r22 = r0.changed(r3)
            if (r22 == 0) goto La6
            r22 = 16384(0x4000, float:2.2959E-41)
            goto La8
        La6:
            r22 = r20
        La8:
            r4 = r4 | r22
            goto Lad
        Lab:
            r3 = r84
        Lad:
            r22 = 196608(0x30000, float:2.75506E-40)
            r23 = r15 & r22
            if (r23 != 0) goto Lc7
            r23 = r12 & 32
            r6 = r85
            if (r23 != 0) goto Lc2
            boolean r24 = r0.changed(r6)
            if (r24 == 0) goto Lc2
            r24 = 131072(0x20000, float:1.83671E-40)
            goto Lc4
        Lc2:
            r24 = 65536(0x10000, float:9.1835E-41)
        Lc4:
            r4 = r4 | r24
            goto Lc9
        Lc7:
            r6 = r85
        Lc9:
            r24 = r12 & 64
            r25 = 1572864(0x180000, float:2.204052E-39)
            if (r24 == 0) goto Ld4
            r4 = r4 | r25
            r7 = r86
            goto Le7
        Ld4:
            r26 = r15 & r25
            r7 = r86
            if (r26 != 0) goto Le7
            boolean r27 = r0.changedInstance(r7)
            if (r27 == 0) goto Le3
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Le5
        Le3:
            r27 = 524288(0x80000, float:7.34684E-40)
        Le5:
            r4 = r4 | r27
        Le7:
            r9 = r12 & 128(0x80, float:1.8E-43)
            r28 = 4194304(0x400000, float:5.877472E-39)
            r29 = 12582912(0xc00000, float:1.7632415E-38)
            if (r9 == 0) goto Lf4
            r4 = r4 | r29
            r10 = r87
            goto L107
        Lf4:
            r30 = r15 & r29
            r10 = r87
            if (r30 != 0) goto L107
            boolean r31 = r0.changedInstance(r10)
            if (r31 == 0) goto L103
            r31 = 8388608(0x800000, float:1.1754944E-38)
            goto L105
        L103:
            r31 = r28
        L105:
            r4 = r4 | r31
        L107:
            r1 = r12 & 256(0x100, float:3.59E-43)
            r31 = 100663296(0x6000000, float:2.4074124E-35)
            if (r1 == 0) goto L112
            r4 = r4 | r31
            r2 = r88
            goto L125
        L112:
            r31 = r15 & r31
            r2 = r88
            if (r31 != 0) goto L125
            boolean r31 = r0.changedInstance(r2)
            if (r31 == 0) goto L121
            r31 = 67108864(0x4000000, float:1.5046328E-36)
            goto L123
        L121:
            r31 = 33554432(0x2000000, float:9.403955E-38)
        L123:
            r4 = r4 | r31
        L125:
            r2 = r12 & 512(0x200, float:7.17E-43)
            r31 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L130
            r4 = r4 | r31
            r3 = r89
            goto L143
        L130:
            r32 = r15 & r31
            r3 = r89
            if (r32 != 0) goto L143
            boolean r32 = r0.changedInstance(r3)
            if (r32 == 0) goto L13f
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto L141
        L13f:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        L141:
            r4 = r4 | r32
        L143:
            r3 = r12 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L14c
            r32 = r14 | 6
            r5 = r90
            goto L162
        L14c:
            r32 = r14 & 6
            r5 = r90
            if (r32 != 0) goto L160
            boolean r32 = r0.changedInstance(r5)
            if (r32 == 0) goto L15b
            r32 = 4
            goto L15d
        L15b:
            r32 = 2
        L15d:
            r32 = r14 | r32
            goto L162
        L160:
            r32 = r14
        L162:
            r5 = r12 & 2048(0x800, float:2.87E-42)
            if (r5 == 0) goto L169
            r32 = r32 | 48
            goto L17c
        L169:
            r33 = r14 & 48
            r6 = r91
            if (r33 != 0) goto L17c
            boolean r33 = r0.changedInstance(r6)
            if (r33 == 0) goto L178
            r33 = 32
            goto L17a
        L178:
            r33 = 16
        L17a:
            r32 = r32 | r33
        L17c:
            r6 = r32
            r7 = r12 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L185
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L199
        L185:
            r10 = r14 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L199
            r10 = r92
            boolean r32 = r0.changedInstance(r10)
            if (r32 == 0) goto L194
            r32 = 256(0x100, float:3.59E-43)
            goto L196
        L194:
            r32 = 128(0x80, float:1.8E-43)
        L196:
            r6 = r6 | r32
            goto L19b
        L199:
            r10 = r92
        L19b:
            r10 = r12 & 8192(0x2000, float:1.148E-41)
            if (r10 == 0) goto L1a2
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L1b4
        L1a2:
            r11 = r14 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L1b4
            r11 = r93
            boolean r32 = r0.changed(r11)
            if (r32 == 0) goto L1af
            goto L1b1
        L1af:
            r17 = r18
        L1b1:
            r6 = r6 | r17
            goto L1b6
        L1b4:
            r11 = r93
        L1b6:
            r11 = r12 & 16384(0x4000, float:2.2959E-41)
            if (r11 == 0) goto L1bf
            r6 = r6 | 24576(0x6000, float:3.4438E-41)
            r17 = r11
            goto L1d2
        L1bf:
            r17 = r11
            r11 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L1d2
            r11 = r94
            boolean r18 = r0.changed(r11)
            if (r18 == 0) goto L1cf
            r20 = 16384(0x4000, float:2.2959E-41)
        L1cf:
            r6 = r6 | r20
            goto L1d4
        L1d2:
            r11 = r94
        L1d4:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r12 & r18
            if (r18 == 0) goto L1e0
            r6 = r6 | r22
            r11 = r95
            goto L1f3
        L1e0:
            r20 = r14 & r22
            r11 = r95
            if (r20 != 0) goto L1f3
            boolean r20 = r0.changed(r11)
            if (r20 == 0) goto L1ef
            r20 = 131072(0x20000, float:1.83671E-40)
            goto L1f1
        L1ef:
            r20 = 65536(0x10000, float:9.1835E-41)
        L1f1:
            r6 = r6 | r20
        L1f3:
            r20 = 65536(0x10000, float:9.1835E-41)
            r20 = r12 & r20
            if (r20 == 0) goto L1fe
            r6 = r6 | r25
            r11 = r96
            goto L211
        L1fe:
            r22 = r14 & r25
            r11 = r96
            if (r22 != 0) goto L211
            boolean r22 = r0.changed(r11)
            if (r22 == 0) goto L20d
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto L20f
        L20d:
            r22 = 524288(0x80000, float:7.34684E-40)
        L20f:
            r6 = r6 | r22
        L211:
            r22 = 131072(0x20000, float:1.83671E-40)
            r22 = r12 & r22
            if (r22 == 0) goto L21c
            r6 = r6 | r29
            r11 = r97
            goto L22f
        L21c:
            r25 = r14 & r29
            r11 = r97
            if (r25 != 0) goto L22f
            boolean r25 = r0.changed(r11)
            if (r25 == 0) goto L22b
            r25 = 8388608(0x800000, float:1.1754944E-38)
            goto L22d
        L22b:
            r25 = r28
        L22d:
            r6 = r6 | r25
        L22f:
            r25 = 100663296(0x6000000, float:2.4074124E-35)
            r25 = r14 & r25
            if (r25 != 0) goto L24b
            r25 = 262144(0x40000, float:3.67342E-40)
            r25 = r12 & r25
            r11 = r98
            if (r25 != 0) goto L246
            boolean r25 = r0.changed(r11)
            if (r25 == 0) goto L246
            r25 = 67108864(0x4000000, float:1.5046328E-36)
            goto L248
        L246:
            r25 = 33554432(0x2000000, float:9.403955E-38)
        L248:
            r6 = r6 | r25
            goto L24d
        L24b:
            r11 = r98
        L24d:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r12 & r25
            if (r25 == 0) goto L258
            r6 = r6 | r31
            r11 = r99
            goto L26b
        L258:
            r29 = r14 & r31
            r11 = r99
            if (r29 != 0) goto L26b
            boolean r29 = r0.changed(r11)
            if (r29 == 0) goto L267
            r29 = 536870912(0x20000000, float:1.0842022E-19)
            goto L269
        L267:
            r29 = 268435456(0x10000000, float:2.524355E-29)
        L269:
            r6 = r6 | r29
        L26b:
            r29 = 1048576(0x100000, float:1.469368E-39)
            r29 = r12 & r29
            if (r29 == 0) goto L276
            r21 = r13 | 6
            r11 = r100
            goto L28c
        L276:
            r31 = r13 & 6
            r11 = r100
            if (r31 != 0) goto L28a
            boolean r31 = r0.changed(r11)
            if (r31 == 0) goto L285
            r21 = 4
            goto L287
        L285:
            r21 = 2
        L287:
            r21 = r13 | r21
            goto L28c
        L28a:
            r21 = r13
        L28c:
            r31 = r13 & 48
            if (r31 != 0) goto L2a6
            r31 = 2097152(0x200000, float:2.938736E-39)
            r31 = r12 & r31
            r11 = r101
            if (r31 != 0) goto L2a1
            boolean r31 = r0.changed(r11)
            if (r31 == 0) goto L2a1
            r23 = 32
            goto L2a3
        L2a1:
            r23 = 16
        L2a3:
            r21 = r21 | r23
            goto L2a8
        L2a6:
            r11 = r101
        L2a8:
            r11 = r13 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L2c2
            r11 = r12 & r28
            if (r11 != 0) goto L2bb
            r11 = r102
            boolean r23 = r0.changed(r11)
            if (r23 == 0) goto L2bd
            r27 = 256(0x100, float:3.59E-43)
            goto L2bf
        L2bb:
            r11 = r102
        L2bd:
            r27 = 128(0x80, float:1.8E-43)
        L2bf:
            r21 = r21 | r27
            goto L2c4
        L2c2:
            r11 = r102
        L2c4:
            r11 = r21
            r21 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r4 & r21
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r14) goto L315
            r13 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r13 & r6
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 != r14) goto L315
            r11 = r11 & 147(0x93, float:2.06E-43)
            r13 = 146(0x92, float:2.05E-43)
            if (r11 != r13) goto L315
            boolean r11 = r0.getSkipping()
            if (r11 != 0) goto L2e6
            goto L315
        L2e6:
            r0.skipToGroupEnd()
            r3 = r82
            r4 = r83
            r5 = r84
            r6 = r85
            r7 = r86
            r8 = r87
            r9 = r88
            r10 = r89
            r11 = r90
            r12 = r91
            r13 = r92
            r14 = r93
            r15 = r94
            r16 = r95
            r17 = r96
            r18 = r97
            r19 = r98
            r20 = r99
            r21 = r100
            r22 = r101
            r23 = r102
            goto L5b4
        L315:
            r0.startDefaults()
            r11 = r15 & 1
            if (r11 == 0) goto L365
            boolean r11 = r0.getDefaultsInvalid()
            if (r11 == 0) goto L323
            goto L365
        L323:
            r0.skipToGroupEnd()
            r1 = r12 & 32
            if (r1 == 0) goto L32e
            r1 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r1
        L32e:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r12
            if (r1 == 0) goto L337
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r6 = r6 & r1
        L337:
            r1 = r82
            r11 = r83
            r2 = r84
            r8 = r85
            r14 = r86
            r9 = r87
            r3 = r88
            r5 = r90
            r82 = r92
            r10 = r93
            r13 = r94
            r40 = r95
            r41 = r96
            r42 = r97
            r43 = r98
            r44 = r99
            r45 = r100
            r46 = r101
            r12 = r102
            r15 = r4
            r7 = r6
            r4 = r89
            r6 = r91
            goto L479
        L365:
            if (r8 == 0) goto L36c
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            goto L36e
        L36c:
            r8 = r82
        L36e:
            if (r16 == 0) goto L372
            r11 = 1
            goto L374
        L372:
            r11 = r83
        L374:
            if (r19 == 0) goto L379
            r16 = 0
            goto L37b
        L379:
            r16 = r84
        L37b:
            r19 = r12 & 32
            if (r19 == 0) goto L39f
            androidx.compose.runtime.ProvidableCompositionLocal r19 = androidx.compose.material3.TextKt.getLocalTextStyle()
            r14 = r19
            androidx.compose.runtime.CompositionLocal r14 = (androidx.compose.runtime.CompositionLocal) r14
            r13 = 2023513938(0x789c5f52, float:2.5372864E34)
            r82 = r8
            java.lang.String r8 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r13, r8)
            java.lang.Object r8 = r0.consume(r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.ui.text.TextStyle r8 = (androidx.compose.ui.text.TextStyle) r8
            r13 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r13
            goto L3a3
        L39f:
            r82 = r8
            r8 = r85
        L3a3:
            r13 = 0
            if (r24 == 0) goto L3a8
            r14 = r13
            goto L3aa
        L3a8:
            r14 = r86
        L3aa:
            if (r9 == 0) goto L3ae
            r9 = r13
            goto L3b0
        L3ae:
            r9 = r87
        L3b0:
            if (r1 == 0) goto L3b4
            r1 = r13
            goto L3b6
        L3b4:
            r1 = r88
        L3b6:
            if (r2 == 0) goto L3ba
            r2 = r13
            goto L3bc
        L3ba:
            r2 = r89
        L3bc:
            if (r3 == 0) goto L3c0
            r3 = r13
            goto L3c2
        L3c0:
            r3 = r90
        L3c2:
            if (r5 == 0) goto L3c6
            r5 = r13
            goto L3c8
        L3c6:
            r5 = r91
        L3c8:
            if (r7 == 0) goto L3cc
            r7 = r13
            goto L3ce
        L3cc:
            r7 = r92
        L3ce:
            if (r10 == 0) goto L3d2
            r10 = 0
            goto L3d4
        L3d2:
            r10 = r93
        L3d4:
            if (r17 == 0) goto L3dd
            androidx.compose.ui.text.input.VisualTransformation$Companion r17 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r17 = r17.getNone()
            goto L3df
        L3dd:
            r17 = r94
        L3df:
            if (r18 == 0) goto L3e8
            androidx.compose.foundation.text.KeyboardOptions$Companion r18 = androidx.compose.foundation.text.KeyboardOptions.Companion
            androidx.compose.foundation.text.KeyboardOptions r18 = r18.getDefault()
            goto L3ea
        L3e8:
            r18 = r95
        L3ea:
            if (r20 == 0) goto L3f3
            androidx.compose.foundation.text.KeyboardActions$Companion r20 = androidx.compose.foundation.text.KeyboardActions.Companion
            androidx.compose.foundation.text.KeyboardActions r20 = r20.getDefault()
            goto L3f5
        L3f3:
            r20 = r96
        L3f5:
            if (r22 == 0) goto L3fa
            r21 = 0
            goto L3fc
        L3fa:
            r21 = r97
        L3fc:
            r22 = 262144(0x40000, float:3.67342E-40)
            r22 = r12 & r22
            if (r22 == 0) goto L410
            if (r21 == 0) goto L407
            r22 = 1
            goto L40a
        L407:
            r22 = 2147483647(0x7fffffff, float:NaN)
        L40a:
            r23 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r6 = r6 & r23
            goto L412
        L410:
            r22 = r98
        L412:
            if (r25 == 0) goto L417
            r23 = 1
            goto L419
        L417:
            r23 = r99
        L419:
            if (r29 == 0) goto L41c
            goto L41e
        L41c:
            r13 = r100
        L41e:
            r24 = 2097152(0x200000, float:2.938736E-39)
            r24 = r12 & r24
            r83 = r1
            r1 = 6
            r84 = r2
            if (r24 == 0) goto L430
            androidx.compose.material3.TextFieldDefaults r2 = androidx.compose.material3.TextFieldDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r0, r1)
            goto L432
        L430:
            r2 = r101
        L432:
            r24 = r12 & r28
            r85 = r2
            if (r24 == 0) goto L459
            androidx.compose.material3.TextFieldDefaults r2 = androidx.compose.material3.TextFieldDefaults.INSTANCE
            androidx.compose.material3.TextFieldColors r1 = r2.colors(r0, r1)
            r46 = r85
            r12 = r1
            r15 = r4
            r45 = r13
            r2 = r16
            r13 = r17
            r40 = r18
            r41 = r20
            r42 = r21
            r43 = r22
            r44 = r23
            r1 = r82
            r4 = r84
            r82 = r7
            goto L474
        L459:
            r1 = r82
            r46 = r85
            r12 = r102
            r15 = r4
            r82 = r7
            r45 = r13
            r2 = r16
            r13 = r17
            r40 = r18
            r41 = r20
            r42 = r21
            r43 = r22
            r44 = r23
            r4 = r84
        L474:
            r7 = r6
            r6 = r5
            r5 = r3
            r3 = r83
        L479:
            r0.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L48f
            r83 = r6
            r6 = -676242365(0xffffffffd7b15c43, float:-3.9001964E14)
            r84 = r5
            java.lang.String r5 = "androidx.compose.material3.TextField (TextField.kt:219)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r15, r7, r5)
            goto L493
        L48f:
            r84 = r5
            r83 = r6
        L493:
            r5 = -508515290(0xffffffffe1b0ac26, float:-4.0737894E20)
            r0.startReplaceGroup(r5)
            java.lang.String r5 = "221@11518L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r5)
            if (r45 != 0) goto L4c3
            r5 = -508514639(0xffffffffe1b0aeb1, float:-4.0740185E20)
            java.lang.String r6 = "CC(remember):TextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r6)
            java.lang.Object r5 = r0.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r5 != r6) goto L4bb
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r0.updateRememberedValue(r5)
        L4bb:
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = (androidx.compose.foundation.interaction.MutableInteractionSource) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r31 = r5
            goto L4c5
        L4c3:
            r31 = r45
        L4c5:
            r0.endReplaceGroup()
            r5 = -508509180(0xffffffffe1b0c404, float:-4.0759392E20)
            r0.startReplaceGroup(r5)
            java.lang.String r5 = "*225@11742L25"
            androidx.compose.runtime.ComposerKt.sourceInformation(r0, r5)
            long r5 = r8.m5814getColor0d7_KjU()
            r15 = 16
            int r7 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r7 == 0) goto L4de
            goto L4f5
        L4de:
            r5 = r31
            androidx.compose.foundation.interaction.InteractionSource r5 = (androidx.compose.foundation.interaction.InteractionSource) r5
            r6 = 0
            androidx.compose.runtime.State r5 = androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState(r5, r0, r6)
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            long r5 = r12.m2342textColorXeAY9LY$material3_release(r11, r10, r5)
        L4f5:
            r48 = r5
            r0.endReplaceGroup()
            androidx.compose.ui.text.TextStyle r5 = new androidx.compose.ui.text.TextStyle
            r47 = r5
            r77 = 16777214(0xfffffe, float:2.3509884E-38)
            r78 = 0
            r50 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r57 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r62 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r47.<init>(r48, r50, r52, r53, r54, r55, r56, r57, r59, r60, r61, r62, r64, r65, r66, r67, r68, r69, r71, r72, r73, r74, r75, r76, r77, r78)
            androidx.compose.ui.text.TextStyle r24 = r8.merge(r5)
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.foundation.text.selection.TextSelectionColors r6 = r12.getTextSelectionColors()
            androidx.compose.runtime.ProvidedValue r5 = r5.provides(r6)
            androidx.compose.material3.TextFieldKt$TextField$1 r6 = new androidx.compose.material3.TextFieldKt$TextField$1
            r16 = r6
            r17 = r1
            r18 = r10
            r19 = r12
            r20 = r80
            r21 = r81
            r22 = r11
            r23 = r2
            r25 = r40
            r26 = r41
            r27 = r42
            r28 = r43
            r29 = r44
            r30 = r13
            r32 = r14
            r33 = r9
            r34 = r3
            r35 = r4
            r36 = r84
            r37 = r83
            r38 = r82
            r39 = r46
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            r7 = 54
            r15 = 1859145987(0x6ed05103, float:3.223541E28)
            r85 = r1
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r1, r6, r0, r7)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r6 = androidx.compose.runtime.ProvidedValue.$stable
            r6 = r6 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r5, r1, r0, r6)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L593
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L593:
            r5 = r2
            r6 = r8
            r8 = r9
            r23 = r12
            r15 = r13
            r7 = r14
            r16 = r40
            r17 = r41
            r18 = r42
            r19 = r43
            r20 = r44
            r21 = r45
            r22 = r46
            r13 = r82
            r12 = r83
            r9 = r3
            r14 = r10
            r3 = r85
            r10 = r4
            r4 = r11
            r11 = r84
        L5b4:
            androidx.compose.runtime.ScopeUpdateScope r2 = r0.endRestartGroup()
            if (r2 == 0) goto L5d8
            androidx.compose.material3.TextFieldKt$TextField$2 r28 = new androidx.compose.material3.TextFieldKt$TextField$2
            r0 = r28
            r1 = r80
            r79 = r2
            r2 = r81
            r24 = r104
            r25 = r105
            r26 = r106
            r27 = r107
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r0 = r28
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r79
            r1.updateScope(r0)
        L5d8:
            return
    }

    public static final void TextFieldLayout(androidx.compose.ui.Modifier r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r42, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r45, boolean r46, float r47, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, androidx.compose.foundation.layout.PaddingValues r50, androidx.compose.runtime.Composer r51, int r52, int r53) {
            r1 = r38
            r2 = r39
            r3 = r40
            r4 = r41
            r5 = r42
            r6 = r43
            r7 = r44
            r8 = r45
            r9 = r46
            r10 = r47
            r11 = r48
            r12 = r49
            r13 = r50
            r14 = r52
            r15 = r53
            r0 = -1830307184(0xffffffff92e7ba90, float:-1.4624141E-27)
            r13 = r51
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            java.lang.String r0 = "C(TextFieldLayout)P(4,11,2,6,3,12,7,9,8!2,10)455@23228L147,458@23423L7,459@23435L4118:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r0)
            r0 = r14 & 6
            r17 = 4
            if (r0 != 0) goto L3e
            boolean r0 = r13.changed(r1)
            if (r0 == 0) goto L3b
            r0 = r17
            goto L3c
        L3b:
            r0 = 2
        L3c:
            r0 = r0 | r14
            goto L3f
        L3e:
            r0 = r14
        L3f:
            r18 = r14 & 48
            r19 = 16
            if (r18 != 0) goto L52
            boolean r18 = r13.changedInstance(r2)
            if (r18 == 0) goto L4e
            r18 = 32
            goto L50
        L4e:
            r18 = r19
        L50:
            r0 = r0 | r18
        L52:
            r12 = r14 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L62
            boolean r12 = r13.changedInstance(r3)
            if (r12 == 0) goto L5f
            r12 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r12 = 128(0x80, float:1.8E-43)
        L61:
            r0 = r0 | r12
        L62:
            r12 = r14 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L72
            boolean r12 = r13.changedInstance(r4)
            if (r12 == 0) goto L6f
            r12 = 2048(0x800, float:2.87E-42)
            goto L71
        L6f:
            r12 = 1024(0x400, float:1.435E-42)
        L71:
            r0 = r0 | r12
        L72:
            r12 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L82
            boolean r12 = r13.changedInstance(r5)
            if (r12 == 0) goto L7f
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L81
        L7f:
            r12 = 8192(0x2000, float:1.148E-41)
        L81:
            r0 = r0 | r12
        L82:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r14
            if (r12 != 0) goto L93
            boolean r12 = r13.changedInstance(r6)
            if (r12 == 0) goto L90
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L92
        L90:
            r12 = 65536(0x10000, float:9.1835E-41)
        L92:
            r0 = r0 | r12
        L93:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r14
            if (r12 != 0) goto La4
            boolean r12 = r13.changedInstance(r7)
            if (r12 == 0) goto La1
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto La3
        La1:
            r12 = 524288(0x80000, float:7.34684E-40)
        La3:
            r0 = r0 | r12
        La4:
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r12 & r14
            if (r12 != 0) goto Lb5
            boolean r12 = r13.changedInstance(r8)
            if (r12 == 0) goto Lb2
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb4
        Lb2:
            r12 = 4194304(0x400000, float:5.877472E-39)
        Lb4:
            r0 = r0 | r12
        Lb5:
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = r12 & r14
            if (r12 != 0) goto Lc6
            boolean r12 = r13.changed(r9)
            if (r12 == 0) goto Lc3
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc5
        Lc3:
            r12 = 33554432(0x2000000, float:9.403955E-38)
        Lc5:
            r0 = r0 | r12
        Lc6:
            r12 = 805306368(0x30000000, float:4.656613E-10)
            r12 = r12 & r14
            if (r12 != 0) goto Ld7
            boolean r12 = r13.changed(r10)
            if (r12 == 0) goto Ld4
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld6
        Ld4:
            r12 = 268435456(0x10000000, float:2.524355E-29)
        Ld6:
            r0 = r0 | r12
        Ld7:
            r12 = r15 & 6
            if (r12 != 0) goto Le7
            boolean r12 = r13.changedInstance(r11)
            if (r12 == 0) goto Le2
            goto Le4
        Le2:
            r17 = 2
        Le4:
            r12 = r15 | r17
            goto Le8
        Le7:
            r12 = r15
        Le8:
            r17 = r15 & 48
            r2 = r49
            r14 = 2
            if (r17 != 0) goto Lf9
            boolean r18 = r13.changedInstance(r2)
            if (r18 == 0) goto Lf7
            r19 = 32
        Lf7:
            r12 = r12 | r19
        Lf9:
            r14 = r15 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L10d
            r14 = r50
            boolean r18 = r13.changed(r14)
            if (r18 == 0) goto L108
            r18 = 256(0x100, float:3.59E-43)
            goto L10a
        L108:
            r18 = 128(0x80, float:1.8E-43)
        L10a:
            r12 = r12 | r18
            goto L10f
        L10d:
            r14 = r50
        L10f:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r15 = r0 & r18
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r15 != r2) goto L132
            r2 = r12 & 147(0x93, float:2.06E-43)
            r15 = 146(0x92, float:2.05E-43)
            if (r2 != r15) goto L132
            boolean r2 = r13.getSkipping()
            if (r2 != 0) goto L126
            goto L132
        L126:
            r13.skipToGroupEnd()
            r2 = r39
            r6 = r3
            r11 = r7
            r3 = r49
            r7 = r4
            goto L993
        L132:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L140
            java.lang.String r2 = "androidx.compose.material3.TextFieldLayout (TextField.kt:453)"
            r15 = -1830307184(0xffffffff92e7ba90, float:-1.4624141E-27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r0, r12, r2)
        L140:
            r2 = -1052646361(0xffffffffc141e427, float:-12.118201)
            java.lang.String r15 = "CC(remember):TextField.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r15)
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r0
            r15 = 67108864(0x4000000, float:1.5046328E-36)
            if (r2 != r15) goto L151
            r2 = 1
            goto L152
        L151:
            r2 = 0
        L152:
            r15 = 1879048192(0x70000000, float:1.5845633E29)
            r15 = r15 & r0
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            if (r15 != r4) goto L15b
            r4 = 1
            goto L15c
        L15b:
            r4 = 0
        L15c:
            r2 = r2 | r4
            r4 = r12 & 896(0x380, float:1.256E-42)
            r15 = 256(0x100, float:3.59E-43)
            if (r4 != r15) goto L165
            r4 = 1
            goto L166
        L165:
            r4 = 0
        L166:
            r2 = r2 | r4
            java.lang.Object r4 = r13.rememberedValue()
            if (r2 != 0) goto L175
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L17d
        L175:
            androidx.compose.material3.TextFieldMeasurePolicy r4 = new androidx.compose.material3.TextFieldMeasurePolicy
            r4.<init>(r9, r10, r14)
            r13.updateRememberedValue(r4)
        L17d:
            androidx.compose.material3.TextFieldMeasurePolicy r4 = (androidx.compose.material3.TextFieldMeasurePolicy) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r15 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r9 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r15, r9)
            java.lang.Object r2 = r13.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.unit.LayoutDirection r2 = (androidx.compose.ui.unit.LayoutDirection) r2
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r15 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r15)
            r9 = 0
            int r19 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r10 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r20 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r1 = r20.getConstructor()
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r8)
            androidx.compose.runtime.Applier r3 = r13.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L1c7
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1c7:
            r13.startReusableNode()
            boolean r3 = r13.getInserting()
            if (r3 == 0) goto L1d4
            r13.createNode(r1)
            goto L1d7
        L1d4:
            r13.useNode()
        L1d7:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.layout.MeasurePolicy r4 = (androidx.compose.ui.layout.MeasurePolicy) r4
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r9, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r4 = r1.getInserting()
            if (r4 != 0) goto L209
            java.lang.Object r4 = r1.rememberedValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r19)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r9)
            if (r4 != 0) goto L217
        L209:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r19)
            r1.updateRememberedValue(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r19)
            r1.apply(r4, r3)
        L217:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r10, r3)
            r1 = -1362557328(0xffffffffaec90670, float:-9.141565E-11)
            java.lang.String r3 = "C465@23754L11,550@26868L187:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r3)
            r1 = r12 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r11.invoke(r13, r1)
            r1 = 1341517187(0x4ff5ed83, float:8.251967E9)
            r13.startReplaceGroup(r1)
            java.lang.String r1 = "468@23818L219"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            java.lang.String r4 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            if (r5 == 0) goto L317
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            java.lang.String r3 = "Leading"
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r10, r3)
            androidx.compose.ui.Modifier r10 = androidx.compose.material3.internal.TextFieldImplKt.getIconDefaultSizeModifier()
            androidx.compose.ui.Modifier r3 = r3.then(r10)
            androidx.compose.ui.Alignment$Companion r10 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r10 = r10.getCenter()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r4)
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r10 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r10, r9)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r11, r15)
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r21 = androidx.compose.ui.node.ComposeUiNode.Companion
            r22 = r12
            kotlin.jvm.functions.Function0 r12 = r21.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r7, r8)
            androidx.compose.runtime.Applier r7 = r13.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L290
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L290:
            r13.startReusableNode()
            boolean r7 = r13.getInserting()
            if (r7 == 0) goto L29d
            r13.createNode(r12)
            goto L2a0
        L29d:
            r13.useNode()
        L2a0:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r10, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r9, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r10 = r7.getInserting()
            if (r10 != 0) goto L2d0
            java.lang.Object r10 = r7.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L2de
        L2d0:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            r7.updateRememberedValue(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            r7.apply(r10, r9)
        L2de:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r3, r9)
            r3 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r3 = (androidx.compose.foundation.layout.BoxScope) r3
            r3 = -948431736(0xffffffffc7781488, float:-63508.53)
            java.lang.String r7 = "C472@24010L9:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r7)
            int r3 = r0 >> 12
            r3 = r3 & 14
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.invoke(r13, r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            goto L319
        L317:
            r22 = r12
        L319:
            r13.endReplaceGroup()
            r3 = 1341526310(0x4ff61126, float:8.256638E9)
            r13.startReplaceGroup(r3)
            java.lang.String r3 = "476@24104L221"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r3)
            if (r6 == 0) goto L3fb
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            java.lang.String r7 = "Trailing"
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r3, r7)
            androidx.compose.ui.Modifier r7 = androidx.compose.material3.internal.TextFieldImplKt.getIconDefaultSizeModifier()
            androidx.compose.ui.Modifier r3 = r3.then(r7)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getCenter()
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r4)
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r9)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r10, r15)
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r12, r8)
            androidx.compose.runtime.Applier r12 = r13.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L375
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L375:
            r13.startReusableNode()
            boolean r12 = r13.getInserting()
            if (r12 == 0) goto L382
            r13.createNode(r11)
            goto L385
        L382:
            r13.useNode()
        L385:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r7, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r9, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r9 = r11.getInserting()
            if (r9 != 0) goto L3b5
            java.lang.Object r9 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r12)
            if (r9 != 0) goto L3c3
        L3b5:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r11.updateRememberedValue(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r11.apply(r9, r7)
        L3c3:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r3, r7)
            r3 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r3 = (androidx.compose.foundation.layout.BoxScope) r3
            r3 = -948147001(0xffffffffc77c6cc7, float:-64620.777)
            java.lang.String r7 = "C480@24297L10:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r7)
            int r3 = r0 >> 15
            r3 = r3 & 14
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6.invoke(r13, r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
        L3fb:
            r13.endReplaceGroup()
            float r3 = androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(r14, r2)
            float r2 = androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(r14, r2)
            if (r5 == 0) goto L420
            float r7 = androidx.compose.material3.internal.TextFieldImplKt.getHorizontalIconPadding()
            float r3 = r3 - r7
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            r7 = 0
            float r9 = (float) r7
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            float r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r9)
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            goto L421
        L420:
            r7 = 0
        L421:
            if (r6 == 0) goto L439
            float r9 = androidx.compose.material3.internal.TextFieldImplKt.getHorizontalIconPadding()
            float r2 = r2 - r9
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r9 = (float) r7
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            float r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r7)
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        L439:
            r7 = 1341556924(0x4ff688bc, float:8.2723123E9)
            r13.startReplaceGroup(r7)
            java.lang.String r7 = "501@25056L309"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r7)
            r7 = 0
            r10 = 0
            r11 = r44
            if (r11 == 0) goto L535
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            java.lang.String r9 = "Prefix"
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r12, r9)
            float r12 = androidx.compose.material3.internal.TextFieldImplKt.getMinTextLineHeight()
            r5 = 2
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r9, r12, r7, r5, r10)
            r5 = 3
            r12 = 0
            androidx.compose.ui.Modifier r23 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r9, r10, r12, r5, r10)
            float r26 = androidx.compose.material3.internal.TextFieldImplKt.getPrefixSuffixTextPadding()
            r28 = 10
            r29 = 0
            r25 = 0
            r27 = 0
            r24 = r3
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r23, r24, r25, r26, r27, r28, r29)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r4)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
            r12 = 0
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r12)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r7, r15)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r12)
            androidx.compose.runtime.CompositionLocalMap r12 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r23 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r10 = r23.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r6, r8)
            androidx.compose.runtime.Applier r6 = r13.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L4af
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L4af:
            r13.startReusableNode()
            boolean r6 = r13.getInserting()
            if (r6 == 0) goto L4bc
            r13.createNode(r10)
            goto L4bf
        L4bc:
            r13.useNode()
        L4bf:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r9, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r12, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r10 = r6.getInserting()
            if (r10 != 0) goto L4ef
            java.lang.Object r10 = r6.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L4fd
        L4ef:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            r6.updateRememberedValue(r10)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.apply(r7, r9)
        L4fd:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r5, r7)
            r5 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r5 = (androidx.compose.foundation.layout.BoxScope) r5
            r5 = -947113399(0xffffffffc78c3249, float:-71780.57)
            java.lang.String r6 = "C507@25339L8:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r6)
            int r5 = r0 >> 18
            r5 = r5 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r11.invoke(r13, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
        L535:
            r13.endReplaceGroup()
            r5 = 1341568890(0x4ff6b77a, float:8.278439E9)
            r13.startReplaceGroup(r5)
            java.lang.String r5 = "511@25430L307"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r5)
            r5 = r8
            r8 = r45
            if (r8 == 0) goto L635
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            java.lang.String r7 = "Suffix"
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r6, r7)
            float r7 = androidx.compose.material3.internal.TextFieldImplKt.getMinTextLineHeight()
            r9 = 0
            r10 = 2
            r12 = 0
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r6, r7, r9, r10, r12)
            r7 = 3
            r9 = 0
            androidx.compose.ui.Modifier r23 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r6, r12, r9, r7, r12)
            float r24 = androidx.compose.material3.internal.TextFieldImplKt.getPrefixSuffixTextPadding()
            r28 = 10
            r29 = 0
            r25 = 0
            r27 = 0
            r26 = r2
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r23, r24, r25, r26, r27, r28, r29)
            r7 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r7, r4)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getTopStart()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r9)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r10, r15)
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r14, r5)
            androidx.compose.runtime.Applier r14 = r13.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto L5af
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L5af:
            r13.startReusableNode()
            boolean r14 = r13.getInserting()
            if (r14 == 0) goto L5bc
            r13.createNode(r12)
            goto L5bf
        L5bc:
            r13.useNode()
        L5bf:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r7, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r9, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r9 = r12.getInserting()
            if (r9 != 0) goto L5ef
            java.lang.Object r9 = r12.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r14)
            if (r9 != 0) goto L5fd
        L5ef:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r12.updateRememberedValue(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r12.apply(r9, r7)
        L5fd:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r6, r7)
            r6 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r6, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r6 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r6 = (androidx.compose.foundation.layout.BoxScope) r6
            r6 = -946744375(0xffffffffc791d3c9, float:-74663.57)
            java.lang.String r7 = "C517@25711L8:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r6, r7)
            int r6 = r0 >> 21
            r6 = r6 & 14
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.invoke(r13, r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
        L635:
            r13.endReplaceGroup()
            r6 = 1341581092(0x4ff6e724, float:8.2846863E9)
            r13.startReplaceGroup(r6)
            java.lang.String r6 = "522@25802L574"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r6)
            r6 = r40
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            if (r6 == 0) goto L742
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            java.lang.String r10 = "Label"
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r9, r10)
            float r10 = androidx.compose.material3.internal.TextFieldImplKt.getMinTextLineHeight()
            float r12 = androidx.compose.material3.internal.TextFieldImplKt.getMinFocusedLabelLineHeight()
            r14 = r47
            float r10 = androidx.compose.ui.unit.DpKt.m6342lerpMdfbLM(r10, r12, r14)
            r7 = 2
            r12 = 0
            r14 = 0
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r9, r10, r12, r7, r14)
            r7 = 3
            r10 = 0
            androidx.compose.ui.Modifier r23 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r9, r14, r10, r7, r14)
            r28 = 10
            r29 = 0
            r25 = 0
            r27 = 0
            r24 = r3
            r26 = r2
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r23, r24, r25, r26, r27, r28, r29)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r4)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
            r10 = 0
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r10)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r12, r15)
            int r12 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r10)
            androidx.compose.runtime.CompositionLocalMap r10 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r14.getConstructor()
            r23 = r2
            r2 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r5)
            androidx.compose.runtime.Applier r2 = r13.getApplier()
            boolean r2 = r2 instanceof androidx.compose.runtime.Applier
            if (r2 != 0) goto L6bb
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L6bb:
            r13.startReusableNode()
            boolean r2 = r13.getInserting()
            if (r2 == 0) goto L6c8
            r13.createNode(r14)
            goto L6cb
        L6c8:
            r13.useNode()
        L6cb:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r9, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r10, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r10 = r2.getInserting()
            if (r10 != 0) goto L6fb
            java.lang.Object r10 = r2.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r12)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r14)
            if (r10 != 0) goto L709
        L6fb:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            r2.updateRememberedValue(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            r2.apply(r10, r9)
        L709:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r7, r9)
            r2 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r2 = (androidx.compose.foundation.layout.BoxScope) r2
            r2 = -946109526(0xffffffffc79b83aa, float:-79623.33)
            java.lang.String r7 = "C535@26351L7:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r7)
            int r2 = r0 >> 6
            r2 = r2 & 14
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r6.invoke(r13, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            goto L744
        L742:
            r23 = r2
        L744:
            r13.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            float r7 = androidx.compose.material3.internal.TextFieldImplKt.getMinTextLineHeight()
            r9 = 0
            r10 = 2
            r12 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r2, r7, r9, r10, r12)
            r7 = 3
            r9 = 0
            androidx.compose.ui.Modifier r30 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r2, r12, r9, r7, r12)
            if (r11 != 0) goto L75f
            goto L764
        L75f:
            float r2 = (float) r9
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        L764:
            r31 = r3
            if (r8 != 0) goto L76b
            r33 = r23
            goto L772
        L76b:
            float r2 = (float) r9
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            r33 = r2
        L772:
            r35 = 10
            r36 = 0
            r32 = 0
            r34 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r30, r31, r32, r33, r34, r35, r36)
            r3 = 1341611627(0x4ff75e6b, float:8.3003203E9)
            r13.startReplaceGroup(r3)
            java.lang.String r3 = "548@26778L63"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r3)
            r7 = r41
            r3 = 1
            if (r7 == 0) goto L7a7
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            java.lang.String r10 = "Hint"
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r9, r10)
            androidx.compose.ui.Modifier r9 = r9.then(r2)
            int r10 = r0 >> 6
            r10 = r10 & 112(0x70, float:1.57E-43)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r7.invoke(r9, r13, r10)
        L7a7:
            r13.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            java.lang.String r10 = "TextField"
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r9, r10)
            androidx.compose.ui.Modifier r2 = r9.then(r2)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r4)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r3)
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r15)
            r9 = 0
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r14, r5)
            androidx.compose.runtime.Applier r14 = r13.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto L7f2
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L7f2:
            r13.startReusableNode()
            boolean r14 = r13.getInserting()
            if (r14 == 0) goto L7ff
            r13.createNode(r12)
            goto L802
        L7ff:
            r13.useNode()
        L802:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r3, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r9, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r9 = r12.getInserting()
            if (r9 != 0) goto L832
            java.lang.Object r9 = r12.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r14)
            if (r9 != 0) goto L840
        L832:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r12.updateRememberedValue(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r12.apply(r9, r3)
        L840:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r2, r3)
            r2 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r2 = (androidx.compose.foundation.layout.BoxScope) r2
            r2 = -945435834(0xffffffffc7a5cb46, float:-84886.55)
            java.lang.String r3 = "C554@27030L11:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            r2 = 3
            int r0 = r0 >> r2
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r39
            r2.invoke(r13, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r0 = 1341622624(0x4ff78960, float:8.3059507E9)
            r13.startReplaceGroup(r0)
            java.lang.String r0 = "559@27167L317"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r0)
            r3 = r49
            if (r3 == 0) goto L97b
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            java.lang.String r9 = "Supporting"
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r0, r9)
            float r9 = androidx.compose.material3.internal.TextFieldImplKt.getMinSupportingTextLineHeight()
            r10 = 0
            r12 = 2
            r14 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r0, r9, r10, r12, r14)
            r9 = 3
            r10 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.wrapContentHeight$default(r0, r14, r10, r9, r14)
            androidx.compose.material3.TextFieldDefaults r23 = androidx.compose.material3.TextFieldDefaults.INSTANCE
            r28 = 15
            r29 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            androidx.compose.foundation.layout.PaddingValues r9 = androidx.compose.material3.TextFieldDefaults.m2350supportingTextPaddinga9UjIt4$material3_release$default(r23, r24, r25, r26, r27, r28, r29)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.padding(r0, r9)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r9, r4)
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getTopStart()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r4 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r4, r9)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r10, r15)
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r9)
            androidx.compose.runtime.CompositionLocalMap r10 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r14, r5)
            androidx.compose.runtime.Applier r5 = r13.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L8f4
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L8f4:
            r13.startReusableNode()
            boolean r5 = r13.getInserting()
            if (r5 == 0) goto L901
            r13.createNode(r12)
            goto L904
        L901:
            r13.useNode()
        L904:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r10, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r10 = r5.getInserting()
            if (r10 != 0) goto L934
            java.lang.Object r10 = r5.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L942
        L934:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r5.updateRememberedValue(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r5.apply(r9, r4)
        L942:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r4)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -945015195(0xffffffffc7ac3665, float:-88172.79)
            java.lang.String r1 = "C565@27454L12:TextField.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            r0 = 3
            int r0 = r22 >> 3
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.invoke(r13, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
        L97b:
            r13.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L993
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L993:
            androidx.compose.runtime.ScopeUpdateScope r15 = r13.endRestartGroup()
            if (r15 == 0) goto L9c9
            androidx.compose.material3.TextFieldKt$TextFieldLayout$2 r16 = new androidx.compose.material3.TextFieldKt$TextFieldLayout$2
            r0 = r16
            r1 = r38
            r2 = r39
            r3 = r40
            r4 = r41
            r5 = r42
            r6 = r43
            r7 = r44
            r8 = r45
            r9 = r46
            r10 = r47
            r11 = r48
            r12 = r49
            r13 = r50
            r14 = r52
            r37 = r15
            r15 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r37
            r1.updateScope(r0)
        L9c9:
            return
    }

    /* renamed from: access$calculateHeight-mKXJcVc  reason: not valid java name */
    public static final /* synthetic */ int m2368access$calculateHeightmKXJcVc(int r0, int r1, int r2, int r3, int r4, int r5, int r6, int r7, float r8, long r9, float r11, androidx.compose.foundation.layout.PaddingValues r12) {
            int r0 = m2370calculateHeightmKXJcVc(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12)
            return r0
    }

    /* renamed from: access$calculateWidth-yeHjK3Y  reason: not valid java name */
    public static final /* synthetic */ int m2369access$calculateWidthyeHjK3Y(int r0, int r1, int r2, int r3, int r4, int r5, int r6, long r7) {
            int r0 = m2371calculateWidthyeHjK3Y(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ void access$placeWithLabel(androidx.compose.ui.layout.Placeable.PlacementScope r0, int r1, int r2, androidx.compose.ui.layout.Placeable r3, androidx.compose.ui.layout.Placeable r4, androidx.compose.ui.layout.Placeable r5, androidx.compose.ui.layout.Placeable r6, androidx.compose.ui.layout.Placeable r7, androidx.compose.ui.layout.Placeable r8, androidx.compose.ui.layout.Placeable r9, androidx.compose.ui.layout.Placeable r10, androidx.compose.ui.layout.Placeable r11, boolean r12, int r13, int r14, float r15, float r16) {
            placeWithLabel(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
    }

    public static final /* synthetic */ void access$placeWithoutLabel(androidx.compose.ui.layout.Placeable.PlacementScope r0, int r1, int r2, androidx.compose.ui.layout.Placeable r3, androidx.compose.ui.layout.Placeable r4, androidx.compose.ui.layout.Placeable r5, androidx.compose.ui.layout.Placeable r6, androidx.compose.ui.layout.Placeable r7, androidx.compose.ui.layout.Placeable r8, androidx.compose.ui.layout.Placeable r9, androidx.compose.ui.layout.Placeable r10, boolean r11, float r12, androidx.compose.foundation.layout.PaddingValues r13) {
            placeWithoutLabel(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public static final /* synthetic */ int access$substractConstraintSafely(int r0, int r1) {
            int r0 = substractConstraintSafely(r0, r1)
            return r0
    }

    /* renamed from: calculateHeight-mKXJcVc  reason: not valid java name */
    private static final int m2370calculateHeightmKXJcVc(int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, float r11, long r12, float r14, androidx.compose.foundation.layout.PaddingValues r15) {
            r0 = 0
            if (r4 <= 0) goto L5
            r1 = 1
            goto L6
        L5:
            r1 = r0
        L6:
            float r2 = r15.mo634calculateTopPaddingD9Ej5fM()
            float r15 = r15.mo631calculateBottomPaddingD9Ej5fM()
            float r2 = r2 + r15
            float r15 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r15 = r15 * r14
            if (r1 == 0) goto L26
            float r1 = androidx.compose.material3.internal.TextFieldImplKt.getTextFieldPadding()
            r2 = 2
            float r2 = (float) r2
            float r1 = r1 * r2
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            float r1 = r1 * r14
            float r15 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r15, r11)
        L26:
            int r14 = androidx.compose.ui.util.MathHelpersKt.lerp(r4, r0, r11)
            int[] r7 = new int[]{r9, r7, r8, r14}
            int r3 = kotlin.comparisons.ComparisonsKt.maxOf(r3, r7)
            int r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r4, r11)
            float r4 = (float) r4
            float r15 = r15 + r4
            float r3 = (float) r3
            float r15 = r15 + r3
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r12)
            int r4 = kotlin.math.MathKt.roundToInt(r15)
            int r4 = java.lang.Math.max(r6, r4)
            int r4 = java.lang.Math.max(r5, r4)
            int r4 = r4 + r10
            int r3 = java.lang.Math.max(r3, r4)
            return r3
    }

    /* renamed from: calculateWidth-yeHjK3Y  reason: not valid java name */
    private static final int m2371calculateWidthyeHjK3Y(int r0, int r1, int r2, int r3, int r4, int r5, int r6, long r7) {
            int r2 = r2 + r3
            int r4 = r4 + r2
            int r6 = r6 + r2
            int r2 = java.lang.Math.max(r6, r5)
            int r2 = java.lang.Math.max(r4, r2)
            int r0 = r0 + r2
            int r0 = r0 + r1
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r7)
            int r0 = java.lang.Math.max(r0, r1)
            return r0
    }

    public static final androidx.compose.ui.Modifier drawIndicatorLine(androidx.compose.ui.Modifier r1, androidx.compose.runtime.State<androidx.compose.foundation.BorderStroke> r2) {
            androidx.compose.material3.TextFieldKt$drawIndicatorLine$1 r0 = new androidx.compose.material3.TextFieldKt$drawIndicatorLine$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.DrawModifierKt.drawWithContent(r1, r0)
            return r1
    }

    public static final float getTextFieldWithLabelVerticalPadding() {
            float r0 = androidx.compose.material3.TextFieldKt.TextFieldWithLabelVerticalPadding
            return r0
    }

    private static final void placeWithLabel(androidx.compose.ui.layout.Placeable.PlacementScope r17, int r18, int r19, androidx.compose.ui.layout.Placeable r20, androidx.compose.ui.layout.Placeable r21, androidx.compose.ui.layout.Placeable r22, androidx.compose.ui.layout.Placeable r23, androidx.compose.ui.layout.Placeable r24, androidx.compose.ui.layout.Placeable r25, androidx.compose.ui.layout.Placeable r26, androidx.compose.ui.layout.Placeable r27, androidx.compose.ui.layout.Placeable r28, boolean r29, int r30, int r31, float r32, float r33) {
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r3 = r0.m6437getZeronOccac()
            r6 = 2
            r7 = 0
            r5 = 0
            r1 = r17
            r2 = r27
            androidx.compose.ui.layout.Placeable.PlacementScope.m5239place70tqf50$default(r1, r2, r3, r5, r6, r7)
            int r0 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r28)
            int r0 = r19 - r0
            if (r23 == 0) goto L31
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            int r2 = r23.getHeight()
            int r4 = r1.align(r2, r0)
            r6 = 4
            r7 = 0
            r3 = 0
            r5 = 0
            r1 = r17
            r2 = r23
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r2, r3, r4, r5, r6, r7)
        L31:
            if (r21 == 0) goto L67
            if (r29 == 0) goto L44
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            int r2 = r21.getHeight()
            int r1 = r1.align(r2, r0)
            goto L4e
        L44:
            float r1 = androidx.compose.material3.internal.TextFieldImplKt.getTextFieldPadding()
            float r1 = r1 * r33
            int r1 = kotlin.math.MathKt.roundToInt(r1)
        L4e:
            int r2 = r1 - r30
            float r2 = (float) r2
            float r2 = r2 * r32
            int r2 = kotlin.math.MathKt.roundToInt(r2)
            int r11 = r1 - r2
            int r10 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r23)
            r13 = 4
            r14 = 0
            r12 = 0
            r8 = r17
            r9 = r21
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r8, r9, r10, r11, r12, r13, r14)
        L67:
            if (r25 == 0) goto L79
            int r3 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r23)
            r6 = 4
            r7 = 0
            r5 = 0
            r1 = r17
            r2 = r25
            r4 = r31
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r2, r3, r4, r5, r6, r7)
        L79:
            int r1 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r23)
            int r2 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r25)
            int r1 = r1 + r2
            r8 = 4
            r9 = 0
            r7 = 0
            r3 = r17
            r4 = r20
            r5 = r1
            r6 = r31
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r3, r4, r5, r6, r7, r8, r9)
            if (r22 == 0) goto L9e
            r8 = 4
            r9 = 0
            r7 = 0
            r3 = r17
            r4 = r22
            r5 = r1
            r6 = r31
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r3, r4, r5, r6, r7, r8, r9)
        L9e:
            if (r26 == 0) goto Lb9
            int r1 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r24)
            int r1 = r18 - r1
            int r2 = r26.getWidth()
            int r12 = r1 - r2
            r15 = 4
            r16 = 0
            r14 = 0
            r10 = r17
            r11 = r26
            r13 = r31
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r10, r11, r12, r13, r14, r15, r16)
        Lb9:
            if (r24 == 0) goto Ld9
            int r1 = r24.getWidth()
            int r3 = r18 - r1
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            int r2 = r24.getHeight()
            int r4 = r1.align(r2, r0)
            r6 = 4
            r7 = 0
            r5 = 0
            r1 = r17
            r2 = r24
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r1, r2, r3, r4, r5, r6, r7)
        Ld9:
            if (r28 == 0) goto Lee
            r1 = 4
            r2 = 0
            r3 = 0
            r4 = 0
            r18 = r28
            r19 = r3
            r20 = r0
            r21 = r4
            r22 = r1
            r23 = r2
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r17, r18, r19, r20, r21, r22, r23)
        Lee:
            return
    }

    private static final void placeWithoutLabel(androidx.compose.ui.layout.Placeable.PlacementScope r20, int r21, int r22, androidx.compose.ui.layout.Placeable r23, androidx.compose.ui.layout.Placeable r24, androidx.compose.ui.layout.Placeable r25, androidx.compose.ui.layout.Placeable r26, androidx.compose.ui.layout.Placeable r27, androidx.compose.ui.layout.Placeable r28, androidx.compose.ui.layout.Placeable r29, androidx.compose.ui.layout.Placeable r30, boolean r31, float r32, androidx.compose.foundation.layout.PaddingValues r33) {
            r1 = r24
            r0 = r27
            r9 = r28
            r10 = r31
            androidx.compose.ui.unit.IntOffset$Companion r2 = androidx.compose.ui.unit.IntOffset.Companion
            long r13 = r2.m6437getZeronOccac()
            r16 = 2
            r17 = 0
            r15 = 0
            r11 = r20
            r12 = r29
            androidx.compose.ui.layout.Placeable.PlacementScope.m5239place70tqf50$default(r11, r12, r13, r15, r16, r17)
            int r2 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r30)
            int r11 = r22 - r2
            float r2 = r33.mo634calculateTopPaddingD9Ej5fM()
            float r2 = r2 * r32
            int r12 = kotlin.math.MathKt.roundToInt(r2)
            if (r25 == 0) goto L45
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getCenterVertically()
            int r3 = r25.getHeight()
            int r5 = r2.align(r3, r11)
            r7 = 4
            r8 = 0
            r4 = 0
            r6 = 0
            r2 = r20
            r3 = r25
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r2, r3, r4, r5, r6, r7, r8)
        L45:
            if (r0 == 0) goto L59
            int r4 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r25)
            int r5 = placeWithoutLabel$calculateVerticalPosition(r10, r11, r12, r0)
            r7 = 4
            r8 = 0
            r6 = 0
            r2 = r20
            r3 = r27
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r2, r3, r4, r5, r6, r7, r8)
        L59:
            int r2 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r25)
            int r0 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r27)
            int r2 = r2 + r0
            r0 = r23
            int r16 = placeWithoutLabel$calculateVerticalPosition(r10, r11, r12, r0)
            r18 = 4
            r19 = 0
            r17 = 0
            r13 = r20
            r14 = r23
            r15 = r2
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r13, r14, r15, r16, r17, r18, r19)
            if (r1 == 0) goto L86
            int r3 = placeWithoutLabel$calculateVerticalPosition(r10, r11, r12, r1)
            r5 = 4
            r6 = 0
            r4 = 0
            r0 = r20
            r1 = r24
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r0, r1, r2, r3, r4, r5, r6)
        L86:
            if (r9 == 0) goto La2
            int r0 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r26)
            int r0 = r21 - r0
            int r1 = r28.getWidth()
            int r2 = r0 - r1
            int r3 = placeWithoutLabel$calculateVerticalPosition(r10, r11, r12, r9)
            r5 = 4
            r6 = 0
            r4 = 0
            r0 = r20
            r1 = r28
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r0, r1, r2, r3, r4, r5, r6)
        La2:
            if (r26 == 0) goto Lc5
            int r0 = r26.getWidth()
            int r14 = r21 - r0
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getCenterVertically()
            int r1 = r26.getHeight()
            int r15 = r0.align(r1, r11)
            r17 = 4
            r18 = 0
            r16 = 0
            r12 = r20
            r13 = r26
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r12, r13, r14, r15, r16, r17, r18)
        Lc5:
            if (r30 == 0) goto Lda
            r0 = 4
            r1 = 0
            r2 = 0
            r3 = 0
            r21 = r30
            r22 = r2
            r23 = r11
            r24 = r3
            r25 = r0
            r26 = r1
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r20, r21, r22, r23, r24, r25, r26)
        Lda:
            return
    }

    private static final int placeWithoutLabel$calculateVerticalPosition(boolean r0, int r1, int r2, androidx.compose.ui.layout.Placeable r3) {
            if (r0 == 0) goto L10
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getCenterVertically()
            int r2 = r3.getHeight()
            int r2 = r0.align(r2, r1)
        L10:
            return r2
    }

    private static final int substractConstraintSafely(int r1, int r2) {
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r0) goto L6
            return r1
        L6:
            int r1 = r1 - r2
            return r1
    }
}
