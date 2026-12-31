package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\"5\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018G@GX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b*\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"<set-?>", "", "testTagsAsResourceId", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "getTestTagsAsResourceId$annotations", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "getTestTagsAsResourceId$delegate", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/Object;", "getTestTagsAsResourceId", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", "setTestTagsAsResourceId", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Z)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsProperties_androidKt {
    static final /* synthetic */ kotlin.reflect.KProperty<java.lang.Object>[] $$delegatedProperties = null;

    static {
            r0 = 1
            kotlin.reflect.KProperty[] r1 = new kotlin.reflect.KProperty[r0]
            kotlin.jvm.internal.MutablePropertyReference1Impl r2 = new kotlin.jvm.internal.MutablePropertyReference1Impl
            java.lang.String r3 = "testTagsAsResourceId"
            java.lang.String r4 = "getTestTagsAsResourceId(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"
            java.lang.Class<androidx.compose.ui.semantics.SemanticsProperties_androidKt> r5 = androidx.compose.ui.semantics.SemanticsProperties_androidKt.class
            r2.<init>(r5, r3, r4, r0)
            kotlin.jvm.internal.MutablePropertyReference1 r2 = (kotlin.jvm.internal.MutablePropertyReference1) r2
            kotlin.reflect.KMutableProperty1 r0 = kotlin.jvm.internal.Reflection.mutableProperty1(r2)
            r2 = 0
            r1[r2] = r0
            androidx.compose.ui.semantics.SemanticsProperties_androidKt.$$delegatedProperties = r1
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid r0 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid.INSTANCE
            r0.getTestTagsAsResourceId()
            return
    }

    public static final boolean getTestTagsAsResourceId(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid r0 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTestTagsAsResourceId()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsProperties_androidKt.$$delegatedProperties
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r3 = r0.getValue(r3, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            return r3
    }

    public static /* synthetic */ void getTestTagsAsResourceId$annotations(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            return
    }

    private static java.lang.Object getTestTagsAsResourceId$delegate(androidx.compose.ui.semantics.SemanticsPropertyReceiver r0) {
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid r0 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTestTagsAsResourceId()
            return r0
    }

    public static final void setTestTagsAsResourceId(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3, boolean r4) {
            androidx.compose.ui.semantics.SemanticsPropertiesAndroid r0 = androidx.compose.ui.semantics.SemanticsPropertiesAndroid.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getTestTagsAsResourceId()
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = androidx.compose.ui.semantics.SemanticsProperties_androidKt.$$delegatedProperties
            r2 = 0
            r1 = r1[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.setValue(r3, r1, r4)
            return
    }
}
