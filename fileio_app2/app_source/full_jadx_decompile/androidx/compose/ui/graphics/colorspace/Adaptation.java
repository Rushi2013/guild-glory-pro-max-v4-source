package androidx.compose.ui.graphics.colorspace;
/* compiled from: Adaptation.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0005\b&\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Adaptation;", "", "transform", "", "([F)V", "getTransform$ui_graphics_release", "()[F", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class Adaptation {
    private static final androidx.compose.ui.graphics.colorspace.Adaptation Bradford = null;
    private static final androidx.compose.ui.graphics.colorspace.Adaptation Ciecat02 = null;
    public static final androidx.compose.ui.graphics.colorspace.Adaptation.Companion Companion = null;
    private static final androidx.compose.ui.graphics.colorspace.Adaptation VonKries = null;
    private final float[] transform;

    /* compiled from: Adaptation.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/Adaptation$Companion;", "", "()V", "Bradford", "Landroidx/compose/ui/graphics/colorspace/Adaptation;", "getBradford", "()Landroidx/compose/ui/graphics/colorspace/Adaptation;", "Ciecat02", "getCiecat02", "VonKries", "getVonKries", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.graphics.colorspace.Adaptation getBradford() {
                r1 = this;
                androidx.compose.ui.graphics.colorspace.Adaptation r0 = androidx.compose.ui.graphics.colorspace.Adaptation.access$getBradford$cp()
                return r0
        }

        public final androidx.compose.ui.graphics.colorspace.Adaptation getCiecat02() {
                r1 = this;
                androidx.compose.ui.graphics.colorspace.Adaptation r0 = androidx.compose.ui.graphics.colorspace.Adaptation.access$getCiecat02$cp()
                return r0
        }

        public final androidx.compose.ui.graphics.colorspace.Adaptation getVonKries() {
                r1 = this;
                androidx.compose.ui.graphics.colorspace.Adaptation r0 = androidx.compose.ui.graphics.colorspace.Adaptation.access$getVonKries$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.colorspace.Adaptation$Companion r0 = new androidx.compose.ui.graphics.colorspace.Adaptation$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.colorspace.Adaptation.Companion = r0
            r0 = 9
            float[] r1 = new float[r0]
            r1 = {x0036: FILL_ARRAY_DATA  , data: [1063593286, -1086321381, 1025463707, 1049126293, 1071338488, -1114879558, -1104853493, 1024873149, 1065601519} // fill-array
            androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1 r2 = new androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Bradford$1
            r2.<init>(r1)
            androidx.compose.ui.graphics.colorspace.Adaptation r2 = (androidx.compose.ui.graphics.colorspace.Adaptation) r2
            androidx.compose.ui.graphics.colorspace.Adaptation.Bradford = r2
            float[] r1 = new float[r0]
            r1 = {x004c: FILL_ARRAY_DATA  , data: [1053617218, -1100498128, 0, 1060447558, 1066740021, 0, -1113227337, 1027289068, 1063981175} // fill-array
            androidx.compose.ui.graphics.colorspace.Adaptation$Companion$VonKries$1 r2 = new androidx.compose.ui.graphics.colorspace.Adaptation$Companion$VonKries$1
            r2.<init>(r1)
            androidx.compose.ui.graphics.colorspace.Adaptation r2 = (androidx.compose.ui.graphics.colorspace.Adaptation) r2
            androidx.compose.ui.graphics.colorspace.Adaptation.VonKries = r2
            float[] r0 = new float[r0]
            r0 = {x0062: FILL_ARRAY_DATA  , data: [1060870344, -1087103199, 994352038, 1054602376, 1071204270, 1012847241, -1104786384, 1002955394, 1065074714} // fill-array
            androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Ciecat02$1 r1 = new androidx.compose.ui.graphics.colorspace.Adaptation$Companion$Ciecat02$1
            r1.<init>(r0)
            androidx.compose.ui.graphics.colorspace.Adaptation r1 = (androidx.compose.ui.graphics.colorspace.Adaptation) r1
            androidx.compose.ui.graphics.colorspace.Adaptation.Ciecat02 = r1
            return
    }

    private Adaptation(float[] r1) {
            r0 = this;
            r0.<init>()
            r0.transform = r1
            return
    }

    public /* synthetic */ Adaptation(float[] r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.colorspace.Adaptation access$getBradford$cp() {
            androidx.compose.ui.graphics.colorspace.Adaptation r0 = androidx.compose.ui.graphics.colorspace.Adaptation.Bradford
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.colorspace.Adaptation access$getCiecat02$cp() {
            androidx.compose.ui.graphics.colorspace.Adaptation r0 = androidx.compose.ui.graphics.colorspace.Adaptation.Ciecat02
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.colorspace.Adaptation access$getVonKries$cp() {
            androidx.compose.ui.graphics.colorspace.Adaptation r0 = androidx.compose.ui.graphics.colorspace.Adaptation.VonKries
            return r0
    }

    public final float[] getTransform$ui_graphics_release() {
            r1 = this;
            float[] r0 = r1.transform
            return r0
    }
}
