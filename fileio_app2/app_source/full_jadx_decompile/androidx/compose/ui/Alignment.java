package androidx.compose.ui;
/* compiled from: Alignment.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bç\u0080\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0003\u000b\f\rJ*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment;", "", "align", "Landroidx/compose/ui/unit/IntOffset;", "size", "Landroidx/compose/ui/unit/IntSize;", "space", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "align-KFBX0sM", "(JJLandroidx/compose/ui/unit/LayoutDirection;)J", "Companion", "Horizontal", "Vertical", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Alignment {
    public static final androidx.compose.ui.Alignment.Companion Companion = null;

    /* compiled from: Alignment.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\fR\u001c\u0010\u0019\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010\fR\u001c\u0010!\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0002\u001a\u0004\b#\u0010\u0007R\u001c\u0010$\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u0002\u001a\u0004\b&\u0010\u001dR\u001c\u0010'\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010\u001dR\u001c\u0010*\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u0002\u001a\u0004\b,\u0010\u0007R\u001c\u0010-\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u0002\u001a\u0004\b/\u0010\fR\u001c\u00100\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\u0002\u001a\u0004\b2\u0010\fR\u001c\u00103\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\u0002\u001a\u0004\b5\u0010\f¨\u00066"}, d2 = {"Landroidx/compose/ui/Alignment$Companion;", "", "()V", "Bottom", "Landroidx/compose/ui/Alignment$Vertical;", "getBottom$annotations", "getBottom", "()Landroidx/compose/ui/Alignment$Vertical;", "BottomCenter", "Landroidx/compose/ui/Alignment;", "getBottomCenter$annotations", "getBottomCenter", "()Landroidx/compose/ui/Alignment;", "BottomEnd", "getBottomEnd$annotations", "getBottomEnd", "BottomStart", "getBottomStart$annotations", "getBottomStart", "Center", "getCenter$annotations", "getCenter", "CenterEnd", "getCenterEnd$annotations", "getCenterEnd", "CenterHorizontally", "Landroidx/compose/ui/Alignment$Horizontal;", "getCenterHorizontally$annotations", "getCenterHorizontally", "()Landroidx/compose/ui/Alignment$Horizontal;", "CenterStart", "getCenterStart$annotations", "getCenterStart", "CenterVertically", "getCenterVertically$annotations", "getCenterVertically", "End", "getEnd$annotations", "getEnd", "Start", "getStart$annotations", "getStart", "Top", "getTop$annotations", "getTop", "TopCenter", "getTopCenter$annotations", "getTopCenter", "TopEnd", "getTopEnd$annotations", "getTopEnd", "TopStart", "getTopStart$annotations", "getTopStart", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.Alignment.Companion $$INSTANCE = null;
        private static final androidx.compose.ui.Alignment.Vertical Bottom = null;
        private static final androidx.compose.ui.Alignment BottomCenter = null;
        private static final androidx.compose.ui.Alignment BottomEnd = null;
        private static final androidx.compose.ui.Alignment BottomStart = null;
        private static final androidx.compose.ui.Alignment Center = null;
        private static final androidx.compose.ui.Alignment CenterEnd = null;
        private static final androidx.compose.ui.Alignment.Horizontal CenterHorizontally = null;
        private static final androidx.compose.ui.Alignment CenterStart = null;
        private static final androidx.compose.ui.Alignment.Vertical CenterVertically = null;
        private static final androidx.compose.ui.Alignment.Horizontal End = null;
        private static final androidx.compose.ui.Alignment.Horizontal Start = null;
        private static final androidx.compose.ui.Alignment.Vertical Top = null;
        private static final androidx.compose.ui.Alignment TopCenter = null;
        private static final androidx.compose.ui.Alignment TopEnd = null;
        private static final androidx.compose.ui.Alignment TopStart = null;

        static {
                androidx.compose.ui.Alignment$Companion r0 = new androidx.compose.ui.Alignment$Companion
                r0.<init>()
                androidx.compose.ui.Alignment.Companion.$$INSTANCE = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                r0.<init>(r1, r1)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.TopStart = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r2 = 0
                r0.<init>(r2, r1)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.TopCenter = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r3 = 1065353216(0x3f800000, float:1.0)
                r0.<init>(r3, r1)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.TopEnd = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r0.<init>(r1, r2)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.CenterStart = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r0.<init>(r2, r2)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.Center = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r0.<init>(r3, r2)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.CenterEnd = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r0.<init>(r1, r3)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.BottomStart = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r0.<init>(r2, r3)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.BottomCenter = r0
                androidx.compose.ui.BiasAlignment r0 = new androidx.compose.ui.BiasAlignment
                r0.<init>(r3, r3)
                androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
                androidx.compose.ui.Alignment.Companion.BottomEnd = r0
                androidx.compose.ui.BiasAlignment$Vertical r0 = new androidx.compose.ui.BiasAlignment$Vertical
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Vertical r0 = (androidx.compose.ui.Alignment.Vertical) r0
                androidx.compose.ui.Alignment.Companion.Top = r0
                androidx.compose.ui.BiasAlignment$Vertical r0 = new androidx.compose.ui.BiasAlignment$Vertical
                r0.<init>(r2)
                androidx.compose.ui.Alignment$Vertical r0 = (androidx.compose.ui.Alignment.Vertical) r0
                androidx.compose.ui.Alignment.Companion.CenterVertically = r0
                androidx.compose.ui.BiasAlignment$Vertical r0 = new androidx.compose.ui.BiasAlignment$Vertical
                r0.<init>(r3)
                androidx.compose.ui.Alignment$Vertical r0 = (androidx.compose.ui.Alignment.Vertical) r0
                androidx.compose.ui.Alignment.Companion.Bottom = r0
                androidx.compose.ui.BiasAlignment$Horizontal r0 = new androidx.compose.ui.BiasAlignment$Horizontal
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Horizontal r0 = (androidx.compose.ui.Alignment.Horizontal) r0
                androidx.compose.ui.Alignment.Companion.Start = r0
                androidx.compose.ui.BiasAlignment$Horizontal r0 = new androidx.compose.ui.BiasAlignment$Horizontal
                r0.<init>(r2)
                androidx.compose.ui.Alignment$Horizontal r0 = (androidx.compose.ui.Alignment.Horizontal) r0
                androidx.compose.ui.Alignment.Companion.CenterHorizontally = r0
                androidx.compose.ui.BiasAlignment$Horizontal r0 = new androidx.compose.ui.BiasAlignment$Horizontal
                r0.<init>(r3)
                androidx.compose.ui.Alignment$Horizontal r0 = (androidx.compose.ui.Alignment.Horizontal) r0
                androidx.compose.ui.Alignment.Companion.End = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getBottom$annotations() {
                return
        }

        public static /* synthetic */ void getBottomCenter$annotations() {
                return
        }

        public static /* synthetic */ void getBottomEnd$annotations() {
                return
        }

        public static /* synthetic */ void getBottomStart$annotations() {
                return
        }

        public static /* synthetic */ void getCenter$annotations() {
                return
        }

        public static /* synthetic */ void getCenterEnd$annotations() {
                return
        }

        public static /* synthetic */ void getCenterHorizontally$annotations() {
                return
        }

        public static /* synthetic */ void getCenterStart$annotations() {
                return
        }

        public static /* synthetic */ void getCenterVertically$annotations() {
                return
        }

        public static /* synthetic */ void getEnd$annotations() {
                return
        }

        public static /* synthetic */ void getStart$annotations() {
                return
        }

        public static /* synthetic */ void getTop$annotations() {
                return
        }

        public static /* synthetic */ void getTopCenter$annotations() {
                return
        }

        public static /* synthetic */ void getTopEnd$annotations() {
                return
        }

        public static /* synthetic */ void getTopStart$annotations() {
                return
        }

        public final androidx.compose.ui.Alignment.Vertical getBottom() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = androidx.compose.ui.Alignment.Companion.Bottom
                return r0
        }

        public final androidx.compose.ui.Alignment getBottomCenter() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.BottomCenter
                return r0
        }

        public final androidx.compose.ui.Alignment getBottomEnd() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.BottomEnd
                return r0
        }

        public final androidx.compose.ui.Alignment getBottomStart() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.BottomStart
                return r0
        }

        public final androidx.compose.ui.Alignment getCenter() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.Center
                return r0
        }

        public final androidx.compose.ui.Alignment getCenterEnd() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.CenterEnd
                return r0
        }

        public final androidx.compose.ui.Alignment.Horizontal getCenterHorizontally() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = androidx.compose.ui.Alignment.Companion.CenterHorizontally
                return r0
        }

        public final androidx.compose.ui.Alignment getCenterStart() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.CenterStart
                return r0
        }

        public final androidx.compose.ui.Alignment.Vertical getCenterVertically() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = androidx.compose.ui.Alignment.Companion.CenterVertically
                return r0
        }

        public final androidx.compose.ui.Alignment.Horizontal getEnd() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = androidx.compose.ui.Alignment.Companion.End
                return r0
        }

        public final androidx.compose.ui.Alignment.Horizontal getStart() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = androidx.compose.ui.Alignment.Companion.Start
                return r0
        }

        public final androidx.compose.ui.Alignment.Vertical getTop() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = androidx.compose.ui.Alignment.Companion.Top
                return r0
        }

        public final androidx.compose.ui.Alignment getTopCenter() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.TopCenter
                return r0
        }

        public final androidx.compose.ui.Alignment getTopEnd() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.TopEnd
                return r0
        }

        public final androidx.compose.ui.Alignment getTopStart() {
                r1 = this;
                androidx.compose.ui.Alignment r0 = androidx.compose.ui.Alignment.Companion.TopStart
                return r0
        }
    }

    /* compiled from: Alignment.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment$Horizontal;", "", "align", "", "size", "space", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Horizontal {
        int align(int r1, int r2, androidx.compose.ui.unit.LayoutDirection r3);
    }

    /* compiled from: Alignment.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/Alignment$Vertical;", "", "align", "", "size", "space", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Vertical {
        int align(int r1, int r2);
    }

    static {
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion.$$INSTANCE
            androidx.compose.ui.Alignment.Companion = r0
            return
    }

    /* renamed from: align-KFBX0sM  reason: not valid java name */
    long mo3445alignKFBX0sM(long r1, long r3, androidx.compose.ui.unit.LayoutDirection r5);
}
