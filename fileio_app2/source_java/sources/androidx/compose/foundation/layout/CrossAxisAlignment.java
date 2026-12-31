package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u00152\u00020\u0001:\u0007\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J-\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH ¢\u0006\u0002\b\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0006\u001a\u001b\u001c\u001d\u001e\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment;", "", "()V", "isRelative", "", "isRelative$foundation_layout_release", "()Z", "align", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "beforeCrossAxisAlignmentLine", "align$foundation_layout_release", "calculateAlignmentLinePosition", "calculateAlignmentLinePosition$foundation_layout_release", "(Landroidx/compose/ui/layout/Placeable;)Ljava/lang/Integer;", "AlignmentLineCrossAxisAlignment", "CenterCrossAxisAlignment", "Companion", "EndCrossAxisAlignment", "HorizontalCrossAxisAlignment", "StartCrossAxisAlignment", "VerticalCrossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment$AlignmentLineCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$CenterCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$EndCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$HorizontalCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$StartCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment$VerticalCrossAxisAlignment;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class CrossAxisAlignment {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.layout.CrossAxisAlignment Center = null;
    public static final androidx.compose.foundation.layout.CrossAxisAlignment.Companion Companion = null;
    private static final androidx.compose.foundation.layout.CrossAxisAlignment End = null;
    private static final androidx.compose.foundation.layout.CrossAxisAlignment Start = null;

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J-\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0010¢\u0006\u0002\b\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$AlignmentLineCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "alignmentLineProvider", "Landroidx/compose/foundation/layout/AlignmentLineProvider;", "(Landroidx/compose/foundation/layout/AlignmentLineProvider;)V", "getAlignmentLineProvider", "()Landroidx/compose/foundation/layout/AlignmentLineProvider;", "isRelative", "", "isRelative$foundation_layout_release", "()Z", "align", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "beforeCrossAxisAlignmentLine", "align$foundation_layout_release", "calculateAlignmentLinePosition", "calculateAlignmentLinePosition$foundation_layout_release", "(Landroidx/compose/ui/layout/Placeable;)Ljava/lang/Integer;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class AlignmentLineCrossAxisAlignment extends androidx.compose.foundation.layout.CrossAxisAlignment {
        private final androidx.compose.foundation.layout.AlignmentLineProvider alignmentLineProvider;

        public AlignmentLineCrossAxisAlignment(androidx.compose.foundation.layout.AlignmentLineProvider r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.alignmentLineProvider = r2
                return
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public int align$foundation_layout_release(int r2, androidx.compose.ui.unit.LayoutDirection r3, androidx.compose.ui.layout.Placeable r4, int r5) {
                r1 = this;
                androidx.compose.foundation.layout.AlignmentLineProvider r0 = r1.alignmentLineProvider
                int r4 = r0.calculateAlignmentLinePosition(r4)
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r4 == r0) goto L12
                int r5 = r5 - r4
                androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Rtl
                if (r3 != r4) goto L13
                int r5 = r2 - r5
                goto L13
            L12:
                r5 = 0
            L13:
                return r5
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public java.lang.Integer calculateAlignmentLinePosition$foundation_layout_release(androidx.compose.ui.layout.Placeable r2) {
                r1 = this;
                androidx.compose.foundation.layout.AlignmentLineProvider r0 = r1.alignmentLineProvider
                int r2 = r0.calculateAlignmentLinePosition(r2)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                return r2
        }

        public final androidx.compose.foundation.layout.AlignmentLineProvider getAlignmentLineProvider() {
                r1 = this;
                androidx.compose.foundation.layout.AlignmentLineProvider r0 = r1.alignmentLineProvider
                return r0
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public boolean isRelative$foundation_layout_release() {
                r1 = this;
                r0 = 1
                return r0
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$CenterCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "()V", "align", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "beforeCrossAxisAlignmentLine", "align$foundation_layout_release", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class CenterCrossAxisAlignment extends androidx.compose.foundation.layout.CrossAxisAlignment {
        public static final androidx.compose.foundation.layout.CrossAxisAlignment.CenterCrossAxisAlignment INSTANCE = null;

        static {
                androidx.compose.foundation.layout.CrossAxisAlignment$CenterCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$CenterCrossAxisAlignment
                r0.<init>()
                androidx.compose.foundation.layout.CrossAxisAlignment.CenterCrossAxisAlignment.INSTANCE = r0
                return
        }

        private CenterCrossAxisAlignment() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public int align$foundation_layout_release(int r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.layout.Placeable r3, int r4) {
                r0 = this;
                int r1 = r1 / 2
                return r1
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u0017J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aR\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$Companion;", "", "()V", "Center", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCenter$annotations", "getCenter", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "End", "getEnd$annotations", "getEnd", "Start", "getStart$annotations", "getStart", "AlignmentLine", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "Relative", "alignmentLineProvider", "Landroidx/compose/foundation/layout/AlignmentLineProvider;", "Relative$foundation_layout_release", "horizontal", "Landroidx/compose/ui/Alignment$Horizontal;", "horizontal$foundation_layout_release", "vertical", "Landroidx/compose/ui/Alignment$Vertical;", "vertical$foundation_layout_release", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getCenter$annotations() {
                return
        }

        public static /* synthetic */ void getEnd$annotations() {
                return
        }

        public static /* synthetic */ void getStart$annotations() {
                return
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment AlignmentLine(androidx.compose.ui.layout.AlignmentLine r3) {
                r2 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment$AlignmentLineCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$AlignmentLineCrossAxisAlignment
                androidx.compose.foundation.layout.AlignmentLineProvider$Value r1 = new androidx.compose.foundation.layout.AlignmentLineProvider$Value
                r1.<init>(r3)
                androidx.compose.foundation.layout.AlignmentLineProvider r1 = (androidx.compose.foundation.layout.AlignmentLineProvider) r1
                r0.<init>(r1)
                androidx.compose.foundation.layout.CrossAxisAlignment r0 = (androidx.compose.foundation.layout.CrossAxisAlignment) r0
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment Relative$foundation_layout_release(androidx.compose.foundation.layout.AlignmentLineProvider r2) {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment$AlignmentLineCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$AlignmentLineCrossAxisAlignment
                r0.<init>(r2)
                androidx.compose.foundation.layout.CrossAxisAlignment r0 = (androidx.compose.foundation.layout.CrossAxisAlignment) r0
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment getCenter() {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.access$getCenter$cp()
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment getEnd() {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.access$getEnd$cp()
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment getStart() {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.access$getStart$cp()
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment horizontal$foundation_layout_release(androidx.compose.ui.Alignment.Horizontal r2) {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment$HorizontalCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$HorizontalCrossAxisAlignment
                r0.<init>(r2)
                androidx.compose.foundation.layout.CrossAxisAlignment r0 = (androidx.compose.foundation.layout.CrossAxisAlignment) r0
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment vertical$foundation_layout_release(androidx.compose.ui.Alignment.Vertical r2) {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment$VerticalCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$VerticalCrossAxisAlignment
                r0.<init>(r2)
                androidx.compose.foundation.layout.CrossAxisAlignment r0 = (androidx.compose.foundation.layout.CrossAxisAlignment) r0
                return r0
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$EndCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "()V", "align", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "beforeCrossAxisAlignmentLine", "align$foundation_layout_release", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class EndCrossAxisAlignment extends androidx.compose.foundation.layout.CrossAxisAlignment {
        public static final androidx.compose.foundation.layout.CrossAxisAlignment.EndCrossAxisAlignment INSTANCE = null;

        static {
                androidx.compose.foundation.layout.CrossAxisAlignment$EndCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$EndCrossAxisAlignment
                r0.<init>()
                androidx.compose.foundation.layout.CrossAxisAlignment.EndCrossAxisAlignment.INSTANCE = r0
                return
        }

        private EndCrossAxisAlignment() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public int align$foundation_layout_release(int r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.layout.Placeable r3, int r4) {
                r0 = this;
                androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r2 != r3) goto L5
                goto L6
            L5:
                r1 = 0
            L6:
                return r1
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J-\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0002\b\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\bHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$HorizontalCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "horizontal", "Landroidx/compose/ui/Alignment$Horizontal;", "(Landroidx/compose/ui/Alignment$Horizontal;)V", "getHorizontal", "()Landroidx/compose/ui/Alignment$Horizontal;", "align", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "beforeCrossAxisAlignmentLine", "align$foundation_layout_release", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class HorizontalCrossAxisAlignment extends androidx.compose.foundation.layout.CrossAxisAlignment {
        private final androidx.compose.ui.Alignment.Horizontal horizontal;

        public HorizontalCrossAxisAlignment(androidx.compose.ui.Alignment.Horizontal r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.horizontal = r2
                return
        }

        public static /* synthetic */ androidx.compose.foundation.layout.CrossAxisAlignment.HorizontalCrossAxisAlignment copy$default(androidx.compose.foundation.layout.CrossAxisAlignment.HorizontalCrossAxisAlignment r0, androidx.compose.ui.Alignment.Horizontal r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                androidx.compose.ui.Alignment$Horizontal r1 = r0.horizontal
            L6:
                androidx.compose.foundation.layout.CrossAxisAlignment$HorizontalCrossAxisAlignment r0 = r0.copy(r1)
                return r0
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public int align$foundation_layout_release(int r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.layout.Placeable r3, int r4) {
                r0 = this;
                androidx.compose.ui.Alignment$Horizontal r3 = r0.horizontal
                r4 = 0
                int r1 = r3.align(r4, r1, r2)
                return r1
        }

        public final androidx.compose.ui.Alignment.Horizontal component1() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r1.horizontal
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment.HorizontalCrossAxisAlignment copy(androidx.compose.ui.Alignment.Horizontal r2) {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment$HorizontalCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$HorizontalCrossAxisAlignment
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.foundation.layout.CrossAxisAlignment.HorizontalCrossAxisAlignment
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.layout.CrossAxisAlignment$HorizontalCrossAxisAlignment r4 = (androidx.compose.foundation.layout.CrossAxisAlignment.HorizontalCrossAxisAlignment) r4
                androidx.compose.ui.Alignment$Horizontal r1 = r3.horizontal
                androidx.compose.ui.Alignment$Horizontal r4 = r4.horizontal
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final androidx.compose.ui.Alignment.Horizontal getHorizontal() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r1.horizontal
                return r0
        }

        public int hashCode() {
                r1 = this;
                androidx.compose.ui.Alignment$Horizontal r0 = r1.horizontal
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HorizontalCrossAxisAlignment(horizontal="
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Horizontal r1 = r2.horizontal
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0010¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$StartCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "()V", "align", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "beforeCrossAxisAlignmentLine", "align$foundation_layout_release", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class StartCrossAxisAlignment extends androidx.compose.foundation.layout.CrossAxisAlignment {
        public static final androidx.compose.foundation.layout.CrossAxisAlignment.StartCrossAxisAlignment INSTANCE = null;

        static {
                androidx.compose.foundation.layout.CrossAxisAlignment$StartCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$StartCrossAxisAlignment
                r0.<init>()
                androidx.compose.foundation.layout.CrossAxisAlignment.StartCrossAxisAlignment.INSTANCE = r0
                return
        }

        private StartCrossAxisAlignment() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public int align$foundation_layout_release(int r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.layout.Placeable r3, int r4) {
                r0 = this;
                androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r2 != r3) goto L5
                r1 = 0
            L5:
                return r1
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J-\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0010¢\u0006\u0002\b\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\bHÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/CrossAxisAlignment$VerticalCrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "vertical", "Landroidx/compose/ui/Alignment$Vertical;", "(Landroidx/compose/ui/Alignment$Vertical;)V", "getVertical", "()Landroidx/compose/ui/Alignment$Vertical;", "align", "", "size", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "beforeCrossAxisAlignmentLine", "align$foundation_layout_release", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class VerticalCrossAxisAlignment extends androidx.compose.foundation.layout.CrossAxisAlignment {
        private final androidx.compose.ui.Alignment.Vertical vertical;

        public VerticalCrossAxisAlignment(androidx.compose.ui.Alignment.Vertical r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.vertical = r2
                return
        }

        public static /* synthetic */ androidx.compose.foundation.layout.CrossAxisAlignment.VerticalCrossAxisAlignment copy$default(androidx.compose.foundation.layout.CrossAxisAlignment.VerticalCrossAxisAlignment r0, androidx.compose.ui.Alignment.Vertical r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                androidx.compose.ui.Alignment$Vertical r1 = r0.vertical
            L6:
                androidx.compose.foundation.layout.CrossAxisAlignment$VerticalCrossAxisAlignment r0 = r0.copy(r1)
                return r0
        }

        @Override // androidx.compose.foundation.layout.CrossAxisAlignment
        public int align$foundation_layout_release(int r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.layout.Placeable r3, int r4) {
                r0 = this;
                androidx.compose.ui.Alignment$Vertical r2 = r0.vertical
                r3 = 0
                int r1 = r2.align(r3, r1)
                return r1
        }

        public final androidx.compose.ui.Alignment.Vertical component1() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r1.vertical
                return r0
        }

        public final androidx.compose.foundation.layout.CrossAxisAlignment.VerticalCrossAxisAlignment copy(androidx.compose.ui.Alignment.Vertical r2) {
                r1 = this;
                androidx.compose.foundation.layout.CrossAxisAlignment$VerticalCrossAxisAlignment r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$VerticalCrossAxisAlignment
                r0.<init>(r2)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.foundation.layout.CrossAxisAlignment.VerticalCrossAxisAlignment
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.layout.CrossAxisAlignment$VerticalCrossAxisAlignment r4 = (androidx.compose.foundation.layout.CrossAxisAlignment.VerticalCrossAxisAlignment) r4
                androidx.compose.ui.Alignment$Vertical r1 = r3.vertical
                androidx.compose.ui.Alignment$Vertical r4 = r4.vertical
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final androidx.compose.ui.Alignment.Vertical getVertical() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r1.vertical
                return r0
        }

        public int hashCode() {
                r1 = this;
                androidx.compose.ui.Alignment$Vertical r0 = r1.vertical
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "VerticalCrossAxisAlignment(vertical="
                r0.<init>(r1)
                androidx.compose.ui.Alignment$Vertical r1 = r2.vertical
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            androidx.compose.foundation.layout.CrossAxisAlignment$Companion r0 = new androidx.compose.foundation.layout.CrossAxisAlignment$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.layout.CrossAxisAlignment.Companion = r0
            androidx.compose.foundation.layout.CrossAxisAlignment$CenterCrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.CenterCrossAxisAlignment.INSTANCE
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = (androidx.compose.foundation.layout.CrossAxisAlignment) r0
            androidx.compose.foundation.layout.CrossAxisAlignment.Center = r0
            androidx.compose.foundation.layout.CrossAxisAlignment$StartCrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.StartCrossAxisAlignment.INSTANCE
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = (androidx.compose.foundation.layout.CrossAxisAlignment) r0
            androidx.compose.foundation.layout.CrossAxisAlignment.Start = r0
            androidx.compose.foundation.layout.CrossAxisAlignment$EndCrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.EndCrossAxisAlignment.INSTANCE
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = (androidx.compose.foundation.layout.CrossAxisAlignment) r0
            androidx.compose.foundation.layout.CrossAxisAlignment.End = r0
            return
    }

    private CrossAxisAlignment() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ CrossAxisAlignment(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.CrossAxisAlignment access$getCenter$cp() {
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.Center
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.CrossAxisAlignment access$getEnd$cp() {
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.End
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.CrossAxisAlignment access$getStart$cp() {
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = androidx.compose.foundation.layout.CrossAxisAlignment.Start
            return r0
    }

    public abstract int align$foundation_layout_release(int r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.layout.Placeable r3, int r4);

    public java.lang.Integer calculateAlignmentLinePosition$foundation_layout_release(androidx.compose.ui.layout.Placeable r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    public boolean isRelative$foundation_layout_release() {
            r1 = this;
            r0 = 0
            return r0
    }
}
