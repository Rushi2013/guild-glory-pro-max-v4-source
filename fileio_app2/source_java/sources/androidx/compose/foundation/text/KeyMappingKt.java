package androidx.compose.foundation.text;
/* compiled from: KeyMapping.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"defaultKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "getDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "commonKeyMapping", "shortcutModifier", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/KeyEvent;", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyMappingKt {
    private static final androidx.compose.foundation.text.KeyMapping defaultKeyMapping = null;

    static {
            androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1 r0 = androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.text.KeyMapping r0 = commonKeyMapping(r0)
            androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1 r1 = new androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$2$1
            r1.<init>(r0)
            androidx.compose.foundation.text.KeyMapping r1 = (androidx.compose.foundation.text.KeyMapping) r1
            androidx.compose.foundation.text.KeyMappingKt.defaultKeyMapping = r1
            return
    }

    public static final androidx.compose.foundation.text.KeyMapping commonKeyMapping(kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.key.KeyEvent, java.lang.Boolean> r1) {
            androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1 r0 = new androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1
            r0.<init>(r1)
            androidx.compose.foundation.text.KeyMapping r0 = (androidx.compose.foundation.text.KeyMapping) r0
            return r0
    }

    public static final androidx.compose.foundation.text.KeyMapping getDefaultKeyMapping() {
            androidx.compose.foundation.text.KeyMapping r0 = androidx.compose.foundation.text.KeyMappingKt.defaultKeyMapping
            return r0
    }
}
