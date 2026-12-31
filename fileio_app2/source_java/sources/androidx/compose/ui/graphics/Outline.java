package androidx.compose.ui.graphics;
/* compiled from: Outline.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/Outline;", "", "()V", "bounds", "Landroidx/compose/ui/geometry/Rect;", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "Generic", "Rectangle", "Rounded", "Landroidx/compose/ui/graphics/Outline$Generic;", "Landroidx/compose/ui/graphics/Outline$Rectangle;", "Landroidx/compose/ui/graphics/Outline$Rounded;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Outline {

    /* compiled from: Outline.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/Outline$Generic;", "Landroidx/compose/ui/graphics/Outline;", "path", "Landroidx/compose/ui/graphics/Path;", "(Landroidx/compose/ui/graphics/Path;)V", "bounds", "Landroidx/compose/ui/geometry/Rect;", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "getPath", "()Landroidx/compose/ui/graphics/Path;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Generic extends androidx.compose.ui.graphics.Outline {
        private final androidx.compose.ui.graphics.Path path;

        public Generic(androidx.compose.ui.graphics.Path r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.path = r2
                return
        }

        @Override // androidx.compose.ui.graphics.Outline
        public androidx.compose.ui.geometry.Rect getBounds() {
                r1 = this;
                androidx.compose.ui.graphics.Path r0 = r1.path
                androidx.compose.ui.geometry.Rect r0 = r0.getBounds()
                return r0
        }

        public final androidx.compose.ui.graphics.Path getPath() {
                r1 = this;
                androidx.compose.ui.graphics.Path r0 = r1.path
                return r0
        }
    }

    /* compiled from: Outline.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/Outline$Rectangle;", "Landroidx/compose/ui/graphics/Outline;", "rect", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;)V", "bounds", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "getRect", "equals", "", "other", "", "hashCode", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Rectangle extends androidx.compose.ui.graphics.Outline {
        private final androidx.compose.ui.geometry.Rect rect;

        public Rectangle(androidx.compose.ui.geometry.Rect r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.rect = r2
                return
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.graphics.Outline.Rectangle
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.geometry.Rect r1 = r3.rect
                androidx.compose.ui.graphics.Outline$Rectangle r4 = (androidx.compose.ui.graphics.Outline.Rectangle) r4
                androidx.compose.ui.geometry.Rect r4 = r4.rect
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // androidx.compose.ui.graphics.Outline
        public androidx.compose.ui.geometry.Rect getBounds() {
                r1 = this;
                androidx.compose.ui.geometry.Rect r0 = r1.rect
                return r0
        }

        public final androidx.compose.ui.geometry.Rect getRect() {
                r1 = this;
                androidx.compose.ui.geometry.Rect r0 = r1.rect
                return r0
        }

        public int hashCode() {
                r1 = this;
                androidx.compose.ui.geometry.Rect r0 = r1.rect
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* compiled from: Outline.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/graphics/Outline$Rounded;", "Landroidx/compose/ui/graphics/Outline;", "roundRect", "Landroidx/compose/ui/geometry/RoundRect;", "(Landroidx/compose/ui/geometry/RoundRect;)V", "bounds", "Landroidx/compose/ui/geometry/Rect;", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "getRoundRect", "()Landroidx/compose/ui/geometry/RoundRect;", "roundRectPath", "Landroidx/compose/ui/graphics/Path;", "getRoundRectPath$ui_graphics_release", "()Landroidx/compose/ui/graphics/Path;", "equals", "", "other", "", "hashCode", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Rounded extends androidx.compose.ui.graphics.Outline {
        private final androidx.compose.ui.geometry.RoundRect roundRect;
        private final androidx.compose.ui.graphics.Path roundRectPath;

        public Rounded(androidx.compose.ui.geometry.RoundRect r4) {
                r3 = this;
                r0 = 0
                r3.<init>(r0)
                r3.roundRect = r4
                boolean r1 = androidx.compose.ui.geometry.RoundRectKt.isSimple(r4)
                if (r1 != 0) goto L15
                androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
                r2 = 2
                androidx.compose.ui.graphics.Path.addRoundRect$default(r1, r4, r0, r2, r0)
                r0 = r1
            L15:
                r3.roundRectPath = r0
                return
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.graphics.Outline.Rounded
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.geometry.RoundRect r1 = r3.roundRect
                androidx.compose.ui.graphics.Outline$Rounded r4 = (androidx.compose.ui.graphics.Outline.Rounded) r4
                androidx.compose.ui.geometry.RoundRect r4 = r4.roundRect
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // androidx.compose.ui.graphics.Outline
        public androidx.compose.ui.geometry.Rect getBounds() {
                r1 = this;
                androidx.compose.ui.geometry.RoundRect r0 = r1.roundRect
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.RoundRectKt.getBoundingRect(r0)
                return r0
        }

        public final androidx.compose.ui.geometry.RoundRect getRoundRect() {
                r1 = this;
                androidx.compose.ui.geometry.RoundRect r0 = r1.roundRect
                return r0
        }

        public final androidx.compose.ui.graphics.Path getRoundRectPath$ui_graphics_release() {
                r1 = this;
                androidx.compose.ui.graphics.Path r0 = r1.roundRectPath
                return r0
        }

        public int hashCode() {
                r1 = this;
                androidx.compose.ui.geometry.RoundRect r0 = r1.roundRect
                int r0 = r0.hashCode()
                return r0
        }
    }

    private Outline() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Outline(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract androidx.compose.ui.geometry.Rect getBounds();
}
