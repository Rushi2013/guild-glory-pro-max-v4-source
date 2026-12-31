package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldTextLayoutModifier.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00126\u0010\u000b\u001a2\u0012\u0004\u0012\u00020\r\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f¢\u0006\u0002\b\u0014¢\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0004HÂ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÂ\u0003J\t\u0010\u0018\u001a\u00020\bHÂ\u0003J\t\u0010\u0019\u001a\u00020\nHÂ\u0003J9\u0010\u001a\u001a2\u0012\u0004\u0012\u00020\r\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f¢\u0006\u0002\b\u0014HÂ\u0003Jk\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n28\b\u0002\u0010\u000b\u001a2\u0012\u0004\u0012\u00020\r\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f¢\u0006\u0002\b\u0014HÆ\u0001J\b\u0010\u001c\u001a\u00020\u0002H\u0016J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0002H\u0016J\f\u0010&\u001a\u00020\u0013*\u00020'H\u0016R>\u0010\u000b\u001a2\u0012\u0004\u0012\u00020\r\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\f¢\u0006\u0002\b\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "singleLine", "", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZLkotlin/jvm/functions/Function2;)V", "component1", "component2", "component3", "component4", "component5", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldTextLayoutModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode> {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> onTextLayout;
    private final boolean singleLine;
    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private final androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;
    private final androidx.compose.ui.text.TextStyle textStyle;

    static {
            return
    }

    public TextFieldTextLayoutModifier(androidx.compose.foundation.text.input.internal.TextLayoutState r1, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, androidx.compose.ui.text.TextStyle r3, boolean r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r5) {
            r0 = this;
            r0.<init>()
            r0.textLayoutState = r1
            r0.textFieldState = r2
            r0.textStyle = r3
            r0.singleLine = r4
            r0.onTextLayout = r5
            return
    }

    private final androidx.compose.foundation.text.input.internal.TextLayoutState component1() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r1.textLayoutState
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState component2() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r1.textFieldState
            return r0
    }

    private final androidx.compose.ui.text.TextStyle component3() {
            r1 = this;
            androidx.compose.ui.text.TextStyle r0 = r1.textStyle
            return r0
    }

    private final boolean component4() {
            r1 = this;
            boolean r0 = r1.singleLine
            return r0
    }

    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> component5() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r0 = r1.onTextLayout
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier copy$default(androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier r3, androidx.compose.foundation.text.input.internal.TextLayoutState r4, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5, androidx.compose.ui.text.TextStyle r6, boolean r7, kotlin.jvm.functions.Function2 r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            androidx.compose.foundation.text.input.internal.TextLayoutState r4 = r3.textLayoutState
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = r3.textFieldState
        Lc:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            androidx.compose.ui.text.TextStyle r6 = r3.textStyle
        L13:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            boolean r7 = r3.singleLine
        L1a:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L21
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r8 = r3.onTextLayout
        L21:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier r3 = r5.copy(r6, r7, r8, r9, r10)
            return r3
    }

    public final androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier copy(androidx.compose.foundation.text.input.internal.TextLayoutState r8, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r9, androidx.compose.ui.text.TextStyle r10, boolean r11, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r12) {
            r7 = this;
            androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier r6 = new androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode create() {
            r7 = this;
            androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode r6 = new androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r7.textLayoutState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r7.textFieldState
            androidx.compose.ui.text.TextStyle r3 = r7.textStyle
            boolean r4 = r7.singleLine
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r5 = r7.onTextLayout
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode create() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier r5 = (androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier) r5
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r4.textLayoutState
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r5.textLayoutState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r4.textFieldState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = r5.textFieldState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.ui.text.TextStyle r1 = r4.textStyle
            androidx.compose.ui.text.TextStyle r3 = r5.textStyle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            boolean r1 = r4.singleLine
            boolean r3 = r5.singleLine
            if (r1 == r3) goto L34
            return r2
        L34:
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r1 = r4.onTextLayout
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r5 = r5.onTextLayout
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L3f
            return r2
        L3f:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r2.textLayoutState
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r2.textFieldState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.textStyle
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.singleLine
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r1 = r2.onTextLayout
            if (r1 != 0) goto L29
            r1 = 0
            goto L2d
        L29:
            int r1 = r1.hashCode()
        L2d:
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
            java.lang.String r1 = "TextFieldTextLayoutModifier(textLayoutState="
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r2.textLayoutState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textFieldState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r2.textFieldState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textStyle="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.TextStyle r1 = r2.textStyle
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", singleLine="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.singleLine
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", onTextLayout="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r1 = r2.onTextLayout
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode r7) {
            r6 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r6.textLayoutState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r6.textFieldState
            androidx.compose.ui.text.TextStyle r3 = r6.textStyle
            boolean r4 = r6.singleLine
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r5 = r6.onTextLayout
            r0 = r7
            r0.updateNode(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode r1 = (androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifierNode) r1
            r0.update2(r1)
            return
    }
}
