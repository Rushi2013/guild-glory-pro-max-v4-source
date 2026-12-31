package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertiesAndroid;", "", "()V", "TestTagsAsResourceId", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "getTestTagsAsResourceId$annotations", "getTestTagsAsResourceId", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsPropertiesAndroid {
    public static final int $stable = 0;
    public static final androidx.compose.ui.semantics.SemanticsPropertiesAndroid INSTANCE = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> TestTagsAsResourceId = null;

    static {
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid r0 = new androidx.compose.ui.semantics.SemanticsPropertiesAndroid
            r0.<init>()
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid.INSTANCE = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid$TestTagsAsResourceId$1 r1 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid$TestTagsAsResourceId$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.String r2 = "TestTagsAsResourceId"
            r3 = 0
            r0.<init>(r2, r3, r1)
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid.TestTagsAsResourceId = r0
            r0 = 8
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid.$stable = r0
            return
    }

    private SemanticsPropertiesAndroid() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getTestTagsAsResourceId$annotations() {
            return
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> getTestTagsAsResourceId() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> r0 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid.TestTagsAsResourceId
            return r0
    }
}
