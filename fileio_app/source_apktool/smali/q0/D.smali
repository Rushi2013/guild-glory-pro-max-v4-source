.class public final Lq0/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/j;
.implements Lq0/g0;
.implements Lq0/j;


# static fields
.field public static final J:Lq0/A;

.field public static final K:Lq0/z;

.field public static final L:LA0/v;


# instance fields
.field public A:Lo0/A;

.field public B:Lq0/Z;

.field public C:Z

.field public D:LS/q;

.field public E:LS/q;

.field public F:Z

.field public G:Z

.field public H:I

.field public I:I

.field public final d:Z

.field public e:I

.field public f:Lq0/D;

.field public g:I

.field public final h:Ly/s;

.field public i:LI/d;

.field public j:Z

.field public k:Lq0/D;

.field public l:Lr0/w;

.field public m:I

.field public n:Z

.field public o:Lx0/i;

.field public final p:LI/d;

.field public q:Z

.field public r:Lo0/E;

.field public s:Ly/s;

.field public t:LL0/b;

.field public u:LL0/k;

.field public v:Lr0/W0;

.field public w:LG/w;

.field public x:Z

.field public final y:LG/t;

.field public final z:Lq0/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq0/A;

    .line 2
    .line 3
    const-string v1, "Undefined intrinsics block and it is required"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lq0/B;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq0/D;->J:Lq0/A;

    .line 9
    .line 10
    new-instance v0, Lq0/z;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lq0/D;->K:Lq0/z;

    .line 16
    .line 17
    new-instance v0, LA0/v;

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-direct {v0, v1}, LA0/v;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lq0/D;->L:LA0/v;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(IIZ)V
    .locals 0

    const/4 p2, 0x1

    and-int/2addr p1, p2

    if-eqz p1, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    sget-object p1, Lx0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    move-result p1

    .line 2
    invoke-direct {p0, p1, p3}, Lq0/D;-><init>(IZ)V

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p2, p0, Lq0/D;->d:Z

    .line 5
    iput p1, p0, Lq0/D;->e:I

    .line 6
    new-instance p1, Ly/s;

    .line 7
    new-instance p2, LI/d;

    const/16 v0, 0x10

    new-array v1, v0, [Lq0/D;

    invoke-direct {p2, v1}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 8
    new-instance v1, LA/K;

    const/16 v2, 0x16

    invoke-direct {v1, v2, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    const/16 v2, 0x10

    invoke-direct {p1, p2, v2, v1}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    iput-object p1, p0, Lq0/D;->h:Ly/s;

    .line 9
    new-instance p1, LI/d;

    new-array p2, v0, [Lq0/D;

    invoke-direct {p1, p2}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 10
    iput-object p1, p0, Lq0/D;->p:LI/d;

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lq0/D;->q:Z

    .line 12
    sget-object p2, Lq0/D;->J:Lq0/A;

    iput-object p2, p0, Lq0/D;->r:Lo0/E;

    .line 13
    sget-object p2, Lq0/G;->a:LL0/c;

    .line 14
    iput-object p2, p0, Lq0/D;->t:LL0/b;

    .line 15
    sget-object p2, LL0/k;->d:LL0/k;

    iput-object p2, p0, Lq0/D;->u:LL0/k;

    .line 16
    sget-object p2, Lq0/D;->K:Lq0/z;

    iput-object p2, p0, Lq0/D;->v:Lr0/W0;

    .line 17
    sget-object p2, LG/w;->a:LG/v;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    sget-object p2, LG/v;->b:LO/r;

    .line 19
    iput-object p2, p0, Lq0/D;->w:LG/w;

    const/4 p2, 0x3

    .line 20
    iput p2, p0, Lq0/D;->H:I

    .line 21
    iput p2, p0, Lq0/D;->I:I

    .line 22
    new-instance p2, LG/t;

    invoke-direct {p2, p0}, LG/t;-><init>(Lq0/D;)V

    iput-object p2, p0, Lq0/D;->y:LG/t;

    .line 23
    new-instance p2, Lq0/K;

    invoke-direct {p2, p0}, Lq0/K;-><init>(Lq0/D;)V

    iput-object p2, p0, Lq0/D;->z:Lq0/K;

    .line 24
    iput-boolean p1, p0, Lq0/D;->C:Z

    .line 25
    sget-object p1, LS/n;->a:LS/n;

    iput-object p1, p0, Lq0/D;->D:LS/q;

    return-void
.end method

.method public static P(Lq0/D;ZI)V
    .locals 4

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move p1, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move v0, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move v0, v1

    .line 15
    :goto_0
    and-int/lit8 p2, p2, 0x4

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    move v1, v2

    .line 20
    :cond_2
    iget-object p2, p0, Lq0/D;->f:Lq0/D;

    .line 21
    .line 22
    if-eqz p2, :cond_b

    .line 23
    .line 24
    iget-object p2, p0, Lq0/D;->l:Lr0/w;

    .line 25
    .line 26
    if-nez p2, :cond_3

    .line 27
    .line 28
    goto :goto_3

    .line 29
    :cond_3
    iget-boolean v3, p0, Lq0/D;->n:Z

    .line 30
    .line 31
    if-nez v3, :cond_a

    .line 32
    .line 33
    iget-boolean v3, p0, Lq0/D;->d:Z

    .line 34
    .line 35
    if-nez v3, :cond_a

    .line 36
    .line 37
    invoke-virtual {p2, p0, v2, p1, v0}, Lr0/w;->z(Lq0/D;ZZZ)V

    .line 38
    .line 39
    .line 40
    if-eqz v1, :cond_a

    .line 41
    .line 42
    iget-object p0, p0, Lq0/D;->z:Lq0/K;

    .line 43
    .line 44
    iget-object p0, p0, Lq0/K;->s:Lq0/I;

    .line 45
    .line 46
    invoke-static {p0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lq0/I;->z:Lq0/K;

    .line 50
    .line 51
    iget-object p2, p0, Lq0/K;->a:Lq0/D;

    .line 52
    .line 53
    invoke-virtual {p2}, Lq0/D;->s()Lq0/D;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    iget-object p0, p0, Lq0/K;->a:Lq0/D;

    .line 58
    .line 59
    iget p0, p0, Lq0/D;->H:I

    .line 60
    .line 61
    if-eqz p2, :cond_a

    .line 62
    .line 63
    const/4 v0, 0x3

    .line 64
    if-eq p0, v0, :cond_a

    .line 65
    .line 66
    :goto_1
    iget v0, p2, Lq0/D;->H:I

    .line 67
    .line 68
    if-ne v0, p0, :cond_5

    .line 69
    .line 70
    invoke-virtual {p2}, Lq0/D;->s()Lq0/D;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-nez v0, :cond_4

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    move-object p2, v0

    .line 78
    goto :goto_1

    .line 79
    :cond_5
    :goto_2
    invoke-static {p0}, Lm/g;->c(I)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_8

    .line 84
    .line 85
    if-ne p0, v2, :cond_7

    .line 86
    .line 87
    iget-object p0, p2, Lq0/D;->f:Lq0/D;

    .line 88
    .line 89
    if-eqz p0, :cond_6

    .line 90
    .line 91
    invoke-virtual {p2, p1}, Lq0/D;->O(Z)V

    .line 92
    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_6
    invoke-virtual {p2, p1}, Lq0/D;->Q(Z)V

    .line 96
    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    const-string p1, "Intrinsics isn\'t used by the parent"

    .line 102
    .line 103
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p0

    .line 107
    :cond_8
    iget-object p0, p2, Lq0/D;->f:Lq0/D;

    .line 108
    .line 109
    const/4 v0, 0x6

    .line 110
    if-eqz p0, :cond_9

    .line 111
    .line 112
    invoke-static {p2, p1, v0}, Lq0/D;->P(Lq0/D;ZI)V

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_9
    invoke-static {p2, p1, v0}, Lq0/D;->R(Lq0/D;ZI)V

    .line 117
    .line 118
    .line 119
    :cond_a
    :goto_3
    return-void

    .line 120
    :cond_b
    const-string p0, "Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope"

    .line 121
    .line 122
    invoke-static {p0}, LY/h;->I(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    const/4 p0, 0x0

    .line 126
    throw p0
.end method

.method public static R(Lq0/D;ZI)V
    .locals 4

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move p1, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move v0, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move v0, v1

    .line 15
    :goto_0
    and-int/lit8 p2, p2, 0x4

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    move p2, v2

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move p2, v1

    .line 22
    :goto_1
    iget-boolean v3, p0, Lq0/D;->n:Z

    .line 23
    .line 24
    if-nez v3, :cond_8

    .line 25
    .line 26
    iget-boolean v3, p0, Lq0/D;->d:Z

    .line 27
    .line 28
    if-nez v3, :cond_8

    .line 29
    .line 30
    iget-object v3, p0, Lq0/D;->l:Lr0/w;

    .line 31
    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    goto :goto_4

    .line 35
    :cond_3
    invoke-virtual {v3, p0, v1, p1, v0}, Lr0/w;->z(Lq0/D;ZZZ)V

    .line 36
    .line 37
    .line 38
    if-eqz p2, :cond_8

    .line 39
    .line 40
    iget-object p0, p0, Lq0/D;->z:Lq0/K;

    .line 41
    .line 42
    iget-object p0, p0, Lq0/K;->r:Lq0/J;

    .line 43
    .line 44
    iget-object p0, p0, Lq0/J;->H:Lq0/K;

    .line 45
    .line 46
    iget-object p2, p0, Lq0/K;->a:Lq0/D;

    .line 47
    .line 48
    invoke-virtual {p2}, Lq0/D;->s()Lq0/D;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    iget-object p0, p0, Lq0/K;->a:Lq0/D;

    .line 53
    .line 54
    iget p0, p0, Lq0/D;->H:I

    .line 55
    .line 56
    if-eqz p2, :cond_8

    .line 57
    .line 58
    const/4 v0, 0x3

    .line 59
    if-eq p0, v0, :cond_8

    .line 60
    .line 61
    :goto_2
    iget v0, p2, Lq0/D;->H:I

    .line 62
    .line 63
    if-ne v0, p0, :cond_5

    .line 64
    .line 65
    invoke-virtual {p2}, Lq0/D;->s()Lq0/D;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-nez v0, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    move-object p2, v0

    .line 73
    goto :goto_2

    .line 74
    :cond_5
    :goto_3
    invoke-static {p0}, Lm/g;->c(I)I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-eqz p0, :cond_7

    .line 79
    .line 80
    if-ne p0, v2, :cond_6

    .line 81
    .line 82
    invoke-virtual {p2, p1}, Lq0/D;->Q(Z)V

    .line 83
    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 87
    .line 88
    const-string p1, "Intrinsics isn\'t used by the parent"

    .line 89
    .line 90
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p0

    .line 94
    :cond_7
    const/4 p0, 0x6

    .line 95
    invoke-static {p2, p1, p0}, Lq0/D;->R(Lq0/D;ZI)V

    .line 96
    .line 97
    .line 98
    :cond_8
    :goto_4
    return-void
.end method

.method public static S(Lq0/D;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget v0, v0, Lq0/K;->c:I

    .line 4
    .line 5
    sget-object v1, Lq0/C;->a:[I

    .line 6
    .line 7
    invoke-static {v0}, Lm/g;->c(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    iget-object v2, p0, Lq0/D;->z:Lq0/K;

    .line 15
    .line 16
    if-ne v0, v1, :cond_4

    .line 17
    .line 18
    iget-boolean v0, v2, Lq0/K;->g:Z

    .line 19
    .line 20
    const/4 v3, 0x6

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-static {p0, v1, v3}, Lq0/D;->P(Lq0/D;ZI)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-boolean v0, v2, Lq0/K;->h:Z

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v1}, Lq0/D;->O(Z)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-boolean v0, v2, Lq0/K;->d:Z

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-static {p0, v1, v3}, Lq0/D;->R(Lq0/D;ZI)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-boolean v0, v2, Lq0/K;->e:Z

    .line 43
    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lq0/D;->Q(Z)V

    .line 47
    .line 48
    .line 49
    :cond_3
    :goto_0
    return-void

    .line 50
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    iget v0, v2, Lq0/K;->c:I

    .line 53
    .line 54
    invoke-static {v0}, LA/m;->q(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "Unexpected state "

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
.end method


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/D;->f:Lq0/D;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x7

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, v1, v2}, Lq0/D;->P(Lq0/D;ZI)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p0, v1, v2}, Lq0/D;->R(Lq0/D;ZI)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lq0/D;->o:Lx0/i;

    .line 3
    .line 4
    invoke-static {p0}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lr0/w;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr0/w;->B()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final C()V
    .locals 1

    .line 1
    iget v0, p0, Lq0/D;->g:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lq0/D;->j:Z

    .line 7
    .line 8
    :cond_0
    iget-boolean v0, p0, Lq0/D;->d:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lq0/D;->k:Lq0/D;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lq0/D;->C()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final D()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public final E()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 4
    .line 5
    iget-boolean v0, v0, Lq0/J;->t:Z

    .line 6
    .line 7
    return v0
.end method

.method public final F()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->s:Lq0/I;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, v0, Lq0/I;->r:Z

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    return-object v0
.end method

.method public final G()V
    .locals 6

    .line 1
    iget v0, p0, Lq0/D;->H:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lq0/D;->g()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 10
    .line 11
    iget-object v0, v0, Lq0/K;->s:Lq0/I;

    .line 12
    .line 13
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    iput-boolean v1, v0, Lq0/I;->i:Z

    .line 19
    .line 20
    iget-boolean v1, v0, Lq0/I;->m:Z

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    iput-boolean v2, v0, Lq0/I;->y:Z

    .line 25
    .line 26
    iget-boolean v1, v0, Lq0/I;->r:Z

    .line 27
    .line 28
    iget-wide v3, v0, Lq0/I;->p:J

    .line 29
    .line 30
    iget-object v5, v0, Lq0/I;->q:Lkotlin/jvm/functions/Function1;

    .line 31
    .line 32
    invoke-virtual {v0, v3, v4, v5}, Lq0/I;->p0(JLkotlin/jvm/functions/Function1;)V

    .line 33
    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    iget-boolean v1, v0, Lq0/I;->y:Z

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    iget-object v1, v0, Lq0/I;->z:Lq0/K;

    .line 42
    .line 43
    iget-object v1, v1, Lq0/K;->a:Lq0/D;

    .line 44
    .line 45
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Lq0/D;->O(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    :goto_0
    iput-boolean v2, v0, Lq0/I;->i:Z

    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    :try_start_1
    const-string v1, "replace() called on item that was not placed"

    .line 61
    .line 62
    invoke-static {v1}, LY/h;->I(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    :goto_1
    iput-boolean v2, v0, Lq0/I;->i:Z

    .line 68
    .line 69
    throw v1
.end method

.method public final H(III)V
    .locals 5

    .line 1
    if-ne p1, p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    if-ge v0, p3, :cond_3

    .line 6
    .line 7
    if-le p1, p2, :cond_1

    .line 8
    .line 9
    add-int v1, p1, v0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_1
    move v1, p1

    .line 13
    :goto_1
    if-le p1, p2, :cond_2

    .line 14
    .line 15
    add-int v2, p2, v0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_2
    add-int v2, p2, p3

    .line 19
    .line 20
    add-int/lit8 v2, v2, -0x2

    .line 21
    .line 22
    :goto_2
    iget-object v3, p0, Lq0/D;->h:Ly/s;

    .line 23
    .line 24
    iget-object v4, v3, Ly/s;->e:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v4, LI/d;

    .line 27
    .line 28
    invoke-virtual {v4, v1}, LI/d;->n(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v4, v3, Ly/s;->f:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v4, LA/K;

    .line 35
    .line 36
    invoke-virtual {v4}, LA/K;->invoke()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    check-cast v1, Lq0/D;

    .line 40
    .line 41
    iget-object v3, v3, Ly/s;->e:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v3, LI/d;

    .line 44
    .line 45
    invoke-virtual {v3, v2, v1}, LI/d;->a(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, LA/K;->invoke()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    invoke-virtual {p0}, Lq0/D;->K()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lq0/D;->C()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lq0/D;->A()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final I(Lq0/D;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget v0, v0, Lq0/K;->n:I

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 8
    .line 9
    iget v1, v0, Lq0/K;->n:I

    .line 10
    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lq0/K;->b(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lq0/D;->i()V

    .line 21
    .line 22
    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    iput-object v0, p1, Lq0/D;->k:Lq0/D;

    .line 25
    .line 26
    iget-object v1, p1, Lq0/D;->y:LG/t;

    .line 27
    .line 28
    iget-object v1, v1, LG/t;->d:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lq0/Z;

    .line 31
    .line 32
    iput-object v0, v1, Lq0/Z;->q:Lq0/Z;

    .line 33
    .line 34
    iget-boolean v1, p1, Lq0/D;->d:Z

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    iget v1, p0, Lq0/D;->g:I

    .line 39
    .line 40
    add-int/lit8 v1, v1, -0x1

    .line 41
    .line 42
    iput v1, p0, Lq0/D;->g:I

    .line 43
    .line 44
    iget-object p1, p1, Lq0/D;->h:Ly/s;

    .line 45
    .line 46
    iget-object p1, p1, Ly/s;->e:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, LI/d;

    .line 49
    .line 50
    iget v1, p1, LI/d;->f:I

    .line 51
    .line 52
    if-lez v1, :cond_3

    .line 53
    .line 54
    iget-object p1, p1, LI/d;->d:[Ljava/lang/Object;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    :cond_2
    aget-object v3, p1, v2

    .line 58
    .line 59
    check-cast v3, Lq0/D;

    .line 60
    .line 61
    iget-object v3, v3, Lq0/D;->y:LG/t;

    .line 62
    .line 63
    iget-object v3, v3, LG/t;->d:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v3, Lq0/Z;

    .line 66
    .line 67
    iput-object v0, v3, Lq0/Z;->q:Lq0/Z;

    .line 68
    .line 69
    add-int/lit8 v2, v2, 0x1

    .line 70
    .line 71
    if-lt v2, v1, :cond_2

    .line 72
    .line 73
    :cond_3
    invoke-virtual {p0}, Lq0/D;->C()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lq0/D;->K()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final J()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/D;->D()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final K()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lq0/D;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lq0/D;->K()V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lq0/D;->q:Z

    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
.end method

.method public final L()V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/D;->h:Ly/s;

    .line 2
    .line 3
    iget-object v1, v0, Ly/s;->e:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, LI/d;

    .line 6
    .line 7
    iget v1, v1, LI/d;->f:I

    .line 8
    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    :goto_0
    const/4 v2, -0x1

    .line 12
    iget-object v3, v0, Ly/s;->e:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v3, LI/d;

    .line 15
    .line 16
    if-ge v2, v1, :cond_0

    .line 17
    .line 18
    iget-object v2, v3, LI/d;->d:[Ljava/lang/Object;

    .line 19
    .line 20
    aget-object v2, v2, v1

    .line 21
    .line 22
    check-cast v2, Lq0/D;

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Lq0/D;->I(Lq0/D;)V

    .line 25
    .line 26
    .line 27
    add-int/lit8 v1, v1, -0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {v3}, LI/d;->g()V

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, Ly/s;->f:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, LA/K;

    .line 36
    .line 37
    invoke-virtual {v0}, LA/K;->invoke()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final M(II)V
    .locals 2

    .line 1
    if-ltz p2, :cond_1

    .line 2
    .line 3
    add-int/2addr p2, p1

    .line 4
    add-int/lit8 p2, p2, -0x1

    .line 5
    .line 6
    if-gt p1, p2, :cond_0

    .line 7
    .line 8
    :goto_0
    iget-object v0, p0, Lq0/D;->h:Ly/s;

    .line 9
    .line 10
    iget-object v1, v0, Ly/s;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, LI/d;

    .line 13
    .line 14
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 15
    .line 16
    aget-object v1, v1, p2

    .line 17
    .line 18
    check-cast v1, Lq0/D;

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Lq0/D;->I(Lq0/D;)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Ly/s;->e:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, LI/d;

    .line 26
    .line 27
    invoke-virtual {v1, p2}, LI/d;->n(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget-object v0, v0, Ly/s;->f:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, LA/K;

    .line 34
    .line 35
    invoke-virtual {v0}, LA/K;->invoke()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    check-cast v1, Lq0/D;

    .line 39
    .line 40
    if-eq p2, p1, :cond_0

    .line 41
    .line 42
    add-int/lit8 p2, p2, -0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return-void

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    const-string v0, "count ("

    .line 49
    .line 50
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p2, ") must be greater than 0"

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-static {p1}, LY/h;->H(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const/4 p1, 0x0

    .line 69
    throw p1
.end method

.method public final N()V
    .locals 7

    .line 1
    iget v0, p0, Lq0/D;->H:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lq0/D;->g()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 10
    .line 11
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    iput-boolean v1, v0, Lq0/J;->i:Z

    .line 19
    .line 20
    iget-boolean v1, v0, Lq0/J;->m:Z

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    iget-boolean v1, v0, Lq0/J;->t:Z

    .line 25
    .line 26
    iget-wide v3, v0, Lq0/J;->o:J

    .line 27
    .line 28
    iget v5, v0, Lq0/J;->q:F

    .line 29
    .line 30
    iget-object v6, v0, Lq0/J;->p:Lkotlin/jvm/functions/Function1;

    .line 31
    .line 32
    invoke-virtual {v0, v3, v4, v5, v6}, Lq0/J;->q0(JFLkotlin/jvm/functions/Function1;)V

    .line 33
    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    iget-boolean v1, v0, Lq0/J;->B:Z

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    iget-object v1, v0, Lq0/J;->H:Lq0/K;

    .line 42
    .line 43
    iget-object v1, v1, Lq0/K;->a:Lq0/D;

    .line 44
    .line 45
    invoke-virtual {v1}, Lq0/D;->s()Lq0/D;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Lq0/D;->Q(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    :goto_0
    iput-boolean v2, v0, Lq0/J;->i:Z

    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    :try_start_1
    const-string v1, "replace called on unplaced item"

    .line 61
    .line 62
    invoke-static {v1}, LY/h;->I(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    :goto_1
    iput-boolean v2, v0, Lq0/J;->i:Z

    .line 68
    .line 69
    throw v1
.end method

.method public final O(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lq0/D;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, p0, v1, p1}, Lr0/w;->A(Lq0/D;ZZ)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final Q(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lq0/D;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p0, v1, p1}, Lr0/w;->A(Lq0/D;ZZ)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final T()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lq0/D;->v()LI/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, v0, LI/d;->f:I

    .line 6
    .line 7
    if-lez v1, :cond_2

    .line 8
    .line 9
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :cond_0
    aget-object v3, v0, v2

    .line 13
    .line 14
    check-cast v3, Lq0/D;

    .line 15
    .line 16
    iget v4, v3, Lq0/D;->I:I

    .line 17
    .line 18
    iput v4, v3, Lq0/D;->H:I

    .line 19
    .line 20
    const/4 v5, 0x3

    .line 21
    if-eq v4, v5, :cond_1

    .line 22
    .line 23
    invoke-virtual {v3}, Lq0/D;->T()V

    .line 24
    .line 25
    .line 26
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    if-lt v2, v1, :cond_0

    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final U(LL0/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->t:LL0/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    iput-object p1, p0, Lq0/D;->t:LL0/b;

    .line 10
    .line 11
    invoke-virtual {p0}, Lq0/D;->A()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lq0/D;->y()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lq0/D;->z()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lq0/D;->y:LG/t;

    .line 27
    .line 28
    iget-object p1, p1, LG/t;->f:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, LS/p;

    .line 31
    .line 32
    :goto_0
    if-eqz p1, :cond_3

    .line 33
    .line 34
    iget v0, p1, LS/p;->f:I

    .line 35
    .line 36
    and-int/lit8 v0, v0, 0x10

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    move-object v0, p1

    .line 41
    check-cast v0, Lq0/k0;

    .line 42
    .line 43
    invoke-interface {v0}, Lq0/k0;->m()V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    instance-of v0, p1, LW/b;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    move-object v0, p1

    .line 52
    check-cast v0, LW/b;

    .line 53
    .line 54
    invoke-virtual {v0}, LW/b;->w0()V

    .line 55
    .line 56
    .line 57
    :cond_2
    :goto_1
    iget-object p1, p1, LS/p;->i:LS/p;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    return-void
.end method

.method public final V(Lq0/D;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/D;->f:Lq0/D;

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iput-object p1, p0, Lq0/D;->f:Lq0/D;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lq0/D;->z:Lq0/K;

    .line 14
    .line 15
    iget-object v0, p1, Lq0/K;->s:Lq0/I;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Lq0/I;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lq0/I;-><init>(Lq0/K;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p1, Lq0/K;->s:Lq0/I;

    .line 25
    .line 26
    :cond_0
    iget-object p1, p0, Lq0/D;->y:LG/t;

    .line 27
    .line 28
    iget-object v0, p1, LG/t;->d:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lq0/Z;

    .line 31
    .line 32
    iget-object p1, p1, LG/t;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, Lq0/t;

    .line 35
    .line 36
    iget-object p1, p1, Lq0/Z;->p:Lq0/Z;

    .line 37
    .line 38
    :goto_0
    invoke-static {v0, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0}, Lq0/Z;->D0()V

    .line 47
    .line 48
    .line 49
    iget-object v0, v0, Lq0/Z;->p:Lq0/Z;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p0}, Lq0/D;->A()V

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method public final W(Lo0/E;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->r:Lo0/E;

    .line 2
    .line 3
    invoke-static {v0, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, Lq0/D;->r:Lo0/E;

    .line 10
    .line 11
    iget-object v0, p0, Lq0/D;->s:Ly/s;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v0, Ly/s;->f:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v0, LG/j0;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lq0/D;->A()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final X(LS/q;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lq0/D;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lq0/D;->D:LS/q;

    .line 6
    .line 7
    sget-object v1, LS/n;->a:LS/n;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_4

    .line 17
    .line 18
    iget-boolean v0, p0, Lq0/D;->G:Z

    .line 19
    .line 20
    if-nez v0, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0}, Lq0/D;->D()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lq0/D;->d(LS/q;)V

    .line 29
    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iput-object p1, p0, Lq0/D;->E:LS/q;

    .line 33
    .line 34
    :goto_2
    return-void

    .line 35
    :cond_3
    const-string p1, "modifier is updated when deactivated"

    .line 36
    .line 37
    invoke-static {p1}, LY/h;->H(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v1

    .line 41
    :cond_4
    const-string p1, "Modifiers are not supported on virtual LayoutNodes"

    .line 42
    .line 43
    invoke-static {p1}, LY/h;->H(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v1
.end method

.method public final Y()V
    .locals 6

    .line 1
    iget v0, p0, Lq0/D;->g:I

    .line 2
    .line 3
    if-lez v0, :cond_4

    .line 4
    .line 5
    iget-boolean v0, p0, Lq0/D;->j:Z

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lq0/D;->j:Z

    .line 11
    .line 12
    iget-object v1, p0, Lq0/D;->i:LI/d;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    new-instance v1, LI/d;

    .line 17
    .line 18
    const/16 v2, 0x10

    .line 19
    .line 20
    new-array v2, v2, [Lq0/D;

    .line 21
    .line 22
    invoke-direct {v1, v2}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lq0/D;->i:LI/d;

    .line 26
    .line 27
    :cond_0
    invoke-virtual {v1}, LI/d;->g()V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lq0/D;->h:Ly/s;

    .line 31
    .line 32
    iget-object v2, v2, Ly/s;->e:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, LI/d;

    .line 35
    .line 36
    iget v3, v2, LI/d;->f:I

    .line 37
    .line 38
    if-lez v3, :cond_3

    .line 39
    .line 40
    iget-object v2, v2, LI/d;->d:[Ljava/lang/Object;

    .line 41
    .line 42
    :cond_1
    aget-object v4, v2, v0

    .line 43
    .line 44
    check-cast v4, Lq0/D;

    .line 45
    .line 46
    iget-boolean v5, v4, Lq0/D;->d:Z

    .line 47
    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    invoke-virtual {v4}, Lq0/D;->v()LI/d;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    iget v5, v1, LI/d;->f:I

    .line 55
    .line 56
    invoke-virtual {v1, v5, v4}, LI/d;->c(ILI/d;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v1, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    add-int/lit8 v0, v0, 0x1

    .line 64
    .line 65
    if-lt v0, v3, :cond_1

    .line 66
    .line 67
    :cond_3
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 68
    .line 69
    iget-object v1, v0, Lq0/K;->r:Lq0/J;

    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    iput-boolean v2, v1, Lq0/J;->x:Z

    .line 73
    .line 74
    iget-object v0, v0, Lq0/K;->s:Lq0/I;

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    iput-boolean v2, v0, Lq0/I;->u:Z

    .line 79
    .line 80
    :cond_4
    return-void
.end method

.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/D;->A:Lo0/A;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lo0/A;->f(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-boolean v1, p0, Lq0/D;->G:Z

    .line 10
    .line 11
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 12
    .line 13
    iget-object v1, v0, LG/t;->e:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lq0/n0;

    .line 16
    .line 17
    :goto_0
    if-eqz v1, :cond_2

    .line 18
    .line 19
    iget-boolean v2, v1, LS/p;->p:Z

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, LS/p;->r0()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    iget-object v0, v0, LG/t;->e:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Lq0/n0;

    .line 32
    .line 33
    move-object v1, v0

    .line 34
    :goto_1
    if-eqz v1, :cond_4

    .line 35
    .line 36
    iget-boolean v2, v1, LS/p;->p:Z

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {v1}, LS/p;->t0()V

    .line 41
    .line 42
    .line 43
    :cond_3
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_4
    :goto_2
    if-eqz v0, :cond_6

    .line 47
    .line 48
    iget-boolean v1, v0, LS/p;->p:Z

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    invoke-virtual {v0}, LS/p;->n0()V

    .line 53
    .line 54
    .line 55
    :cond_5
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_6
    invoke-virtual {p0}, Lq0/D;->D()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_7

    .line 63
    .line 64
    invoke-virtual {p0}, Lq0/D;->B()V

    .line 65
    .line 66
    .line 67
    :cond_7
    return-void
.end method

.method public final b()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lq0/D;->D()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    iget-object v0, p0, Lq0/D;->A:Lo0/A;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lo0/A;->f(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-boolean v0, p0, Lq0/D;->G:Z

    .line 16
    .line 17
    iget-object v2, p0, Lq0/D;->y:LG/t;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iput-boolean v1, p0, Lq0/D;->G:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lq0/D;->B()V

    .line 24
    .line 25
    .line 26
    goto :goto_3

    .line 27
    :cond_1
    iget-object v0, v2, LG/t;->e:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lq0/n0;

    .line 30
    .line 31
    :goto_0
    if-eqz v0, :cond_3

    .line 32
    .line 33
    iget-boolean v1, v0, LS/p;->p:Z

    .line 34
    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v0}, LS/p;->r0()V

    .line 38
    .line 39
    .line 40
    :cond_2
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    iget-object v0, v2, LG/t;->e:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, Lq0/n0;

    .line 46
    .line 47
    move-object v1, v0

    .line 48
    :goto_1
    if-eqz v1, :cond_5

    .line 49
    .line 50
    iget-boolean v3, v1, LS/p;->p:Z

    .line 51
    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    invoke-virtual {v1}, LS/p;->t0()V

    .line 55
    .line 56
    .line 57
    :cond_4
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_5
    :goto_2
    if-eqz v0, :cond_7

    .line 61
    .line 62
    iget-boolean v1, v0, LS/p;->p:Z

    .line 63
    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    invoke-virtual {v0}, LS/p;->n0()V

    .line 67
    .line 68
    .line 69
    :cond_6
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_7
    :goto_3
    sget-object v0, Lx0/j;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 73
    .line 74
    const/4 v1, 0x1

    .line 75
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iput v0, p0, Lq0/D;->e:I

    .line 80
    .line 81
    iget-object v0, v2, LG/t;->f:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v0, LS/p;

    .line 84
    .line 85
    :goto_4
    if-eqz v0, :cond_8

    .line 86
    .line 87
    invoke-virtual {v0}, LS/p;->m0()V

    .line 88
    .line 89
    .line 90
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_8
    invoke-virtual {v2}, LG/t;->i()V

    .line 94
    .line 95
    .line 96
    invoke-static {p0}, Lq0/D;->S(Lq0/D;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_9
    const-string v0, "onReuse is only expected on attached node"

    .line 101
    .line 102
    invoke-static {v0}, LY/h;->H(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const/4 v0, 0x0

    .line 106
    throw v0
.end method

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/D;->A:Lo0/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lo0/A;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 9
    .line 10
    iget-object v1, v0, LG/t;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lq0/Z;

    .line 13
    .line 14
    iget-object v0, v0, LG/t;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lq0/t;

    .line 17
    .line 18
    iget-object v0, v0, Lq0/Z;->p:Lq0/Z;

    .line 19
    .line 20
    :goto_0
    invoke-static {v1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    iput-boolean v2, v1, Lq0/Z;->r:Z

    .line 30
    .line 31
    iget-object v2, v1, Lq0/Z;->E:LA/K;

    .line 32
    .line 33
    invoke-virtual {v2}, LA/K;->invoke()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    iget-object v2, v1, Lq0/Z;->G:Lq0/e0;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual {v1, v2, v3}, Lq0/Z;->d1(Lkotlin/jvm/functions/Function1;Z)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v1, Lq0/Z;->o:Lq0/D;

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Lq0/D;->Q(Z)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v1, v1, Lq0/Z;->p:Lq0/Z;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return-void
.end method

.method public final d(LS/q;)V
    .locals 14

    .line 1
    iput-object p1, p0, Lq0/D;->D:LS/q;

    .line 2
    .line 3
    iget-object v6, p0, Lq0/D;->y:LG/t;

    .line 4
    .line 5
    iget-object v0, v6, LG/t;->f:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LS/p;

    .line 8
    .line 9
    sget-object v4, Lq0/W;->a:Lq0/V;

    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    if-eq v0, v4, :cond_20

    .line 13
    .line 14
    iput-object v4, v0, LS/p;->h:LS/p;

    .line 15
    .line 16
    iput-object v0, v4, LS/p;->i:LS/p;

    .line 17
    .line 18
    iget-object v0, v6, LG/t;->g:Ljava/lang/Object;

    .line 19
    .line 20
    move-object v8, v0

    .line 21
    check-cast v8, LI/d;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    if-eqz v8, :cond_0

    .line 25
    .line 26
    iget v1, v8, LI/d;->f:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v1, v0

    .line 30
    :goto_0
    iget-object v2, v6, LG/t;->h:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, LI/d;

    .line 33
    .line 34
    const/16 v3, 0x10

    .line 35
    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    new-instance v2, LI/d;

    .line 39
    .line 40
    new-array v5, v3, [LS/o;

    .line 41
    .line 42
    invoke-direct {v2, v5}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    move-object v9, v2

    .line 46
    iget v2, v9, LI/d;->f:I

    .line 47
    .line 48
    if-ge v2, v3, :cond_2

    .line 49
    .line 50
    move v2, v3

    .line 51
    :cond_2
    new-instance v5, LI/d;

    .line 52
    .line 53
    new-array v2, v2, [LS/q;

    .line 54
    .line 55
    invoke-direct {v5, v2}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5, p1}, LI/d;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object p1, v7

    .line 62
    :goto_1
    invoke-virtual {v5}, LI/d;->l()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    const/4 v10, 0x1

    .line 67
    if-eqz v2, :cond_6

    .line 68
    .line 69
    iget v2, v5, LI/d;->f:I

    .line 70
    .line 71
    sub-int/2addr v2, v10

    .line 72
    invoke-virtual {v5, v2}, LI/d;->n(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, LS/q;

    .line 77
    .line 78
    instance-of v10, v2, LS/k;

    .line 79
    .line 80
    if-eqz v10, :cond_3

    .line 81
    .line 82
    check-cast v2, LS/k;

    .line 83
    .line 84
    iget-object v10, v2, LS/k;->b:LS/q;

    .line 85
    .line 86
    invoke-virtual {v5, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v2, v2, LS/k;->a:LS/q;

    .line 90
    .line 91
    invoke-virtual {v5, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    instance-of v10, v2, LS/o;

    .line 96
    .line 97
    if-eqz v10, :cond_4

    .line 98
    .line 99
    invoke-virtual {v9, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    if-nez p1, :cond_5

    .line 104
    .line 105
    new-instance p1, LA/h0;

    .line 106
    .line 107
    const/16 v10, 0x1a

    .line 108
    .line 109
    invoke-direct {p1, v10, v9}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_5
    move-object v10, p1

    .line 113
    invoke-interface {v2, p1}, LS/q;->g(Lkotlin/jvm/functions/Function1;)Z

    .line 114
    .line 115
    .line 116
    move-object p1, v10

    .line 117
    goto :goto_1

    .line 118
    :cond_6
    iget p1, v9, LI/d;->f:I

    .line 119
    .line 120
    iget-object v2, v6, LG/t;->e:Ljava/lang/Object;

    .line 121
    .line 122
    move-object v11, v2

    .line 123
    check-cast v11, Lq0/n0;

    .line 124
    .line 125
    const-string v2, "expected prior modifier list to be non-empty"

    .line 126
    .line 127
    iget-object v5, v6, LG/t;->b:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v5, Lq0/D;

    .line 130
    .line 131
    if-ne p1, v1, :cond_11

    .line 132
    .line 133
    iget-object p1, v4, LS/p;->i:LS/p;

    .line 134
    .line 135
    move v3, v0

    .line 136
    :goto_2
    if-eqz p1, :cond_b

    .line 137
    .line 138
    if-ge v3, v1, :cond_b

    .line 139
    .line 140
    if-eqz v8, :cond_c

    .line 141
    .line 142
    iget-object v4, v8, LI/d;->d:[Ljava/lang/Object;

    .line 143
    .line 144
    aget-object v4, v4, v3

    .line 145
    .line 146
    check-cast v4, LS/o;

    .line 147
    .line 148
    iget-object v12, v9, LI/d;->d:[Ljava/lang/Object;

    .line 149
    .line 150
    aget-object v12, v12, v3

    .line 151
    .line 152
    check-cast v12, LS/o;

    .line 153
    .line 154
    invoke-static {v4, v12}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    if-eqz v13, :cond_7

    .line 159
    .line 160
    const/4 v13, 0x2

    .line 161
    goto :goto_3

    .line 162
    :cond_7
    invoke-static {v4, v12}, LS/a;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v13

    .line 166
    if-eqz v13, :cond_8

    .line 167
    .line 168
    move v13, v10

    .line 169
    goto :goto_3

    .line 170
    :cond_8
    move v13, v0

    .line 171
    :goto_3
    if-eqz v13, :cond_a

    .line 172
    .line 173
    if-eq v13, v10, :cond_9

    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_9
    invoke-static {v4, v12, p1}, LG/t;->l(LS/o;LS/o;LS/p;)V

    .line 177
    .line 178
    .line 179
    :goto_4
    iget-object p1, p1, LS/p;->i:LS/p;

    .line 180
    .line 181
    add-int/lit8 v3, v3, 0x1

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_a
    iget-object p1, p1, LS/p;->h:LS/p;

    .line 185
    .line 186
    :cond_b
    move-object v4, p1

    .line 187
    goto :goto_5

    .line 188
    :cond_c
    invoke-static {v2}, LY/h;->J(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v7

    .line 192
    :goto_5
    if-ge v3, v1, :cond_1a

    .line 193
    .line 194
    if-eqz v8, :cond_10

    .line 195
    .line 196
    if-eqz v4, :cond_f

    .line 197
    .line 198
    iget-object p1, v5, Lq0/D;->E:LS/q;

    .line 199
    .line 200
    if-eqz p1, :cond_d

    .line 201
    .line 202
    move v0, v10

    .line 203
    :cond_d
    xor-int/lit8 v5, v0, 0x1

    .line 204
    .line 205
    move-object v0, v6

    .line 206
    move v1, v3

    .line 207
    move-object v2, v8

    .line 208
    move-object v3, v9

    .line 209
    invoke-virtual/range {v0 .. v5}, LG/t;->j(ILI/d;LI/d;LS/p;Z)V

    .line 210
    .line 211
    .line 212
    :cond_e
    :goto_6
    move v0, v10

    .line 213
    goto/16 :goto_b

    .line 214
    .line 215
    :cond_f
    const-string p1, "structuralUpdate requires a non-null tail"

    .line 216
    .line 217
    invoke-static {p1}, LY/h;->J(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw v7

    .line 221
    :cond_10
    invoke-static {v2}, LY/h;->J(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw v7

    .line 225
    :cond_11
    iget-object v12, v5, Lq0/D;->E:LS/q;

    .line 226
    .line 227
    if-eqz v12, :cond_13

    .line 228
    .line 229
    if-nez v1, :cond_13

    .line 230
    .line 231
    move p1, v0

    .line 232
    :goto_7
    iget v1, v9, LI/d;->f:I

    .line 233
    .line 234
    if-ge p1, v1, :cond_12

    .line 235
    .line 236
    iget-object v1, v9, LI/d;->d:[Ljava/lang/Object;

    .line 237
    .line 238
    aget-object v1, v1, p1

    .line 239
    .line 240
    check-cast v1, LS/o;

    .line 241
    .line 242
    invoke-static {v1, v4}, LG/t;->b(LS/o;LS/p;)LS/p;

    .line 243
    .line 244
    .line 245
    move-result-object v4

    .line 246
    add-int/lit8 p1, p1, 0x1

    .line 247
    .line 248
    goto :goto_7

    .line 249
    :cond_12
    iget-object p1, v11, LS/p;->h:LS/p;

    .line 250
    .line 251
    :goto_8
    if-eqz p1, :cond_e

    .line 252
    .line 253
    sget-object v1, Lq0/W;->a:Lq0/V;

    .line 254
    .line 255
    if-eq p1, v1, :cond_e

    .line 256
    .line 257
    iget v1, p1, LS/p;->f:I

    .line 258
    .line 259
    or-int/2addr v0, v1

    .line 260
    iput v0, p1, LS/p;->g:I

    .line 261
    .line 262
    iget-object p1, p1, LS/p;->h:LS/p;

    .line 263
    .line 264
    goto :goto_8

    .line 265
    :cond_13
    if-nez p1, :cond_17

    .line 266
    .line 267
    if-eqz v8, :cond_16

    .line 268
    .line 269
    iget-object p1, v4, LS/p;->i:LS/p;

    .line 270
    .line 271
    move v1, v0

    .line 272
    :goto_9
    if-eqz p1, :cond_14

    .line 273
    .line 274
    iget v2, v8, LI/d;->f:I

    .line 275
    .line 276
    if-ge v1, v2, :cond_14

    .line 277
    .line 278
    invoke-static {p1}, LG/t;->c(LS/p;)LS/p;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    iget-object p1, p1, LS/p;->i:LS/p;

    .line 283
    .line 284
    add-int/lit8 v1, v1, 0x1

    .line 285
    .line 286
    goto :goto_9

    .line 287
    :cond_14
    invoke-virtual {v5}, Lq0/D;->s()Lq0/D;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    if-eqz p1, :cond_15

    .line 292
    .line 293
    iget-object p1, p1, Lq0/D;->y:LG/t;

    .line 294
    .line 295
    iget-object p1, p1, LG/t;->c:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast p1, Lq0/t;

    .line 298
    .line 299
    goto :goto_a

    .line 300
    :cond_15
    move-object p1, v7

    .line 301
    :goto_a
    iget-object v1, v6, LG/t;->c:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v1, Lq0/t;

    .line 304
    .line 305
    iput-object p1, v1, Lq0/Z;->q:Lq0/Z;

    .line 306
    .line 307
    iput-object v1, v6, LG/t;->d:Ljava/lang/Object;

    .line 308
    .line 309
    goto :goto_b

    .line 310
    :cond_16
    invoke-static {v2}, LY/h;->J(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    throw v7

    .line 314
    :cond_17
    if-nez v8, :cond_18

    .line 315
    .line 316
    new-instance v8, LI/d;

    .line 317
    .line 318
    new-array p1, v3, [LS/o;

    .line 319
    .line 320
    invoke-direct {v8, p1}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    :cond_18
    if-eqz v12, :cond_19

    .line 324
    .line 325
    move v0, v10

    .line 326
    :cond_19
    xor-int/lit8 v5, v0, 0x1

    .line 327
    .line 328
    const/4 v1, 0x0

    .line 329
    move-object v0, v6

    .line 330
    move-object v2, v8

    .line 331
    move-object v3, v9

    .line 332
    invoke-virtual/range {v0 .. v5}, LG/t;->j(ILI/d;LI/d;LS/p;Z)V

    .line 333
    .line 334
    .line 335
    goto :goto_6

    .line 336
    :cond_1a
    :goto_b
    iput-object v9, v6, LG/t;->g:Ljava/lang/Object;

    .line 337
    .line 338
    if-eqz v8, :cond_1b

    .line 339
    .line 340
    invoke-virtual {v8}, LI/d;->g()V

    .line 341
    .line 342
    .line 343
    goto :goto_c

    .line 344
    :cond_1b
    move-object v8, v7

    .line 345
    :goto_c
    iput-object v8, v6, LG/t;->h:Ljava/lang/Object;

    .line 346
    .line 347
    sget-object p1, Lq0/W;->a:Lq0/V;

    .line 348
    .line 349
    iget-object v1, p1, LS/p;->i:LS/p;

    .line 350
    .line 351
    if-nez v1, :cond_1c

    .line 352
    .line 353
    goto :goto_d

    .line 354
    :cond_1c
    move-object v11, v1

    .line 355
    :goto_d
    iput-object v7, v11, LS/p;->h:LS/p;

    .line 356
    .line 357
    iput-object v7, p1, LS/p;->i:LS/p;

    .line 358
    .line 359
    const/4 v1, -0x1

    .line 360
    iput v1, p1, LS/p;->g:I

    .line 361
    .line 362
    iput-object v7, p1, LS/p;->k:Lq0/Z;

    .line 363
    .line 364
    if-eq v11, p1, :cond_1f

    .line 365
    .line 366
    iput-object v11, v6, LG/t;->f:Ljava/lang/Object;

    .line 367
    .line 368
    if-eqz v0, :cond_1d

    .line 369
    .line 370
    invoke-virtual {v6}, LG/t;->k()V

    .line 371
    .line 372
    .line 373
    :cond_1d
    iget-object p1, p0, Lq0/D;->z:Lq0/K;

    .line 374
    .line 375
    invoke-virtual {p1}, Lq0/K;->h()V

    .line 376
    .line 377
    .line 378
    iget-object p1, p0, Lq0/D;->f:Lq0/D;

    .line 379
    .line 380
    if-nez p1, :cond_1e

    .line 381
    .line 382
    const/16 p1, 0x200

    .line 383
    .line 384
    invoke-virtual {v6, p1}, LG/t;->f(I)Z

    .line 385
    .line 386
    .line 387
    move-result p1

    .line 388
    if-eqz p1, :cond_1e

    .line 389
    .line 390
    invoke-virtual {p0, p0}, Lq0/D;->V(Lq0/D;)V

    .line 391
    .line 392
    .line 393
    :cond_1e
    return-void

    .line 394
    :cond_1f
    const-string p1, "trimChain did not update the head"

    .line 395
    .line 396
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    throw v7

    .line 400
    :cond_20
    const-string p1, "padChain called on already padded chain"

    .line 401
    .line 402
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    throw v7
.end method

.method public final e(Lr0/w;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    const/4 v3, 0x0

    .line 11
    if-eqz v0, :cond_19

    .line 12
    .line 13
    iget-object v0, p0, Lq0/D;->k:Lq0/D;

    .line 14
    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    iget-object v0, v0, Lq0/D;->l:Lr0/w;

    .line 18
    .line 19
    invoke-static {v0, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_3

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string v2, "Attaching to a different owner("

    .line 29
    .line 30
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p1, ") than the parent\'s owner("

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    iget-object p1, p1, Lq0/D;->l:Lr0/w;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object p1, v3

    .line 51
    :goto_1
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, "). This tree: "

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Lq0/D;->h(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p1, " Parent tree: "

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lq0/D;->k:Lq0/D;

    .line 72
    .line 73
    if-eqz p1, :cond_3

    .line 74
    .line 75
    invoke-virtual {p1, v1}, Lq0/D;->h(I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move-object p1, v3

    .line 81
    :goto_2
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v3

    .line 92
    :cond_4
    :goto_3
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iget-object v4, p0, Lq0/D;->z:Lq0/K;

    .line 97
    .line 98
    if-nez v0, :cond_5

    .line 99
    .line 100
    iget-object v5, v4, Lq0/K;->r:Lq0/J;

    .line 101
    .line 102
    iput-boolean v2, v5, Lq0/J;->t:Z

    .line 103
    .line 104
    iget-object v5, v4, Lq0/K;->s:Lq0/I;

    .line 105
    .line 106
    if-eqz v5, :cond_5

    .line 107
    .line 108
    iput-boolean v2, v5, Lq0/I;->r:Z

    .line 109
    .line 110
    :cond_5
    iget-object v5, p0, Lq0/D;->y:LG/t;

    .line 111
    .line 112
    iget-object v6, v5, LG/t;->d:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v6, Lq0/Z;

    .line 115
    .line 116
    if-eqz v0, :cond_6

    .line 117
    .line 118
    iget-object v7, v0, Lq0/D;->y:LG/t;

    .line 119
    .line 120
    iget-object v7, v7, LG/t;->c:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v7, Lq0/t;

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_6
    move-object v7, v3

    .line 126
    :goto_4
    iput-object v7, v6, Lq0/Z;->q:Lq0/Z;

    .line 127
    .line 128
    iput-object p1, p0, Lq0/D;->l:Lr0/w;

    .line 129
    .line 130
    if-eqz v0, :cond_7

    .line 131
    .line 132
    iget v6, v0, Lq0/D;->m:I

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_7
    const/4 v6, -0x1

    .line 136
    :goto_5
    add-int/2addr v6, v2

    .line 137
    iput v6, p0, Lq0/D;->m:I

    .line 138
    .line 139
    iget-object v6, p0, Lq0/D;->E:LS/q;

    .line 140
    .line 141
    if-eqz v6, :cond_8

    .line 142
    .line 143
    invoke-virtual {p0, v6}, Lq0/D;->d(LS/q;)V

    .line 144
    .line 145
    .line 146
    :cond_8
    iput-object v3, p0, Lq0/D;->E:LS/q;

    .line 147
    .line 148
    const/16 v3, 0x8

    .line 149
    .line 150
    invoke-virtual {v5, v3}, LG/t;->f(I)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-eqz v3, :cond_9

    .line 155
    .line 156
    invoke-virtual {p0}, Lq0/D;->B()V

    .line 157
    .line 158
    .line 159
    :cond_9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    iget-object v3, p0, Lq0/D;->k:Lq0/D;

    .line 163
    .line 164
    if-eqz v3, :cond_a

    .line 165
    .line 166
    iget-object v3, v3, Lq0/D;->f:Lq0/D;

    .line 167
    .line 168
    if-nez v3, :cond_b

    .line 169
    .line 170
    :cond_a
    iget-object v3, p0, Lq0/D;->f:Lq0/D;

    .line 171
    .line 172
    :cond_b
    invoke-virtual {p0, v3}, Lq0/D;->V(Lq0/D;)V

    .line 173
    .line 174
    .line 175
    iget-object v3, p0, Lq0/D;->f:Lq0/D;

    .line 176
    .line 177
    if-nez v3, :cond_c

    .line 178
    .line 179
    const/16 v3, 0x200

    .line 180
    .line 181
    invoke-virtual {v5, v3}, LG/t;->f(I)Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-eqz v3, :cond_c

    .line 186
    .line 187
    invoke-virtual {p0, p0}, Lq0/D;->V(Lq0/D;)V

    .line 188
    .line 189
    .line 190
    :cond_c
    iget-boolean v3, p0, Lq0/D;->G:Z

    .line 191
    .line 192
    if-nez v3, :cond_d

    .line 193
    .line 194
    iget-object v3, v5, LG/t;->f:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v3, LS/p;

    .line 197
    .line 198
    :goto_6
    if-eqz v3, :cond_d

    .line 199
    .line 200
    invoke-virtual {v3}, LS/p;->m0()V

    .line 201
    .line 202
    .line 203
    iget-object v3, v3, LS/p;->i:LS/p;

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_d
    iget-object v3, p0, Lq0/D;->h:Ly/s;

    .line 207
    .line 208
    iget-object v3, v3, Ly/s;->e:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v3, LI/d;

    .line 211
    .line 212
    iget v6, v3, LI/d;->f:I

    .line 213
    .line 214
    if-lez v6, :cond_f

    .line 215
    .line 216
    iget-object v3, v3, LI/d;->d:[Ljava/lang/Object;

    .line 217
    .line 218
    move v7, v1

    .line 219
    :cond_e
    aget-object v8, v3, v7

    .line 220
    .line 221
    check-cast v8, Lq0/D;

    .line 222
    .line 223
    invoke-virtual {v8, p1}, Lq0/D;->e(Lr0/w;)V

    .line 224
    .line 225
    .line 226
    add-int/2addr v7, v2

    .line 227
    if-lt v7, v6, :cond_e

    .line 228
    .line 229
    :cond_f
    iget-boolean p1, p0, Lq0/D;->G:Z

    .line 230
    .line 231
    if-nez p1, :cond_10

    .line 232
    .line 233
    invoke-virtual {v5}, LG/t;->i()V

    .line 234
    .line 235
    .line 236
    :cond_10
    invoke-virtual {p0}, Lq0/D;->A()V

    .line 237
    .line 238
    .line 239
    if-eqz v0, :cond_11

    .line 240
    .line 241
    invoke-virtual {v0}, Lq0/D;->A()V

    .line 242
    .line 243
    .line 244
    :cond_11
    iget-object p1, v5, LG/t;->d:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast p1, Lq0/Z;

    .line 247
    .line 248
    iget-object v0, v5, LG/t;->c:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v0, Lq0/t;

    .line 251
    .line 252
    iget-object v0, v0, Lq0/Z;->p:Lq0/Z;

    .line 253
    .line 254
    :goto_7
    invoke-static {p1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    if-nez v3, :cond_13

    .line 259
    .line 260
    if-eqz p1, :cond_13

    .line 261
    .line 262
    iget-object v3, p1, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 263
    .line 264
    invoke-virtual {p1, v3, v2}, Lq0/Z;->d1(Lkotlin/jvm/functions/Function1;Z)V

    .line 265
    .line 266
    .line 267
    iget-object v3, p1, Lq0/Z;->G:Lq0/e0;

    .line 268
    .line 269
    if-eqz v3, :cond_12

    .line 270
    .line 271
    invoke-interface {v3}, Lq0/e0;->invalidate()V

    .line 272
    .line 273
    .line 274
    :cond_12
    iget-object p1, p1, Lq0/Z;->p:Lq0/Z;

    .line 275
    .line 276
    goto :goto_7

    .line 277
    :cond_13
    invoke-virtual {v4}, Lq0/K;->h()V

    .line 278
    .line 279
    .line 280
    iget-boolean p1, p0, Lq0/D;->G:Z

    .line 281
    .line 282
    if-nez p1, :cond_18

    .line 283
    .line 284
    iget-object p1, v5, LG/t;->f:Ljava/lang/Object;

    .line 285
    .line 286
    check-cast p1, LS/p;

    .line 287
    .line 288
    iget v0, p1, LS/p;->g:I

    .line 289
    .line 290
    and-int/lit16 v0, v0, 0x1c00

    .line 291
    .line 292
    if-eqz v0, :cond_18

    .line 293
    .line 294
    :goto_8
    if-eqz p1, :cond_18

    .line 295
    .line 296
    iget v0, p1, LS/p;->f:I

    .line 297
    .line 298
    and-int/lit16 v3, v0, 0x400

    .line 299
    .line 300
    if-eqz v3, :cond_14

    .line 301
    .line 302
    move v3, v2

    .line 303
    goto :goto_9

    .line 304
    :cond_14
    move v3, v1

    .line 305
    :goto_9
    and-int/lit16 v4, v0, 0x800

    .line 306
    .line 307
    if-eqz v4, :cond_15

    .line 308
    .line 309
    move v4, v2

    .line 310
    goto :goto_a

    .line 311
    :cond_15
    move v4, v1

    .line 312
    :goto_a
    or-int/2addr v3, v4

    .line 313
    and-int/lit16 v0, v0, 0x1000

    .line 314
    .line 315
    if-eqz v0, :cond_16

    .line 316
    .line 317
    move v0, v2

    .line 318
    goto :goto_b

    .line 319
    :cond_16
    move v0, v1

    .line 320
    :goto_b
    or-int/2addr v0, v3

    .line 321
    if-eqz v0, :cond_17

    .line 322
    .line 323
    invoke-static {p1}, Lq0/a0;->a(LS/p;)V

    .line 324
    .line 325
    .line 326
    :cond_17
    iget-object p1, p1, LS/p;->i:LS/p;

    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_18
    return-void

    .line 330
    :cond_19
    new-instance p1, Ljava/lang/StringBuilder;

    .line 331
    .line 332
    const-string v0, "Cannot attach "

    .line 333
    .line 334
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 338
    .line 339
    .line 340
    const-string v0, " as it already is attached.  Tree: "

    .line 341
    .line 342
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {p0, v1}, Lq0/D;->h(I)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 357
    .line 358
    .line 359
    throw v3
.end method

.method public final f()V
    .locals 6

    .line 1
    iget v0, p0, Lq0/D;->H:I

    .line 2
    .line 3
    iput v0, p0, Lq0/D;->I:I

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    iput v0, p0, Lq0/D;->H:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lq0/D;->v()LI/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget v2, v1, LI/d;->f:I

    .line 13
    .line 14
    if-lez v2, :cond_2

    .line 15
    .line 16
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    :cond_0
    aget-object v4, v1, v3

    .line 20
    .line 21
    check-cast v4, Lq0/D;

    .line 22
    .line 23
    iget v5, v4, Lq0/D;->H:I

    .line 24
    .line 25
    if-eq v5, v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v4}, Lq0/D;->f()V

    .line 28
    .line 29
    .line 30
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 31
    .line 32
    if-lt v3, v2, :cond_0

    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public final g()V
    .locals 6

    .line 1
    iget v0, p0, Lq0/D;->H:I

    .line 2
    .line 3
    iput v0, p0, Lq0/D;->I:I

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    iput v0, p0, Lq0/D;->H:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lq0/D;->v()LI/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget v1, v0, LI/d;->f:I

    .line 13
    .line 14
    if-lez v1, :cond_2

    .line 15
    .line 16
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    :cond_0
    aget-object v3, v0, v2

    .line 20
    .line 21
    check-cast v3, Lq0/D;

    .line 22
    .line 23
    iget v4, v3, Lq0/D;->H:I

    .line 24
    .line 25
    const/4 v5, 0x2

    .line 26
    if-ne v4, v5, :cond_1

    .line 27
    .line 28
    invoke-virtual {v3}, Lq0/D;->g()V

    .line 29
    .line 30
    .line 31
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 32
    .line 33
    if-lt v2, v1, :cond_0

    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public final h(I)Ljava/lang/String;
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    if-ge v2, p1, :cond_0

    .line 9
    .line 10
    const-string v3, "  "

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string v2, "|-"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lq0/D;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const/16 v2, 0xa

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lq0/D;->v()LI/d;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget v3, v2, LI/d;->f:I

    .line 40
    .line 41
    if-lez v3, :cond_2

    .line 42
    .line 43
    iget-object v2, v2, LI/d;->d:[Ljava/lang/Object;

    .line 44
    .line 45
    move v4, v1

    .line 46
    :cond_1
    aget-object v5, v2, v4

    .line 47
    .line 48
    check-cast v5, Lq0/D;

    .line 49
    .line 50
    add-int/lit8 v6, p1, 0x1

    .line 51
    .line 52
    invoke-virtual {v5, v6}, Lq0/D;->h(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    add-int/lit8 v4, v4, 0x1

    .line 60
    .line 61
    if-lt v4, v3, :cond_1

    .line 62
    .line 63
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez p1, :cond_3

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    add-int/lit8 p1, p1, -0x1

    .line 74
    .line 75
    invoke-virtual {v0, v1, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const-string p1, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    .line 80
    .line 81
    invoke-static {v0, p1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    return-object v0
.end method

.method public final i()V
    .locals 10

    .line 1
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v3, "Cannot detach node that is already detached!  Tree: "

    .line 10
    .line 11
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    invoke-virtual {v3, v2}, Lq0/D;->h(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v2, v1

    .line 26
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, LY/h;->J(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v1

    .line 37
    :cond_1
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    iget-object v4, p0, Lq0/D;->z:Lq0/K;

    .line 42
    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    invoke-virtual {v3}, Lq0/D;->y()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Lq0/D;->A()V

    .line 49
    .line 50
    .line 51
    iget-object v3, v4, Lq0/K;->r:Lq0/J;

    .line 52
    .line 53
    const/4 v5, 0x3

    .line 54
    iput v5, v3, Lq0/J;->n:I

    .line 55
    .line 56
    iget-object v3, v4, Lq0/K;->s:Lq0/I;

    .line 57
    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    iput v5, v3, Lq0/I;->l:I

    .line 61
    .line 62
    :cond_2
    iget-object v3, v4, Lq0/K;->r:Lq0/J;

    .line 63
    .line 64
    iget-object v3, v3, Lq0/J;->v:Lq0/E;

    .line 65
    .line 66
    const/4 v5, 0x1

    .line 67
    iput-boolean v5, v3, Lq0/E;->b:Z

    .line 68
    .line 69
    iput-boolean v2, v3, Lq0/E;->c:Z

    .line 70
    .line 71
    iput-boolean v2, v3, Lq0/E;->d:Z

    .line 72
    .line 73
    iput-boolean v2, v3, Lq0/E;->e:Z

    .line 74
    .line 75
    iput-object v1, v3, Lq0/E;->f:Lq0/a;

    .line 76
    .line 77
    iget-object v3, v4, Lq0/K;->s:Lq0/I;

    .line 78
    .line 79
    if-eqz v3, :cond_3

    .line 80
    .line 81
    iget-object v3, v3, Lq0/I;->s:Lq0/E;

    .line 82
    .line 83
    if-eqz v3, :cond_3

    .line 84
    .line 85
    iput-boolean v5, v3, Lq0/E;->b:Z

    .line 86
    .line 87
    iput-boolean v2, v3, Lq0/E;->c:Z

    .line 88
    .line 89
    iput-boolean v2, v3, Lq0/E;->d:Z

    .line 90
    .line 91
    iput-boolean v2, v3, Lq0/E;->e:Z

    .line 92
    .line 93
    iput-object v1, v3, Lq0/E;->f:Lq0/a;

    .line 94
    .line 95
    :cond_3
    const/16 v3, 0x8

    .line 96
    .line 97
    iget-object v6, p0, Lq0/D;->y:LG/t;

    .line 98
    .line 99
    invoke-virtual {v6, v3}, LG/t;->f(I)Z

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    if-eqz v3, :cond_4

    .line 104
    .line 105
    invoke-virtual {p0}, Lq0/D;->B()V

    .line 106
    .line 107
    .line 108
    :cond_4
    iget-object v3, v6, LG/t;->e:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v3, Lq0/n0;

    .line 111
    .line 112
    move-object v6, v3

    .line 113
    :goto_1
    if-eqz v6, :cond_6

    .line 114
    .line 115
    iget-boolean v7, v6, LS/p;->p:Z

    .line 116
    .line 117
    if-eqz v7, :cond_5

    .line 118
    .line 119
    invoke-virtual {v6}, LS/p;->t0()V

    .line 120
    .line 121
    .line 122
    :cond_5
    iget-object v6, v6, LS/p;->h:LS/p;

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_6
    iput-boolean v5, p0, Lq0/D;->n:Z

    .line 126
    .line 127
    iget-object v6, p0, Lq0/D;->h:Ly/s;

    .line 128
    .line 129
    iget-object v6, v6, Ly/s;->e:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v6, LI/d;

    .line 132
    .line 133
    iget v7, v6, LI/d;->f:I

    .line 134
    .line 135
    if-lez v7, :cond_8

    .line 136
    .line 137
    iget-object v6, v6, LI/d;->d:[Ljava/lang/Object;

    .line 138
    .line 139
    move v8, v2

    .line 140
    :cond_7
    aget-object v9, v6, v8

    .line 141
    .line 142
    check-cast v9, Lq0/D;

    .line 143
    .line 144
    invoke-virtual {v9}, Lq0/D;->i()V

    .line 145
    .line 146
    .line 147
    add-int/2addr v8, v5

    .line 148
    if-lt v8, v7, :cond_7

    .line 149
    .line 150
    :cond_8
    iput-boolean v2, p0, Lq0/D;->n:Z

    .line 151
    .line 152
    :goto_2
    if-eqz v3, :cond_a

    .line 153
    .line 154
    iget-boolean v6, v3, LS/p;->p:Z

    .line 155
    .line 156
    if-eqz v6, :cond_9

    .line 157
    .line 158
    invoke-virtual {v3}, LS/p;->n0()V

    .line 159
    .line 160
    .line 161
    :cond_9
    iget-object v3, v3, LS/p;->h:LS/p;

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_a
    iget-object v3, v0, Lr0/w;->J:Lq0/Q;

    .line 165
    .line 166
    iget-object v6, v3, Lq0/Q;->b:Ly/s;

    .line 167
    .line 168
    iget-object v7, v6, Ly/s;->e:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v7, Ly/s;

    .line 171
    .line 172
    invoke-virtual {v7, p0}, Ly/s;->w(Lq0/D;)Z

    .line 173
    .line 174
    .line 175
    iget-object v6, v6, Ly/s;->f:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v6, Ly/s;

    .line 178
    .line 179
    invoke-virtual {v6, p0}, Ly/s;->w(Lq0/D;)Z

    .line 180
    .line 181
    .line 182
    iget-object v3, v3, Lq0/Q;->e:Ly/s;

    .line 183
    .line 184
    iget-object v3, v3, Ly/s;->e:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v3, LI/d;

    .line 187
    .line 188
    invoke-virtual {v3, p0}, LI/d;->m(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    iput-boolean v5, v0, Lr0/w;->B:Z

    .line 192
    .line 193
    iput-object v1, p0, Lq0/D;->l:Lr0/w;

    .line 194
    .line 195
    invoke-virtual {p0, v1}, Lq0/D;->V(Lq0/D;)V

    .line 196
    .line 197
    .line 198
    iput v2, p0, Lq0/D;->m:I

    .line 199
    .line 200
    iget-object v0, v4, Lq0/K;->r:Lq0/J;

    .line 201
    .line 202
    const v1, 0x7fffffff

    .line 203
    .line 204
    .line 205
    iput v1, v0, Lq0/J;->k:I

    .line 206
    .line 207
    iput v1, v0, Lq0/J;->j:I

    .line 208
    .line 209
    iput-boolean v2, v0, Lq0/J;->t:Z

    .line 210
    .line 211
    iget-object v0, v4, Lq0/K;->s:Lq0/I;

    .line 212
    .line 213
    if-eqz v0, :cond_b

    .line 214
    .line 215
    iput v1, v0, Lq0/I;->k:I

    .line 216
    .line 217
    iput v1, v0, Lq0/I;->j:I

    .line 218
    .line 219
    iput-boolean v2, v0, Lq0/I;->r:Z

    .line 220
    .line 221
    :cond_b
    return-void
.end method

.method public final j(LZ/p;Lc0/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 2
    .line 3
    iget-object v0, v0, LG/t;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lq0/Z;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lq0/Z;->A0(LZ/p;Lc0/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final k()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/D;->f:Lq0/D;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x5

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, v1, v2}, Lq0/D;->P(Lq0/D;ZI)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p0, v1, v2}, Lq0/D;->R(Lq0/D;ZI)V

    .line 12
    .line 13
    .line 14
    :goto_0
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 15
    .line 16
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 17
    .line 18
    iget-boolean v1, v0, Lq0/J;->l:Z

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-wide v0, v0, Lo0/M;->g:J

    .line 23
    .line 24
    new-instance v2, LL0/a;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, LL0/a;-><init>(J)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_1
    if-eqz v2, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iget-wide v1, v2, LL0/a;->a:J

    .line 38
    .line 39
    invoke-virtual {v0, p0, v1, v2}, Lr0/w;->u(Lq0/D;J)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    iget-object v0, p0, Lq0/D;->l:Lr0/w;

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-virtual {v0, v1}, Lr0/w;->t(Z)V

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_2
    return-void
.end method

.method public final l()Ljava/util/List;
    .locals 10

    .line 1
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->s:Lq0/I;

    .line 4
    .line 5
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lq0/I;->z:Lq0/K;

    .line 9
    .line 10
    iget-object v2, v1, Lq0/K;->a:Lq0/D;

    .line 11
    .line 12
    invoke-virtual {v2}, Lq0/D;->n()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    iget-boolean v2, v0, Lq0/I;->u:Z

    .line 16
    .line 17
    iget-object v3, v0, Lq0/I;->t:LI/d;

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v3}, LI/d;->f()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-object v1, v1, Lq0/K;->a:Lq0/D;

    .line 27
    .line 28
    invoke-virtual {v1}, Lq0/D;->v()LI/d;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iget v4, v2, LI/d;->f:I

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    if-lez v4, :cond_3

    .line 36
    .line 37
    iget-object v2, v2, LI/d;->d:[Ljava/lang/Object;

    .line 38
    .line 39
    move v6, v5

    .line 40
    :cond_1
    aget-object v7, v2, v6

    .line 41
    .line 42
    check-cast v7, Lq0/D;

    .line 43
    .line 44
    iget v8, v3, LI/d;->f:I

    .line 45
    .line 46
    if-gt v8, v6, :cond_2

    .line 47
    .line 48
    iget-object v7, v7, Lq0/D;->z:Lq0/K;

    .line 49
    .line 50
    iget-object v7, v7, Lq0/K;->s:Lq0/I;

    .line 51
    .line 52
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object v7, v7, Lq0/D;->z:Lq0/K;

    .line 60
    .line 61
    iget-object v7, v7, Lq0/K;->s:Lq0/I;

    .line 62
    .line 63
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v8, v3, LI/d;->d:[Ljava/lang/Object;

    .line 67
    .line 68
    aget-object v9, v8, v6

    .line 69
    .line 70
    aput-object v7, v8, v6

    .line 71
    .line 72
    :goto_0
    add-int/lit8 v6, v6, 0x1

    .line 73
    .line 74
    if-lt v6, v4, :cond_1

    .line 75
    .line 76
    :cond_3
    invoke-virtual {v1}, Lq0/D;->n()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, LI/a;

    .line 81
    .line 82
    iget-object v1, v1, LI/a;->d:LI/d;

    .line 83
    .line 84
    iget v1, v1, LI/d;->f:I

    .line 85
    .line 86
    iget v2, v3, LI/d;->f:I

    .line 87
    .line 88
    invoke-virtual {v3, v1, v2}, LI/d;->o(II)V

    .line 89
    .line 90
    .line 91
    iput-boolean v5, v0, Lq0/I;->u:Z

    .line 92
    .line 93
    invoke-virtual {v3}, LI/d;->f()Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    :goto_1
    return-object v0
.end method

.method public final m()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 4
    .line 5
    invoke-virtual {v0}, Lq0/J;->k0()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final n()Ljava/util/List;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/D;->v()LI/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LI/d;->f()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final o()Lx0/i;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lq0/D;->D()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-boolean v0, p0, Lq0/D;->G:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LG/t;->f(I)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lq0/D;->o:Lx0/i;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance v0, LD1/t;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lx0/i;

    .line 33
    .line 34
    invoke-direct {v1}, Lx0/i;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 38
    .line 39
    invoke-static {p0}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lr0/w;

    .line 44
    .line 45
    invoke-virtual {v1}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v2, LA/g0;

    .line 50
    .line 51
    const/4 v3, 0x5

    .line 52
    invoke-direct {v2, p0, v3, v0}, LA/g0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v3, v1, Lq0/h0;->d:Lq0/e;

    .line 56
    .line 57
    invoke-virtual {v1, p0, v3, v2}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, v0, LD1/t;->d:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lx0/i;

    .line 63
    .line 64
    iput-object v0, p0, Lq0/D;->o:Lx0/i;

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_2
    :goto_0
    iget-object v0, p0, Lq0/D;->o:Lx0/i;

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_3
    :goto_1
    const/4 v0, 0x0

    .line 71
    return-object v0
.end method

.method public final p()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->h:Ly/s;

    .line 2
    .line 3
    iget-object v0, v0, Ly/s;->e:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LI/d;

    .line 6
    .line 7
    invoke-virtual {v0}, LI/d;->f()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final q()I
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->s:Lq0/I;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lq0/I;->l:I

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x3

    .line 12
    :cond_1
    return v0
.end method

.method public final r()Ly/s;
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/D;->s:Ly/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ly/s;

    .line 6
    .line 7
    iget-object v1, p0, Lq0/D;->r:Lo0/E;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1}, Ly/s;-><init>(Lq0/D;Lo0/E;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lq0/D;->s:Ly/s;

    .line 13
    .line 14
    :cond_0
    return-object v0
.end method

.method public final s()Lq0/D;
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/D;->k:Lq0/D;

    .line 2
    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lq0/D;->d:Z

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, Lq0/D;->k:Lq0/D;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-object v0
.end method

.method public final t()I
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/D;->z:Lq0/K;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 4
    .line 5
    iget v0, v0, Lq0/J;->k:I

    .line 6
    .line 7
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lr0/Q;->p(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " children: "

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lq0/D;->n()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LI/a;

    .line 23
    .line 24
    iget-object v1, v1, LI/a;->d:LI/d;

    .line 25
    .line 26
    iget v1, v1, LI/d;->f:I

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, " measurePolicy: "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lq0/D;->r:Lo0/E;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method public final u()LI/d;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lq0/D;->q:Z

    .line 2
    .line 3
    iget-object v1, p0, Lq0/D;->p:LI/d;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, LI/d;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lq0/D;->v()LI/d;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget v2, v1, LI/d;->f:I

    .line 15
    .line 16
    invoke-virtual {v1, v2, v0}, LI/d;->c(ILI/d;)V

    .line 17
    .line 18
    .line 19
    sget-object v0, Lq0/D;->L:LA0/v;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, LI/d;->p(Ljava/util/Comparator;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Lq0/D;->q:Z

    .line 26
    .line 27
    :cond_0
    return-object v1
.end method

.method public final v()LI/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/D;->Y()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lq0/D;->g:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lq0/D;->h:Ly/s;

    .line 9
    .line 10
    iget-object v0, v0, Ly/s;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LI/d;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lq0/D;->i:LI/d;

    .line 16
    .line 17
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-object v0
.end method

.method public final w(JLq0/r;ZZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 2
    .line 3
    iget-object v1, v0, LG/t;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lq0/Z;

    .line 6
    .line 7
    sget-object v2, Lq0/Z;->H:LZ/L;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v1, p1, p2, v2}, Lq0/Z;->F0(JZ)J

    .line 11
    .line 12
    .line 13
    move-result-wide v5

    .line 14
    iget-object p1, v0, LG/t;->d:Ljava/lang/Object;

    .line 15
    .line 16
    move-object v3, p1

    .line 17
    check-cast v3, Lq0/Z;

    .line 18
    .line 19
    sget-object v4, Lq0/Z;->K:Lq0/d;

    .line 20
    .line 21
    move-object v7, p3

    .line 22
    move v8, p4

    .line 23
    move v9, p5

    .line 24
    invoke-virtual/range {v3 .. v9}, Lq0/Z;->M0(Lq0/d;JLq0/r;ZZ)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final x(ILq0/D;)V
    .locals 6

    .line 1
    iget-object v0, p2, Lq0/D;->k:Lq0/D;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    const/4 v3, 0x0

    .line 11
    const-string v4, " Other tree: "

    .line 12
    .line 13
    const-string v5, "Cannot insert "

    .line 14
    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    new-instance p1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, " because it already has a parent. This tree: "

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1}, Lq0/D;->h(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p2, p2, Lq0/D;->k:Lq0/D;

    .line 41
    .line 42
    if-eqz p2, :cond_1

    .line 43
    .line 44
    invoke-virtual {p2, v1}, Lq0/D;->h(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object p2, v3

    .line 50
    :goto_1
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v3

    .line 61
    :cond_2
    iget-object v0, p2, Lq0/D;->l:Lr0/w;

    .line 62
    .line 63
    if-nez v0, :cond_6

    .line 64
    .line 65
    iput-object p0, p2, Lq0/D;->k:Lq0/D;

    .line 66
    .line 67
    iget-object v0, p0, Lq0/D;->h:Ly/s;

    .line 68
    .line 69
    iget-object v1, v0, Ly/s;->e:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v1, LI/d;

    .line 72
    .line 73
    invoke-virtual {v1, p1, p2}, LI/d;->a(ILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, v0, Ly/s;->f:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p1, LA/K;

    .line 79
    .line 80
    invoke-virtual {p1}, LA/K;->invoke()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Lq0/D;->K()V

    .line 84
    .line 85
    .line 86
    iget-boolean p1, p2, Lq0/D;->d:Z

    .line 87
    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    iget p1, p0, Lq0/D;->g:I

    .line 91
    .line 92
    add-int/2addr p1, v2

    .line 93
    iput p1, p0, Lq0/D;->g:I

    .line 94
    .line 95
    :cond_3
    invoke-virtual {p0}, Lq0/D;->C()V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lq0/D;->l:Lr0/w;

    .line 99
    .line 100
    if-eqz p1, :cond_4

    .line 101
    .line 102
    invoke-virtual {p2, p1}, Lq0/D;->e(Lr0/w;)V

    .line 103
    .line 104
    .line 105
    :cond_4
    iget-object p1, p2, Lq0/D;->z:Lq0/K;

    .line 106
    .line 107
    iget p1, p1, Lq0/K;->n:I

    .line 108
    .line 109
    if-lez p1, :cond_5

    .line 110
    .line 111
    iget-object p1, p0, Lq0/D;->z:Lq0/K;

    .line 112
    .line 113
    iget p2, p1, Lq0/K;->n:I

    .line 114
    .line 115
    add-int/2addr p2, v2

    .line 116
    invoke-virtual {p1, p2}, Lq0/K;->b(I)V

    .line 117
    .line 118
    .line 119
    :cond_5
    return-void

    .line 120
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v0, " because it already has an owner. This tree: "

    .line 129
    .line 130
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v1}, Lq0/D;->h(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p2, v1}, Lq0/D;->h(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw v3
.end method

.method public final y()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lq0/D;->C:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 7
    .line 8
    iget-object v2, v0, LG/t;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, Lq0/t;

    .line 11
    .line 12
    iget-object v0, v0, LG/t;->d:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lq0/Z;

    .line 15
    .line 16
    iget-object v0, v0, Lq0/Z;->q:Lq0/Z;

    .line 17
    .line 18
    iput-object v1, p0, Lq0/D;->B:Lq0/Z;

    .line 19
    .line 20
    :goto_0
    invoke-static {v2, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_3

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    iget-object v3, v2, Lq0/Z;->G:Lq0/e0;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    move-object v3, v1

    .line 32
    :goto_1
    if-eqz v3, :cond_1

    .line 33
    .line 34
    iput-object v2, p0, Lq0/D;->B:Lq0/Z;

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    if-eqz v2, :cond_2

    .line 38
    .line 39
    iget-object v2, v2, Lq0/Z;->q:Lq0/Z;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    move-object v2, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    :goto_2
    iget-object v0, p0, Lq0/D;->B:Lq0/Z;

    .line 45
    .line 46
    if-eqz v0, :cond_5

    .line 47
    .line 48
    iget-object v2, v0, Lq0/Z;->G:Lq0/e0;

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const-string v0, "layer was not set"

    .line 54
    .line 55
    invoke-static {v0}, LY/h;->J(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v1

    .line 59
    :cond_5
    :goto_3
    if-eqz v0, :cond_6

    .line 60
    .line 61
    invoke-virtual {v0}, Lq0/Z;->O0()V

    .line 62
    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_6
    invoke-virtual {p0}, Lq0/D;->s()Lq0/D;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_7

    .line 70
    .line 71
    invoke-virtual {v0}, Lq0/D;->y()V

    .line 72
    .line 73
    .line 74
    :cond_7
    :goto_4
    return-void
.end method

.method public final z()V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/D;->y:LG/t;

    .line 2
    .line 3
    iget-object v1, v0, LG/t;->d:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lq0/Z;

    .line 6
    .line 7
    iget-object v2, v0, LG/t;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lq0/t;

    .line 10
    .line 11
    :goto_0
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    .line 14
    .line 15
    invoke-static {v1, v3}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v1, Lq0/y;

    .line 19
    .line 20
    iget-object v3, v1, Lq0/Z;->G:Lq0/e0;

    .line 21
    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    invoke-interface {v3}, Lq0/e0;->invalidate()V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v1, v1, Lq0/Z;->p:Lq0/Z;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v0, v0, LG/t;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Lq0/t;

    .line 33
    .line 34
    iget-object v0, v0, Lq0/Z;->G:Lq0/e0;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-interface {v0}, Lq0/e0;->invalidate()V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method
