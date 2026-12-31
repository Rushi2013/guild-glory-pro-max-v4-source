package androidx.activity.result;
/* compiled from: ActivityResultCaller.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B/\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0004H\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u001b"}, d2 = {"Landroidx/activity/result/ActivityResultCallerLauncher;", "I", "O", "Landroidx/activity/result/ActivityResultLauncher;", "", "launcher", "callerContract", "Landroidx/activity/result/contract/ActivityResultContract;", "callerInput", "(Landroidx/activity/result/ActivityResultLauncher;Landroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;)V", "getCallerContract", "()Landroidx/activity/result/contract/ActivityResultContract;", "getCallerInput", "()Ljava/lang/Object;", "Ljava/lang/Object;", "contract", "getContract", "resultContract", "getResultContract", "resultContract$delegate", "Lkotlin/Lazy;", "launch", "input", "options", "Landroidx/core/app/ActivityOptionsCompat;", "(Lkotlin/Unit;Landroidx/core/app/ActivityOptionsCompat;)V", "unregister", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ActivityResultCallerLauncher<I, O> extends androidx.activity.result.ActivityResultLauncher<kotlin.Unit> {
    private final androidx.activity.result.contract.ActivityResultContract<I, O> callerContract;
    private final I callerInput;
    private final androidx.activity.result.contract.ActivityResultContract<kotlin.Unit, O> contract;
    private final androidx.activity.result.ActivityResultLauncher<I> launcher;
    private final kotlin.Lazy resultContract$delegate;

    public ActivityResultCallerLauncher(androidx.activity.result.ActivityResultLauncher<I> r2, androidx.activity.result.contract.ActivityResultContract<I, O> r3, I r4) {
            r1 = this;
            java.lang.String r0 = "launcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "callerContract"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>()
            r1.launcher = r2
            r1.callerContract = r3
            r1.callerInput = r4
            androidx.activity.result.ActivityResultCallerLauncher$resultContract$2 r2 = new androidx.activity.result.ActivityResultCallerLauncher$resultContract$2
            r2.<init>(r1)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2)
            r1.resultContract$delegate = r2
            androidx.activity.result.contract.ActivityResultContract r2 = r1.getResultContract()
            r1.contract = r2
            return
    }

    private final androidx.activity.result.contract.ActivityResultContract<kotlin.Unit, O> getResultContract() {
            r1 = this;
            kotlin.Lazy r0 = r1.resultContract$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.activity.result.contract.ActivityResultContract r0 = (androidx.activity.result.contract.ActivityResultContract) r0
            return r0
    }

    public final androidx.activity.result.contract.ActivityResultContract<I, O> getCallerContract() {
            r1 = this;
            androidx.activity.result.contract.ActivityResultContract<I, O> r0 = r1.callerContract
            return r0
    }

    public final I getCallerInput() {
            r1 = this;
            I r0 = r1.callerInput
            return r0
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public androidx.activity.result.contract.ActivityResultContract<kotlin.Unit, ?> getContract() {
            r1 = this;
            androidx.activity.result.contract.ActivityResultContract<kotlin.Unit, O> r0 = r1.contract
            return r0
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public /* bridge */ /* synthetic */ void launch(kotlin.Unit r1, androidx.core.app.ActivityOptionsCompat r2) {
            r0 = this;
            kotlin.Unit r1 = (kotlin.Unit) r1
            r0.launch2(r1, r2)
            return
    }

    /* renamed from: launch  reason: avoid collision after fix types in other method */
    public void launch2(kotlin.Unit r2, androidx.core.app.ActivityOptionsCompat r3) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.activity.result.ActivityResultLauncher<I> r2 = r1.launcher
            I r0 = r1.callerInput
            r2.launch(r0, r3)
            return
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public void unregister() {
            r1 = this;
            androidx.activity.result.ActivityResultLauncher<I> r0 = r1.launcher
            r0.unregister()
            return
    }
}
