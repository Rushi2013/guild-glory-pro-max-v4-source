.class public final Lcom/nexvo/mods/MainActivity;
.super Landroidx/activity/ComponentActivity;
.source "MainActivity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/nexvo/mods/MainActivity;",
        "Landroidx/activity/ComponentActivity;",
        "<init>",
        "()V",
        "onCreate",
        "",
        "savedInstanceState",
        "Landroid/os/Bundle;",
        "app_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I

.field public static appCtx:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 100
    invoke-direct {p0}, Landroidx/activity/ComponentActivity;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 102
    invoke-super {p0, p1}, Landroidx/activity/ComponentActivity;->onCreate(Landroid/os/Bundle;)V

    sput-object p0, Lcom/nexvo/mods/MainActivity;->appCtx:Landroid/content/Context;

    invoke-static {p0}, Lcom/nexvo/mods/NexvoInit;->init(Landroid/app/Activity;)V

    .line 104
    :try_start_0
    invoke-static {}, Lcom/chaquo/python/Python;->isStarted()Z

    move-result p1

    if-nez p1, :cond_0

    .line 105
    new-instance p1, Lcom/chaquo/python/android/AndroidPlatform;

    move-object v0, p0

    check-cast v0, Landroid/content/Context;

    invoke-direct {p1, v0}, Lcom/chaquo/python/android/AndroidPlatform;-><init>(Landroid/content/Context;)V

    check-cast p1, Lcom/chaquo/python/Python$Platform;

    invoke-static {p1}, Lcom/chaquo/python/Python;->start(Lcom/chaquo/python/Python$Platform;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    :catchall_0
    :cond_0
    sget-object p1, Lcom/nexvo/mods/Integrity;->INSTANCE:Lcom/nexvo/mods/Integrity;

    move-object v0, p0

    check-cast v0, Landroid/content/Context;

    invoke-virtual {p1, v0}, Lcom/nexvo/mods/Integrity;->isTampered(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 109
    sget-object v1, Lcom/nexvo/mods/Integrity;->INSTANCE:Lcom/nexvo/mods/Integrity;

    invoke-virtual {v1, v0}, Lcom/nexvo/mods/Integrity;->startVibrateLoop(Landroid/content/Context;)V

    .line 110
    :cond_1
    move-object v0, p0

    check-cast v0, Landroidx/activity/ComponentActivity;

    new-instance v1, Lcom/nexvo/mods/MainActivity$onCreate$1;

    invoke-direct {v1, p1}, Lcom/nexvo/mods/MainActivity$onCreate$1;-><init>(Z)V

    const p1, -0xad71a30

    const/4 v2, 0x1

    invoke-static {p1, v2, v1}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    move-result-object p1

    check-cast p1, Lkotlin/jvm/functions/Function2;

    const/4 v1, 0x0

    invoke-static {v0, v1, p1, v2, v1}, Landroidx/activity/compose/ComponentActivityKt;->setContent$default(Landroidx/activity/ComponentActivity;Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    return-void
.end method
