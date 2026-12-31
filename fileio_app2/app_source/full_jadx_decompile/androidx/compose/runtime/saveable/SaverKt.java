package androidx.compose.runtime.saveable;
/* compiled from: Saver.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aw\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0001\"\u0004\b\u0000\u0010\u0004\"\b\b\u0001\u0010\u0005*\u00020\u00022.\u0010\u0006\u001a*\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0006\u0012\u0004\u0018\u0001H\u00050\u0007¢\u0006\u0002\b\f2#\u0010\r\u001a\u001f\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0006\u0012\u0004\u0018\u0001H\u00040\u000e\u001a\u0018\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0010\"\u001c\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"AutoSaver", "Landroidx/compose/runtime/saveable/Saver;", "", "Saver", "Original", "Saveable", "save", "Lkotlin/Function2;", "Landroidx/compose/runtime/saveable/SaverScope;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/ExtensionFunctionType;", "restore", "Lkotlin/Function1;", "autoSaver", "T", "runtime-saveable_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SaverKt {
    private static final androidx.compose.runtime.saveable.Saver<java.lang.Object, java.lang.Object> AutoSaver = null;

    static {
            androidx.compose.runtime.saveable.SaverKt$AutoSaver$1 r0 = androidx.compose.runtime.saveable.SaverKt$AutoSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.runtime.saveable.SaverKt$AutoSaver$2 r1 = androidx.compose.runtime.saveable.SaverKt$AutoSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = Saver(r0, r1)
            androidx.compose.runtime.saveable.SaverKt.AutoSaver = r0
            return
    }

    public static final <Original, Saveable> androidx.compose.runtime.saveable.Saver<Original, Saveable> Saver(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.saveable.SaverScope, ? super Original, ? extends Saveable> r1, kotlin.jvm.functions.Function1<? super Saveable, ? extends Original> r2) {
            androidx.compose.runtime.saveable.SaverKt$Saver$1 r0 = new androidx.compose.runtime.saveable.SaverKt$Saver$1
            r0.<init>(r1, r2)
            androidx.compose.runtime.saveable.Saver r0 = (androidx.compose.runtime.saveable.Saver) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.saveable.Saver<T, java.lang.Object> autoSaver() {
            androidx.compose.runtime.saveable.Saver<java.lang.Object, java.lang.Object> r0 = androidx.compose.runtime.saveable.SaverKt.AutoSaver
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            return r0
    }
}
