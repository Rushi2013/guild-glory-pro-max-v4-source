package androidx.activity;
/* compiled from: ActivityViewModelLazy.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ActivityViewModelLazyKt$viewModels$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0<androidx.lifecycle.viewmodel.CreationExtras> {
    final /* synthetic */ androidx.activity.ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt$viewModels$2(androidx.activity.ComponentActivity r1) {
            r0 = this;
            r0.$this_viewModels = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final androidx.lifecycle.viewmodel.CreationExtras invoke() {
            r1 = this;
            androidx.activity.ComponentActivity r0 = r1.$this_viewModels
            androidx.lifecycle.viewmodel.CreationExtras r0 = r0.getDefaultViewModelCreationExtras()
            return r0
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ androidx.lifecycle.viewmodel.CreationExtras invoke() {
            r1 = this;
            androidx.lifecycle.viewmodel.CreationExtras r0 = r1.invoke()
            return r0
    }
}
