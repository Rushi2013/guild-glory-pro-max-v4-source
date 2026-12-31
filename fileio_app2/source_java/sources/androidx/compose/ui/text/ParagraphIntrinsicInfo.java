package androidx.compose.ui.text;
/* compiled from: MultiParagraphIntrinsics.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/ParagraphIntrinsicInfo;", "", "intrinsics", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "startIndex", "", "endIndex", "(Landroidx/compose/ui/text/ParagraphIntrinsics;II)V", "getEndIndex", "()I", "getIntrinsics", "()Landroidx/compose/ui/text/ParagraphIntrinsics;", "getStartIndex", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ParagraphIntrinsicInfo {
    public static final int $stable = 8;
    private final int endIndex;
    private final androidx.compose.ui.text.ParagraphIntrinsics intrinsics;
    private final int startIndex;

    static {
            return
    }

    public ParagraphIntrinsicInfo(androidx.compose.ui.text.ParagraphIntrinsics r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.intrinsics = r1
            r0.startIndex = r2
            r0.endIndex = r3
            return
    }

    public static /* synthetic */ androidx.compose.ui.text.ParagraphIntrinsicInfo copy$default(androidx.compose.ui.text.ParagraphIntrinsicInfo r0, androidx.compose.ui.text.ParagraphIntrinsics r1, int r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.ui.text.ParagraphIntrinsics r1 = r0.intrinsics
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            int r2 = r0.startIndex
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            int r3 = r0.endIndex
        L12:
            androidx.compose.ui.text.ParagraphIntrinsicInfo r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final androidx.compose.ui.text.ParagraphIntrinsics component1() {
            r1 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r0 = r1.intrinsics
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.startIndex
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.endIndex
            return r0
    }

    public final androidx.compose.ui.text.ParagraphIntrinsicInfo copy(androidx.compose.ui.text.ParagraphIntrinsics r2, int r3, int r4) {
            r1 = this;
            androidx.compose.ui.text.ParagraphIntrinsicInfo r0 = new androidx.compose.ui.text.ParagraphIntrinsicInfo
            r0.<init>(r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.ParagraphIntrinsicInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.ParagraphIntrinsicInfo r5 = (androidx.compose.ui.text.ParagraphIntrinsicInfo) r5
            androidx.compose.ui.text.ParagraphIntrinsics r1 = r4.intrinsics
            androidx.compose.ui.text.ParagraphIntrinsics r3 = r5.intrinsics
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.startIndex
            int r3 = r5.startIndex
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.endIndex
            int r5 = r5.endIndex
            if (r1 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int getEndIndex() {
            r1 = this;
            int r0 = r1.endIndex
            return r0
    }

    public final androidx.compose.ui.text.ParagraphIntrinsics getIntrinsics() {
            r1 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r0 = r1.intrinsics
            return r0
    }

    public final int getStartIndex() {
            r1 = this;
            int r0 = r1.startIndex
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r0 = r2.intrinsics
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.startIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.endIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphIntrinsicInfo(intrinsics="
            r0.<init>(r1)
            androidx.compose.ui.text.ParagraphIntrinsics r1 = r2.intrinsics
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", startIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.startIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.endIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
