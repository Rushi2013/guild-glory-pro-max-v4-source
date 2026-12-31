package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldDecoratorModifier.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0004HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0014HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÂ\u0003J\t\u0010\u0019\u001a\u00020\bHÂ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÂ\u0003J\t\u0010\u001b\u001a\u00020\fHÂ\u0003J\t\u0010\u001c\u001a\u00020\fHÂ\u0003J\t\u0010\u001d\u001a\u00020\u000fHÂ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0011HÂ\u0003J\t\u0010\u001f\u001a\u00020\fHÂ\u0003Jq\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\b\u0010!\u001a\u00020\u0002H\u0016J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0002H\u0016J\f\u0010,\u001a\u00020**\u00020-H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "filter", "Landroidx/compose/foundation/text/input/InputTransformation;", "enabled", "", "readOnly", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActionHandler", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "singleLine", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/InputTransformation;ZZLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldDecoratorModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode> {
    public static final int $stable = 0;
    private final boolean enabled;
    private final androidx.compose.foundation.text.input.InputTransformation filter;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final androidx.compose.foundation.text.input.KeyboardActionHandler keyboardActionHandler;
    private final androidx.compose.foundation.text.KeyboardOptions keyboardOptions;
    private final boolean readOnly;
    private final boolean singleLine;
    private final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private final androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;

    static {
            return
    }

    public TextFieldDecoratorModifier(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1, androidx.compose.foundation.text.input.internal.TextLayoutState r2, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3, androidx.compose.foundation.text.input.InputTransformation r4, boolean r5, boolean r6, androidx.compose.foundation.text.KeyboardOptions r7, androidx.compose.foundation.text.input.KeyboardActionHandler r8, boolean r9, androidx.compose.foundation.interaction.MutableInteractionSource r10) {
            r0 = this;
            r0.<init>()
            r0.textFieldState = r1
            r0.textLayoutState = r2
            r0.textFieldSelectionState = r3
            r0.filter = r4
            r0.enabled = r5
            r0.readOnly = r6
            r0.keyboardOptions = r7
            r0.keyboardActionHandler = r8
            r0.singleLine = r9
            r0.interactionSource = r10
            return
    }

    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState component1() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r1.textFieldState
            return r0
    }

    private final androidx.compose.foundation.interaction.MutableInteractionSource component10() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.interactionSource
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.TextLayoutState component2() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r1.textLayoutState
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState component3() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r1.textFieldSelectionState
            return r0
    }

    private final androidx.compose.foundation.text.input.InputTransformation component4() {
            r1 = this;
            androidx.compose.foundation.text.input.InputTransformation r0 = r1.filter
            return r0
    }

    private final boolean component5() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    private final boolean component6() {
            r1 = this;
            boolean r0 = r1.readOnly
            return r0
    }

    private final androidx.compose.foundation.text.KeyboardOptions component7() {
            r1 = this;
            androidx.compose.foundation.text.KeyboardOptions r0 = r1.keyboardOptions
            return r0
    }

    private final androidx.compose.foundation.text.input.KeyboardActionHandler component8() {
            r1 = this;
            androidx.compose.foundation.text.input.KeyboardActionHandler r0 = r1.keyboardActionHandler
            return r0
    }

    private final boolean component9() {
            r1 = this;
            boolean r0 = r1.singleLine
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier copy$default(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier r11, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r12, androidx.compose.foundation.text.input.internal.TextLayoutState r13, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r14, androidx.compose.foundation.text.input.InputTransformation r15, boolean r16, boolean r17, androidx.compose.foundation.text.KeyboardOptions r18, androidx.compose.foundation.text.input.KeyboardActionHandler r19, boolean r20, androidx.compose.foundation.interaction.MutableInteractionSource r21, int r22, java.lang.Object r23) {
            r0 = r11
            r1 = r22
            r2 = r1 & 1
            if (r2 == 0) goto La
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r0.textFieldState
            goto Lb
        La:
            r2 = r12
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r0.textLayoutState
            goto L13
        L12:
            r3 = r13
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4 = r0.textFieldSelectionState
            goto L1b
        L1a:
            r4 = r14
        L1b:
            r5 = r1 & 8
            if (r5 == 0) goto L22
            androidx.compose.foundation.text.input.InputTransformation r5 = r0.filter
            goto L23
        L22:
            r5 = r15
        L23:
            r6 = r1 & 16
            if (r6 == 0) goto L2a
            boolean r6 = r0.enabled
            goto L2c
        L2a:
            r6 = r16
        L2c:
            r7 = r1 & 32
            if (r7 == 0) goto L33
            boolean r7 = r0.readOnly
            goto L35
        L33:
            r7 = r17
        L35:
            r8 = r1 & 64
            if (r8 == 0) goto L3c
            androidx.compose.foundation.text.KeyboardOptions r8 = r0.keyboardOptions
            goto L3e
        L3c:
            r8 = r18
        L3e:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L45
            androidx.compose.foundation.text.input.KeyboardActionHandler r9 = r0.keyboardActionHandler
            goto L47
        L45:
            r9 = r19
        L47:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L4e
            boolean r10 = r0.singleLine
            goto L50
        L4e:
            r10 = r20
        L50:
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L57
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r0.interactionSource
            goto L59
        L57:
            r1 = r21
        L59:
            r12 = r2
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r10
            r21 = r1
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier r0 = r11.copy(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier copy(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r13, androidx.compose.foundation.text.input.internal.TextLayoutState r14, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r15, androidx.compose.foundation.text.input.InputTransformation r16, boolean r17, boolean r18, androidx.compose.foundation.text.KeyboardOptions r19, androidx.compose.foundation.text.input.KeyboardActionHandler r20, boolean r21, androidx.compose.foundation.interaction.MutableInteractionSource r22) {
            r12 = this;
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier r11 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier
            r0 = r11
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode create() {
            r12 = this;
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r11 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r12.textFieldState
            androidx.compose.foundation.text.input.internal.TextLayoutState r2 = r12.textLayoutState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r12.textFieldSelectionState
            androidx.compose.foundation.text.input.InputTransformation r4 = r12.filter
            boolean r5 = r12.enabled
            boolean r6 = r12.readOnly
            androidx.compose.foundation.text.KeyboardOptions r7 = r12.keyboardOptions
            androidx.compose.foundation.text.input.KeyboardActionHandler r8 = r12.keyboardActionHandler
            boolean r9 = r12.singleLine
            androidx.compose.foundation.interaction.MutableInteractionSource r10 = r12.interactionSource
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode create() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier r5 = (androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifier) r5
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r4.textFieldState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = r5.textFieldState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r4.textLayoutState
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r5.textLayoutState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r4.textFieldSelectionState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r5.textFieldSelectionState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.foundation.text.input.InputTransformation r1 = r4.filter
            androidx.compose.foundation.text.input.InputTransformation r3 = r5.filter
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.enabled
            boolean r3 = r5.enabled
            if (r1 == r3) goto L3f
            return r2
        L3f:
            boolean r1 = r4.readOnly
            boolean r3 = r5.readOnly
            if (r1 == r3) goto L46
            return r2
        L46:
            androidx.compose.foundation.text.KeyboardOptions r1 = r4.keyboardOptions
            androidx.compose.foundation.text.KeyboardOptions r3 = r5.keyboardOptions
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            androidx.compose.foundation.text.input.KeyboardActionHandler r1 = r4.keyboardActionHandler
            androidx.compose.foundation.text.input.KeyboardActionHandler r3 = r5.keyboardActionHandler
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L5c
            return r2
        L5c:
            boolean r1 = r4.singleLine
            boolean r3 = r5.singleLine
            if (r1 == r3) goto L63
            return r2
        L63:
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r4.interactionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r5.interactionSource
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L6e
            return r2
        L6e:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r3.textFieldState
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r3.textLayoutState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r3.textFieldSelectionState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.InputTransformation r1 = r3.filter
            r2 = 0
            if (r1 != 0) goto L21
            r1 = r2
            goto L25
        L21:
            int r1 = r1.hashCode()
        L25:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.readOnly
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.KeyboardOptions r1 = r3.keyboardOptions
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.KeyboardActionHandler r1 = r3.keyboardActionHandler
            if (r1 != 0) goto L48
            goto L4c
        L48:
            int r2 = r1.hashCode()
        L4c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r1 = r3.singleLine
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextFieldDecoratorModifier(textFieldState="
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r2.textFieldState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textLayoutState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r2.textLayoutState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textFieldSelectionState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r2.textFieldSelectionState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", filter="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.InputTransformation r1 = r2.filter
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", enabled="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.enabled
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", readOnly="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.readOnly
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", keyboardOptions="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.KeyboardOptions r1 = r2.keyboardOptions
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", keyboardActionHandler="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.KeyboardActionHandler r1 = r2.keyboardActionHandler
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", singleLine="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.singleLine
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", interactionSource="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r2.interactionSource
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r12) {
            r11 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r11.textFieldState
            androidx.compose.foundation.text.input.internal.TextLayoutState r2 = r11.textLayoutState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r11.textFieldSelectionState
            androidx.compose.foundation.text.input.InputTransformation r4 = r11.filter
            boolean r5 = r11.enabled
            boolean r6 = r11.readOnly
            androidx.compose.foundation.text.KeyboardOptions r7 = r11.keyboardOptions
            androidx.compose.foundation.text.input.KeyboardActionHandler r8 = r11.keyboardActionHandler
            boolean r9 = r11.singleLine
            androidx.compose.foundation.interaction.MutableInteractionSource r10 = r11.interactionSource
            r0 = r12
            r0.updateNode(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r1 = (androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode) r1
            r0.update2(r1)
            return
    }
}
