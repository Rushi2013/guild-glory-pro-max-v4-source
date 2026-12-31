package androidx.compose.runtime.external.kotlinx.collections.immutable.internal;
/* compiled from: MutableCounter.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0086\u0002J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;", "", "count", "", "(I)V", "getCount", "()I", "setCount", "component1", "copy", "equals", "", "other", "hashCode", "plusAssign", "", "that", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DeltaCounter {
    public static final int $stable = 8;
    private int count;

    static {
            return
    }

    public DeltaCounter() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public DeltaCounter(int r1) {
            r0 = this;
            r0.<init>()
            r0.count = r1
            return
    }

    public /* synthetic */ DeltaCounter(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter copy$default(androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0.count
        L6:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r0 = r0.copy(r1)
            return r0
    }

    public final int component1() {
            r1 = this;
            int r0 = r1.count
            return r0
    }

    public final androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter copy(int r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter) r4
            int r1 = r3.count
            int r4 = r4.count
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int getCount() {
            r1 = this;
            int r0 = r1.count
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.count
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final void plusAssign(int r2) {
            r1 = this;
            int r0 = r1.count
            int r0 = r0 + r2
            r1.count = r0
            return
    }

    public final void setCount(int r1) {
            r0 = this;
            r0.count = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeltaCounter(count="
            r0.<init>(r1)
            int r1 = r2.count
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
