.class public final Ln/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp/m0;


# static fields
.field public static final i:Ly/s;


# instance fields
.field public final a:LG/g0;

.field public final b:LG/g0;

.field public final c:Lq/i;

.field public final d:LG/g0;

.field public e:F

.field public final f:Lp/q;

.field public final g:LG/F;

.field public final h:LG/F;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Ln/m0;->e:Ln/m0;

    .line 2
    .line 3
    sget-object v1, Ln/Q;->h:Ln/Q;

    .line 4
    .line 5
    sget-object v2, LP/o;->a:Ly/s;

    .line 6
    .line 7
    new-instance v2, Ly/s;

    .line 8
    .line 9
    const/4 v3, 0x5

    .line 10
    invoke-direct {v2, v0, v3, v1}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sput-object v2, Ln/o0;->i:Ly/s;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, LG/d;->I(I)LG/g0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Ln/o0;->a:LG/g0;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1}, LG/d;->I(I)LG/g0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Ln/o0;->b:LG/g0;

    .line 16
    .line 17
    new-instance p1, Lq/i;

    .line 18
    .line 19
    invoke-direct {p1}, Lq/i;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Ln/o0;->c:Lq/i;

    .line 23
    .line 24
    const p1, 0x7fffffff

    .line 25
    .line 26
    .line 27
    invoke-static {p1}, LG/d;->I(I)LG/g0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Ln/o0;->d:LG/g0;

    .line 32
    .line 33
    new-instance p1, LA/h0;

    .line 34
    .line 35
    const/16 v0, 0x13

    .line 36
    .line 37
    invoke-direct {p1, v0, p0}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Lp/q;

    .line 41
    .line 42
    invoke-direct {v0, p1}, Lp/q;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Ln/o0;->f:Lp/q;

    .line 46
    .line 47
    new-instance p1, Ln/n0;

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    invoke-direct {p1, p0, v0}, Ln/n0;-><init>(Ln/o0;I)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1}, LG/d;->B(Lkotlin/jvm/functions/Function0;)LG/F;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Ln/o0;->g:LG/F;

    .line 58
    .line 59
    new-instance p1, Ln/n0;

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-direct {p1, p0, v0}, Ln/n0;-><init>(Ln/o0;I)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1}, LG/d;->B(Lkotlin/jvm/functions/Function0;)LG/F;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Ln/o0;->h:LG/F;

    .line 70
    .line 71
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ln/o0;->g:LG/F;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/F;->getValue()Ljava/lang/Object;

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

.method public final b(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ln/o0;->f:Lp/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lp/q;->b(Ln/V;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 8
    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 13
    .line 14
    return-object p1
.end method

.method public final c(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Ln/o0;->f:Lp/q;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lp/q;->c(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ln/o0;->h:LG/F;

    .line 2
    .line 3
    invoke-virtual {v0}, LG/F;->getValue()Ljava/lang/Object;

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

.method public final e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ln/o0;->f:Lp/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Lp/q;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
