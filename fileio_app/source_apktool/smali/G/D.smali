.class public final LG/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/X;


# static fields
.field public static final d:LG/D;

.field public static final e:Landroid/view/Choreographer;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LG/D;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/D;->d:LG/D;

    .line 7
    .line 8
    sget-object v0, LM1/D;->a:LT1/d;

    .line 9
    .line 10
    sget-object v0, LR1/n;->a:LN1/d;

    .line 11
    .line 12
    iget-object v0, v0, LN1/d;->i:LN1/d;

    .line 13
    .line 14
    new-instance v1, LG/B;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v1, v2, v3}, Lx1/i;-><init>(ILv1/d;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, LM1/x;->s(LN1/d;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/view/Choreographer;

    .line 26
    .line 27
    sput-object v0, LG/D;->e:Landroid/view/Choreographer;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final d(Lv1/h;)Lv1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->f0(Lv1/g;Lv1/h;)Lv1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final j(Lv1/h;)Lv1/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->R(Lv1/g;Lv1/h;)Lv1/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final o(Lv1/i;)Lv1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->g0(Lv1/g;Lv1/i;)Lv1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LM1/f;

    .line 2
    .line 3
    invoke-static {p2}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LM1/f;-><init>(ILv1/d;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LM1/f;->q()V

    .line 12
    .line 13
    .line 14
    new-instance p2, LG/C;

    .line 15
    .line 16
    invoke-direct {p2, v0, p1}, LG/C;-><init>(LM1/f;Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    sget-object p1, LG/D;->e:Landroid/view/Choreographer;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 22
    .line 23
    .line 24
    new-instance p1, LA/h0;

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    invoke-direct {p1, v1, p2}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, LM1/f;->t(Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, LM1/f;->p()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method
