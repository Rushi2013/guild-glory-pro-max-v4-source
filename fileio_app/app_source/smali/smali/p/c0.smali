.class public final Lp/c0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lp/u0;

.field public b:Z


# direct methods
.method public constructor <init>(Lp/u0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp/c0;->a:Lp/u0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lp/c0;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(JJLx1/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    instance-of p1, p5, Lp/b0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p5

    .line 6
    check-cast p1, Lp/b0;

    .line 7
    .line 8
    iget p2, p1, Lp/b0;->j:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    and-int v1, p2, v0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    sub-int/2addr p2, v0

    .line 17
    iput p2, p1, Lp/b0;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lp/b0;

    .line 21
    .line 22
    invoke-direct {p1, p0, p5}, Lp/b0;-><init>(Lp/c0;Lx1/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, p1, Lp/b0;->h:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p5, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v0, p1, Lp/b0;->j:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    iget-wide p3, p1, Lp/b0;->g:J

    .line 37
    .line 38
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p2}, LY/d;->o0(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-boolean p2, p0, Lp/c0;->b:Z

    .line 54
    .line 55
    if-eqz p2, :cond_4

    .line 56
    .line 57
    iput-wide p3, p1, Lp/b0;->g:J

    .line 58
    .line 59
    iput v1, p1, Lp/b0;->j:I

    .line 60
    .line 61
    iget-object p2, p0, Lp/c0;->a:Lp/u0;

    .line 62
    .line 63
    invoke-virtual {p2, p3, p4, p1}, Lp/u0;->b(JLx1/c;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-ne p2, p5, :cond_3

    .line 68
    .line 69
    return-object p5

    .line 70
    :cond_3
    :goto_1
    check-cast p2, LL0/o;

    .line 71
    .line 72
    iget-wide p1, p2, LL0/o;->a:J

    .line 73
    .line 74
    invoke-static {p3, p4, p1, p2}, LL0/o;->d(JJ)J

    .line 75
    .line 76
    .line 77
    move-result-wide p1

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    const-wide/16 p1, 0x0

    .line 80
    .line 81
    :goto_2
    new-instance p3, LL0/o;

    .line 82
    .line 83
    invoke-direct {p3, p1, p2}, LL0/o;-><init>(J)V

    .line 84
    .line 85
    .line 86
    return-object p3
.end method
