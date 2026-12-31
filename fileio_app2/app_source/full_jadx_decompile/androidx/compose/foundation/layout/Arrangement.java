package androidx.compose.foundation.layout;
/* compiled from: Arrangement.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005EFGHIB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020$H\u0007J-\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b.J%\u0010/\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b0J-\u00101\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b2J-\u00103\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b4J-\u00105\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b6J-\u00107\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b8J\u001a\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020;H\u0007ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\"\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020;2\u0006\u0010\"\u001a\u00020#H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\"\u00109\u001a\u00020\u00042\u0006\u0010:\u001a\u00020;2\u0006\u0010\"\u001a\u00020$H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010@J/\u0010A\u001a\u00020&*\u00020*2\u0006\u0010B\u001a\u00020-2\u0018\u0010C\u001a\u0014\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020&0DH\u0082\bR\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\fR\u001c\u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\fR\u001c\u0010\u0018\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0002\u001a\u0004\b\u001a\u0010\fR\u001c\u0010\u001b\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0002\u001a\u0004\b\u001d\u0010\u0011R\u001c\u0010\u001e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006J"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement;", "", "()V", "Bottom", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getBottom$annotations", "getBottom", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "Center", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "getCenter$annotations", "getCenter", "()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "End", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getEnd$annotations", "getEnd", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "SpaceAround", "getSpaceAround$annotations", "getSpaceAround", "SpaceBetween", "getSpaceBetween$annotations", "getSpaceBetween", "SpaceEvenly", "getSpaceEvenly$annotations", "getSpaceEvenly", "Start", "getStart$annotations", "getStart", "Top", "getTop$annotations", "getTop", "aligned", "alignment", "Landroidx/compose/ui/Alignment$Horizontal;", "Landroidx/compose/ui/Alignment$Vertical;", "placeCenter", "", "totalSize", "", "size", "", "outPosition", "reverseInput", "", "placeCenter$foundation_layout_release", "placeLeftOrTop", "placeLeftOrTop$foundation_layout_release", "placeRightOrBottom", "placeRightOrBottom$foundation_layout_release", "placeSpaceAround", "placeSpaceAround$foundation_layout_release", "placeSpaceBetween", "placeSpaceBetween$foundation_layout_release", "placeSpaceEvenly", "placeSpaceEvenly$foundation_layout_release", "spacedBy", "space", "Landroidx/compose/ui/unit/Dp;", "spacedBy-0680j_4", "(F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "spacedBy-D5KLDUw", "(FLandroidx/compose/ui/Alignment$Horizontal;)Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "(FLandroidx/compose/ui/Alignment$Vertical;)Landroidx/compose/foundation/layout/Arrangement$Vertical;", "forEachIndexed", "reversed", "action", "Lkotlin/Function2;", "Absolute", "Horizontal", "HorizontalOrVertical", "SpacedAligned", "Vertical", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Arrangement {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.layout.Arrangement.Vertical Bottom = null;
    private static final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical Center = null;
    private static final androidx.compose.foundation.layout.Arrangement.Horizontal End = null;
    public static final androidx.compose.foundation.layout.Arrangement INSTANCE = null;
    private static final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical SpaceAround = null;
    private static final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical SpaceBetween = null;
    private static final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical SpaceEvenly = null;
    private static final androidx.compose.foundation.layout.Arrangement.Horizontal Start = null;
    private static final androidx.compose.foundation.layout.Arrangement.Vertical Top = null;

    /* compiled from: Arrangement.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\"\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!J\"\u0010\u001a\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020#H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010$R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0007R\u001c\u0010\u0014\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$Absolute;", "", "()V", "Center", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getCenter$annotations", "getCenter", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Left", "getLeft$annotations", "getLeft", "Right", "getRight$annotations", "getRight", "SpaceAround", "getSpaceAround$annotations", "getSpaceAround", "SpaceBetween", "getSpaceBetween$annotations", "getSpaceBetween", "SpaceEvenly", "getSpaceEvenly$annotations", "getSpaceEvenly", "aligned", "alignment", "Landroidx/compose/ui/Alignment$Horizontal;", "spacedBy", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "space", "Landroidx/compose/ui/unit/Dp;", "spacedBy-0680j_4", "(F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "spacedBy-D5KLDUw", "(FLandroidx/compose/ui/Alignment$Horizontal;)Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "Landroidx/compose/ui/Alignment$Vertical;", "(FLandroidx/compose/ui/Alignment$Vertical;)Landroidx/compose/foundation/layout/Arrangement$Vertical;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Absolute {
        public static final int $stable = 0;
        private static final androidx.compose.foundation.layout.Arrangement.Horizontal Center = null;
        public static final androidx.compose.foundation.layout.Arrangement.Absolute INSTANCE = null;
        private static final androidx.compose.foundation.layout.Arrangement.Horizontal Left = null;
        private static final androidx.compose.foundation.layout.Arrangement.Horizontal Right = null;
        private static final androidx.compose.foundation.layout.Arrangement.Horizontal SpaceAround = null;
        private static final androidx.compose.foundation.layout.Arrangement.Horizontal SpaceBetween = null;
        private static final androidx.compose.foundation.layout.Arrangement.Horizontal SpaceEvenly = null;

        static {
                androidx.compose.foundation.layout.Arrangement$Absolute r0 = new androidx.compose.foundation.layout.Arrangement$Absolute
                r0.<init>()
                androidx.compose.foundation.layout.Arrangement.Absolute.INSTANCE = r0
                androidx.compose.foundation.layout.Arrangement$Absolute$Left$1 r0 = new androidx.compose.foundation.layout.Arrangement$Absolute$Left$1
                r0.<init>()
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                androidx.compose.foundation.layout.Arrangement.Absolute.Left = r0
                androidx.compose.foundation.layout.Arrangement$Absolute$Center$1 r0 = new androidx.compose.foundation.layout.Arrangement$Absolute$Center$1
                r0.<init>()
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                androidx.compose.foundation.layout.Arrangement.Absolute.Center = r0
                androidx.compose.foundation.layout.Arrangement$Absolute$Right$1 r0 = new androidx.compose.foundation.layout.Arrangement$Absolute$Right$1
                r0.<init>()
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                androidx.compose.foundation.layout.Arrangement.Absolute.Right = r0
                androidx.compose.foundation.layout.Arrangement$Absolute$SpaceBetween$1 r0 = new androidx.compose.foundation.layout.Arrangement$Absolute$SpaceBetween$1
                r0.<init>()
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                androidx.compose.foundation.layout.Arrangement.Absolute.SpaceBetween = r0
                androidx.compose.foundation.layout.Arrangement$Absolute$SpaceEvenly$1 r0 = new androidx.compose.foundation.layout.Arrangement$Absolute$SpaceEvenly$1
                r0.<init>()
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                androidx.compose.foundation.layout.Arrangement.Absolute.SpaceEvenly = r0
                androidx.compose.foundation.layout.Arrangement$Absolute$SpaceAround$1 r0 = new androidx.compose.foundation.layout.Arrangement$Absolute$SpaceAround$1
                r0.<init>()
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                androidx.compose.foundation.layout.Arrangement.Absolute.SpaceAround = r0
                return
        }

        private Absolute() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getCenter$annotations() {
                return
        }

        public static /* synthetic */ void getLeft$annotations() {
                return
        }

        public static /* synthetic */ void getRight$annotations() {
                return
        }

        public static /* synthetic */ void getSpaceAround$annotations() {
                return
        }

        public static /* synthetic */ void getSpaceBetween$annotations() {
                return
        }

        public static /* synthetic */ void getSpaceEvenly$annotations() {
                return
        }

        public final androidx.compose.foundation.layout.Arrangement.Horizontal aligned(androidx.compose.ui.Alignment.Horizontal r5) {
                r4 = this;
                androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
                r1 = 0
                float r2 = (float) r1
                float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
                androidx.compose.foundation.layout.Arrangement$Absolute$aligned$1 r3 = new androidx.compose.foundation.layout.Arrangement$Absolute$aligned$1
                r3.<init>(r5)
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                r5 = 0
                r0.<init>(r2, r1, r3, r5)
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                return r0
        }

        public final androidx.compose.foundation.layout.Arrangement.Horizontal getCenter() {
                r1 = this;
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.Absolute.Center
                return r0
        }

        public final androidx.compose.foundation.layout.Arrangement.Horizontal getLeft() {
                r1 = this;
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.Absolute.Left
                return r0
        }

        public final androidx.compose.foundation.layout.Arrangement.Horizontal getRight() {
                r1 = this;
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.Absolute.Right
                return r0
        }

        public final androidx.compose.foundation.layout.Arrangement.Horizontal getSpaceAround() {
                r1 = this;
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.Absolute.SpaceAround
                return r0
        }

        public final androidx.compose.foundation.layout.Arrangement.Horizontal getSpaceBetween() {
                r1 = this;
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.Absolute.SpaceBetween
                return r0
        }

        public final androidx.compose.foundation.layout.Arrangement.Horizontal getSpaceEvenly() {
                r1 = this;
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.Absolute.SpaceEvenly
                return r0
        }

        /* renamed from: spacedBy-0680j_4  reason: not valid java name */
        public final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical m564spacedBy0680j_4(float r4) {
                r3 = this;
                androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
                r1 = 0
                r2 = 0
                r0.<init>(r4, r1, r2, r2)
                androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = (androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical) r0
                return r0
        }

        /* renamed from: spacedBy-D5KLDUw  reason: not valid java name */
        public final androidx.compose.foundation.layout.Arrangement.Horizontal m565spacedByD5KLDUw(float r4, androidx.compose.ui.Alignment.Horizontal r5) {
                r3 = this;
                androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
                androidx.compose.foundation.layout.Arrangement$Absolute$spacedBy$1 r1 = new androidx.compose.foundation.layout.Arrangement$Absolute$spacedBy$1
                r1.<init>(r5)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r5 = 0
                r2 = 0
                r0.<init>(r4, r2, r1, r5)
                androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
                return r0
        }

        /* renamed from: spacedBy-D5KLDUw  reason: not valid java name */
        public final androidx.compose.foundation.layout.Arrangement.Vertical m566spacedByD5KLDUw(float r4, androidx.compose.ui.Alignment.Vertical r5) {
                r3 = this;
                androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
                androidx.compose.foundation.layout.Arrangement$Absolute$spacedBy$2 r1 = new androidx.compose.foundation.layout.Arrangement$Absolute$spacedBy$2
                r1.<init>(r5)
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                r5 = 0
                r2 = 0
                r0.<init>(r4, r2, r1, r5)
                androidx.compose.foundation.layout.Arrangement$Vertical r0 = (androidx.compose.foundation.layout.Arrangement.Vertical) r0
                return r0
        }
    }

    /* compiled from: Arrangement.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J,\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH&R\u001a\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "", "spacing", "Landroidx/compose/ui/unit/Dp;", "getSpacing-D9Ej5fM", "()F", "arrange", "", "Landroidx/compose/ui/unit/Density;", "totalSize", "", "sizes", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "outPositions", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Horizontal {

        /* compiled from: Arrangement.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class DefaultImpls {
            @java.lang.Deprecated
            /* renamed from: getSpacing-D9Ej5fM  reason: not valid java name */
            public static float m569getSpacingD9Ej5fM(androidx.compose.foundation.layout.Arrangement.Horizontal r0) {
                    float r0 = androidx.compose.foundation.layout.Arrangement.Horizontal.m568access$getSpacingD9Ej5fM$jd(r0)
                    return r0
            }
        }

        /* renamed from: access$getSpacing-D9Ej5fM$jd  reason: not valid java name */
        static /* synthetic */ float m568access$getSpacingD9Ej5fM$jd(androidx.compose.foundation.layout.Arrangement.Horizontal r0) {
                float r0 = super.mo567getSpacingD9Ej5fM()
                return r0
        }

        void arrange(androidx.compose.ui.unit.Density r1, int r2, int[] r3, androidx.compose.ui.unit.LayoutDirection r4, int[] r5);

        /* renamed from: getSpacing-D9Ej5fM */
        default float mo567getSpacingD9Ej5fM() {
                r1 = this;
                r0 = 0
                float r0 = (float) r0
                float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
                return r0
        }
    }

    /* compiled from: Arrangement.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u00012\u00020\u0002R\u001a\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "spacing", "Landroidx/compose/ui/unit/Dp;", "getSpacing-D9Ej5fM", "()F", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface HorizontalOrVertical extends androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical {

        /* compiled from: Arrangement.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class DefaultImpls {
            @java.lang.Deprecated
            /* renamed from: getSpacing-D9Ej5fM  reason: not valid java name */
            public static float m571getSpacingD9Ej5fM(androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical r0) {
                    float r0 = androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical.m570access$getSpacingD9Ej5fM$jd(r0)
                    return r0
            }
        }

        /* renamed from: access$getSpacing-D9Ej5fM$jd  reason: not valid java name */
        static /* synthetic */ float m570access$getSpacingD9Ej5fM$jd(androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical r0) {
                float r0 = super.mo567getSpacingD9Ej5fM()
                return r0
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* renamed from: getSpacing-D9Ej5fM */
        default float mo567getSpacingD9Ej5fM() {
                r1 = this;
                r0 = 0
                float r0 = (float) r0
                float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
                return r0
        }
    }

    /* compiled from: Arrangement.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\u0016\u0010\u0014\u001a\u00020\u0003HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0010J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\b\u0010\u001f\u001a\u00020 H\u0016J,\u0010!\u001a\u00020\"*\u00020#2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020&H\u0016J$\u0010!\u001a\u00020\"*\u00020#2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0016R%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u00020\u0003X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "space", "Landroidx/compose/ui/unit/Dp;", "rtlMirror", "", "alignment", "Lkotlin/Function2;", "", "Landroidx/compose/ui/unit/LayoutDirection;", "(FZLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlignment", "()Lkotlin/jvm/functions/Function2;", "getRtlMirror", "()Z", "getSpace-D9Ej5fM", "()F", "F", "spacing", "getSpacing-D9Ej5fM", "component1", "component1-D9Ej5fM", "component2", "component3", "copy", "copy-8Feqmps", "(FZLkotlin/jvm/functions/Function2;)Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;", "equals", "other", "", "hashCode", "toString", "", "arrange", "", "Landroidx/compose/ui/unit/Density;", "totalSize", "sizes", "", "layoutDirection", "outPositions", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SpacedAligned implements androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical {
        public static final int $stable = 0;
        private final kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> alignment;
        private final boolean rtlMirror;
        private final float space;
        private final float spacing;

        static {
                return
        }

        private SpacedAligned(float r1, boolean r2, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r3) {
                r0 = this;
                r0.<init>()
                r0.space = r1
                r0.rtlMirror = r2
                r0.alignment = r3
                r0.spacing = r1
                return
        }

        public /* synthetic */ SpacedAligned(float r1, boolean r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r0.<init>(r1, r2, r3)
                return
        }

        /* renamed from: copy-8Feqmps$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.foundation.layout.Arrangement.SpacedAligned m572copy8Feqmps$default(androidx.compose.foundation.layout.Arrangement.SpacedAligned r0, float r1, boolean r2, kotlin.jvm.functions.Function2 r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                float r1 = r0.space
            L6:
                r5 = r4 & 2
                if (r5 == 0) goto Lc
                boolean r2 = r0.rtlMirror
            Lc:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r3 = r0.alignment
            L12:
                androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = r0.m574copy8Feqmps(r1, r2, r3)
                return r0
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public void arrange(androidx.compose.ui.unit.Density r10, int r11, int[] r12, androidx.compose.ui.unit.LayoutDirection r13, int[] r14) {
                r9 = this;
                int r0 = r12.length
                if (r0 != 0) goto L4
                return
            L4:
                float r0 = r9.space
                int r10 = r10.mo367roundToPx0680j_4(r0)
                boolean r0 = r9.rtlMirror
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L16
                androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Rtl
                if (r13 != r0) goto L16
                r0 = r1
                goto L17
            L16:
                r0 = r2
            L17:
                androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
                if (r0 != 0) goto L41
                int r0 = r12.length
                r1 = r2
                r3 = r1
                r4 = r3
                r5 = r4
            L20:
                if (r1 >= r0) goto L60
                r4 = r12[r1]
                int r6 = r5 + 1
                int r7 = r11 - r4
                int r3 = java.lang.Math.min(r3, r7)
                r14[r5] = r3
                int r3 = r11 - r3
                int r3 = r3 - r4
                int r3 = java.lang.Math.min(r10, r3)
                r5 = r14[r5]
                int r5 = r5 + r4
                int r4 = r5 + r3
                int r1 = r1 + 1
                r5 = r6
                r8 = r4
                r4 = r3
                r3 = r8
                goto L20
            L41:
                int r0 = r12.length
                int r0 = r0 - r1
                r3 = r2
                r4 = r3
            L45:
                r1 = -1
                if (r1 >= r0) goto L60
                r1 = r12[r0]
                int r4 = r11 - r1
                int r3 = java.lang.Math.min(r3, r4)
                r14[r0] = r3
                int r3 = r11 - r3
                int r3 = r3 - r1
                int r4 = java.lang.Math.min(r10, r3)
                r3 = r14[r0]
                int r3 = r3 + r1
                int r3 = r3 + r4
                int r0 = r0 + (-1)
                goto L45
            L60:
                int r3 = r3 - r4
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r10 = r9.alignment
                if (r10 == 0) goto L81
                if (r3 >= r11) goto L81
                int r11 = r11 - r3
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
                java.lang.Object r10 = r10.invoke(r11, r13)
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                int r11 = r14.length
            L77:
                if (r2 >= r11) goto L81
                r12 = r14[r2]
                int r12 = r12 + r10
                r14[r2] = r12
                int r2 = r2 + 1
                goto L77
            L81:
                return
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public void arrange(androidx.compose.ui.unit.Density r7, int r8, int[] r9, int[] r10) {
                r6 = this;
                androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Ltr
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r5 = r10
                r0.arrange(r1, r2, r3, r4, r5)
                return
        }

        /* renamed from: component1-D9Ej5fM  reason: not valid java name */
        public final float m573component1D9Ej5fM() {
                r1 = this;
                float r0 = r1.space
                return r0
        }

        public final boolean component2() {
                r1 = this;
                boolean r0 = r1.rtlMirror
                return r0
        }

        public final kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> component3() {
                r1 = this;
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r0 = r1.alignment
                return r0
        }

        /* renamed from: copy-8Feqmps  reason: not valid java name */
        public final androidx.compose.foundation.layout.Arrangement.SpacedAligned m574copy8Feqmps(float r3, boolean r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r5) {
                r2 = this;
                androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
                r1 = 0
                r0.<init>(r3, r4, r5, r1)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.foundation.layout.Arrangement.SpacedAligned
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.layout.Arrangement$SpacedAligned r5 = (androidx.compose.foundation.layout.Arrangement.SpacedAligned) r5
                float r1 = r4.space
                float r3 = r5.space
                boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r1 = r4.rtlMirror
                boolean r3 = r5.rtlMirror
                if (r1 == r3) goto L1e
                return r2
            L1e:
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r1 = r4.alignment
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r5 = r5.alignment
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L29
                return r2
            L29:
                return r0
        }

        public final kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> getAlignment() {
                r1 = this;
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r0 = r1.alignment
                return r0
        }

        public final boolean getRtlMirror() {
                r1 = this;
                boolean r0 = r1.rtlMirror
                return r0
        }

        /* renamed from: getSpace-D9Ej5fM  reason: not valid java name */
        public final float m575getSpaceD9Ej5fM() {
                r1 = this;
                float r0 = r1.space
                return r0
        }

        @Override // androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical, androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* renamed from: getSpacing-D9Ej5fM */
        public float mo567getSpacingD9Ej5fM() {
                r1 = this;
                float r0 = r1.spacing
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.space
                int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
                int r0 = r0 * 31
                boolean r1 = r2.rtlMirror
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r1 = r2.alignment
                if (r1 != 0) goto L17
                r1 = 0
                goto L1b
            L17:
                int r1 = r1.hashCode()
            L1b:
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                boolean r1 = r2.rtlMirror
                if (r1 == 0) goto Lc
                java.lang.String r1 = ""
                goto Le
            Lc:
                java.lang.String r1 = "Absolute"
            Le:
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "Arrangement#spacedAligned("
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.space
                java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", "
                java.lang.StringBuilder r0 = r0.append(r1)
                kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.ui.unit.LayoutDirection, java.lang.Integer> r1 = r2.alignment
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: Arrangement.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J$\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&R\u001a\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$Vertical;", "", "spacing", "Landroidx/compose/ui/unit/Dp;", "getSpacing-D9Ej5fM", "()F", "arrange", "", "Landroidx/compose/ui/unit/Density;", "totalSize", "", "sizes", "", "outPositions", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Vertical {

        /* compiled from: Arrangement.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class DefaultImpls {
            @java.lang.Deprecated
            /* renamed from: getSpacing-D9Ej5fM  reason: not valid java name */
            public static float m577getSpacingD9Ej5fM(androidx.compose.foundation.layout.Arrangement.Vertical r0) {
                    float r0 = androidx.compose.foundation.layout.Arrangement.Vertical.m576access$getSpacingD9Ej5fM$jd(r0)
                    return r0
            }
        }

        /* renamed from: access$getSpacing-D9Ej5fM$jd  reason: not valid java name */
        static /* synthetic */ float m576access$getSpacingD9Ej5fM$jd(androidx.compose.foundation.layout.Arrangement.Vertical r0) {
                float r0 = super.mo567getSpacingD9Ej5fM()
                return r0
        }

        void arrange(androidx.compose.ui.unit.Density r1, int r2, int[] r3, int[] r4);

        /* renamed from: getSpacing-D9Ej5fM */
        default float mo567getSpacingD9Ej5fM() {
                r1 = this;
                r0 = 0
                float r0 = (float) r0
                float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
                return r0
        }
    }

    static {
            androidx.compose.foundation.layout.Arrangement r0 = new androidx.compose.foundation.layout.Arrangement
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement.INSTANCE = r0
            androidx.compose.foundation.layout.Arrangement$Start$1 r0 = new androidx.compose.foundation.layout.Arrangement$Start$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
            androidx.compose.foundation.layout.Arrangement.Start = r0
            androidx.compose.foundation.layout.Arrangement$End$1 r0 = new androidx.compose.foundation.layout.Arrangement$End$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
            androidx.compose.foundation.layout.Arrangement.End = r0
            androidx.compose.foundation.layout.Arrangement$Top$1 r0 = new androidx.compose.foundation.layout.Arrangement$Top$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = (androidx.compose.foundation.layout.Arrangement.Vertical) r0
            androidx.compose.foundation.layout.Arrangement.Top = r0
            androidx.compose.foundation.layout.Arrangement$Bottom$1 r0 = new androidx.compose.foundation.layout.Arrangement$Bottom$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = (androidx.compose.foundation.layout.Arrangement.Vertical) r0
            androidx.compose.foundation.layout.Arrangement.Bottom = r0
            androidx.compose.foundation.layout.Arrangement$Center$1 r0 = new androidx.compose.foundation.layout.Arrangement$Center$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = (androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical) r0
            androidx.compose.foundation.layout.Arrangement.Center = r0
            androidx.compose.foundation.layout.Arrangement$SpaceEvenly$1 r0 = new androidx.compose.foundation.layout.Arrangement$SpaceEvenly$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = (androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical) r0
            androidx.compose.foundation.layout.Arrangement.SpaceEvenly = r0
            androidx.compose.foundation.layout.Arrangement$SpaceBetween$1 r0 = new androidx.compose.foundation.layout.Arrangement$SpaceBetween$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = (androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical) r0
            androidx.compose.foundation.layout.Arrangement.SpaceBetween = r0
            androidx.compose.foundation.layout.Arrangement$SpaceAround$1 r0 = new androidx.compose.foundation.layout.Arrangement$SpaceAround$1
            r0.<init>()
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = (androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical) r0
            androidx.compose.foundation.layout.Arrangement.SpaceAround = r0
            return
    }

    private Arrangement() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void forEachIndexed(int[] r5, boolean r6, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r7) {
            r4 = this;
            if (r6 != 0) goto L1a
            int r6 = r5.length
            r0 = 0
            r1 = r0
        L5:
            if (r0 >= r6) goto L30
            r2 = r5[r0]
            int r3 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r7.invoke(r1, r2)
            int r0 = r0 + 1
            r1 = r3
            goto L5
        L1a:
            int r6 = r5.length
            int r6 = r6 + (-1)
        L1d:
            r0 = -1
            if (r0 >= r6) goto L30
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r1 = r5[r6]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r7.invoke(r0, r1)
            int r6 = r6 + (-1)
            goto L1d
        L30:
            return
    }

    public static /* synthetic */ void getBottom$annotations() {
            return
    }

    public static /* synthetic */ void getCenter$annotations() {
            return
    }

    public static /* synthetic */ void getEnd$annotations() {
            return
    }

    public static /* synthetic */ void getSpaceAround$annotations() {
            return
    }

    public static /* synthetic */ void getSpaceBetween$annotations() {
            return
    }

    public static /* synthetic */ void getSpaceEvenly$annotations() {
            return
    }

    public static /* synthetic */ void getStart$annotations() {
            return
    }

    public static /* synthetic */ void getTop$annotations() {
            return
    }

    public final androidx.compose.foundation.layout.Arrangement.Horizontal aligned(androidx.compose.ui.Alignment.Horizontal r5) {
            r4 = this;
            androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
            r1 = 0
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.foundation.layout.Arrangement$aligned$1 r2 = new androidx.compose.foundation.layout.Arrangement$aligned$1
            r2.<init>(r5)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r5 = 0
            r3 = 1
            r0.<init>(r1, r3, r2, r5)
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.Vertical aligned(androidx.compose.ui.Alignment.Vertical r5) {
            r4 = this;
            androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
            r1 = 0
            float r2 = (float) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.layout.Arrangement$aligned$2 r3 = new androidx.compose.foundation.layout.Arrangement$aligned$2
            r3.<init>(r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r5 = 0
            r0.<init>(r2, r1, r3, r5)
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = (androidx.compose.foundation.layout.Arrangement.Vertical) r0
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.Vertical getBottom() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = androidx.compose.foundation.layout.Arrangement.Bottom
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical getCenter() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = androidx.compose.foundation.layout.Arrangement.Center
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.Horizontal getEnd() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.End
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical getSpaceAround() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = androidx.compose.foundation.layout.Arrangement.SpaceAround
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical getSpaceBetween() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = androidx.compose.foundation.layout.Arrangement.SpaceBetween
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical getSpaceEvenly() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.Horizontal getStart() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = androidx.compose.foundation.layout.Arrangement.Start
            return r0
    }

    public final androidx.compose.foundation.layout.Arrangement.Vertical getTop() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = androidx.compose.foundation.layout.Arrangement.Top
            return r0
    }

    public final void placeCenter$foundation_layout_release(int r6, int[] r7, int[] r8, boolean r9) {
            r5 = this;
            int r0 = r7.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r7[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r6 = r6 - r3
            float r6 = (float) r6
            r0 = 2
            float r0 = (float) r0
            float r6 = r6 / r0
            if (r9 != 0) goto L27
            int r9 = r7.length
            r0 = r1
        L15:
            if (r1 >= r9) goto L3a
            r2 = r7[r1]
            int r3 = r0 + 1
            int r4 = java.lang.Math.round(r6)
            r8[r0] = r4
            float r0 = (float) r2
            float r6 = r6 + r0
            int r1 = r1 + 1
            r0 = r3
            goto L15
        L27:
            int r9 = r7.length
            int r9 = r9 + (-1)
        L2a:
            r0 = -1
            if (r0 >= r9) goto L3a
            r0 = r7[r9]
            int r1 = java.lang.Math.round(r6)
            r8[r9] = r1
            float r0 = (float) r0
            float r6 = r6 + r0
            int r9 = r9 + (-1)
            goto L2a
        L3a:
            return
    }

    public final void placeLeftOrTop$foundation_layout_release(int[] r6, int[] r7, boolean r8) {
            r5 = this;
            r0 = 0
            if (r8 != 0) goto L13
            int r8 = r6.length
            r1 = r0
            r2 = r1
        L6:
            if (r0 >= r8) goto L21
            r3 = r6[r0]
            int r4 = r1 + 1
            r7[r1] = r2
            int r2 = r2 + r3
            int r0 = r0 + 1
            r1 = r4
            goto L6
        L13:
            int r8 = r6.length
            int r8 = r8 + (-1)
        L16:
            r1 = -1
            if (r1 >= r8) goto L21
            r1 = r6[r8]
            r7[r8] = r0
            int r0 = r0 + r1
            int r8 = r8 + (-1)
            goto L16
        L21:
            return
    }

    public final void placeRightOrBottom$foundation_layout_release(int r6, int[] r7, int[] r8, boolean r9) {
            r5 = this;
            int r0 = r7.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r7[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r6 = r6 - r3
            if (r9 != 0) goto L1e
            int r9 = r7.length
            r0 = r1
        L11:
            if (r1 >= r9) goto L2c
            r2 = r7[r1]
            int r3 = r0 + 1
            r8[r0] = r6
            int r6 = r6 + r2
            int r1 = r1 + 1
            r0 = r3
            goto L11
        L1e:
            int r9 = r7.length
            int r9 = r9 + (-1)
        L21:
            r0 = -1
            if (r0 >= r9) goto L2c
            r0 = r7[r9]
            r8[r9] = r6
            int r6 = r6 + r0
            int r9 = r9 + (-1)
            goto L21
        L2c:
            return
    }

    public final void placeSpaceAround$foundation_layout_release(int r7, int[] r8, int[] r9, boolean r10) {
            r6 = this;
            int r0 = r8.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r8[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r0 = r8.length
            r2 = 1
            if (r0 != 0) goto L12
            r0 = r2
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 != 0) goto L1b
            int r7 = r7 - r3
            float r7 = (float) r7
            int r0 = r8.length
            float r0 = (float) r0
            float r7 = r7 / r0
            goto L1c
        L1b:
            r7 = 0
        L1c:
            r0 = 2
            float r0 = (float) r0
            float r0 = r7 / r0
            if (r10 != 0) goto L37
            int r10 = r8.length
            r2 = r1
        L24:
            if (r1 >= r10) goto L4a
            r3 = r8[r1]
            int r4 = r2 + 1
            int r5 = java.lang.Math.round(r0)
            r9[r2] = r5
            float r2 = (float) r3
            float r2 = r2 + r7
            float r0 = r0 + r2
            int r1 = r1 + 1
            r2 = r4
            goto L24
        L37:
            int r10 = r8.length
            int r10 = r10 - r2
        L39:
            r1 = -1
            if (r1 >= r10) goto L4a
            r1 = r8[r10]
            int r2 = java.lang.Math.round(r0)
            r9[r10] = r2
            float r1 = (float) r1
            float r1 = r1 + r7
            float r0 = r0 + r1
            int r10 = r10 + (-1)
            goto L39
        L4a:
            return
    }

    public final void placeSpaceBetween$foundation_layout_release(int r7, int[] r8, int[] r9, boolean r10) {
            r6 = this;
            int r0 = r8.length
            if (r0 != 0) goto L4
            return
        L4:
            int r0 = r8.length
            r1 = 0
            r2 = r1
            r3 = r2
        L8:
            if (r2 >= r0) goto L10
            r4 = r8[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L8
        L10:
            int r0 = kotlin.collections.ArraysKt.getLastIndex(r8)
            r2 = 1
            int r0 = java.lang.Math.max(r0, r2)
            int r7 = r7 - r3
            float r7 = (float) r7
            float r0 = (float) r0
            float r7 = r7 / r0
            if (r10 == 0) goto L24
            int r0 = r8.length
            if (r0 != r2) goto L24
            r0 = r7
            goto L25
        L24:
            r0 = 0
        L25:
            if (r10 != 0) goto L3c
            int r10 = r8.length
            r2 = r1
        L29:
            if (r1 >= r10) goto L4f
            r3 = r8[r1]
            int r4 = r2 + 1
            int r5 = java.lang.Math.round(r0)
            r9[r2] = r5
            float r2 = (float) r3
            float r2 = r2 + r7
            float r0 = r0 + r2
            int r1 = r1 + 1
            r2 = r4
            goto L29
        L3c:
            int r10 = r8.length
            int r10 = r10 - r2
        L3e:
            r1 = -1
            if (r1 >= r10) goto L4f
            r1 = r8[r10]
            int r2 = java.lang.Math.round(r0)
            r9[r10] = r2
            float r1 = (float) r1
            float r1 = r1 + r7
            float r0 = r0 + r1
            int r10 = r10 + (-1)
            goto L3e
        L4f:
            return
    }

    public final void placeSpaceEvenly$foundation_layout_release(int r7, int[] r8, int[] r9, boolean r10) {
            r6 = this;
            int r0 = r8.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r8[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r7 = r7 - r3
            float r7 = (float) r7
            int r0 = r8.length
            int r0 = r0 + 1
            float r0 = (float) r0
            float r7 = r7 / r0
            if (r10 != 0) goto L2b
            int r10 = r8.length
            r2 = r7
            r0 = r1
        L18:
            if (r1 >= r10) goto L40
            r3 = r8[r1]
            int r4 = r0 + 1
            int r5 = java.lang.Math.round(r2)
            r9[r0] = r5
            float r0 = (float) r3
            float r0 = r0 + r7
            float r2 = r2 + r0
            int r1 = r1 + 1
            r0 = r4
            goto L18
        L2b:
            int r10 = r8.length
            int r10 = r10 + (-1)
            r0 = r7
        L2f:
            r1 = -1
            if (r1 >= r10) goto L40
            r1 = r8[r10]
            int r2 = java.lang.Math.round(r0)
            r9[r10] = r2
            float r1 = (float) r1
            float r1 = r1 + r7
            float r0 = r0 + r1
            int r10 = r10 + (-1)
            goto L2f
        L40:
            return
    }

    /* renamed from: spacedBy-0680j_4  reason: not valid java name */
    public final androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical m561spacedBy0680j_4(float r5) {
            r4 = this;
            androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
            androidx.compose.foundation.layout.Arrangement$spacedBy$1 r1 = androidx.compose.foundation.layout.Arrangement$spacedBy$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = 0
            r3 = 1
            r0.<init>(r5, r3, r1, r2)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r0 = (androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical) r0
            return r0
    }

    /* renamed from: spacedBy-D5KLDUw  reason: not valid java name */
    public final androidx.compose.foundation.layout.Arrangement.Horizontal m562spacedByD5KLDUw(float r4, androidx.compose.ui.Alignment.Horizontal r5) {
            r3 = this;
            androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
            androidx.compose.foundation.layout.Arrangement$spacedBy$2 r1 = new androidx.compose.foundation.layout.Arrangement$spacedBy$2
            r1.<init>(r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r5 = 0
            r2 = 1
            r0.<init>(r4, r2, r1, r5)
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r0
            return r0
    }

    /* renamed from: spacedBy-D5KLDUw  reason: not valid java name */
    public final androidx.compose.foundation.layout.Arrangement.Vertical m563spacedByD5KLDUw(float r4, androidx.compose.ui.Alignment.Vertical r5) {
            r3 = this;
            androidx.compose.foundation.layout.Arrangement$SpacedAligned r0 = new androidx.compose.foundation.layout.Arrangement$SpacedAligned
            androidx.compose.foundation.layout.Arrangement$spacedBy$3 r1 = new androidx.compose.foundation.layout.Arrangement$spacedBy$3
            r1.<init>(r5)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r5 = 0
            r2 = 0
            r0.<init>(r4, r2, r1, r5)
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = (androidx.compose.foundation.layout.Arrangement.Vertical) r0
            return r0
    }
}
