package androidx.compose.ui.graphics;
/* compiled from: PathSegment.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/graphics/PathSegment;", "", "type", "Landroidx/compose/ui/graphics/PathSegment$Type;", "points", "", "weight", "", "(Landroidx/compose/ui/graphics/PathSegment$Type;[FF)V", "getPoints", "()[F", "getType", "()Landroidx/compose/ui/graphics/PathSegment$Type;", "getWeight", "()F", "equals", "", "other", "hashCode", "", "toString", "", "Type", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathSegment {
    private final float[] points;
    private final androidx.compose.ui.graphics.PathSegment.Type type;
    private final float weight;

    /* compiled from: PathSegment.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/PathSegment$Type;", "", "(Ljava/lang/String;I)V", "Move", "Line", "Quadratic", "Conic", "Cubic", "Close", "Done", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum Type extends java.lang.Enum<androidx.compose.ui.graphics.PathSegment.Type> {
        private static final /* synthetic */ androidx.compose.ui.graphics.PathSegment.Type[] $VALUES = null;
        public static final androidx.compose.ui.graphics.PathSegment.Type Close = null;
        public static final androidx.compose.ui.graphics.PathSegment.Type Conic = null;
        public static final androidx.compose.ui.graphics.PathSegment.Type Cubic = null;
        public static final androidx.compose.ui.graphics.PathSegment.Type Done = null;
        public static final androidx.compose.ui.graphics.PathSegment.Type Line = null;
        public static final androidx.compose.ui.graphics.PathSegment.Type Move = null;
        public static final androidx.compose.ui.graphics.PathSegment.Type Quadratic = null;

        private static final /* synthetic */ androidx.compose.ui.graphics.PathSegment.Type[] $values() {
                androidx.compose.ui.graphics.PathSegment$Type r0 = androidx.compose.ui.graphics.PathSegment.Type.Move
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Line
                androidx.compose.ui.graphics.PathSegment$Type r2 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic
                androidx.compose.ui.graphics.PathSegment$Type r3 = androidx.compose.ui.graphics.PathSegment.Type.Conic
                androidx.compose.ui.graphics.PathSegment$Type r4 = androidx.compose.ui.graphics.PathSegment.Type.Cubic
                androidx.compose.ui.graphics.PathSegment$Type r5 = androidx.compose.ui.graphics.PathSegment.Type.Close
                androidx.compose.ui.graphics.PathSegment$Type r6 = androidx.compose.ui.graphics.PathSegment.Type.Done
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = new androidx.compose.ui.graphics.PathSegment.Type[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
        }

        static {
                androidx.compose.ui.graphics.PathSegment$Type r0 = new androidx.compose.ui.graphics.PathSegment$Type
                java.lang.String r1 = "Move"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathSegment.Type.Move = r0
                androidx.compose.ui.graphics.PathSegment$Type r0 = new androidx.compose.ui.graphics.PathSegment$Type
                java.lang.String r1 = "Line"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathSegment.Type.Line = r0
                androidx.compose.ui.graphics.PathSegment$Type r0 = new androidx.compose.ui.graphics.PathSegment$Type
                java.lang.String r1 = "Quadratic"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathSegment.Type.Quadratic = r0
                androidx.compose.ui.graphics.PathSegment$Type r0 = new androidx.compose.ui.graphics.PathSegment$Type
                java.lang.String r1 = "Conic"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathSegment.Type.Conic = r0
                androidx.compose.ui.graphics.PathSegment$Type r0 = new androidx.compose.ui.graphics.PathSegment$Type
                java.lang.String r1 = "Cubic"
                r2 = 4
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathSegment.Type.Cubic = r0
                androidx.compose.ui.graphics.PathSegment$Type r0 = new androidx.compose.ui.graphics.PathSegment$Type
                java.lang.String r1 = "Close"
                r2 = 5
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathSegment.Type.Close = r0
                androidx.compose.ui.graphics.PathSegment$Type r0 = new androidx.compose.ui.graphics.PathSegment$Type
                java.lang.String r1 = "Done"
                r2 = 6
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathSegment.Type.Done = r0
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = $values()
                androidx.compose.ui.graphics.PathSegment.Type.$VALUES = r0
                return
        }

        Type(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.graphics.PathSegment.Type valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.graphics.PathSegment$Type> r0 = androidx.compose.ui.graphics.PathSegment.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.graphics.PathSegment$Type r1 = (androidx.compose.ui.graphics.PathSegment.Type) r1
                return r1
        }

        public static androidx.compose.ui.graphics.PathSegment.Type[] values() {
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = androidx.compose.ui.graphics.PathSegment.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = (androidx.compose.ui.graphics.PathSegment.Type[]) r0
                return r0
        }
    }

    public PathSegment(androidx.compose.ui.graphics.PathSegment.Type r1, float[] r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.type = r1
            r0.points = r2
            r0.weight = r3
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L2f
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L12
            goto L2f
        L12:
            androidx.compose.ui.graphics.PathSegment r5 = (androidx.compose.ui.graphics.PathSegment) r5
            androidx.compose.ui.graphics.PathSegment$Type r2 = r4.type
            androidx.compose.ui.graphics.PathSegment$Type r3 = r5.type
            if (r2 == r3) goto L1b
            return r1
        L1b:
            float[] r2 = r4.points
            float[] r3 = r5.points
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 != 0) goto L26
            return r1
        L26:
            float r2 = r4.weight
            float r5 = r5.weight
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 != 0) goto L2f
            return r0
        L2f:
            return r1
    }

    public final float[] getPoints() {
            r1 = this;
            float[] r0 = r1.points
            return r0
    }

    public final androidx.compose.ui.graphics.PathSegment.Type getType() {
            r1 = this;
            androidx.compose.ui.graphics.PathSegment$Type r0 = r1.type
            return r0
    }

    public final float getWeight() {
            r1 = this;
            float r0 = r1.weight
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.graphics.PathSegment$Type r0 = r2.type
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float[] r1 = r2.points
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
            androidx.compose.ui.graphics.PathSegment$Type r1 = r3.type
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", points="
            java.lang.StringBuilder r0 = r0.append(r1)
            float[] r1 = r3.points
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
