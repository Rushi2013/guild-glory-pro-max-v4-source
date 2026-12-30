.class public final Ln/q;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lx0/f;

.field public final synthetic h:Lkotlin/jvm/functions/Function0;


# direct methods
.method public constructor <init>(ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Ln/q;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Ln/q;->f:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Ln/q;->g:Lx0/f;

    .line 6
    .line 7
    iput-object p4, p0, Ln/q;->h:Lkotlin/jvm/functions/Function0;

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LS/q;

    .line 2
    .line 3
    check-cast p2, LG/p;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const p1, -0x2d10e1f7

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Landroidx/compose/foundation/d;->a:LG/T0;

    .line 17
    .line 18
    invoke-virtual {p2, p1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    move-object v2, p1

    .line 23
    check-cast v2, Ln/J;

    .line 24
    .line 25
    instance-of p1, v2, Ln/O;

    .line 26
    .line 27
    const/4 p3, 0x0

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    const p1, 0x24c8cff8

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    :goto_0
    move-object v1, p1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const p1, 0x24ca75bd

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    sget-object v0, LG/l;->a:LG/W;

    .line 53
    .line 54
    if-ne p1, v0, :cond_1

    .line 55
    .line 56
    new-instance p1, Lq/i;

    .line 57
    .line 58
    invoke-direct {p1}, Lq/i;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    check-cast p1, Lq/i;

    .line 65
    .line 66
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :goto_1
    sget-object v0, LS/n;->a:LS/n;

    .line 71
    .line 72
    iget-object v5, p0, Ln/q;->g:Lx0/f;

    .line 73
    .line 74
    iget-object v6, p0, Ln/q;->h:Lkotlin/jvm/functions/Function0;

    .line 75
    .line 76
    iget-boolean v3, p0, Ln/q;->e:Z

    .line 77
    .line 78
    iget-object v4, p0, Ln/q;->f:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/a;->d(LS/q;Lq/i;Ln/J;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)LS/q;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 85
    .line 86
    .line 87
    return-object p1
.end method
