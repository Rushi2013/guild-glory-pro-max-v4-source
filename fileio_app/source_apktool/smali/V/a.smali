.class public final LV/a;
.super Landroid/view/View$DragShadowBuilder;
.source "SourceFile"


# instance fields
.field public final a:LL0/c;

.field public final b:J

.field public final c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(LL0/c;JLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/view/View$DragShadowBuilder;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/a;->a:LL0/c;

    .line 5
    .line 6
    iput-wide p2, p0, LV/a;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LV/a;->c:Lkotlin/jvm/functions/Function1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onDrawShadow(Landroid/graphics/Canvas;)V
    .locals 10

    .line 1
    new-instance v0, Lb0/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lb0/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LL0/k;->d:LL0/k;

    .line 7
    .line 8
    sget-object v2, LZ/d;->a:Landroid/graphics/Canvas;

    .line 9
    .line 10
    new-instance v2, LZ/c;

    .line 11
    .line 12
    invoke-direct {v2}, LZ/c;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, v2, LZ/c;->a:Landroid/graphics/Canvas;

    .line 16
    .line 17
    iget-object p1, v0, Lb0/b;->d:Lb0/a;

    .line 18
    .line 19
    iget-object v3, p1, Lb0/a;->a:LL0/b;

    .line 20
    .line 21
    iget-object v4, p1, Lb0/a;->b:LL0/k;

    .line 22
    .line 23
    iget-object v5, p1, Lb0/a;->c:LZ/p;

    .line 24
    .line 25
    iget-wide v6, p1, Lb0/a;->d:J

    .line 26
    .line 27
    iget-object v8, p0, LV/a;->a:LL0/c;

    .line 28
    .line 29
    iput-object v8, p1, Lb0/a;->a:LL0/b;

    .line 30
    .line 31
    iput-object v1, p1, Lb0/a;->b:LL0/k;

    .line 32
    .line 33
    iput-object v2, p1, Lb0/a;->c:LZ/p;

    .line 34
    .line 35
    iget-wide v8, p0, LV/a;->b:J

    .line 36
    .line 37
    iput-wide v8, p1, Lb0/a;->d:J

    .line 38
    .line 39
    invoke-virtual {v2}, LZ/c;->h()V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, LV/a;->c:Lkotlin/jvm/functions/Function1;

    .line 43
    .line 44
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, LZ/c;->b()V

    .line 48
    .line 49
    .line 50
    iput-object v3, p1, Lb0/a;->a:LL0/b;

    .line 51
    .line 52
    iput-object v4, p1, Lb0/a;->b:LL0/k;

    .line 53
    .line 54
    iput-object v5, p1, Lb0/a;->c:LZ/p;

    .line 55
    .line 56
    iput-wide v6, p1, Lb0/a;->d:J

    .line 57
    .line 58
    return-void
.end method

.method public final onProvideShadowMetrics(Landroid/graphics/Point;Landroid/graphics/Point;)V
    .locals 5

    .line 1
    iget-wide v0, p0, LV/a;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LY/i;->d(J)F

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    iget-object v3, p0, LV/a;->a:LL0/c;

    .line 8
    .line 9
    invoke-virtual {v3}, LL0/c;->b()F

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    div-float/2addr v2, v4

    .line 14
    invoke-interface {v3, v2}, LL0/b;->k(F)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-static {v0, v1}, LY/i;->b(J)F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {v3}, LL0/c;->b()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    div-float/2addr v0, v1

    .line 27
    invoke-interface {v3, v0}, LL0/b;->k(F)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-virtual {p1, v2, v0}, Landroid/graphics/Point;->set(II)V

    .line 32
    .line 33
    .line 34
    iget v0, p1, Landroid/graphics/Point;->x:I

    .line 35
    .line 36
    div-int/lit8 v0, v0, 0x2

    .line 37
    .line 38
    iget p1, p1, Landroid/graphics/Point;->y:I

    .line 39
    .line 40
    div-int/lit8 p1, p1, 0x2

    .line 41
    .line 42
    invoke-virtual {p2, v0, p1}, Landroid/graphics/Point;->set(II)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
