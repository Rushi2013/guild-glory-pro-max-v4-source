package androidx.compose.ui.semantics;
/* compiled from: SemanticsModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u00038VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsModifier;", "Landroidx/compose/ui/Modifier$Element;", "id", "", "getId$annotations", "()V", "getId", "()I", "semanticsConfiguration", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "getSemanticsConfiguration", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface SemanticsModifier extends androidx.compose.ui.Modifier.Element {

    /* compiled from: SemanticsModifier.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static boolean all(androidx.compose.ui.semantics.SemanticsModifier r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.semantics.SemanticsModifier.access$all$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static boolean any(androidx.compose.ui.semantics.SemanticsModifier r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.semantics.SemanticsModifier.access$any$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static <R> R foldIn(androidx.compose.ui.semantics.SemanticsModifier r0, R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsModifier.access$foldIn$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static <R> R foldOut(androidx.compose.ui.semantics.SemanticsModifier r0, R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsModifier.access$foldOut$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static int getId(androidx.compose.ui.semantics.SemanticsModifier r0) {
                int r0 = androidx.compose.ui.semantics.SemanticsModifier.access$getId$jd(r0)
                return r0
        }

        @kotlin.Deprecated(message = "SemanticsModifier.id is now unused and has been set to a fixed value. Retrieve the id from LayoutInfo instead.", replaceWith = @kotlin.ReplaceWith(expression = "", imports = {}))
        public static /* synthetic */ void getId$annotations() {
                return
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.Modifier then(androidx.compose.ui.semantics.SemanticsModifier r0, androidx.compose.ui.Modifier r1) {
                androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifier.access$then$jd(r0, r1)
                return r0
        }
    }

    static /* synthetic */ boolean access$all$jd(androidx.compose.ui.semantics.SemanticsModifier r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.all(r1)
            return r0
    }

    static /* synthetic */ boolean access$any$jd(androidx.compose.ui.semantics.SemanticsModifier r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.any(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldIn$jd(androidx.compose.ui.semantics.SemanticsModifier r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldIn(r1, r2)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldOut$jd(androidx.compose.ui.semantics.SemanticsModifier r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldOut(r1, r2)
            return r0
    }

    static /* synthetic */ int access$getId$jd(androidx.compose.ui.semantics.SemanticsModifier r0) {
            int r0 = super.getId()
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$then$jd(androidx.compose.ui.semantics.SemanticsModifier r0, androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.Modifier r0 = super.then(r1)
            return r0
    }

    default int getId() {
            r1 = this;
            r0 = -1
            return r0
    }

    androidx.compose.ui.semantics.SemanticsConfiguration getSemanticsConfiguration();
}
