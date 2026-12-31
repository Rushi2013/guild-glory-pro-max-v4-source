package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/layout/SiblingsAlignedNode;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "()V", "modifyParentData", "", "Landroidx/compose/ui/unit/Density;", "parentData", "WithAlignmentLineBlockNode", "WithAlignmentLineNode", "Landroidx/compose/foundation/layout/SiblingsAlignedNode$WithAlignmentLineBlockNode;", "Landroidx/compose/foundation/layout/SiblingsAlignedNode$WithAlignmentLineNode;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class SiblingsAlignedNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.ParentDataModifierNode {
    public static final int $stable = 0;

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0016\u0010\n\u001a\u00020\u000b*\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/SiblingsAlignedNode$WithAlignmentLineBlockNode;", "Landroidx/compose/foundation/layout/SiblingsAlignedNode;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "", "(Lkotlin/jvm/functions/Function1;)V", "getBlock", "()Lkotlin/jvm/functions/Function1;", "setBlock", "modifyParentData", "", "Landroidx/compose/ui/unit/Density;", "parentData", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class WithAlignmentLineBlockNode extends androidx.compose.foundation.layout.SiblingsAlignedNode {
        public static final int $stable = 8;
        private kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> block;

        static {
                return
        }

        public WithAlignmentLineBlockNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.block = r2
                return
        }

        public final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> getBlock() {
                r1 = this;
                kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.block
                return r0
        }

        @Override // androidx.compose.foundation.layout.SiblingsAlignedNode, androidx.compose.ui.node.ParentDataModifierNode
        public java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r8, java.lang.Object r9) {
                r7 = this;
                boolean r8 = r9 instanceof androidx.compose.foundation.layout.RowColumnParentData
                if (r8 == 0) goto L7
                androidx.compose.foundation.layout.RowColumnParentData r9 = (androidx.compose.foundation.layout.RowColumnParentData) r9
                goto L8
            L7:
                r9 = 0
            L8:
                if (r9 != 0) goto L17
                androidx.compose.foundation.layout.RowColumnParentData r9 = new androidx.compose.foundation.layout.RowColumnParentData
                r5 = 15
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
            L17:
                androidx.compose.foundation.layout.CrossAxisAlignment$Companion r8 = androidx.compose.foundation.layout.CrossAxisAlignment.Companion
                androidx.compose.foundation.layout.AlignmentLineProvider$Block r0 = new androidx.compose.foundation.layout.AlignmentLineProvider$Block
                kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r1 = r7.block
                r0.<init>(r1)
                androidx.compose.foundation.layout.AlignmentLineProvider r0 = (androidx.compose.foundation.layout.AlignmentLineProvider) r0
                androidx.compose.foundation.layout.CrossAxisAlignment r8 = r8.Relative$foundation_layout_release(r0)
                r9.setCrossAxisAlignment(r8)
                return r9
        }

        public final void setBlock(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r1) {
                r0 = this;
                r0.block = r1
                return
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t*\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/layout/SiblingsAlignedNode$WithAlignmentLineNode;", "Landroidx/compose/foundation/layout/SiblingsAlignedNode;", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "(Landroidx/compose/ui/layout/AlignmentLine;)V", "getAlignmentLine", "()Landroidx/compose/ui/layout/AlignmentLine;", "setAlignmentLine", "modifyParentData", "", "Landroidx/compose/ui/unit/Density;", "parentData", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class WithAlignmentLineNode extends androidx.compose.foundation.layout.SiblingsAlignedNode {
        public static final int $stable = 8;
        private androidx.compose.ui.layout.AlignmentLine alignmentLine;

        static {
                return
        }

        public WithAlignmentLineNode(androidx.compose.ui.layout.AlignmentLine r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.alignmentLine = r2
                return
        }

        public final androidx.compose.ui.layout.AlignmentLine getAlignmentLine() {
                r1 = this;
                androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
                return r0
        }

        @Override // androidx.compose.foundation.layout.SiblingsAlignedNode, androidx.compose.ui.node.ParentDataModifierNode
        public java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r8, java.lang.Object r9) {
                r7 = this;
                boolean r8 = r9 instanceof androidx.compose.foundation.layout.RowColumnParentData
                if (r8 == 0) goto L7
                androidx.compose.foundation.layout.RowColumnParentData r9 = (androidx.compose.foundation.layout.RowColumnParentData) r9
                goto L8
            L7:
                r9 = 0
            L8:
                if (r9 != 0) goto L17
                androidx.compose.foundation.layout.RowColumnParentData r9 = new androidx.compose.foundation.layout.RowColumnParentData
                r5 = 15
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
            L17:
                androidx.compose.foundation.layout.CrossAxisAlignment$Companion r8 = androidx.compose.foundation.layout.CrossAxisAlignment.Companion
                androidx.compose.foundation.layout.AlignmentLineProvider$Value r0 = new androidx.compose.foundation.layout.AlignmentLineProvider$Value
                androidx.compose.ui.layout.AlignmentLine r1 = r7.alignmentLine
                r0.<init>(r1)
                androidx.compose.foundation.layout.AlignmentLineProvider r0 = (androidx.compose.foundation.layout.AlignmentLineProvider) r0
                androidx.compose.foundation.layout.CrossAxisAlignment r8 = r8.Relative$foundation_layout_release(r0)
                r9.setCrossAxisAlignment(r8)
                return r9
        }

        public final void setAlignmentLine(androidx.compose.ui.layout.AlignmentLine r1) {
                r0 = this;
                r0.alignmentLine = r1
                return
        }
    }

    static {
            return
    }

    private SiblingsAlignedNode() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ SiblingsAlignedNode(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public abstract java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2);
}
