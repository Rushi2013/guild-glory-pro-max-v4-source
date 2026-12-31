package androidx.compose.foundation.text.modifiers;
/* compiled from: TextStringSimpleElement.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\b\u0010\u0014\u001a\u00020\u0002H\u0016J\u0013\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J\f\u0010\u001c\u001a\u00020\u001a*\u00020\u001dH\u0016R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "I", "create", "equals", "other", "", "hashCode", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextStringSimpleElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.modifiers.TextStringSimpleNode> {
    public static final int $stable = 0;
    private final androidx.compose.ui.graphics.ColorProducer color;
    private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private final int maxLines;
    private final int minLines;
    private final int overflow;
    private final boolean softWrap;
    private final androidx.compose.ui.text.TextStyle style;
    private final java.lang.String text;

    static {
            return
    }

    private TextStringSimpleElement(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, androidx.compose.ui.graphics.ColorProducer r8) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.style = r2
            r0.fontFamilyResolver = r3
            r0.overflow = r4
            r0.softWrap = r5
            r0.maxLines = r6
            r0.minLines = r7
            r0.color = r8
            return
    }

    public /* synthetic */ TextStringSimpleElement(java.lang.String r13, androidx.compose.ui.text.TextStyle r14, androidx.compose.ui.text.font.FontFamily.Resolver r15, int r16, boolean r17, int r18, int r19, androidx.compose.ui.graphics.ColorProducer r20, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
            r12 = this;
            r0 = r21
            r1 = r0 & 8
            if (r1 == 0) goto Le
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r6 = r1
            goto L10
        Le:
            r6 = r16
        L10:
            r1 = r0 & 16
            r2 = 1
            if (r1 == 0) goto L17
            r7 = r2
            goto L19
        L17:
            r7 = r17
        L19:
            r1 = r0 & 32
            if (r1 == 0) goto L22
            r1 = 2147483647(0x7fffffff, float:NaN)
            r8 = r1
            goto L24
        L22:
            r8 = r18
        L24:
            r1 = r0 & 64
            if (r1 == 0) goto L2a
            r9 = r2
            goto L2c
        L2a:
            r9 = r19
        L2c:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L33
            r0 = 0
            r10 = r0
            goto L35
        L33:
            r10 = r20
        L35:
            r11 = 0
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public /* synthetic */ TextStringSimpleElement(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, androidx.compose.ui.graphics.ColorProducer r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.modifiers.TextStringSimpleNode create() {
            r11 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode r10 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode
            java.lang.String r1 = r11.text
            androidx.compose.ui.text.TextStyle r2 = r11.style
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r11.fontFamilyResolver
            int r4 = r11.overflow
            boolean r5 = r11.softWrap
            int r6 = r11.maxLines
            int r7 = r11.minLines
            androidx.compose.ui.graphics.ColorProducer r8 = r11.color
            r9 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.modifiers.TextStringSimpleNode create() {
            r1 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.text.modifiers.TextStringSimpleElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.ColorProducer r1 = r4.color
            androidx.compose.foundation.text.modifiers.TextStringSimpleElement r5 = (androidx.compose.foundation.text.modifiers.TextStringSimpleElement) r5
            androidx.compose.ui.graphics.ColorProducer r3 = r5.color
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.text
            java.lang.String r3 = r5.text
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.ui.text.TextStyle r1 = r4.style
            androidx.compose.ui.text.TextStyle r3 = r5.style
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r4.fontFamilyResolver
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r5.fontFamilyResolver
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            int r1 = r4.overflow
            int r3 = r5.overflow
            boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            boolean r1 = r4.softWrap
            boolean r3 = r5.softWrap
            if (r1 == r3) goto L4a
            return r2
        L4a:
            int r1 = r4.maxLines
            int r3 = r5.maxLines
            if (r1 == r3) goto L51
            return r2
        L51:
            int r1 = r4.minLines
            int r5 = r5.minLines
            if (r1 == r5) goto L58
            return r2
        L58:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.text
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.TextStyle r1 = r2.style
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r2.fontFamilyResolver
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.overflow
            int r1 = androidx.compose.ui.text.style.TextOverflow.m6231hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.softWrap
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.maxLines
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.minLines
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.ColorProducer r1 = r2.color
            if (r1 == 0) goto L3f
            int r1 = r1.hashCode()
            goto L40
        L3f:
            r1 = 0
        L40:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r10) {
            r9 = this;
            androidx.compose.ui.graphics.ColorProducer r0 = r9.color
            androidx.compose.ui.text.TextStyle r1 = r9.style
            boolean r0 = r10.updateDraw(r0, r1)
            java.lang.String r1 = r9.text
            boolean r1 = r10.updateText(r1)
            androidx.compose.ui.text.TextStyle r3 = r9.style
            int r4 = r9.minLines
            int r5 = r9.maxLines
            boolean r6 = r9.softWrap
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r9.fontFamilyResolver
            int r8 = r9.overflow
            r2 = r10
            boolean r2 = r2.m1322updateLayoutRelatedArgsHuAbxIM(r3, r4, r5, r6, r7, r8)
            r10.doInvalidations(r0, r1, r2)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r1) {
            r0 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode r1 = (androidx.compose.foundation.text.modifiers.TextStringSimpleNode) r1
            r0.update2(r1)
            return
    }
}
