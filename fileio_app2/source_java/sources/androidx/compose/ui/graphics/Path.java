package androidx.compose.ui.graphics;
/* compiled from: Path.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000 ^2\u00020\u0001:\u0002^_J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&J \u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H&J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH'J\u001a\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H&J$\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u001cH&ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000fH'J\u001a\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H'J\u001a\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H&J\u0011\u0010$\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0004J(\u0010%\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\tH&J(\u0010'\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\tH\u0016J\b\u0010(\u001a\u00020\rH&J8\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011H&J\b\u00100\u001a\u00020\u000fH&J\t\u00101\u001a\u000202H\u0096\u0002J\u001a\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\u0011H\u0016J\u0018\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H&J\u0011\u00109\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002J\u0018\u0010:\u001a\u00020\r2\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H&J*\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?H&ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\u0011\u0010B\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0004J\u0011\u0010C\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002J(\u0010D\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0011H'J(\u0010E\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0011H\u0016J8\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u0011H&J\u0018\u0010M\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u0011H&J\u0018\u0010P\u001a\u00020\r2\u0006\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u0011H&J(\u0010Q\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u0011H'J(\u0010R\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u0011H\u0016J\b\u0010S\u001a\u00020\rH&J\b\u0010T\u001a\u00020\rH\u0016J\u001a\u0010U\u001a\u00020\r2\u0006\u0010V\u001a\u00020WH\u0016ø\u0001\u0000¢\u0006\u0004\bX\u0010YJ\u001a\u0010Z\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH&ø\u0001\u0000¢\u0006\u0004\b[\u0010\\J\u0011\u0010]\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0004R\u001e\u0010\u0002\u001a\u00020\u0003X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0012\u0010\u000b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006`À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/Path;", "", "fillType", "Landroidx/compose/ui/graphics/PathFillType;", "getFillType-Rg-k1Os", "()I", "setFillType-oQ8Xj4U", "(I)V", "isConvex", "", "()Z", "isEmpty", "addArc", "", "oval", "Landroidx/compose/ui/geometry/Rect;", "startAngleDegrees", "", "sweepAngleDegrees", "addArcRad", "startAngleRadians", "sweepAngleRadians", "addOval", "direction", "Landroidx/compose/ui/graphics/Path$Direction;", "addPath", "path", "offset", "Landroidx/compose/ui/geometry/Offset;", "addPath-Uv8p0NA", "(Landroidx/compose/ui/graphics/Path;J)V", "addRect", "rect", "addRoundRect", "roundRect", "Landroidx/compose/ui/geometry/RoundRect;", "and", "arcTo", "forceMoveTo", "arcToRad", "close", "cubicTo", "x1", "y1", "x2", "y2", "x3", "y3", "getBounds", "iterator", "Landroidx/compose/ui/graphics/PathIterator;", "conicEvaluation", "Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "tolerance", "lineTo", "x", "y", "minus", "moveTo", "op", "path1", "path2", "operation", "Landroidx/compose/ui/graphics/PathOperation;", "op-N5in7k0", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;I)Z", "or", "plus", "quadraticBezierTo", "quadraticTo", "relativeCubicTo", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", "relativeLineTo", "dx", "dy", "relativeMoveTo", "relativeQuadraticBezierTo", "relativeQuadraticTo", "reset", "rewind", "transform", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "transform-58bKbWc", "([F)V", "translate", "translate-k-4lQ0M", "(J)V", "xor", "Companion", "Direction", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Path {
    public static final androidx.compose.ui.graphics.Path.Companion Companion = null;

    /* compiled from: Path.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/Path$Companion;", "", "()V", "combine", "Landroidx/compose/ui/graphics/Path;", "operation", "Landroidx/compose/ui/graphics/PathOperation;", "path1", "path2", "combine-xh6zSI8", "(ILandroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;)Landroidx/compose/ui/graphics/Path;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.graphics.Path.Companion $$INSTANCE = null;

        static {
                androidx.compose.ui.graphics.Path$Companion r0 = new androidx.compose.ui.graphics.Path$Companion
                r0.<init>()
                androidx.compose.ui.graphics.Path.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: combine-xh6zSI8  reason: not valid java name */
        public final androidx.compose.ui.graphics.Path m4111combinexh6zSI8(int r2, androidx.compose.ui.graphics.Path r3, androidx.compose.ui.graphics.Path r4) {
                r1 = this;
                androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
                boolean r2 = r0.mo3732opN5in7k0(r3, r4, r2)
                if (r2 == 0) goto Lb
                return r0
            Lb:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Path.combine() failed.  This may be due an invalid path; in particular, check for NaN values."
                r2.<init>(r3)
                throw r2
        }
    }

    /* compiled from: Path.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void addOval$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Path.Direction r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.graphics.Path.addOval$default(r0, r1, r2, r3, r4)
                return
        }

        /* renamed from: addPath-Uv8p0NA$default  reason: not valid java name */
        public static /* synthetic */ void m4112addPathUv8p0NA$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1, long r2, int r4, java.lang.Object r5) {
                androidx.compose.ui.graphics.Path.m4110addPathUv8p0NA$default(r0, r1, r2, r4, r5)
                return
        }

        public static /* synthetic */ void addRect$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Path.Direction r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.graphics.Path.addRect$default(r0, r1, r2, r3, r4)
                return
        }

        public static /* synthetic */ void addRoundRect$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.RoundRect r1, androidx.compose.ui.graphics.Path.Direction r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.graphics.Path.addRoundRect$default(r0, r1, r2, r3, r4)
                return
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.Path and(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
                androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.Path.access$and$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static void arcToRad(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4) {
                androidx.compose.ui.graphics.Path.access$arcToRad$jd(r0, r1, r2, r3, r4)
                return
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.PathIterator iterator(androidx.compose.ui.graphics.Path r0) {
                androidx.compose.ui.graphics.PathIterator r0 = androidx.compose.ui.graphics.Path.access$iterator$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.PathIterator iterator(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.PathIterator.ConicEvaluation r1, float r2) {
                androidx.compose.ui.graphics.PathIterator r0 = androidx.compose.ui.graphics.Path.access$iterator$jd(r0, r1, r2)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.graphics.PathIterator iterator$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.PathIterator.ConicEvaluation r1, float r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.graphics.PathIterator r0 = androidx.compose.ui.graphics.Path.iterator$default(r0, r1, r2, r3, r4)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.Path minus(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
                androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.Path.access$minus$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.Path or(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
                androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.Path.access$or$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.Path plus(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
                androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.Path.access$plus$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static void quadraticTo(androidx.compose.ui.graphics.Path r0, float r1, float r2, float r3, float r4) {
                androidx.compose.ui.graphics.Path.access$quadraticTo$jd(r0, r1, r2, r3, r4)
                return
        }

        @java.lang.Deprecated
        public static void relativeQuadraticTo(androidx.compose.ui.graphics.Path r0, float r1, float r2, float r3, float r4) {
                androidx.compose.ui.graphics.Path.access$relativeQuadraticTo$jd(r0, r1, r2, r3, r4)
                return
        }

        @java.lang.Deprecated
        public static void rewind(androidx.compose.ui.graphics.Path r0) {
                androidx.compose.ui.graphics.Path.access$rewind$jd(r0)
                return
        }

        @java.lang.Deprecated
        /* renamed from: transform-58bKbWc  reason: not valid java name */
        public static void m4113transform58bKbWc(androidx.compose.ui.graphics.Path r0, float[] r1) {
                androidx.compose.ui.graphics.Path.m4109access$transform58bKbWc$jd(r0, r1)
                return
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.Path xor(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
                androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.Path.access$xor$jd(r0, r1)
                return r0
        }
    }

    /* compiled from: Path.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/Path$Direction;", "", "(Ljava/lang/String;I)V", "CounterClockwise", "Clockwise", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum Direction extends java.lang.Enum<androidx.compose.ui.graphics.Path.Direction> {
        private static final /* synthetic */ androidx.compose.ui.graphics.Path.Direction[] $VALUES = null;
        public static final androidx.compose.ui.graphics.Path.Direction Clockwise = null;
        public static final androidx.compose.ui.graphics.Path.Direction CounterClockwise = null;

        private static final /* synthetic */ androidx.compose.ui.graphics.Path.Direction[] $values() {
                androidx.compose.ui.graphics.Path$Direction r0 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
                androidx.compose.ui.graphics.Path$Direction r1 = androidx.compose.ui.graphics.Path.Direction.Clockwise
                androidx.compose.ui.graphics.Path$Direction[] r0 = new androidx.compose.ui.graphics.Path.Direction[]{r0, r1}
                return r0
        }

        static {
                androidx.compose.ui.graphics.Path$Direction r0 = new androidx.compose.ui.graphics.Path$Direction
                java.lang.String r1 = "CounterClockwise"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.Path.Direction.CounterClockwise = r0
                androidx.compose.ui.graphics.Path$Direction r0 = new androidx.compose.ui.graphics.Path$Direction
                java.lang.String r1 = "Clockwise"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.Path.Direction.Clockwise = r0
                androidx.compose.ui.graphics.Path$Direction[] r0 = $values()
                androidx.compose.ui.graphics.Path.Direction.$VALUES = r0
                return
        }

        Direction(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.graphics.Path.Direction valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.graphics.Path$Direction> r0 = androidx.compose.ui.graphics.Path.Direction.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.graphics.Path$Direction r1 = (androidx.compose.ui.graphics.Path.Direction) r1
                return r1
        }

        public static androidx.compose.ui.graphics.Path.Direction[] values() {
                androidx.compose.ui.graphics.Path$Direction[] r0 = androidx.compose.ui.graphics.Path.Direction.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.graphics.Path$Direction[] r0 = (androidx.compose.ui.graphics.Path.Direction[]) r0
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.Path$Companion r0 = androidx.compose.ui.graphics.Path.Companion.$$INSTANCE
            androidx.compose.ui.graphics.Path.Companion = r0
            return
    }

    static /* synthetic */ androidx.compose.ui.graphics.Path access$and$jd(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
            androidx.compose.ui.graphics.Path r0 = super.and(r1)
            return r0
    }

    static /* synthetic */ void access$arcToRad$jd(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4) {
            super.arcToRad(r1, r2, r3, r4)
            return
    }

    static /* synthetic */ androidx.compose.ui.graphics.PathIterator access$iterator$jd(androidx.compose.ui.graphics.Path r0) {
            androidx.compose.ui.graphics.PathIterator r0 = super.iterator()
            return r0
    }

    static /* synthetic */ androidx.compose.ui.graphics.PathIterator access$iterator$jd(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.PathIterator.ConicEvaluation r1, float r2) {
            androidx.compose.ui.graphics.PathIterator r0 = super.iterator(r1, r2)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.graphics.Path access$minus$jd(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
            androidx.compose.ui.graphics.Path r0 = super.minus(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.graphics.Path access$or$jd(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
            androidx.compose.ui.graphics.Path r0 = super.or(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.graphics.Path access$plus$jd(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
            androidx.compose.ui.graphics.Path r0 = super.plus(r1)
            return r0
    }

    static /* synthetic */ void access$quadraticTo$jd(androidx.compose.ui.graphics.Path r0, float r1, float r2, float r3, float r4) {
            super.quadraticTo(r1, r2, r3, r4)
            return
    }

    static /* synthetic */ void access$relativeQuadraticTo$jd(androidx.compose.ui.graphics.Path r0, float r1, float r2, float r3, float r4) {
            super.relativeQuadraticTo(r1, r2, r3, r4)
            return
    }

    static /* synthetic */ void access$rewind$jd(androidx.compose.ui.graphics.Path r0) {
            super.rewind()
            return
    }

    /* renamed from: access$transform-58bKbWc$jd  reason: not valid java name */
    static /* synthetic */ void m4109access$transform58bKbWc$jd(androidx.compose.ui.graphics.Path r0, float[] r1) {
            super.mo3734transform58bKbWc(r1)
            return
    }

    static /* synthetic */ androidx.compose.ui.graphics.Path access$xor$jd(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1) {
            androidx.compose.ui.graphics.Path r0 = super.xor(r1)
            return r0
    }

    static /* synthetic */ void addOval$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Path.Direction r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L8
            androidx.compose.ui.graphics.Path$Direction r2 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
        L8:
            r0.addOval(r1, r2)
            return
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: addOval"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: addPath-Uv8p0NA$default  reason: not valid java name */
    static /* synthetic */ void m4110addPathUv8p0NA$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.Path r1, long r2, int r4, java.lang.Object r5) {
            if (r5 != 0) goto L10
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
        Lc:
            r0.mo3730addPathUv8p0NA(r1, r2)
            return
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ void addRect$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Path.Direction r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L8
            androidx.compose.ui.graphics.Path$Direction r2 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
        L8:
            r0.addRect(r1, r2)
            return
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: addRect"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ void addRoundRect$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.geometry.RoundRect r1, androidx.compose.ui.graphics.Path.Direction r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L8
            androidx.compose.ui.graphics.Path$Direction r2 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
        L8:
            r0.addRoundRect(r1, r2)
            return
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: addRoundRect"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.graphics.PathIterator iterator$default(androidx.compose.ui.graphics.Path r0, androidx.compose.ui.graphics.PathIterator.ConicEvaluation r1, float r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Ld
            r3 = r3 & 2
            if (r3 == 0) goto L8
            r2 = 1048576000(0x3e800000, float:0.25)
        L8:
            androidx.compose.ui.graphics.PathIterator r0 = r0.iterator(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: iterator"
            r0.<init>(r1)
            throw r0
    }

    void addArc(androidx.compose.ui.geometry.Rect r1, float r2, float r3);

    void addArcRad(androidx.compose.ui.geometry.Rect r1, float r2, float r3);

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Prefer usage of addOval() with a winding direction", replaceWith = @kotlin.ReplaceWith(expression = "addOval(oval)", imports = {}))
    /* synthetic */ void addOval(androidx.compose.ui.geometry.Rect r1);

    void addOval(androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Path.Direction r2);

    /* renamed from: addPath-Uv8p0NA */
    void mo3730addPathUv8p0NA(androidx.compose.ui.graphics.Path r1, long r2);

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Prefer usage of addRect() with a winding direction", replaceWith = @kotlin.ReplaceWith(expression = "addRect(rect)", imports = {}))
    /* synthetic */ void addRect(androidx.compose.ui.geometry.Rect r1);

    void addRect(androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Path.Direction r2);

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Prefer usage of addRoundRect() with a winding direction", replaceWith = @kotlin.ReplaceWith(expression = "addRoundRect(roundRect)", imports = {}))
    /* synthetic */ void addRoundRect(androidx.compose.ui.geometry.RoundRect r1);

    void addRoundRect(androidx.compose.ui.geometry.RoundRect r1, androidx.compose.ui.graphics.Path.Direction r2);

    default androidx.compose.ui.graphics.Path and(androidx.compose.ui.graphics.Path r3) {
            r2 = this;
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.graphics.PathOperation$Companion r1 = androidx.compose.ui.graphics.PathOperation.Companion
            int r1 = r1.m4133getIntersectb3I0S0c()
            r0.mo3732opN5in7k0(r2, r3, r1)
            return r0
    }

    void arcTo(androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4);

    default void arcToRad(androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4) {
            r0 = this;
            float r2 = androidx.compose.ui.graphics.DegreesKt.degrees(r2)
            float r3 = androidx.compose.ui.graphics.DegreesKt.degrees(r3)
            r0.arcTo(r1, r2, r3, r4)
            return
    }

    void close();

    void cubicTo(float r1, float r2, float r3, float r4, float r5, float r6);

    androidx.compose.ui.geometry.Rect getBounds();

    /* renamed from: getFillType-Rg-k1Os */
    int mo3731getFillTypeRgk1Os();

    boolean isConvex();

    boolean isEmpty();

    default androidx.compose.ui.graphics.PathIterator iterator() {
            r3 = this;
            r0 = 0
            r1 = 6
            r2 = 0
            androidx.compose.ui.graphics.PathIterator r0 = androidx.compose.ui.graphics.AndroidPathIterator_androidKt.PathIterator$default(r3, r2, r0, r1, r2)
            return r0
    }

    default androidx.compose.ui.graphics.PathIterator iterator(androidx.compose.ui.graphics.PathIterator.ConicEvaluation r1, float r2) {
            r0 = this;
            androidx.compose.ui.graphics.PathIterator r1 = androidx.compose.ui.graphics.AndroidPathIterator_androidKt.PathIterator(r0, r1, r2)
            return r1
    }

    void lineTo(float r1, float r2);

    default androidx.compose.ui.graphics.Path minus(androidx.compose.ui.graphics.Path r3) {
            r2 = this;
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.graphics.PathOperation$Companion r1 = androidx.compose.ui.graphics.PathOperation.Companion
            int r1 = r1.m4132getDifferenceb3I0S0c()
            r0.mo3732opN5in7k0(r2, r3, r1)
            return r0
    }

    void moveTo(float r1, float r2);

    /* renamed from: op-N5in7k0 */
    boolean mo3732opN5in7k0(androidx.compose.ui.graphics.Path r1, androidx.compose.ui.graphics.Path r2, int r3);

    default androidx.compose.ui.graphics.Path or(androidx.compose.ui.graphics.Path r1) {
            r0 = this;
            androidx.compose.ui.graphics.Path r1 = r0.plus(r1)
            return r1
    }

    default androidx.compose.ui.graphics.Path plus(androidx.compose.ui.graphics.Path r3) {
            r2 = this;
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.graphics.PathOperation$Companion r1 = androidx.compose.ui.graphics.PathOperation.Companion
            int r1 = r1.m4135getUnionb3I0S0c()
            r0.mo3732opN5in7k0(r2, r3, r1)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Use quadraticTo() for consistency with cubicTo()", replaceWith = @kotlin.ReplaceWith(expression = "quadraticTo(x1, y1, x2, y2)", imports = {}))
    void quadraticBezierTo(float r1, float r2, float r3, float r4);

    default void quadraticTo(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.quadraticBezierTo(r1, r2, r3, r4)
            return
    }

    void relativeCubicTo(float r1, float r2, float r3, float r4, float r5, float r6);

    void relativeLineTo(float r1, float r2);

    void relativeMoveTo(float r1, float r2);

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Use relativeQuadraticTo() for consistency with relativeCubicTo()", replaceWith = @kotlin.ReplaceWith(expression = "relativeQuadraticTo(dx1, dy1, dx2, dy2)", imports = {}))
    void relativeQuadraticBezierTo(float r1, float r2, float r3, float r4);

    default void relativeQuadraticTo(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.relativeQuadraticBezierTo(r1, r2, r3, r4)
            return
    }

    void reset();

    default void rewind() {
            r0 = this;
            r0.reset()
            return
    }

    /* renamed from: setFillType-oQ8Xj4U */
    void mo3733setFillTypeoQ8Xj4U(int r1);

    /* renamed from: transform-58bKbWc */
    default void mo3734transform58bKbWc(float[] r1) {
            r0 = this;
            return
    }

    /* renamed from: translate-k-4lQ0M */
    void mo3735translatek4lQ0M(long r1);

    default androidx.compose.ui.graphics.Path xor(androidx.compose.ui.graphics.Path r3) {
            r2 = this;
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.graphics.PathOperation$Companion r1 = androidx.compose.ui.graphics.PathOperation.Companion
            int r1 = r1.m4136getXorb3I0S0c()
            r0.mo3732opN5in7k0(r2, r3, r1)
            return r0
    }
}
