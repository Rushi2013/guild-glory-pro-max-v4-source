package androidx.compose.foundation.text.selection;
/* compiled from: Selection.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u0019ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/selection/Selection;", "", "start", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "end", "handlesCrossed", "", "(Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;Z)V", "getEnd", "()Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "getHandlesCrossed", "()Z", "getStart", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "merge", "toString", "", "toTextRange", "Landroidx/compose/ui/text/TextRange;", "toTextRange-d9O1mEE", "()J", "AnchorInfo", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Selection {
    public static final int $stable = 0;
    private final androidx.compose.foundation.text.selection.Selection.AnchorInfo end;
    private final boolean handlesCrossed;
    private final androidx.compose.foundation.text.selection.Selection.AnchorInfo start;

    /* compiled from: Selection.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "offset", "", "selectableId", "", "(Landroidx/compose/ui/text/style/ResolvedTextDirection;IJ)V", "getDirection", "()Landroidx/compose/ui/text/style/ResolvedTextDirection;", "getOffset", "()I", "getSelectableId", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class AnchorInfo {
        public static final int $stable = 0;
        private final androidx.compose.ui.text.style.ResolvedTextDirection direction;
        private final int offset;
        private final long selectableId;

        static {
                return
        }

        public AnchorInfo(androidx.compose.ui.text.style.ResolvedTextDirection r1, int r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.direction = r1
                r0.offset = r2
                r0.selectableId = r3
                return
        }

        public static /* synthetic */ androidx.compose.foundation.text.selection.Selection.AnchorInfo copy$default(androidx.compose.foundation.text.selection.Selection.AnchorInfo r0, androidx.compose.ui.text.style.ResolvedTextDirection r1, int r2, long r3, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = r0.direction
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                int r2 = r0.offset
            Lc:
                r5 = r5 & 4
                if (r5 == 0) goto L12
                long r3 = r0.selectableId
            L12:
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final androidx.compose.ui.text.style.ResolvedTextDirection component1() {
                r1 = this;
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = r1.direction
                return r0
        }

        public final int component2() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }

        public final long component3() {
                r2 = this;
                long r0 = r2.selectableId
                return r0
        }

        public final androidx.compose.foundation.text.selection.Selection.AnchorInfo copy(androidx.compose.ui.text.style.ResolvedTextDirection r2, int r3, long r4) {
                r1 = this;
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
                r0.<init>(r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof androidx.compose.foundation.text.selection.Selection.AnchorInfo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.text.selection.Selection$AnchorInfo r8 = (androidx.compose.foundation.text.selection.Selection.AnchorInfo) r8
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = r7.direction
                androidx.compose.ui.text.style.ResolvedTextDirection r3 = r8.direction
                if (r1 == r3) goto L13
                return r2
            L13:
                int r1 = r7.offset
                int r3 = r8.offset
                if (r1 == r3) goto L1a
                return r2
            L1a:
                long r3 = r7.selectableId
                long r5 = r8.selectableId
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 == 0) goto L23
                return r2
            L23:
                return r0
        }

        public final androidx.compose.ui.text.style.ResolvedTextDirection getDirection() {
                r1 = this;
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = r1.direction
                return r0
        }

        public final int getOffset() {
                r1 = this;
                int r0 = r1.offset
                return r0
        }

        public final long getSelectableId() {
                r2 = this;
                long r0 = r2.selectableId
                return r0
        }

        public int hashCode() {
                r3 = this;
                androidx.compose.ui.text.style.ResolvedTextDirection r0 = r3.direction
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r3.offset
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.selectableId
                int r1 = java.lang.Long.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AnchorInfo(direction="
                r0.<init>(r1)
                androidx.compose.ui.text.style.ResolvedTextDirection r1 = r3.direction
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", offset="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r3.offset
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", selectableId="
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.selectableId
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

    public Selection(androidx.compose.foundation.text.selection.Selection.AnchorInfo r1, androidx.compose.foundation.text.selection.Selection.AnchorInfo r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.start = r1
            r0.end = r2
            r0.handlesCrossed = r3
            return
    }

    public /* synthetic */ Selection(androidx.compose.foundation.text.selection.Selection.AnchorInfo r1, androidx.compose.foundation.text.selection.Selection.AnchorInfo r2, boolean r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ androidx.compose.foundation.text.selection.Selection copy$default(androidx.compose.foundation.text.selection.Selection r0, androidx.compose.foundation.text.selection.Selection.AnchorInfo r1, androidx.compose.foundation.text.selection.Selection.AnchorInfo r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r0.start
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r0.end
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            boolean r3 = r0.handlesCrossed
        L12:
            androidx.compose.foundation.text.selection.Selection r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection.AnchorInfo component1() {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r1.start
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection.AnchorInfo component2() {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r1.end
            return r0
    }

    public final boolean component3() {
            r1 = this;
            boolean r0 = r1.handlesCrossed
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection copy(androidx.compose.foundation.text.selection.Selection.AnchorInfo r2, androidx.compose.foundation.text.selection.Selection.AnchorInfo r3, boolean r4) {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection r0 = new androidx.compose.foundation.text.selection.Selection
            r0.<init>(r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.selection.Selection
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.selection.Selection r5 = (androidx.compose.foundation.text.selection.Selection) r5
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r4.start
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r5.start
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r4.end
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r5.end
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.handlesCrossed
            boolean r5 = r5.handlesCrossed
            if (r1 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection.AnchorInfo getEnd() {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r1.end
            return r0
    }

    public final boolean getHandlesCrossed() {
            r1 = this;
            boolean r0 = r1.handlesCrossed
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection.AnchorInfo getStart() {
            r1 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r1.start
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r2.start
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r2.end
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.handlesCrossed
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.foundation.text.selection.Selection merge(androidx.compose.foundation.text.selection.Selection r9) {
            r8 = this;
            if (r9 != 0) goto L3
            return r8
        L3:
            boolean r0 = r8.handlesCrossed
            if (r0 != 0) goto L18
            boolean r1 = r9.handlesCrossed
            if (r1 == 0) goto Lc
            goto L18
        Lc:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = r9.end
            r6 = 5
            r7 = 0
            r3 = 0
            r5 = 0
            r2 = r8
            androidx.compose.foundation.text.selection.Selection r9 = copy$default(r2, r3, r4, r5, r6, r7)
            goto L2f
        L18:
            androidx.compose.foundation.text.selection.Selection r1 = new androidx.compose.foundation.text.selection.Selection
            boolean r2 = r9.handlesCrossed
            if (r2 == 0) goto L21
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r9 = r9.start
            goto L23
        L21:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r9 = r9.end
        L23:
            if (r0 == 0) goto L28
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.end
            goto L2a
        L28:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r8.start
        L2a:
            r2 = 1
            r1.<init>(r9, r0, r2)
            r9 = r1
        L2f:
            return r9
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Selection(start="
            r0.<init>(r1)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r2.start
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", end="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r2.end
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", handlesCrossed="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.handlesCrossed
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: toTextRange-d9O1mEE  reason: not valid java name */
    public final long m1334toTextRanged9O1mEE() {
            r2 = this;
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r2.start
            int r0 = r0.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r2.end
            int r1 = r1.getOffset()
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            return r0
    }
}
