.class public final Lcom/nexvo/mods/NexvoService;
.super Landroid/app/Service;
.source "NexvoService.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0008\u0010\u000c\u001a\u00020\rH\u0016J\"\u0010\u000e\u001a\u00020\u000f2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0008\u0010\u0016\u001a\u00020\rH\u0016J\u0008\u0010\u0017\u001a\u00020\rH\u0002J\u0008\u0010\u0018\u001a\u00020\u0019H\u0002J\u0008\u0010\u001a\u001a\u00020\rH\u0002J\u0008\u0010\u001b\u001a\u00020\rH\u0002J\u0008\u0010\u001c\u001a\u00020\rH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/nexvo/mods/NexvoService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "wm",
        "Landroid/view/WindowManager;",
        "bubble",
        "Landroid/view/View;",
        "job",
        "Lkotlinx/coroutines/Job;",
        "scope",
        "Lkotlinx/coroutines/CoroutineScope;",
        "onCreate",
        "",
        "onStartCommand",
        "",
        "intent",
        "Landroid/content/Intent;",
        "flags",
        "startId",
        "onBind",
        "Landroid/os/IBinder;",
        "onDestroy",
        "createChannel",
        "buildNotification",
        "Landroid/app/Notification;",
        "showBubble",
        "removeBubble",
        "startWatchdog",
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
.field public static final $stable:I = 0x8


# instance fields
.field private bubble:Landroid/view/View;

.field private job:Lkotlinx/coroutines/Job;

.field private final scope:Lkotlinx/coroutines/CoroutineScope;

.field private wm:Landroid/view/WindowManager;


