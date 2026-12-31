package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineProvider;", "", "()V", "calculateAlignmentLinePosition", "", "placeable", "Landroidx/compose/ui/layout/Placeable;", "Block", "Value", "Landroidx/compose/foundation/layout/AlignmentLineProvider$Block;", "Landroidx/compose/foundation/layout/AlignmentLineProvider$Value;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AlignmentLineProvider {
    public static final int $stable = 0;

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0015\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineProvider$Block;", "Landroidx/compose/foundation/layout/AlignmentLineProvider;", "lineProviderBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "", "(Lkotlin/jvm/functions/Function1;)V", "getLineProviderBlock", "()Lkotlin/jvm/functions/Function1;", "calculateAlignmentLinePosition", "placeable", "Landroidx/compose/ui/layout/Placeable;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Block extends androidx.compose.foundation.layout.AlignmentLineProvider {
        public static final int $stable = 0;
        private final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> lineProviderBlock;

        static {
                return
        }

        public Block(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.lineProviderBlock = r2
                return
        }

        public static /* synthetic */ androidx.compose.foundation.layout.AlignmentLineProvider.Block copy$default(androidx.compose.foundation.layout.AlignmentLineProvider.Block r0, kotlin.jvm.functions.Function1 r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r1 = r0.lineProviderBlock
            L6:
                androidx.compose.foundation.layout.AlignmentLineProvider$Block r0 = r0.copy(r1)
                return r0
        }

        @Override // androidx.compose.foundation.layout.AlignmentLineProvider
        public int calculateAlignmentLinePosition(androidx.compose.ui.layout.Placeable r2) {
                r1 = this;
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.lineProviderBlock
                java.lang.Object r2 = r0.invoke(r2)
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                return r2
        }

        public final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> component1() {
                r1 = this;
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.lineProviderBlock
                return r0
        }

        public final androidx.compose.foundation.layout.AlignmentLineProvider.Block copy(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r2) {
                r1 = this;
                androidx.compose.foundation.layout.AlignmentLineProvider$Block r0 = new androidx.compose.foundation.layout.AlignmentLineProvider$Block
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.foundation.layout.AlignmentLineProvider.Block
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.layout.AlignmentLineProvider$Block r4 = (androidx.compose.foundation.layout.AlignmentLineProvider.Block) r4
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r1 = r3.lineProviderBlock
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r4 = r4.lineProviderBlock
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> getLineProviderBlock() {
                r1 = this;
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.lineProviderBlock
                return r0
        }

        public int hashCode() {
                r1 = this;
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r0 = r1.lineProviderBlock
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Block(lineProviderBlock="
                r0.<init>(r1)
                kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Measured, java.lang.Integer> r1 = r2.lineProviderBlock
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\bHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/AlignmentLineProvider$Value;", "Landroidx/compose/foundation/layout/AlignmentLineProvider;", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "(Landroidx/compose/ui/layout/AlignmentLine;)V", "getAlignmentLine", "()Landroidx/compose/ui/layout/AlignmentLine;", "calculateAlignmentLinePosition", "", "placeable", "Landroidx/compose/ui/layout/Placeable;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Value extends androidx.compose.foundation.layout.AlignmentLineProvider {
        public static final int $stable = 0;
        private final androidx.compose.ui.layout.AlignmentLine alignmentLine;

        static {
                return
        }

        public Value(androidx.compose.ui.layout.AlignmentLine r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.alignmentLine = r2
                return
        }

        public static /* synthetic */ androidx.compose.foundation.layout.AlignmentLineProvider.Value copy$default(androidx.compose.foundation.layout.AlignmentLineProvider.Value r0, androidx.compose.ui.layout.AlignmentLine r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                androidx.compose.ui.layout.AlignmentLine r1 = r0.alignmentLine
            L6:
                androidx.compose.foundation.layout.AlignmentLineProvider$Value r0 = r0.copy(r1)
                return r0
        }

        @Override // androidx.compose.foundation.layout.AlignmentLineProvider
        public int calculateAlignmentLinePosition(androidx.compose.ui.layout.Placeable r2) {
                r1 = this;
                androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
                int r2 = r2.get(r0)
                return r2
        }

        public final androidx.compose.ui.layout.AlignmentLine component1() {
                r1 = this;
                androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
                return r0
        }

        public final androidx.compose.foundation.layout.AlignmentLineProvider.Value copy(androidx.compose.ui.layout.AlignmentLine r2) {
                r1 = this;
                androidx.compose.foundation.layout.AlignmentLineProvider$Value r0 = new androidx.compose.foundation.layout.AlignmentLineProvider$Value
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.foundation.layout.AlignmentLineProvider.Value
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.layout.AlignmentLineProvider$Value r4 = (androidx.compose.foundation.layout.AlignmentLineProvider.Value) r4
                androidx.compose.ui.layout.AlignmentLine r1 = r3.alignmentLine
                androidx.compose.ui.layout.AlignmentLine r4 = r4.alignmentLine
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final androidx.compose.ui.layout.AlignmentLine getAlignmentLine() {
                r1 = this;
                androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
                return r0
        }

        public int hashCode() {
                r1 = this;
                androidx.compose.ui.layout.AlignmentLine r0 = r1.alignmentLine
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Value(alignmentLine="
                r0.<init>(r1)
                androidx.compose.ui.layout.AlignmentLine r1 = r2.alignmentLine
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

    private AlignmentLineProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AlignmentLineProvider(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int calculateAlignmentLinePosition(androidx.compose.ui.layout.Placeable r1);
}
