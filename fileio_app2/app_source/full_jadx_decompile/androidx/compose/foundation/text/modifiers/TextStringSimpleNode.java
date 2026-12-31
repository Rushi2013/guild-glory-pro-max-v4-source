package androidx.compose.foundation.text.modifiers;
/* compiled from: TextStringSimpleNode.kt */
@kotlin.Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001LBQ\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\b\u0010&\u001a\u00020'H\u0002J\u001e\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000eJ\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020'H\u0002J\u0010\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0006H\u0002J\u0018\u00101\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\bJ@\u00103\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b4\u00105J\u000e\u00106\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006J\f\u00107\u001a\u00020'*\u000208H\u0016J\f\u00109\u001a\u00020'*\u00020:H\u0016J\u001c\u0010;\u001a\u00020\u0010*\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0010H\u0016J\u001c\u0010@\u001a\u00020\u0010*\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010A\u001a\u00020\u0010H\u0016J&\u0010B\u001a\u00020C*\u00020D2\u0006\u0010=\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0016ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\u001c\u0010J\u001a\u00020\u0010*\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0010H\u0016J\u001c\u0010K\u001a\u00020\u0010*\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010A\u001a\u00020\u0010H\u0016R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0018X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u001bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u00020\fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010 \u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0004\u0012\u00020\u000e\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "overrideColor", "Landroidx/compose/ui/graphics/ColorProducer;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "_layoutCache", "Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "baselineCache", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getBaselineCache$annotations", "()V", "layoutCache", "getLayoutCache", "()Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "I", "semanticsTextLayoutResult", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/TextLayoutResult;", "textSubstitution", "Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode$TextSubstitutionValue;", "clearSubstitution", "", "doInvalidations", "drawChanged", "textChanged", "layoutChanged", "density", "Landroidx/compose/ui/unit/Density;", "invalidateForTranslate", "setSubstitution", "updatedText", "updateDraw", "color", "updateLayoutRelatedArgs", "updateLayoutRelatedArgs-HuAbxIM", "(Landroidx/compose/ui/text/TextStyle;IIZLandroidx/compose/ui/text/font/FontFamily$Resolver;I)Z", "updateText", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "TextSubstitutionValue", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextStringSimpleNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.SemanticsModifierNode {
    public static final int $stable = 8;
    private androidx.compose.foundation.text.modifiers.ParagraphLayoutCache _layoutCache;
    private java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> baselineCache;
    private androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private int maxLines;
    private int minLines;
    private int overflow;
    private androidx.compose.ui.graphics.ColorProducer overrideColor;
    private kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.text.TextLayoutResult>, java.lang.Boolean> semanticsTextLayoutResult;
    private boolean softWrap;
    private androidx.compose.ui.text.TextStyle style;
    private java.lang.String text;
    private androidx.compose.foundation.text.modifiers.TextStringSimpleNode.TextSubstitutionValue textSubstitution;

    /* compiled from: TextStringSimpleNode.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\b\u0010\u001f\u001a\u00020\u0003H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleNode$TextSubstitutionValue;", "", "original", "", "substitution", "isShowingSubstitution", "", "layoutCache", "Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;)V", "()Z", "setShowingSubstitution", "(Z)V", "getLayoutCache", "()Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "setLayoutCache", "(Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;)V", "getOriginal", "()Ljava/lang/String;", "getSubstitution", "setSubstitution", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TextSubstitutionValue {
        public static final int $stable = 8;
        private boolean isShowingSubstitution;
        private androidx.compose.foundation.text.modifiers.ParagraphLayoutCache layoutCache;
        private final java.lang.String original;
        private java.lang.String substitution;

        static {
                return
        }

        public TextSubstitutionValue(java.lang.String r1, java.lang.String r2, boolean r3, androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r4) {
                r0 = this;
                r0.<init>()
                r0.original = r1
                r0.substitution = r2
                r0.isShowingSubstitution = r3
                r0.layoutCache = r4
                return
        }

        public /* synthetic */ TextSubstitutionValue(java.lang.String r1, java.lang.String r2, boolean r3, androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r0 = this;
                r6 = r5 & 4
                if (r6 == 0) goto L5
                r3 = 0
            L5:
                r5 = r5 & 8
                if (r5 == 0) goto La
                r4 = 0
            La:
                r0.<init>(r1, r2, r3, r4)
                return
        }

        public static /* synthetic */ androidx.compose.foundation.text.modifiers.TextStringSimpleNode.TextSubstitutionValue copy$default(androidx.compose.foundation.text.modifiers.TextStringSimpleNode.TextSubstitutionValue r0, java.lang.String r1, java.lang.String r2, boolean r3, androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                java.lang.String r1 = r0.original
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                java.lang.String r2 = r0.substitution
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                boolean r3 = r0.isShowingSubstitution
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r4 = r0.layoutCache
            L18:
                androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final java.lang.String component1() {
                r1 = this;
                java.lang.String r0 = r1.original
                return r0
        }

        public final java.lang.String component2() {
                r1 = this;
                java.lang.String r0 = r1.substitution
                return r0
        }

        public final boolean component3() {
                r1 = this;
                boolean r0 = r1.isShowingSubstitution
                return r0
        }

        public final androidx.compose.foundation.text.modifiers.ParagraphLayoutCache component4() {
                r1 = this;
                androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r1.layoutCache
                return r0
        }

        public final androidx.compose.foundation.text.modifiers.TextStringSimpleNode.TextSubstitutionValue copy(java.lang.String r2, java.lang.String r3, boolean r4, androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r5) {
                r1 = this;
                androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r0 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue
                r0.<init>(r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.foundation.text.modifiers.TextStringSimpleNode.TextSubstitutionValue
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r5 = (androidx.compose.foundation.text.modifiers.TextStringSimpleNode.TextSubstitutionValue) r5
                java.lang.String r1 = r4.original
                java.lang.String r3 = r5.original
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.substitution
                java.lang.String r3 = r5.substitution
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                boolean r1 = r4.isShowingSubstitution
                boolean r3 = r5.isShowingSubstitution
                if (r1 == r3) goto L29
                return r2
            L29:
                androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r1 = r4.layoutCache
                androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r5 = r5.layoutCache
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L34
                return r2
            L34:
                return r0
        }

        public final androidx.compose.foundation.text.modifiers.ParagraphLayoutCache getLayoutCache() {
                r1 = this;
                androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r1.layoutCache
                return r0
        }

        public final java.lang.String getOriginal() {
                r1 = this;
                java.lang.String r0 = r1.original
                return r0
        }

        public final java.lang.String getSubstitution() {
                r1 = this;
                java.lang.String r0 = r1.substitution
                return r0
        }

        public int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.original
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.String r1 = r2.substitution
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                boolean r1 = r2.isShowingSubstitution
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r1 = r2.layoutCache
                if (r1 != 0) goto L20
                r1 = 0
                goto L24
            L20:
                int r1 = r1.hashCode()
            L24:
                int r0 = r0 + r1
                return r0
        }

        public final boolean isShowingSubstitution() {
                r1 = this;
                boolean r0 = r1.isShowingSubstitution
                return r0
        }

        public final void setLayoutCache(androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r1) {
                r0 = this;
                r0.layoutCache = r1
                return
        }

        public final void setShowingSubstitution(boolean r1) {
                r0 = this;
                r0.isShowingSubstitution = r1
                return
        }

        public final void setSubstitution(java.lang.String r1) {
                r0 = this;
                r0.substitution = r1
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TextSubstitution(layoutCache="
                r0.<init>(r1)
                androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r1 = r2.layoutCache
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isShowingSubstitution="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.isShowingSubstitution
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    private TextStringSimpleNode(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, androidx.compose.ui.graphics.ColorProducer r8) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.style = r2
            r0.fontFamilyResolver = r3
            r0.overflow = r4
            r0.softWrap = r5
            r0.maxLines = r6
            r0.minLines = r7
            r0.overrideColor = r8
            return
    }

    public /* synthetic */ TextStringSimpleNode(java.lang.String r13, androidx.compose.ui.text.TextStyle r14, androidx.compose.ui.text.font.FontFamily.Resolver r15, int r16, boolean r17, int r18, int r19, androidx.compose.ui.graphics.ColorProducer r20, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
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

    public /* synthetic */ TextStringSimpleNode(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, androidx.compose.ui.graphics.ColorProducer r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static final /* synthetic */ void access$clearSubstitution(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0) {
            r0.clearSubstitution()
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.modifiers.ParagraphLayoutCache access$getLayoutCache(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0) {
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r0.getLayoutCache()
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.ColorProducer access$getOverrideColor$p(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0) {
            androidx.compose.ui.graphics.ColorProducer r0 = r0.overrideColor
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.TextStyle access$getStyle$p(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0) {
            androidx.compose.ui.text.TextStyle r0 = r0.style
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.modifiers.TextStringSimpleNode.TextSubstitutionValue access$getTextSubstitution$p(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0) {
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r0 = r0.textSubstitution
            return r0
    }

    public static final /* synthetic */ void access$invalidateForTranslate(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0) {
            r0.invalidateForTranslate()
            return
    }

    public static final /* synthetic */ boolean access$setSubstitution(androidx.compose.foundation.text.modifiers.TextStringSimpleNode r0, java.lang.String r1) {
            boolean r0 = r0.setSubstitution(r1)
            return r0
    }

    private final void clearSubstitution() {
            r1 = this;
            r0 = 0
            r1.textSubstitution = r0
            return
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
            return
    }

    private final androidx.compose.foundation.text.modifiers.ParagraphLayoutCache getLayoutCache() {
            r10 = this;
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r10._layoutCache
            if (r0 != 0) goto L1b
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = new androidx.compose.foundation.text.modifiers.ParagraphLayoutCache
            java.lang.String r2 = r10.text
            androidx.compose.ui.text.TextStyle r3 = r10.style
            androidx.compose.ui.text.font.FontFamily$Resolver r4 = r10.fontFamilyResolver
            int r5 = r10.overflow
            boolean r6 = r10.softWrap
            int r7 = r10.maxLines
            int r8 = r10.minLines
            r9 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10._layoutCache = r0
        L1b:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r10._layoutCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    private final androidx.compose.foundation.text.modifiers.ParagraphLayoutCache getLayoutCache(androidx.compose.ui.unit.Density r3) {
            r2 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r0 = r2.textSubstitution
            if (r0 == 0) goto L14
            boolean r1 = r0.isShowingSubstitution()
            if (r1 == 0) goto L14
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r0.getLayoutCache()
            if (r0 == 0) goto L14
            r0.setDensity$foundation_release(r3)
            return r0
        L14:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r2.getLayoutCache()
            r0.setDensity$foundation_release(r3)
            return r0
    }

    private final void invalidateForTranslate() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.SemanticsModifierNode r0 = (androidx.compose.ui.node.SemanticsModifierNode) r0
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r0)
            r0 = r1
            androidx.compose.ui.node.LayoutModifierNode r0 = (androidx.compose.ui.node.LayoutModifierNode) r0
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r0)
            r0 = r1
            androidx.compose.ui.node.DrawModifierNode r0 = (androidx.compose.ui.node.DrawModifierNode) r0
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r0)
            return
    }

    private final boolean setSubstitution(java.lang.String r13) {
            r12 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r0 = r12.textSubstitution
            if (r0 == 0) goto L31
            java.lang.String r1 = r0.getSubstitution()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r1)
            r8 = 0
            if (r1 == 0) goto L10
            return r8
        L10:
            r0.setSubstitution(r13)
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r0.getLayoutCache()
            if (r0 == 0) goto L2d
            androidx.compose.ui.text.TextStyle r2 = r12.style
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r12.fontFamilyResolver
            int r4 = r12.overflow
            boolean r5 = r12.softWrap
            int r6 = r12.maxLines
            int r9 = r12.minLines
            r1 = r13
            r7 = r9
            r0.m1315updateL6sJoHM(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L2e
        L2d:
            r0 = 0
        L2e:
            if (r0 != 0) goto L65
            return r8
        L31:
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r9 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue
            java.lang.String r1 = r12.text
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r9
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r10 = new androidx.compose.foundation.text.modifiers.ParagraphLayoutCache
            androidx.compose.ui.text.TextStyle r2 = r12.style
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r12.fontFamilyResolver
            int r4 = r12.overflow
            boolean r5 = r12.softWrap
            int r6 = r12.maxLines
            int r8 = r12.minLines
            r11 = 0
            r0 = r10
            r1 = r13
            r7 = r8
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r12.getLayoutCache()
            androidx.compose.ui.unit.Density r0 = r0.getDensity$foundation_release()
            r10.setDensity$foundation_release(r0)
            r9.setLayoutCache(r10)
            r12.textSubstitution = r9
        L65:
            r0 = 1
            return r0
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r10) {
            r9 = this;
            kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.text.TextLayoutResult>, java.lang.Boolean> r0 = r9.semanticsTextLayoutResult
            if (r0 != 0) goto Ld
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1 r0 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$1
            r0.<init>(r9)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r9.semanticsTextLayoutResult = r0
        Ld:
            androidx.compose.ui.text.AnnotatedString r7 = new androidx.compose.ui.text.AnnotatedString
            java.lang.String r2 = r9.text
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setText(r10, r7)
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r1 = r9.textSubstitution
            if (r1 == 0) goto L38
            boolean r2 = r1.isShowingSubstitution()
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setShowingTextSubstitution(r10, r2)
            androidx.compose.ui.text.AnnotatedString r2 = new androidx.compose.ui.text.AnnotatedString
            java.lang.String r4 = r1.getSubstitution()
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setTextSubstitution(r10, r2)
        L38:
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$2 r1 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$2
            r1.<init>(r9)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2 = 0
            r3 = 1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setTextSubstitution$default(r10, r2, r1, r3, r2)
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$3 r1 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$3
            r1.<init>(r9)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.showTextSubstitution$default(r10, r2, r1, r3, r2)
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$4 r1 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$applySemantics$4
            r1.<init>(r9)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.clearTextSubstitution$default(r10, r2, r1, r3, r2)
            androidx.compose.ui.semantics.SemanticsPropertiesKt.getTextLayoutResult$default(r10, r2, r0, r3, r2)
            return
    }

    public final void doInvalidations(boolean r9, boolean r10, boolean r11) {
            r8 = this;
            if (r10 != 0) goto L4
            if (r11 == 0) goto L19
        L4:
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r8.getLayoutCache()
            java.lang.String r1 = r8.text
            androidx.compose.ui.text.TextStyle r2 = r8.style
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r8.fontFamilyResolver
            int r4 = r8.overflow
            boolean r5 = r8.softWrap
            int r6 = r8.maxLines
            int r7 = r8.minLines
            r0.m1315updateL6sJoHM(r1, r2, r3, r4, r5, r6, r7)
        L19:
            boolean r0 = r8.isAttached()
            if (r0 != 0) goto L20
            return
        L20:
            if (r10 != 0) goto L28
            if (r9 == 0) goto L2e
            kotlin.jvm.functions.Function1<? super java.util.List<androidx.compose.ui.text.TextLayoutResult>, java.lang.Boolean> r0 = r8.semanticsTextLayoutResult
            if (r0 == 0) goto L2e
        L28:
            r0 = r8
            androidx.compose.ui.node.SemanticsModifierNode r0 = (androidx.compose.ui.node.SemanticsModifierNode) r0
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r0)
        L2e:
            if (r10 != 0) goto L32
            if (r11 == 0) goto L3e
        L32:
            r10 = r8
            androidx.compose.ui.node.LayoutModifierNode r10 = (androidx.compose.ui.node.LayoutModifierNode) r10
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r10)
            r10 = r8
            androidx.compose.ui.node.DrawModifierNode r10 = (androidx.compose.ui.node.DrawModifierNode) r10
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r10)
        L3e:
            if (r9 == 0) goto L46
            r9 = r8
            androidx.compose.ui.node.DrawModifierNode r9 = (androidx.compose.ui.node.DrawModifierNode) r9
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r9)
        L46:
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r13) {
            r12 = this;
            boolean r0 = r12.isAttached()
            if (r0 != 0) goto L7
            return
        L7:
            r0 = r13
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r12.getLayoutCache(r0)
            androidx.compose.ui.text.Paragraph r1 = r0.getParagraph$foundation_release()
            if (r1 == 0) goto Lc9
            androidx.compose.ui.graphics.drawscope.DrawScope r13 = (androidx.compose.ui.graphics.drawscope.DrawScope) r13
            androidx.compose.ui.graphics.drawscope.DrawContext r13 = r13.getDrawContext()
            androidx.compose.ui.graphics.Canvas r13 = r13.getCanvas()
            boolean r11 = r0.getDidOverflow$foundation_release()
            if (r11 == 0) goto L43
            long r2 = r0.m1312getLayoutSizeYbymL2g$foundation_release()
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r5 = (float) r2
            long r2 = r0.m1312getLayoutSizeYbymL2g$foundation_release()
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            float r6 = (float) r0
            r13.save()
            r8 = 16
            r9 = 0
            r3 = 0
            r4 = 0
            r7 = 0
            r2 = r13
            androidx.compose.ui.graphics.Canvas.m3812clipRectN_I0leg$default(r2, r3, r4, r5, r6, r7, r8, r9)
        L43:
            androidx.compose.ui.text.TextStyle r0 = r12.style     // Catch: java.lang.Throwable -> Lc2
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getTextDecoration()     // Catch: java.lang.Throwable -> Lc2
            if (r0 != 0) goto L51
            androidx.compose.ui.text.style.TextDecoration$Companion r0 = androidx.compose.ui.text.style.TextDecoration.Companion     // Catch: java.lang.Throwable -> Lc2
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getNone()     // Catch: java.lang.Throwable -> Lc2
        L51:
            r6 = r0
            androidx.compose.ui.text.TextStyle r0 = r12.style     // Catch: java.lang.Throwable -> Lc2
            androidx.compose.ui.graphics.Shadow r0 = r0.getShadow()     // Catch: java.lang.Throwable -> Lc2
            if (r0 != 0) goto L60
            androidx.compose.ui.graphics.Shadow$Companion r0 = androidx.compose.ui.graphics.Shadow.Companion     // Catch: java.lang.Throwable -> Lc2
            androidx.compose.ui.graphics.Shadow r0 = r0.getNone()     // Catch: java.lang.Throwable -> Lc2
        L60:
            r5 = r0
            androidx.compose.ui.text.TextStyle r0 = r12.style     // Catch: java.lang.Throwable -> Lc2
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r0.getDrawStyle()     // Catch: java.lang.Throwable -> Lc2
            if (r0 != 0) goto L6d
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE     // Catch: java.lang.Throwable -> Lc2
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0     // Catch: java.lang.Throwable -> Lc2
        L6d:
            r7 = r0
            androidx.compose.ui.text.TextStyle r0 = r12.style     // Catch: java.lang.Throwable -> Lc2
            androidx.compose.ui.graphics.Brush r3 = r0.getBrush()     // Catch: java.lang.Throwable -> Lc2
            if (r3 == 0) goto L85
            androidx.compose.ui.text.TextStyle r0 = r12.style     // Catch: java.lang.Throwable -> Lc2
            float r4 = r0.getAlpha()     // Catch: java.lang.Throwable -> Lc2
            r9 = 64
            r10 = 0
            r8 = 0
            r2 = r13
            androidx.compose.ui.text.Paragraph.m5659painthn5TExg$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lc2
            goto Lbc
        L85:
            androidx.compose.ui.graphics.ColorProducer r0 = r12.overrideColor     // Catch: java.lang.Throwable -> Lc2
            if (r0 == 0) goto L8e
            long r2 = r0.mo1740invoke0d7_KjU()     // Catch: java.lang.Throwable -> Lc2
            goto L94
        L8e:
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion     // Catch: java.lang.Throwable -> Lc2
            long r2 = r0.m3876getUnspecified0d7_KjU()     // Catch: java.lang.Throwable -> Lc2
        L94:
            r8 = 16
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 == 0) goto L9c
        L9a:
            r3 = r2
            goto Lb4
        L9c:
            androidx.compose.ui.text.TextStyle r0 = r12.style     // Catch: java.lang.Throwable -> Lc2
            long r2 = r0.m5814getColor0d7_KjU()     // Catch: java.lang.Throwable -> Lc2
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 == 0) goto Lad
            androidx.compose.ui.text.TextStyle r0 = r12.style     // Catch: java.lang.Throwable -> Lc2
            long r2 = r0.m5814getColor0d7_KjU()     // Catch: java.lang.Throwable -> Lc2
            goto L9a
        Lad:
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion     // Catch: java.lang.Throwable -> Lc2
            long r2 = r0.m3866getBlack0d7_KjU()     // Catch: java.lang.Throwable -> Lc2
            goto L9a
        Lb4:
            r9 = 32
            r10 = 0
            r8 = 0
            r2 = r13
            androidx.compose.ui.text.Paragraph.m5657paintLG529CI$default(r1, r2, r3, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lc2
        Lbc:
            if (r11 == 0) goto Lc1
            r13.restore()
        Lc1:
            return
        Lc2:
            r0 = move-exception
            if (r11 == 0) goto Lc8
            r13.restore()
        Lc8:
            throw r0
        Lc9:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "no paragraph (layoutCache="
            r13.<init>(r0)
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r12._layoutCache
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r0 = ", textSubstitution="
            java.lang.StringBuilder r13 = r13.append(r0)
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$TextSubstitutionValue r0 = r12.textSubstitution
            java.lang.StringBuilder r13 = r13.append(r0)
            r0 = 41
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r2 = r1
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r0.getLayoutCache(r2)
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            int r1 = r2.intrinsicHeight(r3, r1)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r2 = r1
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r0.getLayoutCache(r2)
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            int r1 = r2.maxIntrinsicWidth(r1)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r6, androidx.compose.ui.layout.Measurable r7, long r8) {
            r5 = this;
            r0 = r6
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r0 = r5.getLayoutCache(r0)
            androidx.compose.ui.unit.LayoutDirection r1 = r6.getLayoutDirection()
            boolean r8 = r0.m1313layoutWithConstraintsK40F9xA(r8, r1)
            r0.getObserveFontChanges$foundation_release()
            androidx.compose.ui.text.Paragraph r9 = r0.getParagraph$foundation_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            long r0 = r0.m1312getLayoutSizeYbymL2g$foundation_release()
            if (r8 == 0) goto L59
            r8 = r5
            androidx.compose.ui.node.LayoutModifierNode r8 = (androidx.compose.ui.node.LayoutModifierNode) r8
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateLayer(r8)
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r8 = r5.baselineCache
            if (r8 != 0) goto L31
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r2 = 2
            r8.<init>(r2)
            java.util.Map r8 = (java.util.Map) r8
        L31:
            androidx.compose.ui.layout.HorizontalAlignmentLine r2 = androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline()
            float r3 = r9.getFirstBaseline()
            int r3 = java.lang.Math.round(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r8.put(r2, r3)
            androidx.compose.ui.layout.HorizontalAlignmentLine r2 = androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline()
            float r9 = r9.getLastBaseline()
            int r9 = java.lang.Math.round(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.put(r2, r9)
            r5.baselineCache = r8
        L59:
            androidx.compose.ui.unit.Constraints$Companion r8 = androidx.compose.ui.unit.Constraints.Companion
            int r9 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            long r8 = r8.m6261fitPrioritizingWidthZbe2FdA(r9, r2, r3, r4)
            androidx.compose.ui.layout.Placeable r7 = r7.mo5175measureBRTryo0(r8)
            int r8 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            int r9 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> r0 = r5.baselineCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode$measure$1 r1 = new androidx.compose.foundation.text.modifiers.TextStringSimpleNode$measure$1
            r1.<init>(r7)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.layout.MeasureResult r6 = r6.layout(r8, r9, r0, r1)
            return r6
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r2 = r1
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r0.getLayoutCache(r2)
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            int r1 = r2.intrinsicHeight(r3, r1)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r2 = r1
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            androidx.compose.foundation.text.modifiers.ParagraphLayoutCache r2 = r0.getLayoutCache(r2)
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            int r1 = r2.minIntrinsicWidth(r1)
            return r1
    }

    public final boolean updateDraw(androidx.compose.ui.graphics.ColorProducer r2, androidx.compose.ui.text.TextStyle r3) {
            r1 = this;
            androidx.compose.ui.graphics.ColorProducer r0 = r1.overrideColor
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r1.overrideColor = r2
            if (r0 == 0) goto L15
            androidx.compose.ui.text.TextStyle r2 = r1.style
            boolean r2 = r3.hasSameDrawAffectingAttributes(r2)
            if (r2 != 0) goto L13
            goto L15
        L13:
            r2 = 0
            goto L16
        L15:
            r2 = 1
        L16:
            return r2
    }

    /* renamed from: updateLayoutRelatedArgs-HuAbxIM  reason: not valid java name */
    public final boolean m1322updateLayoutRelatedArgsHuAbxIM(androidx.compose.ui.text.TextStyle r3, int r4, int r5, boolean r6, androidx.compose.ui.text.font.FontFamily.Resolver r7, int r8) {
            r2 = this;
            androidx.compose.ui.text.TextStyle r0 = r2.style
            boolean r0 = r0.hasSameLayoutAffectingAttributes(r3)
            r1 = 1
            r0 = r0 ^ r1
            r2.style = r3
            int r3 = r2.minLines
            if (r3 == r4) goto L11
            r2.minLines = r4
            r0 = r1
        L11:
            int r3 = r2.maxLines
            if (r3 == r5) goto L18
            r2.maxLines = r5
            r0 = r1
        L18:
            boolean r3 = r2.softWrap
            if (r3 == r6) goto L1f
            r2.softWrap = r6
            r0 = r1
        L1f:
            androidx.compose.ui.text.font.FontFamily$Resolver r3 = r2.fontFamilyResolver
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r3 != 0) goto L2a
            r2.fontFamilyResolver = r7
            r0 = r1
        L2a:
            int r3 = r2.overflow
            boolean r3 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r3, r8)
            if (r3 != 0) goto L35
            r2.overflow = r8
            goto L36
        L35:
            r1 = r0
        L36:
            return r1
    }

    public final boolean updateText(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = r1.text
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto La
            r2 = 0
            return r2
        La:
            r1.text = r2
            r1.clearSubstitution()
            r2 = 1
            return r2
    }
}
