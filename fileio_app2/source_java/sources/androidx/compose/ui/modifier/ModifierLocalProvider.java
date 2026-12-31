package androidx.compose.ui.modifier;
/* compiled from: ModifierLocalProvider.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocalProvider;", "T", "Landroidx/compose/ui/Modifier$Element;", "key", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "getKey", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "value", "getValue", "()Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ModifierLocalProvider<T> extends androidx.compose.ui.Modifier.Element {

    /* compiled from: ModifierLocalProvider.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static <T> boolean all(androidx.compose.ui.modifier.ModifierLocalProvider<T> r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.modifier.ModifierLocalProvider.access$all$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static <T> boolean any(androidx.compose.ui.modifier.ModifierLocalProvider<T> r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.modifier.ModifierLocalProvider.access$any$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static <T, R> R foldIn(androidx.compose.ui.modifier.ModifierLocalProvider<T> r0, R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.modifier.ModifierLocalProvider.access$foldIn$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static <T, R> R foldOut(androidx.compose.ui.modifier.ModifierLocalProvider<T> r0, R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.modifier.ModifierLocalProvider.access$foldOut$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static <T> androidx.compose.ui.Modifier then(androidx.compose.ui.modifier.ModifierLocalProvider<T> r0, androidx.compose.ui.Modifier r1) {
                androidx.compose.ui.Modifier r0 = androidx.compose.ui.modifier.ModifierLocalProvider.access$then$jd(r0, r1)
                return r0
        }
    }

    static /* synthetic */ boolean access$all$jd(androidx.compose.ui.modifier.ModifierLocalProvider r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.all(r1)
            return r0
    }

    static /* synthetic */ boolean access$any$jd(androidx.compose.ui.modifier.ModifierLocalProvider r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.any(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldIn$jd(androidx.compose.ui.modifier.ModifierLocalProvider r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldIn(r1, r2)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldOut$jd(androidx.compose.ui.modifier.ModifierLocalProvider r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldOut(r1, r2)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$then$jd(androidx.compose.ui.modifier.ModifierLocalProvider r0, androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.Modifier r0 = super.then(r1)
            return r0
    }

    androidx.compose.ui.modifier.ProvidableModifierLocal<T> getKey();

    T getValue();
}
