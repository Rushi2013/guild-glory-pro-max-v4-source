package androidx.compose.ui.layout;
/* compiled from: ContentScale.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/ContentScale;", "", "computeScaleFactor", "Landroidx/compose/ui/layout/ScaleFactor;", "srcSize", "Landroidx/compose/ui/geometry/Size;", "dstSize", "computeScaleFactor-H7hwNQA", "(JJ)J", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ContentScale {
    public static final androidx.compose.ui.layout.ContentScale.Companion Companion = null;

    /* compiled from: ContentScale.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0007R\u001c\u0010\u0014\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0007R\u001c\u0010\u0017\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0002\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/layout/ContentScale$Companion;", "", "()V", "Crop", "Landroidx/compose/ui/layout/ContentScale;", "getCrop$annotations", "getCrop", "()Landroidx/compose/ui/layout/ContentScale;", "FillBounds", "getFillBounds$annotations", "getFillBounds", "FillHeight", "getFillHeight$annotations", "getFillHeight", "FillWidth", "getFillWidth$annotations", "getFillWidth", "Fit", "getFit$annotations", "getFit", "Inside", "getInside$annotations", "getInside", "None", "Landroidx/compose/ui/layout/FixedScale;", "getNone$annotations", "getNone", "()Landroidx/compose/ui/layout/FixedScale;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.layout.ContentScale.Companion $$INSTANCE = null;
        private static final androidx.compose.ui.layout.ContentScale Crop = null;
        private static final androidx.compose.ui.layout.ContentScale FillBounds = null;
        private static final androidx.compose.ui.layout.ContentScale FillHeight = null;
        private static final androidx.compose.ui.layout.ContentScale FillWidth = null;
        private static final androidx.compose.ui.layout.ContentScale Fit = null;
        private static final androidx.compose.ui.layout.ContentScale Inside = null;
        private static final androidx.compose.ui.layout.FixedScale None = null;

        static {
                androidx.compose.ui.layout.ContentScale$Companion r0 = new androidx.compose.ui.layout.ContentScale$Companion
                r0.<init>()
                androidx.compose.ui.layout.ContentScale.Companion.$$INSTANCE = r0
                androidx.compose.ui.layout.ContentScale$Companion$Crop$1 r0 = new androidx.compose.ui.layout.ContentScale$Companion$Crop$1
                r0.<init>()
                androidx.compose.ui.layout.ContentScale r0 = (androidx.compose.ui.layout.ContentScale) r0
                androidx.compose.ui.layout.ContentScale.Companion.Crop = r0
                androidx.compose.ui.layout.ContentScale$Companion$Fit$1 r0 = new androidx.compose.ui.layout.ContentScale$Companion$Fit$1
                r0.<init>()
                androidx.compose.ui.layout.ContentScale r0 = (androidx.compose.ui.layout.ContentScale) r0
                androidx.compose.ui.layout.ContentScale.Companion.Fit = r0
                androidx.compose.ui.layout.ContentScale$Companion$FillHeight$1 r0 = new androidx.compose.ui.layout.ContentScale$Companion$FillHeight$1
                r0.<init>()
                androidx.compose.ui.layout.ContentScale r0 = (androidx.compose.ui.layout.ContentScale) r0
                androidx.compose.ui.layout.ContentScale.Companion.FillHeight = r0
                androidx.compose.ui.layout.ContentScale$Companion$FillWidth$1 r0 = new androidx.compose.ui.layout.ContentScale$Companion$FillWidth$1
                r0.<init>()
                androidx.compose.ui.layout.ContentScale r0 = (androidx.compose.ui.layout.ContentScale) r0
                androidx.compose.ui.layout.ContentScale.Companion.FillWidth = r0
                androidx.compose.ui.layout.ContentScale$Companion$Inside$1 r0 = new androidx.compose.ui.layout.ContentScale$Companion$Inside$1
                r0.<init>()
                androidx.compose.ui.layout.ContentScale r0 = (androidx.compose.ui.layout.ContentScale) r0
                androidx.compose.ui.layout.ContentScale.Companion.Inside = r0
                androidx.compose.ui.layout.FixedScale r0 = new androidx.compose.ui.layout.FixedScale
                r1 = 1065353216(0x3f800000, float:1.0)
                r0.<init>(r1)
                androidx.compose.ui.layout.ContentScale.Companion.None = r0
                androidx.compose.ui.layout.ContentScale$Companion$FillBounds$1 r0 = new androidx.compose.ui.layout.ContentScale$Companion$FillBounds$1
                r0.<init>()
                androidx.compose.ui.layout.ContentScale r0 = (androidx.compose.ui.layout.ContentScale) r0
                androidx.compose.ui.layout.ContentScale.Companion.FillBounds = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getCrop$annotations() {
                return
        }

        public static /* synthetic */ void getFillBounds$annotations() {
                return
        }

        public static /* synthetic */ void getFillHeight$annotations() {
                return
        }

        public static /* synthetic */ void getFillWidth$annotations() {
                return
        }

        public static /* synthetic */ void getFit$annotations() {
                return
        }

        public static /* synthetic */ void getInside$annotations() {
                return
        }

        public static /* synthetic */ void getNone$annotations() {
                return
        }

        public final androidx.compose.ui.layout.ContentScale getCrop() {
                r1 = this;
                androidx.compose.ui.layout.ContentScale r0 = androidx.compose.ui.layout.ContentScale.Companion.Crop
                return r0
        }

        public final androidx.compose.ui.layout.ContentScale getFillBounds() {
                r1 = this;
                androidx.compose.ui.layout.ContentScale r0 = androidx.compose.ui.layout.ContentScale.Companion.FillBounds
                return r0
        }

        public final androidx.compose.ui.layout.ContentScale getFillHeight() {
                r1 = this;
                androidx.compose.ui.layout.ContentScale r0 = androidx.compose.ui.layout.ContentScale.Companion.FillHeight
                return r0
        }

        public final androidx.compose.ui.layout.ContentScale getFillWidth() {
                r1 = this;
                androidx.compose.ui.layout.ContentScale r0 = androidx.compose.ui.layout.ContentScale.Companion.FillWidth
                return r0
        }

        public final androidx.compose.ui.layout.ContentScale getFit() {
                r1 = this;
                androidx.compose.ui.layout.ContentScale r0 = androidx.compose.ui.layout.ContentScale.Companion.Fit
                return r0
        }

        public final androidx.compose.ui.layout.ContentScale getInside() {
                r1 = this;
                androidx.compose.ui.layout.ContentScale r0 = androidx.compose.ui.layout.ContentScale.Companion.Inside
                return r0
        }

        public final androidx.compose.ui.layout.FixedScale getNone() {
                r1 = this;
                androidx.compose.ui.layout.FixedScale r0 = androidx.compose.ui.layout.ContentScale.Companion.None
                return r0
        }
    }

    static {
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion.$$INSTANCE
            androidx.compose.ui.layout.ContentScale.Companion = r0
            return
    }

    /* renamed from: computeScaleFactor-H7hwNQA  reason: not valid java name */
    long mo5166computeScaleFactorH7hwNQA(long r1, long r3);
}
