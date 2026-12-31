package androidx.graphics.path;
/* compiled from: PathSegment.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Landroidx/graphics/path/PathSegment;", "", "type", "Landroidx/graphics/path/PathSegment$Type;", "points", "", "Landroid/graphics/PointF;", "weight", "", "(Landroidx/graphics/path/PathSegment$Type;[Landroid/graphics/PointF;F)V", "getPoints", "()[Landroid/graphics/PointF;", "[Landroid/graphics/PointF;", "getType", "()Landroidx/graphics/path/PathSegment$Type;", "getWeight", "()F", "equals", "", "other", "hashCode", "", "toString", "", "Type", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class PathSegment {
    private final android.graphics.PointF[] points;
    private final androidx.graphics.path.PathSegment.Type type;
    private final float weight;

    /* compiled from: PathSegment.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/graphics/path/PathSegment$Type;", "", "(Ljava/lang/String;I)V", "Move", "Line", "Quadratic", "Conic", "Cubic", "Close", "Done", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public enum Type extends java.lang.Enum<androidx.graphics.path.PathSegment.Type> {
        private static final /* synthetic */ androidx.graphics.path.PathSegment.Type[] $VALUES = null;
        public static final androidx.graphics.path.PathSegment.Type Close = null;
        public static final androidx.graphics.path.PathSegment.Type Conic = null;
        public static final androidx.graphics.path.PathSegment.Type Cubic = null;
        public static final androidx.graphics.path.PathSegment.Type Done = null;
        public static final androidx.graphics.path.PathSegment.Type Line = null;
        public static final androidx.graphics.path.PathSegment.Type Move = null;
        public static final androidx.graphics.path.PathSegment.Type Quadratic = null;

        private static final /* synthetic */ androidx.graphics.path.PathSegment.Type[] $values() {
                androidx.graphics.path.PathSegment$Type r0 = androidx.graphics.path.PathSegment.Type.Move
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Line
                androidx.graphics.path.PathSegment$Type r2 = androidx.graphics.path.PathSegment.Type.Quadratic
                androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Conic
                androidx.graphics.path.PathSegment$Type r4 = androidx.graphics.path.PathSegment.Type.Cubic
                androidx.graphics.path.PathSegment$Type r5 = androidx.graphics.path.PathSegment.Type.Close
                androidx.graphics.path.PathSegment$Type r6 = androidx.graphics.path.PathSegment.Type.Done
                androidx.graphics.path.PathSegment$Type[] r0 = new androidx.graphics.path.PathSegment.Type[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
        }

        static {
                androidx.graphics.path.PathSegment$Type r0 = new androidx.graphics.path.PathSegment$Type
                java.lang.String r1 = "Move"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.graphics.path.PathSegment.Type.Move = r0
                androidx.graphics.path.PathSegment$Type r0 = new androidx.graphics.path.PathSegment$Type
                java.lang.String r1 = "Line"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.graphics.path.PathSegment.Type.Line = r0
                androidx.graphics.path.PathSegment$Type r0 = new androidx.graphics.path.PathSegment$Type
                java.lang.String r1 = "Quadratic"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.graphics.path.PathSegment.Type.Quadratic = r0
                androidx.graphics.path.PathSegment$Type r0 = new androidx.graphics.path.PathSegment$Type
                java.lang.String r1 = "Conic"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.graphics.path.PathSegment.Type.Conic = r0
                androidx.graphics.path.PathSegment$Type r0 = new androidx.graphics.path.PathSegment$Type
                java.lang.String r1 = "Cubic"
                r2 = 4
                r0.<init>(r1, r2)
                androidx.graphics.path.PathSegment.Type.Cubic = r0
                androidx.graphics.path.PathSegment$Type r0 = new androidx.graphics.path.PathSegment$Type
                java.lang.String r1 = "Close"
                r2 = 5
                r0.<init>(r1, r2)
                androidx.graphics.path.PathSegment.Type.Close = r0
                androidx.graphics.path.PathSegment$Type r0 = new androidx.graphics.path.PathSegment$Type
                java.lang.String r1 = "Done"
                r2 = 6
                r0.<init>(r1, r2)
                androidx.graphics.path.PathSegment.Type.Done = r0
                androidx.graphics.path.PathSegment$Type[] r0 = $values()
                androidx.graphics.path.PathSegment.Type.$VALUES = r0
                return
        }

        Type(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.graphics.path.PathSegment.Type valueOf(java.lang.String r1) {
                java.lang.Class<androidx.graphics.path.PathSegment$Type> r0 = androidx.graphics.path.PathSegment.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.graphics.path.PathSegment$Type r1 = (androidx.graphics.path.PathSegment.Type) r1
                return r1
        }

        public static androidx.graphics.path.PathSegment.Type[] values() {
                androidx.graphics.path.PathSegment$Type[] r0 = androidx.graphics.path.PathSegment.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.graphics.path.PathSegment$Type[] r0 = (androidx.graphics.path.PathSegment.Type[]) r0
                return r0
        }
    }

    public PathSegment(androidx.graphics.path.PathSegment.Type r2, android.graphics.PointF[] r3, float r4) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>()
            r1.type = r2
            r1.points = r3
            r1.weight = r4
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            java.lang.Class r1 = r4.getClass()
            if (r5 == 0) goto Lf
            java.lang.Class r2 = r5.getClass()
            goto L10
        Lf:
            r2 = 0
        L10:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 0
            if (r1 != 0) goto L18
            return r2
        L18:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.graphics.path.PathSegment"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r1)
            androidx.graphics.path.PathSegment r5 = (androidx.graphics.path.PathSegment) r5
            androidx.graphics.path.PathSegment$Type r1 = r4.type
            androidx.graphics.path.PathSegment$Type r3 = r5.type
            if (r1 == r3) goto L26
            return r2
        L26:
            android.graphics.PointF[] r1 = r4.points
            android.graphics.PointF[] r3 = r5.points
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 != 0) goto L31
            return r2
        L31:
            float r1 = r4.weight
            float r5 = r5.weight
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L3a
            return r0
        L3a:
            return r2
    }

    public final android.graphics.PointF[] getPoints() {
            r1 = this;
            android.graphics.PointF[] r0 = r1.points
            return r0
    }

    public final androidx.graphics.path.PathSegment.Type getType() {
            r1 = this;
            androidx.graphics.path.PathSegment$Type r0 = r1.type
            return r0
    }

    public final float getWeight() {
            r1 = this;
            float r0 = r1.weight
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.graphics.path.PathSegment$Type r0 = r2.type
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            android.graphics.PointF[] r1 = r2.points
            int r1 = java.util.Arrays.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.weight
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PathSegment(type="
            r0.<init>(r1)
            androidx.graphics.path.PathSegment$Type r1 = r3.type
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", points="
            java.lang.StringBuilder r0 = r0.append(r1)
            android.graphics.PointF[] r1 = r3.points
            java.lang.String r1 = java.util.Arrays.toString(r1)
            java.lang.String r2 = "toString(this)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", weight="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r3.weight
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
