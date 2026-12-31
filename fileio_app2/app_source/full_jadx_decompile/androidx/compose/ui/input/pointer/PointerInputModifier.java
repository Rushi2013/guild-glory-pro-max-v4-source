package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputModifier;", "Landroidx/compose/ui/Modifier$Element;", "pointerInputFilter", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "getPointerInputFilter", "()Landroidx/compose/ui/input/pointer/PointerInputFilter;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PointerInputModifier extends androidx.compose.ui.Modifier.Element {

    /* compiled from: PointerEvent.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static boolean all(androidx.compose.ui.input.pointer.PointerInputModifier r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.input.pointer.PointerInputModifier.access$all$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static boolean any(androidx.compose.ui.input.pointer.PointerInputModifier r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.input.pointer.PointerInputModifier.access$any$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static <R> R foldIn(androidx.compose.ui.input.pointer.PointerInputModifier r0, R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.input.pointer.PointerInputModifier.access$foldIn$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static <R> R foldOut(androidx.compose.ui.input.pointer.PointerInputModifier r0, R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.input.pointer.PointerInputModifier.access$foldOut$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.Modifier then(androidx.compose.ui.input.pointer.PointerInputModifier r0, androidx.compose.ui.Modifier r1) {
                androidx.compose.ui.Modifier r0 = androidx.compose.ui.input.pointer.PointerInputModifier.access$then$jd(r0, r1)
                return r0
        }
    }

    static /* synthetic */ boolean access$all$jd(androidx.compose.ui.input.pointer.PointerInputModifier r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.all(r1)
            return r0
    }

    static /* synthetic */ boolean access$any$jd(androidx.compose.ui.input.pointer.PointerInputModifier r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.any(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldIn$jd(androidx.compose.ui.input.pointer.PointerInputModifier r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldIn(r1, r2)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldOut$jd(androidx.compose.ui.input.pointer.PointerInputModifier r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldOut(r1, r2)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$then$jd(androidx.compose.ui.input.pointer.PointerInputModifier r0, androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.Modifier r0 = super.then(r1)
            return r0
    }

    androidx.compose.ui.input.pointer.PointerInputFilter getPointerInputFilter();
}
