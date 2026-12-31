package androidx.compose.material3;
/* compiled from: Shapes.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ8\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/Shapes;", "", "extraSmall", "Landroidx/compose/foundation/shape/CornerBasedShape;", "small", "medium", "large", "extraLarge", "(Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;)V", "getExtraLarge", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "getExtraSmall", "getLarge", "getMedium", "getSmall", "copy", "equals", "", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Shapes {
    public static final int $stable = 0;
    private final androidx.compose.foundation.shape.CornerBasedShape extraLarge;
    private final androidx.compose.foundation.shape.CornerBasedShape extraSmall;
    private final androidx.compose.foundation.shape.CornerBasedShape large;
    private final androidx.compose.foundation.shape.CornerBasedShape medium;
    private final androidx.compose.foundation.shape.CornerBasedShape small;

    static {
            return
    }

    public Shapes() {
            r8 = this;
            r6 = 31
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public Shapes(androidx.compose.foundation.shape.CornerBasedShape r1, androidx.compose.foundation.shape.CornerBasedShape r2, androidx.compose.foundation.shape.CornerBasedShape r3, androidx.compose.foundation.shape.CornerBasedShape r4, androidx.compose.foundation.shape.CornerBasedShape r5) {
            r0 = this;
            r0.<init>()
            r0.extraSmall = r1
            r0.small = r2
            r0.medium = r3
            r0.large = r4
            r0.extraLarge = r5
            return
    }

    public /* synthetic */ Shapes(androidx.compose.foundation.shape.CornerBasedShape r4, androidx.compose.foundation.shape.CornerBasedShape r5, androidx.compose.foundation.shape.CornerBasedShape r6, androidx.compose.foundation.shape.CornerBasedShape r7, androidx.compose.foundation.shape.CornerBasedShape r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto La
            androidx.compose.material3.ShapeDefaults r4 = androidx.compose.material3.ShapeDefaults.INSTANCE
            androidx.compose.foundation.shape.CornerBasedShape r4 = r4.getExtraSmall()
        La:
            r10 = r9 & 2
            if (r10 == 0) goto L14
            androidx.compose.material3.ShapeDefaults r5 = androidx.compose.material3.ShapeDefaults.INSTANCE
            androidx.compose.foundation.shape.CornerBasedShape r5 = r5.getSmall()
        L14:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L1f
            androidx.compose.material3.ShapeDefaults r5 = androidx.compose.material3.ShapeDefaults.INSTANCE
            androidx.compose.foundation.shape.CornerBasedShape r6 = r5.getMedium()
        L1f:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L2a
            androidx.compose.material3.ShapeDefaults r5 = androidx.compose.material3.ShapeDefaults.INSTANCE
            androidx.compose.foundation.shape.CornerBasedShape r7 = r5.getLarge()
        L2a:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L35
            androidx.compose.material3.ShapeDefaults r5 = androidx.compose.material3.ShapeDefaults.INSTANCE
            androidx.compose.foundation.shape.CornerBasedShape r8 = r5.getExtraLarge()
        L35:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            return
    }

    public static /* synthetic */ androidx.compose.material3.Shapes copy$default(androidx.compose.material3.Shapes r3, androidx.compose.foundation.shape.CornerBasedShape r4, androidx.compose.foundation.shape.CornerBasedShape r5, androidx.compose.foundation.shape.CornerBasedShape r6, androidx.compose.foundation.shape.CornerBasedShape r7, androidx.compose.foundation.shape.CornerBasedShape r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            androidx.compose.foundation.shape.CornerBasedShape r4 = r3.extraSmall
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            androidx.compose.foundation.shape.CornerBasedShape r5 = r3.small
        Lc:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            androidx.compose.foundation.shape.CornerBasedShape r6 = r3.medium
        L13:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            androidx.compose.foundation.shape.CornerBasedShape r7 = r3.large
        L1a:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L21
            androidx.compose.foundation.shape.CornerBasedShape r8 = r3.extraLarge
        L21:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.material3.Shapes r3 = r5.copy(r6, r7, r8, r9, r10)
            return r3
    }

    public final androidx.compose.material3.Shapes copy(androidx.compose.foundation.shape.CornerBasedShape r8, androidx.compose.foundation.shape.CornerBasedShape r9, androidx.compose.foundation.shape.CornerBasedShape r10, androidx.compose.foundation.shape.CornerBasedShape r11, androidx.compose.foundation.shape.CornerBasedShape r12) {
            r7 = this;
            androidx.compose.material3.Shapes r6 = new androidx.compose.material3.Shapes
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.Shapes
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r4.extraSmall
            androidx.compose.material3.Shapes r5 = (androidx.compose.material3.Shapes) r5
            androidx.compose.foundation.shape.CornerBasedShape r3 = r5.extraSmall
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r4.small
            androidx.compose.foundation.shape.CornerBasedShape r3 = r5.small
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r4.medium
            androidx.compose.foundation.shape.CornerBasedShape r3 = r5.medium
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r4.large
            androidx.compose.foundation.shape.CornerBasedShape r3 = r5.large
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r4.extraLarge
            androidx.compose.foundation.shape.CornerBasedShape r5 = r5.extraLarge
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getExtraLarge() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = r1.extraLarge
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getExtraSmall() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = r1.extraSmall
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getLarge() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = r1.large
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getMedium() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = r1.medium
            return r0
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getSmall() {
            r1 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = r1.small
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.shape.CornerBasedShape r0 = r2.extraSmall
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.small
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.medium
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.large
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.extraLarge
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shapes(extraSmall="
            r0.<init>(r1)
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.extraSmall
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", small="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.small
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", medium="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.medium
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", large="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.large
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", extraLarge="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.shape.CornerBasedShape r1 = r2.extraLarge
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
