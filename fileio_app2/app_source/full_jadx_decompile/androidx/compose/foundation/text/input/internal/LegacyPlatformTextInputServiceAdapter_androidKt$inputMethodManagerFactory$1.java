package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<android.view.View, androidx.compose.foundation.text.input.internal.InputMethodManagerImpl> {
    public static final androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 r0 = new androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1
            r0.<init>()
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1.INSTANCE = r0
            return
    }

    LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1() {
            r6 = this;
            java.lang.Class<androidx.compose.foundation.text.input.internal.InputMethodManagerImpl> r2 = androidx.compose.foundation.text.input.internal.InputMethodManagerImpl.class
            java.lang.String r4 = "<init>(Landroid/view/View;)V"
            r5 = 0
            r1 = 1
            java.lang.String r3 = "<init>"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final androidx.compose.foundation.text.input.internal.InputMethodManagerImpl invoke2(android.view.View r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.InputMethodManagerImpl r0 = new androidx.compose.foundation.text.input.internal.InputMethodManagerImpl
            r0.<init>(r2)
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.input.internal.InputMethodManagerImpl invoke(android.view.View r1) {
            r0 = this;
            android.view.View r1 = (android.view.View) r1
            androidx.compose.foundation.text.input.internal.InputMethodManagerImpl r1 = r0.invoke2(r1)
            return r1
    }
}
