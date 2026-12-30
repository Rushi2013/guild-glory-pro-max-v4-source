.class public final Lcom/softworks/ytlite/UiHolder;
.super Ljava/lang/Object;
.source "UiHolder.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u000c\u001a\u00020\tR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0004@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/softworks/ytlite/UiHolder;",
        "",
        "()V",
        "<set-?>",
        "Landroid/widget/FrameLayout;",
        "root",
        "getRoot",
        "()Landroid/widget/FrameLayout;",
        "attach",
        "",
        "activity",
        "Landroid/app/Activity;",
        "detach",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/softworks/ytlite/UiHolder;

.field private static root:Landroid/widget/FrameLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/softworks/ytlite/UiHolder;

    invoke-direct {v0}, Lcom/softworks/ytlite/UiHolder;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/UiHolder;->INSTANCE:Lcom/softworks/ytlite/UiHolder;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final attach(Landroid/app/Activity;)V
    .locals 3
    .param p1, "activity"    # Landroid/app/Activity;

    const/16 v0, 0x8

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    invoke-static {v1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    sget-object v0, Lcom/softworks/ytlite/UiHolder;->root:Landroid/widget/FrameLayout;

    if-eqz v0, :cond_0

    return-void

    .line 20
    :cond_0
    new-instance v0, Landroid/widget/FrameLayout;

    move-object v1, p1

    check-cast v1, Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 21
    .local v0, "fl":Landroid/widget/FrameLayout;
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 22
    nop

    .line 23
    nop

    .line 21
    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    check-cast v1, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 25
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setClickable(Z)V

    .line 26
    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 27
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    instance-of v2, v1, Landroid/view/ViewGroup;

    if-eqz v2, :cond_1

    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_2

    return-void

    .line 28
    .local v1, "decor":Landroid/view/ViewGroup;
    :cond_2
    move-object v2, v0

    check-cast v2, Landroid/view/View;

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 29
    sput-object v0, Lcom/softworks/ytlite/UiHolder;->root:Landroid/widget/FrameLayout;

    .line 30
    return-void

    :array_0
    .array-data 1
        -0x72t
        -0x21t
        -0x69t
        -0x4at
        -0x68t
        -0x21t
        0x23t
        0x39t
    .end array-data

    :array_1
    .array-data 1
        -0x11t
        -0x44t
        -0x1dt
        -0x21t
        -0x12t
        -0x4at
        0x57t
        0x40t
    .end array-data
.end method

.method public final detach()V
    .locals 5

    .line 33
    sget-object v0, Lcom/softworks/ytlite/UiHolder;->root:Landroid/widget/FrameLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    .local v0, "r":Landroid/widget/FrameLayout;
    const/4 v2, 0x0

    .line 34
    .local v2, "$i$a$-let-UiHolder$detach$1":I
    nop

    .line 35
    :try_start_0
    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_0

    check-cast v3, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    move-object v3, v1

    :goto_0
    if-eqz v3, :cond_1

    move-object v4, v0

    check-cast v4, Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 36
    :catchall_0
    move-exception v3

    .local v3, "_":Ljava/lang/Throwable;
    sget-object v4, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 34
    .end local v3    # "_":Ljava/lang/Throwable;
    :cond_1
    :goto_1
    nop

    .line 33
    .end local v0    # "r":Landroid/widget/FrameLayout;
    .end local v2    # "$i$a$-let-UiHolder$detach$1":I
    nop

    .line 39
    :cond_2
    sput-object v1, Lcom/softworks/ytlite/UiHolder;->root:Landroid/widget/FrameLayout;

    .line 40
    return-void
.end method

.method public final getRoot()Landroid/widget/FrameLayout;
    .locals 1

    .line 15
    sget-object v0, Lcom/softworks/ytlite/UiHolder;->root:Landroid/widget/FrameLayout;

    return-object v0
.end method
