package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldCoreModifier.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0004HÂ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÂ\u0003J\t\u0010\u0017\u001a\u00020\tHÂ\u0003J\t\u0010\u0018\u001a\u00020\u000bHÂ\u0003J\t\u0010\u0019\u001a\u00020\rHÂ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÂ\u0003J\t\u0010\u001b\u001a\u00020\u0010HÂ\u0003J\t\u0010\u001c\u001a\u00020\u0012HÂ\u0003Jc\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\b\u0010\u001e\u001a\u00020\u0002H\u0016J\u0013\u0010\u001f\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0002H\u0016J\f\u0010)\u001a\u00020'*\u00020*H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldCoreModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode;", "isFocused", "", "isDragHovered", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "writeable", "scrollState", "Landroidx/compose/foundation/ScrollState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(ZZLandroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/Brush;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/Orientation;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldCoreModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode> {
    public static final int $stable = 0;
    private final androidx.compose.ui.graphics.Brush cursorBrush;
    private final boolean isDragHovered;
    private final boolean isFocused;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final androidx.compose.foundation.ScrollState scrollState;
    private final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private final androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;
    private final boolean writeable;

    static {
            return
    }

    public TextFieldCoreModifier(boolean r1, boolean r2, androidx.compose.foundation.text.input.internal.TextLayoutState r3, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5, androidx.compose.ui.graphics.Brush r6, boolean r7, androidx.compose.foundation.ScrollState r8, androidx.compose.foundation.gestures.Orientation r9) {
            r0 = this;
            r0.<init>()
            r0.isFocused = r1
            r0.isDragHovered = r2
            r0.textLayoutState = r3
            r0.textFieldState = r4
            r0.textFieldSelectionState = r5
            r0.cursorBrush = r6
            r0.writeable = r7
            r0.scrollState = r8
            r0.orientation = r9
            return
    }

    private final boolean component1() {
            r1 = this;
            boolean r0 = r1.isFocused
            return r0
    }

    private final boolean component2() {
            r1 = this;
            boolean r0 = r1.isDragHovered
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.TextLayoutState component3() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r1.textLayoutState
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState component4() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r1.textFieldState
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState component5() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r1.textFieldSelectionState
            return r0
    }

    private final androidx.compose.ui.graphics.Brush component6() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.cursorBrush
            return r0
    }

    private final boolean component7() {
            r1 = this;
            boolean r0 = r1.writeable
            return r0
    }

    private final androidx.compose.foundation.ScrollState component8() {
            r1 = this;
            androidx.compose.foundation.ScrollState r0 = r1.scrollState
            return r0
    }

    private final androidx.compose.foundation.gestures.Orientation component9() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldCoreModifier copy$default(androidx.compose.foundation.text.input.internal.TextFieldCoreModifier r10, boolean r11, boolean r12, androidx.compose.foundation.text.input.internal.TextLayoutState r13, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r14, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r15, androidx.compose.ui.graphics.Brush r16, boolean r17, androidx.compose.foundation.ScrollState r18, androidx.compose.foundation.gestures.Orientation r19, int r20, java.lang.Object r21) {
            r0 = r10
            r1 = r20
            r2 = r1 & 1
            if (r2 == 0) goto La
            boolean r2 = r0.isFocused
            goto Lb
        La:
            r2 = r11
        Lb:
            r3 = r1 & 2
            if (r3 == 0) goto L12
            boolean r3 = r0.isDragHovered
            goto L13
        L12:
            r3 = r12
        L13:
            r4 = r1 & 4
            if (r4 == 0) goto L1a
            androidx.compose.foundation.text.input.internal.TextLayoutState r4 = r0.textLayoutState
            goto L1b
        L1a:
            r4 = r13
        L1b:
            r5 = r1 & 8
            if (r5 == 0) goto L22
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = r0.textFieldState
            goto L23
        L22:
            r5 = r14
        L23:
            r6 = r1 & 16
            if (r6 == 0) goto L2a
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r6 = r0.textFieldSelectionState
            goto L2b
        L2a:
            r6 = r15
        L2b:
            r7 = r1 & 32
            if (r7 == 0) goto L32
            androidx.compose.ui.graphics.Brush r7 = r0.cursorBrush
            goto L34
        L32:
            r7 = r16
        L34:
            r8 = r1 & 64
            if (r8 == 0) goto L3b
            boolean r8 = r0.writeable
            goto L3d
        L3b:
            r8 = r17
        L3d:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L44
            androidx.compose.foundation.ScrollState r9 = r0.scrollState
            goto L46
        L44:
            r9 = r18
        L46:
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4d
            androidx.compose.foundation.gestures.Orientation r1 = r0.orientation
            goto L4f
        L4d:
            r1 = r19
        L4f:
            r11 = r2
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r9
            r19 = r1
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifier r0 = r10.copy(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.TextFieldCoreModifier copy(boolean r12, boolean r13, androidx.compose.foundation.text.input.internal.TextLayoutState r14, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r15, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r16, androidx.compose.ui.graphics.Brush r17, boolean r18, androidx.compose.foundation.ScrollState r19, androidx.compose.foundation.gestures.Orientation r20) {
            r11 = this;
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifier r10 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifier
            r0 = r10
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode create() {
            r11 = this;
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r10 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode
            boolean r1 = r11.isFocused
            boolean r2 = r11.isDragHovered
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r11.textLayoutState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4 = r11.textFieldState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5 = r11.textFieldSelectionState
            androidx.compose.ui.graphics.Brush r6 = r11.cursorBrush
            boolean r7 = r11.writeable
            androidx.compose.foundation.ScrollState r8 = r11.scrollState
            androidx.compose.foundation.gestures.Orientation r9 = r11.orientation
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode create() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.TextFieldCoreModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifier r5 = (androidx.compose.foundation.text.input.internal.TextFieldCoreModifier) r5
            boolean r1 = r4.isFocused
            boolean r3 = r5.isFocused
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.isDragHovered
            boolean r3 = r5.isDragHovered
            if (r1 == r3) goto L1a
            return r2
        L1a:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r4.textLayoutState
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r5.textLayoutState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L25
            return r2
        L25:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r4.textFieldState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = r5.textFieldState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r4.textFieldSelectionState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r5.textFieldSelectionState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            androidx.compose.ui.graphics.Brush r1 = r4.cursorBrush
            androidx.compose.ui.graphics.Brush r3 = r5.cursorBrush
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L46
            return r2
        L46:
            boolean r1 = r4.writeable
            boolean r3 = r5.writeable
            if (r1 == r3) goto L4d
            return r2
        L4d:
            androidx.compose.foundation.ScrollState r1 = r4.scrollState
            androidx.compose.foundation.ScrollState r3 = r5.scrollState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L58
            return r2
        L58:
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r5 = r5.orientation
            if (r1 == r5) goto L5f
            return r2
        L5f:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            boolean r0 = r2.isFocused
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r2.isDragHovered
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r2.textLayoutState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r2.textFieldState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r2.textFieldSelectionState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Brush r1 = r2.cursorBrush
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.writeable
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.ScrollState r1 = r2.scrollState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.Orientation r1 = r2.orientation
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
            java.lang.String r1 = "TextFieldCoreModifier(isFocused="
            r0.<init>(r1)
            boolean r1 = r2.isFocused
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isDragHovered="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.isDragHovered
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textLayoutState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r2.textLayoutState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textFieldState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r2.textFieldState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textFieldSelectionState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r2.textFieldSelectionState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", cursorBrush="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.Brush r1 = r2.cursorBrush
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", writeable="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.writeable
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", scrollState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.ScrollState r1 = r2.scrollState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", orientation="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.gestures.Orientation r1 = r2.orientation
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r11) {
            r10 = this;
            boolean r1 = r10.isFocused
            boolean r2 = r10.isDragHovered
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r10.textLayoutState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4 = r10.textFieldState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5 = r10.textFieldSelectionState
            androidx.compose.ui.graphics.Brush r6 = r10.cursorBrush
            boolean r7 = r10.writeable
            androidx.compose.foundation.ScrollState r8 = r10.scrollState
            androidx.compose.foundation.gestures.Orientation r9 = r10.orientation
            r0 = r11
            r0.updateNode(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r1 = (androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode) r1
            r0.update2(r1)
            return
    }
}
