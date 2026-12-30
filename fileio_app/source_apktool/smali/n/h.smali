.class public final Ln/h;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic h:Ln/s;


# direct methods
.method public constructor <init>(Ln/s;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln/h;->h:Ln/s;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lx1/i;-><init>(ILv1/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 1

    .line 1
    new-instance p1, Ln/h;

    .line 2
    .line 3
    iget-object v0, p0, Ln/h;->h:Ln/s;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, Ln/h;-><init>(Ln/s;Lv1/d;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Ln/h;->h:Ln/s;

    .line 5
    .line 6
    iget-object v0, p1, Ln/s;->D:Lq/f;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    new-instance v1, Lq/g;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Lq/g;-><init>(Lq/f;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p1, Ln/s;->s:Lq/i;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, LS/p;->k0()LM1/w;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    new-instance v4, Ln/b;

    .line 25
    .line 26
    invoke-direct {v4, v0, v1, v2}, Ln/b;-><init>(Lq/i;Lq/g;Lv1/d;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-static {v3, v2, v1, v4, v0}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 32
    .line 33
    .line 34
    :cond_0
    iput-object v2, p1, Ln/s;->D:Lq/f;

    .line 35
    .line 36
    :cond_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 37
    .line 38
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ln/h;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ln/h;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ln/h;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
