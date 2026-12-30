.class final Lx9/q4/c$GoogleGView;
.super Landroid/view/View;
.source "c.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx9/q4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "GoogleGView"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0008H\u0014\u00a8\u0006\t"
    }
    d2 = {
        "Lx9/q4/c$GoogleGView;",
        "Landroid/view/View;",
        "context",
        "Landroid/content/Context;",
        "(Lx9/q4/c;Landroid/content/Context;)V",
        "onDraw",
        "",
        "canvas",
        "Landroid/graphics/Canvas;",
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


# instance fields
.field final synthetic this$0:Lx9/q4/c;


# direct methods
.method public constructor <init>(Lx9/q4/c;Landroid/content/Context;)V
    .locals 2
    .param p1, "this$0"    # Lx9/q4/c;
    .param p2, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 380
    iput-object p1, p0, Lx9/q4/c$GoogleGView;->this$0:Lx9/q4/c;

    invoke-direct {p0, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    return-void

    :array_0
    .array-data 1
        -0x34t
        -0x76t
        -0x7bt
        -0x7at
        -0x5bt
        0x65t
        -0x32t
    .end array-data

    :array_1
    .array-data 1
        -0x51t
        -0x1bt
        -0x15t
        -0xet
        -0x40t
        0x1dt
        -0x46t
        -0x73t
    .end array-data
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 5
    .param p1, "canvas"    # Landroid/graphics/Canvas;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 382
    invoke-virtual {p0}, Lx9/q4/c$GoogleGView;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Lx9/q4/c$GoogleGView;->getHeight()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    int-to-float v0, v0

    .line 383
    .local v0, "s":F
    const/4 v1, 0x0

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_0

    return-void

    .line 384
    :cond_0
    iget-object v1, p0, Lx9/q4/c$GoogleGView;->this$0:Lx9/q4/c;

    invoke-virtual {p0}, Lx9/q4/c$GoogleGView;->getWidth()I

    move-result v2

    int-to-float v2, v2

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    invoke-virtual {p0}, Lx9/q4/c$GoogleGView;->getHeight()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v4, v3

    const v3, 0x3ecccccd    # 0.4f

    mul-float/2addr v3, v0

    invoke-static {v1, p1, v2, v4, v3}, Lx9/q4/c;->access$drawG(Lx9/q4/c;Landroid/graphics/Canvas;FFF)V

    .line 385
    return-void

    nop

    :array_0
    .array-data 1
        0x64t
        -0x39t
        -0xct
        0x70t
        -0x52t
        -0x74t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x7t
        -0x5at
        -0x66t
        0x6t
        -0x31t
        -0x1t
        -0x62t
        0x20t
    .end array-data
.end method
