package androidx.compose.ui.layout;
/* compiled from: ContentScale.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/layout/FixedScale;", "Landroidx/compose/ui/layout/ContentScale;", "value", "", "(F)V", "getValue", "()F", "component1", "computeScaleFactor", "Landroidx/compose/ui/layout/ScaleFactor;", "srcSize", "Landroidx/compose/ui/geometry/Size;", "dstSize", "computeScaleFactor-H7hwNQA", "(JJ)J", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FixedScale implements androidx.compose.ui.layout.ContentScale {
    public static final int $stable = 0;
    private final float value;

    static {
            return
    }

    public FixedScale(float r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static /* synthetic */ androidx.compose.ui.layout.FixedScale copy$default(androidx.compose.ui.layout.FixedScale r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            float r1 = r0.value
        L6:
            androidx.compose.ui.layout.FixedScale r0 = r0.copy(r1)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.value
            return r0
    }

    @Override // androidx.compose.ui.layout.ContentScale
    /* renamed from: computeScaleFactor-H7hwNQA */
    public long mo5166computeScaleFactorH7hwNQA(long r1, long r3) {
            r0 = this;
            float r1 = r0.value
            long r1 = androidx.compose.ui.layout.ScaleFactorKt.ScaleFactor(r1, r1)
            return r1
    }

    public final androidx.compose.ui.layout.FixedScale copy(float r2) {
            r1 = this;
            androidx.compose.ui.layout.FixedScale r0 = new androidx.compose.ui.layout.FixedScale
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.layout.FixedScale
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.layout.FixedScale r4 = (androidx.compose.ui.layout.FixedScale) r4
            float r1 = r3.value
            float r4 = r4.value
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final float getValue() {
            r1 = this;
            float r0 = r1.value
            return r0
    }

    public int hashCode() {
            r1 = this;
            float r0 = r1.value
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FixedScale(value="
            r0.<init>(r1)
            float r1 = r2.value
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
