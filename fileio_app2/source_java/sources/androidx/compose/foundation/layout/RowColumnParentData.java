package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnParentData;", "", "weight", "", "fill", "", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "flowLayoutData", "Landroidx/compose/foundation/layout/FlowLayoutData;", "(FZLandroidx/compose/foundation/layout/CrossAxisAlignment;Landroidx/compose/foundation/layout/FlowLayoutData;)V", "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "setCrossAxisAlignment", "(Landroidx/compose/foundation/layout/CrossAxisAlignment;)V", "getFill", "()Z", "setFill", "(Z)V", "getFlowLayoutData", "()Landroidx/compose/foundation/layout/FlowLayoutData;", "setFlowLayoutData", "(Landroidx/compose/foundation/layout/FlowLayoutData;)V", "getWeight", "()F", "setWeight", "(F)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RowColumnParentData {
    public static final int $stable = 8;
    private androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment;
    private boolean fill;
    private androidx.compose.foundation.layout.FlowLayoutData flowLayoutData;
    private float weight;

    static {
            return
    }

    public RowColumnParentData() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public RowColumnParentData(float r1, boolean r2, androidx.compose.foundation.layout.CrossAxisAlignment r3, androidx.compose.foundation.layout.FlowLayoutData r4) {
            r0 = this;
            r0.<init>()
            r0.weight = r1
            r0.fill = r2
            r0.crossAxisAlignment = r3
            r0.flowLayoutData = r4
            return
    }

    public /* synthetic */ RowColumnParentData(float r2, boolean r3, androidx.compose.foundation.layout.CrossAxisAlignment r4, androidx.compose.foundation.layout.FlowLayoutData r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L5
            r2 = 0
        L5:
            r7 = r6 & 2
            if (r7 == 0) goto La
            r3 = 1
        La:
            r7 = r6 & 4
            r0 = 0
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ androidx.compose.foundation.layout.RowColumnParentData copy$default(androidx.compose.foundation.layout.RowColumnParentData r0, float r1, boolean r2, androidx.compose.foundation.layout.CrossAxisAlignment r3, androidx.compose.foundation.layout.FlowLayoutData r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            float r1 = r0.weight
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            boolean r2 = r0.fill
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            androidx.compose.foundation.layout.CrossAxisAlignment r3 = r0.crossAxisAlignment
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            androidx.compose.foundation.layout.FlowLayoutData r4 = r0.flowLayoutData
        L18:
            androidx.compose.foundation.layout.RowColumnParentData r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.weight
            return r0
    }

    public final boolean component2() {
            r1 = this;
            boolean r0 = r1.fill
            return r0
    }

    public final androidx.compose.foundation.layout.CrossAxisAlignment component3() {
            r1 = this;
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = r1.crossAxisAlignment
            return r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutData component4() {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutData r0 = r1.flowLayoutData
            return r0
    }

    public final androidx.compose.foundation.layout.RowColumnParentData copy(float r2, boolean r3, androidx.compose.foundation.layout.CrossAxisAlignment r4, androidx.compose.foundation.layout.FlowLayoutData r5) {
            r1 = this;
            androidx.compose.foundation.layout.RowColumnParentData r0 = new androidx.compose.foundation.layout.RowColumnParentData
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.RowColumnParentData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.RowColumnParentData r5 = (androidx.compose.foundation.layout.RowColumnParentData) r5
            float r1 = r4.weight
            float r3 = r5.weight
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            boolean r1 = r4.fill
            boolean r3 = r5.fill
            if (r1 == r3) goto L1e
            return r2
        L1e:
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = r4.crossAxisAlignment
            androidx.compose.foundation.layout.CrossAxisAlignment r3 = r5.crossAxisAlignment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            androidx.compose.foundation.layout.FlowLayoutData r1 = r4.flowLayoutData
            androidx.compose.foundation.layout.FlowLayoutData r5 = r5.flowLayoutData
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final androidx.compose.foundation.layout.CrossAxisAlignment getCrossAxisAlignment() {
            r1 = this;
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = r1.crossAxisAlignment
            return r0
    }

    public final boolean getFill() {
            r1 = this;
            boolean r0 = r1.fill
            return r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutData getFlowLayoutData() {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutData r0 = r1.flowLayoutData
            return r0
    }

    public final float getWeight() {
            r1 = this;
            float r0 = r1.weight
            return r0
    }

    public int hashCode() {
            r3 = this;
            float r0 = r3.weight
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r3.fill
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = r3.crossAxisAlignment
            r2 = 0
            if (r1 != 0) goto L18
            r1 = r2
            goto L1c
        L18:
            int r1 = r1.hashCode()
        L1c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.layout.FlowLayoutData r1 = r3.flowLayoutData
            if (r1 != 0) goto L24
            goto L28
        L24:
            int r2 = r1.hashCode()
        L28:
            int r0 = r0 + r2
            return r0
    }

    public final void setCrossAxisAlignment(androidx.compose.foundation.layout.CrossAxisAlignment r1) {
            r0 = this;
            r0.crossAxisAlignment = r1
            return
    }

    public final void setFill(boolean r1) {
            r0 = this;
            r0.fill = r1
            return
    }

    public final void setFlowLayoutData(androidx.compose.foundation.layout.FlowLayoutData r1) {
            r0 = this;
            r0.flowLayoutData = r1
            return
    }

    public final void setWeight(float r1) {
            r0 = this;
            r0.weight = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RowColumnParentData(weight="
            r0.<init>(r1)
            float r1 = r2.weight
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", fill="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.fill
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", crossAxisAlignment="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.CrossAxisAlignment r1 = r2.crossAxisAlignment
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", flowLayoutData="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.FlowLayoutData r1 = r2.flowLayoutData
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
