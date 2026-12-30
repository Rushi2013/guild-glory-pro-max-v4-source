.class public final Lp/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp/m0;


# instance fields
.field public final a:LD1/j;

.field public final b:Lp/p;

.field public final c:Ln/Y;

.field public final d:LG/j0;

.field public final e:LG/j0;

.field public final f:LG/j0;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    check-cast p1, LD1/j;

    .line 5
    .line 6
    iput-object p1, p0, Lp/q;->a:LD1/j;

    .line 7
    .line 8
    new-instance p1, Lp/p;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lp/p;-><init>(Lp/q;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lp/q;->b:Lp/p;

    .line 14
    .line 15
    new-instance p1, Ln/Y;

    .line 16
    .line 17
    invoke-direct {p1}, Ln/Y;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lp/q;->c:Ln/Y;

    .line 21
    .line 22
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 23
    .line 24
    sget-object v0, LG/W;->i:LG/W;

    .line 25
    .line 26
    invoke-static {p1, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, Lp/q;->d:LG/j0;

    .line 31
    .line 32
    invoke-static {p1, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lp/q;->e:LG/j0;

    .line 37
    .line 38
    invoke-static {p1, v0}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lp/q;->f:LG/j0;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final b(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lp/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Lp/o;-><init>(Lp/q;Ln/V;Lkotlin/jvm/functions/Function2;Lv1/d;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p3}, LM1/x;->d(Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 12
    .line 13
    if-ne p1, p2, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 17
    .line 18
    return-object p1
.end method

.method public final c(F)F
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lp/q;->a:LD1/j;

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp/q;->d:LG/j0;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method