# direct methods
.method public static synthetic $r8$lambda$J366aACFaZLk-f84Zev71nnm1iI(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$IntRef;Landroid/view/WindowManager$LayoutParams;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$BooleanRef;FLandroid/view/WindowManager;Landroid/widget/FrameLayout;Lcom/nexvo/mods/NexvoService;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    invoke-static/range {p0 .. p11}, Lcom/nexvo/mods/NexvoService;->showBubble$lambda$0(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$IntRef;Landroid/view/WindowManager$LayoutParams;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$BooleanRef;FLandroid/view/WindowManager;Landroid/widget/FrameLayout;Lcom/nexvo/mods/NexvoService;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p0

    return p0
.end method

.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 38
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 43
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/SupervisorKt;->SupervisorJob$default(Lkotlinx/coroutines/Job;ILjava/lang/Object;)Lkotlinx/coroutines/CompletableJob;

    move-result-object v0

    invoke-static {}, Lkotlinx/coroutines/Dispatchers;->getIO()Lkotlinx/coroutines/CoroutineDispatcher;

    move-result-object v1

    check-cast v1, Lkotlin/coroutines/CoroutineContext;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/CompletableJob;->plus(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/CoroutineScopeKt;->CoroutineScope(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;

    move-result-object v0

    iput-object v0, p0, Lcom/nexvo/mods/NexvoService;->scope:Lkotlinx/coroutines/CoroutineScope;

    return-void
.end method

.method private final buildNotification()Landroid/app/Notification;
    .locals 4

    .line 79
    move-object v0, p0

    check-cast v0, Landroid/content/Context;

    .line 80
    new-instance v1, Landroid/content/Intent;

    const-class v2, Lcom/nexvo/mods/MainActivity;

    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v2, 0x20000000

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v1

    const/4 v2, 0x0

    const/high16 v3, 0x4000000

    .line 78
    invoke-static {v0, v2, v1, v3}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    .line 83
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-lt v2, v3, :cond_0

    .line 84
    new-instance v2, Landroid/app/Notification$Builder;

    const-string v3, "nexvo_service"

    invoke-direct {v2, v0, v3}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 86
    :cond_0
    new-instance v2, Landroid/app/Notification$Builder;

    invoke-direct {v2, v0}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;)V

    .line 87
    :goto_0
    const-string v0, "NEXVO MODS"

    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v2, v0}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 88
    const-string v2, "NEXVO MODS \u091a\u093e\u0932\u0942 \u0939\u0948 \u00b7 tap \u0915\u0930\u0915\u0947 \u0916\u094b\u0932\u094b"

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 89
    const v2, 0x7f040016

    invoke-virtual {v0, v2}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 90
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 91
    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    .line 92
    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method private final createChannel()V
    .locals 5

    .line 68
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    .line 69
    const-string v0, "notification"

    invoke-virtual {p0, v0}, Lcom/nexvo/mods/NexvoService;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/app/NotificationManager;

    .line 70
    new-instance v1, Landroid/app/NotificationChannel;

    const-string v2, "NEXVO MODS"

    check-cast v2, Ljava/lang/CharSequence;

    const/4 v3, 0x2

    const-string v4, "nexvo_service"

    invoke-direct {v1, v4, v2, v3}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 71
    const-string v2, "NEXVO MODS engine service"

    invoke-virtual {v1, v2}, Landroid/app/NotificationChannel;->setDescription(Ljava/lang/String;)V

    const/4 v2, 0x0

    .line 72
    invoke-virtual {v1, v2}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    .line 73
    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    :cond_0
    return-void
.end method

.method private final removeBubble()V
    .locals 2

    .line 168
    iget-object v0, p0, Lcom/nexvo/mods/NexvoService;->bubble:Landroid/view/View;

    if-nez v0, :cond_0

    return-void

    .line 169
    :cond_0
    :try_start_0
    iget-object v1, p0, Lcom/nexvo/mods/NexvoService;->wm:Landroid/view/WindowManager;

    if-eqz v1, :cond_1

    invoke-interface {v1, v0}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    const/4 v0, 0x0

    .line 170
    iput-object v0, p0, Lcom/nexvo/mods/NexvoService;->bubble:Landroid/view/View;

    return-void
.end method

.method private final showBubble()V
    .locals 15

    .line 96
    iget-object v0, p0, Lcom/nexvo/mods/NexvoService;->bubble:Landroid/view/View;

    if-eqz v0, :cond_0

    return-void

    .line 97
    :cond_0
    move-object v0, p0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    .line 98
    :cond_1
    const-string v0, "window"

    invoke-virtual {p0, v0}, Lcom/nexvo/mods/NexvoService;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/WindowManager;

    .line 99
    iput-object v0, p0, Lcom/nexvo/mods/NexvoService;->wm:Landroid/view/WindowManager;

    .line 101
    invoke-virtual {p0}, Lcom/nexvo/mods/NexvoService;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v9, v1, Landroid/util/DisplayMetrics;->density:F

    const/16 v1, 0x38

    int-to-float v1, v1

    mul-float/2addr v1, v9

    float-to-int v4, v1

    .line 104
    new-instance v1, Landroid/widget/ImageView;

    move-object v2, p0

    check-cast v2, Landroid/content/Context;

    invoke-direct {v1, v2}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 105
    sget v3, Lcom/nexvo/mods/R$drawable;->nexvo_bubble:I

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 106
    sget-object v3, Landroid/widget/ImageView$ScaleType;->CENTER_CROP:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    const/4 v3, 0x0

    .line 107
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setBackgroundColor(I)V

    .line 109
    new-instance v13, Landroid/widget/FrameLayout;

    invoke-direct {v13, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 110
    check-cast v1, Landroid/view/View;

    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {v2, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    check-cast v2, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v13, v1, v2}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 112
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1a

    if-lt v1, v2, :cond_2

    const/16 v1, 0x7f6

    goto :goto_0

    :cond_2
    const/16 v1, 0x7d2

    :goto_0
    move v5, v1

    .line 117
    new-instance v1, Landroid/view/WindowManager$LayoutParams;

    const/16 v6, 0x208

    const/4 v7, -0x3

    move-object v2, v1

    move v3, v4

    invoke-direct/range {v2 .. v7}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const v2, 0x800033

    .line 122
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    const/16 v2, 0x8

    int-to-float v2, v2

    mul-float/2addr v2, v9

    float-to-int v2, v2

    .line 123
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    const/16 v2, 0x104

    int-to-float v2, v2

    mul-float/2addr v2, v9

    float-to-int v2, v2

    .line 124
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 126
    new-instance v3, Lkotlin/jvm/internal/Ref$FloatRef;

    invoke-direct {v3}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 127
    new-instance v4, Lkotlin/jvm/internal/Ref$FloatRef;

    invoke-direct {v4}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 128
    new-instance v5, Lkotlin/jvm/internal/Ref$IntRef;

    invoke-direct {v5}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 129
    new-instance v7, Lkotlin/jvm/internal/Ref$IntRef;

    invoke-direct {v7}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 130
    new-instance v8, Lkotlin/jvm/internal/Ref$BooleanRef;

    invoke-direct {v8}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 132
    new-instance v14, Lcom/nexvo/mods/NexvoService$$ExternalSyntheticLambda0;

    move-object v2, v14

    move-object v6, v1

    move-object v10, v0

    move-object v11, v13

    move-object v12, p0

    invoke-direct/range {v2 .. v12}, Lcom/nexvo/mods/NexvoService$$ExternalSyntheticLambda0;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$IntRef;Landroid/view/WindowManager$LayoutParams;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$BooleanRef;FLandroid/view/WindowManager;Landroid/widget/FrameLayout;Lcom/nexvo/mods/NexvoService;)V

    invoke-virtual {v13, v14}, Landroid/widget/FrameLayout;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 163
    check-cast v13, Landroid/view/View;

    check-cast v1, Landroid/view/ViewGroup$LayoutParams;

    invoke-interface {v0, v13, v1}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 164
    iput-object v13, p0, Lcom/nexvo/mods/NexvoService;->bubble:Landroid/view/View;

    return-void
.end method

.method private static final showBubble$lambda$0(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$IntRef;Landroid/view/WindowManager$LayoutParams;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$BooleanRef;FLandroid/view/WindowManager;Landroid/widget/FrameLayout;Lcom/nexvo/mods/NexvoService;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 133
    invoke-virtual {p11}, Landroid/view/MotionEvent;->getAction()I

    move-result p10

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p10, :cond_4

    if-eq p10, v1, :cond_3

    const/4 p9, 0x2

    if-eq p10, p9, :cond_0

    goto :goto_1

    .line 141
    :cond_0
    invoke-virtual {p11}, Landroid/view/MotionEvent;->getRawX()F

    move-result p9

    iget p0, p0, Lkotlin/jvm/internal/Ref$FloatRef;->element:F

    sub-float/2addr p9, p0

    .line 142
    invoke-virtual {p11}, Landroid/view/MotionEvent;->getRawY()F

    move-result p0

    iget p1, p1, Lkotlin/jvm/internal/Ref$FloatRef;->element:F

    sub-float/2addr p0, p1

    .line 143
    invoke-static {p9}, Ljava/lang/Math;->abs(F)F

    move-result p1

    const/16 p10, 0xc

    int-to-float p10, p10

    mul-float/2addr p10, p6

    cmpl-float p1, p1, p10

    if-gtz p1, :cond_1

    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    move-result p1

    cmpl-float p1, p1, p10

    if-lez p1, :cond_2

    :cond_1
    iput-boolean v1, p5, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 144
    :cond_2
    iget p1, p2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    float-to-int p2, p9

    add-int/2addr p1, p2

    iput p1, p3, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 145
    iget p1, p4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    float-to-int p0, p0

    add-int/2addr p1, p0

    iput p1, p3, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 146
    :try_start_0
    check-cast p8, Landroid/view/View;

    check-cast p3, Landroid/view/ViewGroup$LayoutParams;

    invoke-interface {p7, p8, p3}, Landroid/view/WindowManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 150
    :cond_3
    iget-boolean p0, p5, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    if-nez p0, :cond_5

    .line 152
    :try_start_1
    move-object p0, p9

    check-cast p0, Landroid/content/Context;

    invoke-static {p0}, Lcom/nexvo/mods/MiniTerm;->toggle(Landroid/content/Context;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    .line 135
    :cond_4
    invoke-virtual {p11}, Landroid/view/MotionEvent;->getRawX()F

    move-result p6

    iput p6, p0, Lkotlin/jvm/internal/Ref$FloatRef;->element:F

    invoke-virtual {p11}, Landroid/view/MotionEvent;->getRawY()F

    move-result p0

    iput p0, p1, Lkotlin/jvm/internal/Ref$FloatRef;->element:F

    .line 136
    iget p0, p3, Landroid/view/WindowManager$LayoutParams;->x:I

    iput p0, p2, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    iget p0, p3, Landroid/view/WindowManager$LayoutParams;->y:I

    iput p0, p4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 137
    iput-boolean v0, p5, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    :catch_0
    :cond_5
    :goto_0
    move v0, v1

    :goto_1
    return v0
.end method

.method private final startWatchdog()V
    .locals 8

    .line 174
    iget-object v0, p0, Lcom/nexvo/mods/NexvoService;->job:Lkotlinx/coroutines/Job;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lkotlinx/coroutines/Job;->isActive()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return-void

    .line 175
    :cond_0
    iget-object v2, p0, Lcom/nexvo/mods/NexvoService;->scope:Lkotlinx/coroutines/CoroutineScope;

    new-instance v0, Lcom/nexvo/mods/NexvoService$startWatchdog$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/nexvo/mods/NexvoService$startWatchdog$1;-><init>(Lcom/nexvo/mods/NexvoService;Lkotlin/coroutines/Continuation;)V

    move-object v5, v0

    check-cast v5, Lkotlin/jvm/functions/Function2;

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/BuildersKt;->launch$default(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;

    move-result-object v0

    iput-object v0, p0, Lcom/nexvo/mods/NexvoService;->job:Lkotlinx/coroutines/Job;

    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()V
    .locals 0

    .line 46
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 47
    invoke-direct {p0}, Lcom/nexvo/mods/NexvoService;->createChannel()V

    return-void
.end method

.method public onDestroy()V
    .locals 3

    .line 62
    :try_start_0
    invoke-direct {p0}, Lcom/nexvo/mods/NexvoService;->removeBubble()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    :catch_0
    :try_start_1
    iget-object v0, p0, Lcom/nexvo/mods/NexvoService;->scope:Lkotlinx/coroutines/CoroutineScope;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/CoroutineScopeKt;->cancel$default(Lkotlinx/coroutines/CoroutineScope;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 64
    :catch_1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 0

    const/16 p1, 0x3e9

    .line 51
    :try_start_0
    invoke-direct {p0}, Lcom/nexvo/mods/NexvoService;->buildNotification()Landroid/app/Notification;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lcom/nexvo/mods/NexvoService;->startForeground(ILandroid/app/Notification;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    :try_start_1
    invoke-direct {p0}, Lcom/nexvo/mods/NexvoService;->showBubble()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 55
    :catch_0
    invoke-direct {p0}, Lcom/nexvo/mods/NexvoService;->startWatchdog()V

    const/4 p1, 0x1

    return p1
.end method

.method public onTaskRemoved(Landroid/content/Intent;)V
    .locals 2

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/nexvo/mods/NexvoService;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, Lcom/nexvo/mods/NexvoService;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    return-void
.end method
