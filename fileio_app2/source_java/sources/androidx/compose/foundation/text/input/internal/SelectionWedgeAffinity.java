package androidx.compose.foundation.text.input.internal;
/* compiled from: TransformedTextFieldState.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/input/internal/SelectionWedgeAffinity;", "", "affinity", "Landroidx/compose/foundation/text/input/internal/WedgeAffinity;", "(Landroidx/compose/foundation/text/input/internal/WedgeAffinity;)V", "startAffinity", "endAffinity", "(Landroidx/compose/foundation/text/input/internal/WedgeAffinity;Landroidx/compose/foundation/text/input/internal/WedgeAffinity;)V", "getEndAffinity", "()Landroidx/compose/foundation/text/input/internal/WedgeAffinity;", "getStartAffinity", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionWedgeAffinity {
    public static final int $stable = 0;
    private final androidx.compose.foundation.text.input.internal.WedgeAffinity endAffinity;
    private final androidx.compose.foundation.text.input.internal.WedgeAffinity startAffinity;

    static {
            return
    }

    public SelectionWedgeAffinity(androidx.compose.foundation.text.input.internal.WedgeAffinity r1) {
            r0 = this;
            r0.<init>(r1, r1)
            return
    }

    public SelectionWedgeAffinity(androidx.compose.foundation.text.input.internal.WedgeAffinity r1, androidx.compose.foundation.text.input.internal.WedgeAffinity r2) {
            r0 = this;
            r0.<init>()
            r0.startAffinity = r1
            r0.endAffinity = r2
            return
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity copy$default(androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r0, androidx.compose.foundation.text.input.internal.WedgeAffinity r1, androidx.compose.foundation.text.input.internal.WedgeAffinity r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = r0.startAffinity
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.foundation.text.input.internal.WedgeAffinity r2 = r0.endAffinity
        Lc:
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.WedgeAffinity component1() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = r1.startAffinity
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.WedgeAffinity component2() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = r1.endAffinity
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity copy(androidx.compose.foundation.text.input.internal.WedgeAffinity r2, androidx.compose.foundation.text.input.internal.WedgeAffinity r3) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r0 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r5 = (androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity) r5
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = r4.startAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r3 = r5.startAffinity
            if (r1 == r3) goto L13
            return r2
        L13:
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = r4.endAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r5 = r5.endAffinity
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.WedgeAffinity getEndAffinity() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = r1.endAffinity
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.WedgeAffinity getStartAffinity() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = r1.startAffinity
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.WedgeAffinity r0 = r2.startAffinity
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = r2.endAffinity
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionWedgeAffinity(startAffinity="
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = r2.startAffinity
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endAffinity="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.input.internal.WedgeAffinity r1 = r2.endAffinity
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
