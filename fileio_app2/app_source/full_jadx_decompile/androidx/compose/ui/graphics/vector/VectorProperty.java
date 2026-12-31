package androidx.compose.ui.graphics.vector;
/* compiled from: VectorPainter.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0010\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0010\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty;", "T", "", "()V", "Fill", "FillAlpha", "PathData", "PivotX", "PivotY", "Rotation", "ScaleX", "ScaleY", "Stroke", "StrokeAlpha", "StrokeLineWidth", "TranslateX", "TranslateY", "TrimPathEnd", "TrimPathOffset", "TrimPathStart", "Landroidx/compose/ui/graphics/vector/VectorProperty$Fill;", "Landroidx/compose/ui/graphics/vector/VectorProperty$FillAlpha;", "Landroidx/compose/ui/graphics/vector/VectorProperty$PathData;", "Landroidx/compose/ui/graphics/vector/VectorProperty$PivotX;", "Landroidx/compose/ui/graphics/vector/VectorProperty$PivotY;", "Landroidx/compose/ui/graphics/vector/VectorProperty$Rotation;", "Landroidx/compose/ui/graphics/vector/VectorProperty$ScaleX;", "Landroidx/compose/ui/graphics/vector/VectorProperty$ScaleY;", "Landroidx/compose/ui/graphics/vector/VectorProperty$Stroke;", "Landroidx/compose/ui/graphics/vector/VectorProperty$StrokeAlpha;", "Landroidx/compose/ui/graphics/vector/VectorProperty$StrokeLineWidth;", "Landroidx/compose/ui/graphics/vector/VectorProperty$TranslateX;", "Landroidx/compose/ui/graphics/vector/VectorProperty$TranslateY;", "Landroidx/compose/ui/graphics/vector/VectorProperty$TrimPathEnd;", "Landroidx/compose/ui/graphics/vector/VectorProperty$TrimPathOffset;", "Landroidx/compose/ui/graphics/vector/VectorProperty$TrimPathStart;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class VectorProperty<T> {
    public static final int $stable = 0;

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$Fill;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "Landroidx/compose/ui/graphics/Brush;", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Fill extends androidx.compose.ui.graphics.vector.VectorProperty<androidx.compose.ui.graphics.Brush> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.Fill INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$Fill r0 = new androidx.compose.ui.graphics.vector.VectorProperty$Fill
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.Fill.INSTANCE = r0
                return
        }

        private Fill() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$FillAlpha;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class FillAlpha extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.FillAlpha INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$FillAlpha r0 = new androidx.compose.ui.graphics.vector.VectorProperty$FillAlpha
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.FillAlpha.INSTANCE = r0
                return
        }

        private FillAlpha() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$PathData;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PathData extends androidx.compose.ui.graphics.vector.VectorProperty<java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode>> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.PathData INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$PathData r0 = new androidx.compose.ui.graphics.vector.VectorProperty$PathData
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.PathData.INSTANCE = r0
                return
        }

        private PathData() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$PivotX;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PivotX extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.PivotX INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$PivotX r0 = new androidx.compose.ui.graphics.vector.VectorProperty$PivotX
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.PivotX.INSTANCE = r0
                return
        }

        private PivotX() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$PivotY;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PivotY extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.PivotY INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$PivotY r0 = new androidx.compose.ui.graphics.vector.VectorProperty$PivotY
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.PivotY.INSTANCE = r0
                return
        }

        private PivotY() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$Rotation;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Rotation extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.Rotation INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$Rotation r0 = new androidx.compose.ui.graphics.vector.VectorProperty$Rotation
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.Rotation.INSTANCE = r0
                return
        }

        private Rotation() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$ScaleX;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ScaleX extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.ScaleX INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$ScaleX r0 = new androidx.compose.ui.graphics.vector.VectorProperty$ScaleX
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.ScaleX.INSTANCE = r0
                return
        }

        private ScaleX() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$ScaleY;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ScaleY extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.ScaleY INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$ScaleY r0 = new androidx.compose.ui.graphics.vector.VectorProperty$ScaleY
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.ScaleY.INSTANCE = r0
                return
        }

        private ScaleY() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$Stroke;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "Landroidx/compose/ui/graphics/Brush;", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Stroke extends androidx.compose.ui.graphics.vector.VectorProperty<androidx.compose.ui.graphics.Brush> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.Stroke INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$Stroke r0 = new androidx.compose.ui.graphics.vector.VectorProperty$Stroke
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.Stroke.INSTANCE = r0
                return
        }

        private Stroke() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$StrokeAlpha;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class StrokeAlpha extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.StrokeAlpha INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$StrokeAlpha r0 = new androidx.compose.ui.graphics.vector.VectorProperty$StrokeAlpha
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.StrokeAlpha.INSTANCE = r0
                return
        }

        private StrokeAlpha() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$StrokeLineWidth;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class StrokeLineWidth extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.StrokeLineWidth INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$StrokeLineWidth r0 = new androidx.compose.ui.graphics.vector.VectorProperty$StrokeLineWidth
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.StrokeLineWidth.INSTANCE = r0
                return
        }

        private StrokeLineWidth() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$TranslateX;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TranslateX extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.TranslateX INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$TranslateX r0 = new androidx.compose.ui.graphics.vector.VectorProperty$TranslateX
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.TranslateX.INSTANCE = r0
                return
        }

        private TranslateX() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$TranslateY;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TranslateY extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.TranslateY INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$TranslateY r0 = new androidx.compose.ui.graphics.vector.VectorProperty$TranslateY
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.TranslateY.INSTANCE = r0
                return
        }

        private TranslateY() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$TrimPathEnd;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TrimPathEnd extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.TrimPathEnd INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$TrimPathEnd r0 = new androidx.compose.ui.graphics.vector.VectorProperty$TrimPathEnd
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.TrimPathEnd.INSTANCE = r0
                return
        }

        private TrimPathEnd() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$TrimPathOffset;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TrimPathOffset extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.TrimPathOffset INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$TrimPathOffset r0 = new androidx.compose.ui.graphics.vector.VectorProperty$TrimPathOffset
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.TrimPathOffset.INSTANCE = r0
                return
        }

        private TrimPathOffset() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    /* compiled from: VectorPainter.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorProperty$TrimPathStart;", "Landroidx/compose/ui/graphics/vector/VectorProperty;", "", "()V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class TrimPathStart extends androidx.compose.ui.graphics.vector.VectorProperty<java.lang.Float> {
        public static final int $stable = 0;
        public static final androidx.compose.ui.graphics.vector.VectorProperty.TrimPathStart INSTANCE = null;

        static {
                androidx.compose.ui.graphics.vector.VectorProperty$TrimPathStart r0 = new androidx.compose.ui.graphics.vector.VectorProperty$TrimPathStart
                r0.<init>()
                androidx.compose.ui.graphics.vector.VectorProperty.TrimPathStart.INSTANCE = r0
                return
        }

        private TrimPathStart() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }
    }

    static {
            return
    }

    private VectorProperty() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ VectorProperty(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }
}
