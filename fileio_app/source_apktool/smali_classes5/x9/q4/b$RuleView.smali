.class final Lx9/q4/b$RuleView;
.super Landroid/view/View;
.source "b.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx9/q4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "RuleView"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000c"
    }
    d2 = {
        "Lx9/q4/b$RuleView;",
        "Landroid/view/View;",
        "context",
        "Landroid/content/Context;",
        "color",
        "",
        "thickness",
        "(Lx9/q4/b;Landroid/content/Context;II)V",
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
.field private final color:I

.field private final thickness:I

.field final synthetic this$0:Lx9/q4/b;


# direct methods
.method public constructor <init>(Lx9/q4/b;Landroid/content/Context;II)V
    .locals 2
    .param p1, "this$0"    # Lx9/q4/b;
    .param p2, "context"    # Landroid/content/Context;
    .param p3, "color"    # I
    .param p4, "thickness"    # I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "II)V"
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

    .line 404
    iput-object p1, p0, Lx9/q4/b$RuleView;->this$0:Lx9/q4/b;

    invoke-direct {p0, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput p3, p0, Lx9/q4/b$RuleView;->color:I

    iput p4, p0, Lx9/q4/b$RuleView;->thickness:I

    return-void

    :array_0
    .array-data 1
        -0x36t
        0x5ft
        -0x46t
        0x45t
        -0x57t
        -0x3at
        0x51t
    .end array-data

    :array_1
    .array-data 1
        -0x57t
        0x30t
        -0x2ct
        0x31t
        -0x34t
        -0x42t
        0x25t
        -0x63t
    .end array-data
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 8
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

    .line 406
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 407
    .local v0, "p":Landroid/graphics/Paint;
    iget v2, p0, Lx9/q4/b$RuleView;->color:I

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 408
    invoke-virtual {p0}, Lx9/q4/b$RuleView;->getHeight()I

    move-result v2

    iget-object v3, p0, Lx9/q4/b$RuleView;->this$0:Lx9/q4/b;

    iget v4, p0, Lx9/q4/b$RuleView;->thickness:I

    invoke-static {v3, v4}, Lx9/q4/b;->access$px(Lx9/q4/b;I)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    move-result v1

    .line 409
    .local v1, "h":I
    const/4 v3, 0x0

    invoke-virtual {p0}, Lx9/q4/b$RuleView;->getHeight()I

    move-result v2

    sub-int/2addr v2, v1

    int-to-float v2, v2

    const/high16 v4, 0x40000000    # 2.0f

    div-float v5, v2, v4

    invoke-virtual {p0}, Lx9/q4/b$RuleView;->getWidth()I

    move-result v2

    int-to-float v6, v2

    invoke-virtual {p0}, Lx9/q4/b$RuleView;->getHeight()I

    move-result v2

    add-int/2addr v2, v1

    int-to-float v2, v2

    div-float v7, v2, v4

    move-object v2, p1

    move v4, v5

    move v5, v6

    move v6, v7

    move-object v7, v0

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 410
    return-void

    :array_0
    .array-data 1
        0x41t
        0x2at
        0x7dt
        -0x33t
        -0x6bt
        -0x14t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x22t
        0x4bt
        0x13t
        -0x45t
        -0xct
        -0x61t
        -0x3bt
        0x2ft
    .end array-data
.end method
