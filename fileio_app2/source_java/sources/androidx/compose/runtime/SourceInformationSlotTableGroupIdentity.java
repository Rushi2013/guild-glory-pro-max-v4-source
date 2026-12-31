package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/SourceInformationSlotTableGroupIdentity;", "", "parentIdentity", "index", "", "(Ljava/lang/Object;I)V", "getIndex", "()I", "getParentIdentity", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SourceInformationSlotTableGroupIdentity {
    private final int index;
    private final java.lang.Object parentIdentity;

    public SourceInformationSlotTableGroupIdentity(java.lang.Object r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.parentIdentity = r1
            r0.index = r2
            return
    }

    public static /* synthetic */ androidx.compose.runtime.SourceInformationSlotTableGroupIdentity copy$default(androidx.compose.runtime.SourceInformationSlotTableGroupIdentity r0, java.lang.Object r1, int r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.Object r1 = r0.parentIdentity
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            int r2 = r0.index
        Lc:
            androidx.compose.runtime.SourceInformationSlotTableGroupIdentity r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.Object component1() {
            r1 = this;
            java.lang.Object r0 = r1.parentIdentity
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    public final androidx.compose.runtime.SourceInformationSlotTableGroupIdentity copy(java.lang.Object r2, int r3) {
            r1 = this;
            androidx.compose.runtime.SourceInformationSlotTableGroupIdentity r0 = new androidx.compose.runtime.SourceInformationSlotTableGroupIdentity
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.runtime.SourceInformationSlotTableGroupIdentity
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.runtime.SourceInformationSlotTableGroupIdentity r5 = (androidx.compose.runtime.SourceInformationSlotTableGroupIdentity) r5
            java.lang.Object r1 = r4.parentIdentity
            java.lang.Object r3 = r5.parentIdentity
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.index
            int r5 = r5.index
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    public final java.lang.Object getParentIdentity() {
            r1 = this;
            java.lang.Object r0 = r1.parentIdentity
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.Object r0 = r2.parentIdentity
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.index
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SourceInformationSlotTableGroupIdentity(parentIdentity="
            r0.<init>(r1)
            java.lang.Object r1 = r2.parentIdentity
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", index="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.index
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
