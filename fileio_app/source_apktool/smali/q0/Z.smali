.class public abstract Lq0/Z;
.super Lq0/N;
.source "SourceFile"

# interfaces
.implements Lo0/D;
.implements Lo0/p;
.implements Lq0/g0;


# static fields
.field public static final H:LZ/L;

.field public static final I:Lq0/u;

.field public static final J:[F

.field public static final K:Lq0/d;

.field public static final L:Lq0/d;


# instance fields
.field public A:F

.field public B:LY/b;

.field public C:Lq0/u;

.field public final D:LD/z;

.field public final E:LA/K;

.field public F:Z

.field public G:Lq0/e0;

.field public final o:Lq0/D;

.field public p:Lq0/Z;

.field public q:Lq0/Z;

.field public r:Z

.field public s:Z

.field public t:Lkotlin/jvm/functions/Function1;

.field public u:LL0/b;

.field public v:LL0/k;

.field public w:F

.field public x:Lo0/F;

.field public y:Ljava/util/LinkedHashMap;

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LZ/L;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    iput v1, v0, LZ/L;->e:F

    .line 9
    .line 10
    iput v1, v0, LZ/L;->f:F

    .line 11
    .line 12
    iput v1, v0, LZ/L;->g:F

    .line 13
    .line 14
    sget-wide v1, LZ/B;->a:J

    .line 15
    .line 16
    iput-wide v1, v0, LZ/L;->k:J

    .line 17
    .line 18
    iput-wide v1, v0, LZ/L;->l:J

    .line 19
    .line 20
    const/high16 v1, 0x41000000    # 8.0f

    .line 21
    .line 22
    iput v1, v0, LZ/L;->p:F

    .line 23
    .line 24
    sget-wide v1, LZ/T;->b:J

    .line 25
    .line 26
    iput-wide v1, v0, LZ/L;->q:J

    .line 27
    .line 28
    sget-object v1, LZ/J;->a:LE0/a;

    .line 29
    .line 30
    iput-object v1, v0, LZ/L;->r:LZ/O;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    iput v1, v0, LZ/L;->t:I

    .line 34
    .line 35
    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    iput-wide v1, v0, LZ/L;->u:J

    .line 41
    .line 42
    invoke-static {}, La/a;->b()LL0/c;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, v0, LZ/L;->v:LL0/b;

    .line 47
    .line 48
    sget-object v1, LL0/k;->d:LL0/k;

    .line 49
    .line 50
    iput-object v1, v0, LZ/L;->w:LL0/k;

    .line 51
    .line 52
    sput-object v0, Lq0/Z;->H:LZ/L;

    .line 53
    .line 54
    new-instance v0, Lq0/u;

    .line 55
    .line 56
    invoke-direct {v0}, Lq0/u;-><init>()V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lq0/Z;->I:Lq0/u;

    .line 60
    .line 61
    invoke-static {}, LZ/D;->a()[F

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lq0/Z;->J:[F

    .line 66
    .line 67
    new-instance v0, Lq0/d;

    .line 68
    .line 69
    const/4 v1, 0x1

    .line 70
    invoke-direct {v0, v1}, Lq0/d;-><init>(I)V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lq0/Z;->K:Lq0/d;

    .line 74
    .line 75
    new-instance v0, Lq0/d;

    .line 76
    .line 77
    const/4 v1, 0x2

    .line 78
    invoke-direct {v0, v1}, Lq0/d;-><init>(I)V

    .line 79
    .line 80
    .line 81
    sput-object v0, Lq0/Z;->L:Lq0/d;

    .line 82
    .line 83
    return-void
.end method

.method public constructor <init>(Lq0/D;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lq0/N;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/Z;->o:Lq0/D;

    .line 5
    .line 6
    iget-object v0, p1, Lq0/D;->t:LL0/b;

    .line 7
    .line 8
    iput-object v0, p0, Lq0/Z;->u:LL0/b;

    .line 9
    .line 10
    iget-object p1, p1, Lq0/D;->u:LL0/k;

    .line 11
    .line 12
    iput-object p1, p0, Lq0/Z;->v:LL0/k;

    .line 13
    .line 14
    const p1, 0x3f4ccccd    # 0.8f

    .line 15
    .line 16
    .line 17
    iput p1, p0, Lq0/Z;->w:F

    .line 18
    .line 19
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    iput-wide v0, p0, Lq0/Z;->z:J

    .line 22
    .line 23
    new-instance p1, LD/z;

    .line 24
    .line 25
    const/16 v0, 0xa

    .line 26
    .line 27
    invoke-direct {p1, v0, p0}, LD/z;-><init>(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lq0/Z;->D:LD/z;

    .line 31
    .line 32
    new-instance p1, LA/K;

    .line 33
    .line 34
    const/16 v0, 0x19

    .line 35
    .line 36
    invoke-direct {p1, v0, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lq0/Z;->E:LA/K;

    .line 40
    .line 41
    return-void
.end method

.method public static Z0(Lo0/p;)Lq0/Z;
    .locals 1

    .line 1
    instance-of v0, p0, Lo0/C;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lo0/C;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, v0, Lo0/C;->d:Lq0/O;

    .line 13
    .line 14
    iget-object v0, v0, Lq0/O;->o:Lq0/Z;

    .line 15
    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    :cond_1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"

    .line 19
    .line 20
    invoke-static {p0, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    move-object v0, p0

    .line 24
    check-cast v0, Lq0/Z;

    .line 25
    .line 26
    :cond_2
    return-object v0
.end method


# virtual methods
.method public final A0(LZ/p;Lc0/b;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lq0/e0;->a(LZ/p;Lc0/b;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 10
    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    shr-long v2, v0, v2

    .line 14
    .line 15
    long-to-int v2, v2

    .line 16
    int-to-float v2, v2

    .line 17
    const-wide v3, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v0, v3

    .line 23
    long-to-int v0, v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-interface {p1, v2, v0}, LZ/p;->q(FF)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Lq0/Z;->C0(LZ/p;Lc0/b;)V

    .line 29
    .line 30
    .line 31
    neg-float p2, v2

    .line 32
    neg-float v0, v0

    .line 33
    invoke-interface {p1, p2, v0}, LZ/p;->q(FF)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method public final B0(LZ/p;LZ/g;)V
    .locals 10

    .line 1
    iget-wide v0, p0, Lo0/M;->f:J

    .line 2
    .line 3
    const/16 v2, 0x20

    .line 4
    .line 5
    shr-long v2, v0, v2

    .line 6
    .line 7
    long-to-int v2, v2

    .line 8
    int-to-float v2, v2

    .line 9
    const/high16 v3, 0x3f000000    # 0.5f

    .line 10
    .line 11
    sub-float v7, v2, v3

    .line 12
    .line 13
    const-wide v4, 0xffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    and-long/2addr v0, v4

    .line 19
    long-to-int v0, v0

    .line 20
    int-to-float v0, v0

    .line 21
    sub-float v8, v0, v3

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/high16 v5, 0x3f000000    # 0.5f

    .line 27
    .line 28
    const/high16 v6, 0x3f000000    # 0.5f

    .line 29
    .line 30
    move-object v4, p1

    .line 31
    move-object v9, p2

    .line 32
    invoke-interface/range {v4 .. v9}, LZ/p;->m(FFFFLZ/g;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final C0(LZ/p;Lc0/b;)V
    .locals 14

    .line 1
    move-object v7, p0

    .line 2
    const/4 v8, 0x4

    .line 3
    invoke-virtual {p0, v8}, Lq0/Z;->J0(I)LS/p;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p2}, Lq0/Z;->U0(LZ/p;Lc0/b;)V

    .line 10
    .line 11
    .line 12
    goto/16 :goto_4

    .line 13
    .line 14
    :cond_0
    iget-object v1, v7, Lq0/Z;->o:Lq0/D;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lr0/w;

    .line 24
    .line 25
    invoke-virtual {v1}, Lr0/w;->getSharedDrawScope()Lq0/F;

    .line 26
    .line 27
    .line 28
    move-result-object v9

    .line 29
    iget-wide v1, v7, Lo0/M;->f:J

    .line 30
    .line 31
    invoke-static {v1, v2}, Li0/c;->I(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v10

    .line 35
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/4 v12, 0x0

    .line 39
    move-object v13, v12

    .line 40
    :goto_0
    if-eqz v0, :cond_8

    .line 41
    .line 42
    instance-of v1, v0, Lq0/o;

    .line 43
    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    move-object v5, v0

    .line 47
    check-cast v5, Lq0/o;

    .line 48
    .line 49
    move-object v0, v9

    .line 50
    move-object v1, p1

    .line 51
    move-wide v2, v10

    .line 52
    move-object v4, p0

    .line 53
    move-object/from16 v6, p2

    .line 54
    .line 55
    invoke-virtual/range {v0 .. v6}, Lq0/F;->c(LZ/p;JLq0/Z;Lq0/o;Lc0/b;)V

    .line 56
    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_1
    iget v1, v0, LS/p;->f:I

    .line 60
    .line 61
    and-int/2addr v1, v8

    .line 62
    if-eqz v1, :cond_7

    .line 63
    .line 64
    instance-of v1, v0, Lq0/m;

    .line 65
    .line 66
    if-eqz v1, :cond_7

    .line 67
    .line 68
    move-object v1, v0

    .line 69
    check-cast v1, Lq0/m;

    .line 70
    .line 71
    iget-object v1, v1, Lq0/m;->r:LS/p;

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    :goto_1
    const/4 v3, 0x1

    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    iget v4, v1, LS/p;->f:I

    .line 78
    .line 79
    and-int/2addr v4, v8

    .line 80
    if-eqz v4, :cond_5

    .line 81
    .line 82
    add-int/lit8 v2, v2, 0x1

    .line 83
    .line 84
    if-ne v2, v3, :cond_2

    .line 85
    .line 86
    move-object v0, v1

    .line 87
    goto :goto_2

    .line 88
    :cond_2
    if-nez v13, :cond_3

    .line 89
    .line 90
    new-instance v13, LI/d;

    .line 91
    .line 92
    const/16 v3, 0x10

    .line 93
    .line 94
    new-array v3, v3, [LS/p;

    .line 95
    .line 96
    invoke-direct {v13, v3}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    if-eqz v0, :cond_4

    .line 100
    .line 101
    invoke-virtual {v13, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    move-object v0, v12

    .line 105
    :cond_4
    invoke-virtual {v13, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    :goto_2
    iget-object v1, v1, LS/p;->i:LS/p;

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_6
    if-ne v2, v3, :cond_7

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_7
    :goto_3
    invoke-static {v13}, Lq0/f;->f(LI/d;)LS/p;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    goto :goto_0

    .line 119
    :cond_8
    :goto_4
    return-void
.end method

.method public abstract D0()V
.end method

.method public final E0(Lq0/Z;)Lq0/Z;
    .locals 5

    .line 1
    iget-object v0, p1, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/Z;->o:Lq0/D;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1}, Lq0/Z;->I0()LS/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v1, v1, LS/p;->d:LS/p;

    .line 16
    .line 17
    iget-boolean v2, v1, LS/p;->p:Z

    .line 18
    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 22
    .line 23
    :goto_0
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget v2, v1, LS/p;->f:I

    .line 26
    .line 27
    and-int/lit8 v2, v2, 0x2

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    if-ne v1, v0, :cond_0

    .line 32
    .line 33
    return-object p1

    .line 34
    :cond_0
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return-object p0

    .line 38
    :cond_2
    const-string p1, "visitLocalAncestors called on an unattached node"

    .line 39
    .line 40
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    throw p1

    .line 45
    :cond_3
    :goto_1
    iget v2, v0, Lq0/D;->m:I

    .line 46
    .line 47
    iget v3, v1, Lq0/D;->m:I

    .line 48
    .line 49
    if-le v2, v3, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0}, Lq0/D;->s()Lq0/D;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_4
    move-object v2, v1

    .line 60
    :goto_2
    iget v3, v2, Lq0/D;->m:I

    .line 61
    .line 62
    iget v4, v0, Lq0/D;->m:I

    .line 63
    .line 64
    if-le v3, v4, :cond_5

    .line 65
    .line 66
    invoke-virtual {v2}, Lq0/D;->s()Lq0/D;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_5
    :goto_3
    if-eq v0, v2, :cond_7

    .line 75
    .line 76
    invoke-virtual {v0}, Lq0/D;->s()Lq0/D;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v2}, Lq0/D;->s()Lq0/D;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    if-eqz v0, :cond_6

    .line 85
    .line 86
    if-eqz v2, :cond_6

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 90
    .line 91
    const-string v0, "layouts are not part of the same hierarchy"

    .line 92
    .line 93
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p1

    .line 97
    :cond_7
    if-ne v2, v1, :cond_8

    .line 98
    .line 99
    move-object p1, p0

    .line 100
    goto :goto_4

    .line 101
    :cond_8
    iget-object v1, p1, Lq0/Z;->o:Lq0/D;

    .line 102
    .line 103
    if-ne v0, v1, :cond_9

    .line 104
    .line 105
    goto :goto_4

    .line 106
    :cond_9
    iget-object p1, v0, Lq0/D;->y:LG/t;

    .line 107
    .line 108
    iget-object p1, p1, LG/t;->c:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast p1, Lq0/t;

    .line 111
    .line 112
    :goto_4
    return-object p1
.end method

.method public final F0(JZ)J
    .locals 4

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-boolean p3, p0, Lq0/N;->i:Z

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 9
    .line 10
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    const/16 v2, 0x20

    .line 15
    .line 16
    shr-long v2, v0, v2

    .line 17
    .line 18
    long-to-int v2, v2

    .line 19
    int-to-float v2, v2

    .line 20
    sub-float/2addr p3, v2

    .line 21
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const-wide v2, 0xffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long/2addr v0, v2

    .line 31
    long-to-int p2, v0

    .line 32
    int-to-float p2, p2

    .line 33
    sub-float/2addr p1, p2

    .line 34
    invoke-static {p3, p1}, LY/d;->z(FF)J

    .line 35
    .line 36
    .line 37
    move-result-wide p1

    .line 38
    :goto_0
    iget-object p3, p0, Lq0/Z;->G:Lq0/e0;

    .line 39
    .line 40
    if-eqz p3, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    invoke-interface {p3, p1, p2, v0}, Lq0/e0;->e(JZ)J

    .line 44
    .line 45
    .line 46
    move-result-wide p1

    .line 47
    :cond_1
    return-wide p1
.end method

.method public abstract G0()Lq0/O;
.end method

.method public final H0()J
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/Z;->u:LL0/b;

    .line 2
    .line 3
    iget-object v1, p0, Lq0/Z;->o:Lq0/D;

    .line 4
    .line 5
    iget-object v1, v1, Lq0/D;->v:Lr0/W0;

    .line 6
    .line 7
    invoke-interface {v1}, Lr0/W0;->g()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-interface {v0, v1, v2}, LL0/b;->B(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public abstract I0()LS/p;
.end method

.method public final J()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lq0/Z;->r:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 10
    .line 11
    invoke-virtual {v0}, Lq0/D;->D()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public final J0(I)LS/p;
    .locals 3

    .line 1
    invoke-static {p1}, Lq0/a0;->h(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lq0/Z;->K0(Z)LS/p;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_1
    if-eqz v0, :cond_3

    .line 22
    .line 23
    iget v2, v0, LS/p;->g:I

    .line 24
    .line 25
    and-int/2addr v2, p1

    .line 26
    if-eqz v2, :cond_3

    .line 27
    .line 28
    iget v2, v0, LS/p;->f:I

    .line 29
    .line 30
    and-int/2addr v2, p1

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_2
    if-eq v0, v1, :cond_3

    .line 35
    .line 36
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    :goto_2
    const/4 p1, 0x0

    .line 40
    return-object p1
.end method

.method public final K0(Z)LS/p;
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/D;->y:LG/t;

    .line 4
    .line 5
    iget-object v1, v0, LG/t;->d:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lq0/Z;

    .line 8
    .line 9
    if-ne v1, p0, :cond_0

    .line 10
    .line 11
    iget-object p1, v0, LG/t;->f:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, LS/p;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-object p1, p0, Lq0/Z;->q:Lq0/Z;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lq0/Z;->I0()LS/p;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p1, LS/p;->i:LS/p;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move-object p1, v0

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object p1, p0, Lq0/Z;->q:Lq0/Z;

    .line 35
    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p1}, Lq0/Z;->I0()LS/p;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    :goto_0
    return-object p1
.end method

.method public final L()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lo0/M;->f:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final L0(LS/p;Lq0/d;JLq0/r;ZZ)V
    .locals 12

    .line 1
    move-object v9, p1

    .line 2
    move-object/from16 v10, p5

    .line 3
    .line 4
    if-nez v9, :cond_0

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p2

    .line 8
    move-wide v2, p3

    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move/from16 v5, p6

    .line 12
    .line 13
    move/from16 v6, p7

    .line 14
    .line 15
    invoke-virtual/range {v0 .. v6}, Lq0/Z;->N0(Lq0/d;JLq0/r;ZZ)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_5

    .line 19
    .line 20
    :cond_0
    new-instance v11, Lq0/X;

    .line 21
    .line 22
    move-object v0, v11

    .line 23
    move-object v1, p0

    .line 24
    move-object v2, p1

    .line 25
    move-object v3, p2

    .line 26
    move-wide v4, p3

    .line 27
    move-object/from16 v6, p5

    .line 28
    .line 29
    move/from16 v7, p6

    .line 30
    .line 31
    move/from16 v8, p7

    .line 32
    .line 33
    invoke-direct/range {v0 .. v8}, Lq0/X;-><init>(Lq0/Z;LS/p;Lq0/d;JLq0/r;ZZ)V

    .line 34
    .line 35
    .line 36
    const/high16 v0, -0x40800000    # -1.0f

    .line 37
    .line 38
    move/from16 v1, p7

    .line 39
    .line 40
    invoke-virtual {v10, p1, v0, v1, v11}, Lq0/r;->b(LS/p;FZLkotlin/jvm/functions/Function0;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, v9, LS/p;->k:Lq0/Z;

    .line 44
    .line 45
    if-eqz v0, :cond_c

    .line 46
    .line 47
    const/16 v1, 0x10

    .line 48
    .line 49
    invoke-static {v1}, Lq0/a0;->h(I)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {v0, v2}, Lq0/Z;->K0(Z)LS/p;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const/4 v2, 0x0

    .line 58
    if-nez v0, :cond_1

    .line 59
    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :cond_1
    iget-boolean v3, v0, LS/p;->p:Z

    .line 63
    .line 64
    if-eqz v3, :cond_b

    .line 65
    .line 66
    iget-object v0, v0, LS/p;->d:LS/p;

    .line 67
    .line 68
    iget-boolean v3, v0, LS/p;->p:Z

    .line 69
    .line 70
    const/4 v4, 0x0

    .line 71
    if-eqz v3, :cond_a

    .line 72
    .line 73
    iget v3, v0, LS/p;->g:I

    .line 74
    .line 75
    and-int/2addr v3, v1

    .line 76
    if-eqz v3, :cond_b

    .line 77
    .line 78
    :goto_0
    if-eqz v0, :cond_b

    .line 79
    .line 80
    iget v3, v0, LS/p;->f:I

    .line 81
    .line 82
    and-int/2addr v3, v1

    .line 83
    if-eqz v3, :cond_9

    .line 84
    .line 85
    move-object v3, v0

    .line 86
    move-object v5, v4

    .line 87
    :goto_1
    if-eqz v3, :cond_9

    .line 88
    .line 89
    instance-of v6, v3, Lq0/k0;

    .line 90
    .line 91
    if-eqz v6, :cond_2

    .line 92
    .line 93
    check-cast v3, Lq0/k0;

    .line 94
    .line 95
    invoke-interface {v3}, Lq0/k0;->w()Z

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-eqz v3, :cond_8

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_2
    iget v6, v3, LS/p;->f:I

    .line 103
    .line 104
    and-int/2addr v6, v1

    .line 105
    if-eqz v6, :cond_8

    .line 106
    .line 107
    instance-of v6, v3, Lq0/m;

    .line 108
    .line 109
    if-eqz v6, :cond_8

    .line 110
    .line 111
    move-object v6, v3

    .line 112
    check-cast v6, Lq0/m;

    .line 113
    .line 114
    iget-object v6, v6, Lq0/m;->r:LS/p;

    .line 115
    .line 116
    move v7, v2

    .line 117
    :goto_2
    const/4 v8, 0x1

    .line 118
    if-eqz v6, :cond_7

    .line 119
    .line 120
    iget v9, v6, LS/p;->f:I

    .line 121
    .line 122
    and-int/2addr v9, v1

    .line 123
    if-eqz v9, :cond_6

    .line 124
    .line 125
    add-int/lit8 v7, v7, 0x1

    .line 126
    .line 127
    if-ne v7, v8, :cond_3

    .line 128
    .line 129
    move-object v3, v6

    .line 130
    goto :goto_3

    .line 131
    :cond_3
    if-nez v5, :cond_4

    .line 132
    .line 133
    new-instance v5, LI/d;

    .line 134
    .line 135
    new-array v8, v1, [LS/p;

    .line 136
    .line 137
    invoke-direct {v5, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_4
    if-eqz v3, :cond_5

    .line 141
    .line 142
    invoke-virtual {v5, v3}, LI/d;->b(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    move-object v3, v4

    .line 146
    :cond_5
    invoke-virtual {v5, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_6
    :goto_3
    iget-object v6, v6, LS/p;->i:LS/p;

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_7
    if-ne v7, v8, :cond_8

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_8
    invoke-static {v5}, Lq0/f;->f(LI/d;)LS/p;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    goto :goto_1

    .line 160
    :cond_9
    iget-object v0, v0, LS/p;->i:LS/p;

    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_a
    const-string v0, "visitLocalDescendants called on an unattached node"

    .line 164
    .line 165
    invoke-static {v0}, LY/h;->I(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    throw v4

    .line 169
    :cond_b
    :goto_4
    iput-boolean v2, v10, Lq0/r;->h:Z

    .line 170
    .line 171
    :cond_c
    :goto_5
    return-void
.end method

.method public final M(J)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LS/p;->p:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lq0/Z;->R0()V

    .line 10
    .line 11
    .line 12
    move-object v0, p0

    .line 13
    :goto_0
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-virtual {v0, p1, p2, v1}, Lq0/Z;->a1(JZ)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    iget-object v0, v0, Lq0/Z;->q:Lq0/Z;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-wide p1

    .line 24
    :cond_1
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 25
    .line 26
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    throw p1
.end method

.method public final M0(Lq0/d;JLq0/r;ZZ)V
    .locals 17

    .line 1
    move-object/from16 v11, p0

    .line 2
    .line 3
    move-wide/from16 v4, p2

    .line 4
    .line 5
    move-object/from16 v12, p4

    .line 6
    .line 7
    move/from16 v13, p6

    .line 8
    .line 9
    invoke-virtual/range {p1 .. p1}, Lq0/d;->a()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {v11, v0}, Lq0/Z;->J0(I)LS/p;

    .line 14
    .line 15
    .line 16
    move-result-object v14

    .line 17
    invoke-static/range {p2 .. p3}, LY/d;->Z(J)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, v11, Lq0/Z;->G:Lq0/e0;

    .line 25
    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    iget-boolean v1, v11, Lq0/Z;->s:Z

    .line 29
    .line 30
    if-eqz v1, :cond_4

    .line 31
    .line 32
    invoke-interface {v0, v4, v5}, Lq0/e0;->j(J)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    goto/16 :goto_2

    .line 39
    .line 40
    :cond_1
    :goto_0
    if-eqz p5, :cond_b

    .line 41
    .line 42
    invoke-virtual/range {p0 .. p0}, Lq0/Z;->H0()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    invoke-virtual {v11, v4, v5, v0, v1}, Lq0/Z;->z0(JJ)F

    .line 47
    .line 48
    .line 49
    move-result v13

    .line 50
    invoke-static {v13}, Ljava/lang/Float;->isInfinite(F)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_b

    .line 55
    .line 56
    invoke-static {v13}, Ljava/lang/Float;->isNaN(F)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_b

    .line 61
    .line 62
    iget v0, v12, Lq0/r;->f:I

    .line 63
    .line 64
    invoke-static/range {p4 .. p4}, Ls1/m;->G(Ljava/util/List;)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-ne v0, v1, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const/4 v0, 0x0

    .line 72
    invoke-static {v13, v0}, Lq0/f;->a(FZ)J

    .line 73
    .line 74
    .line 75
    move-result-wide v0

    .line 76
    invoke-virtual/range {p4 .. p4}, Lq0/r;->a()J

    .line 77
    .line 78
    .line 79
    move-result-wide v2

    .line 80
    invoke-static {v2, v3, v0, v1}, Lq0/f;->h(JJ)I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-lez v0, :cond_b

    .line 85
    .line 86
    :goto_1
    const/4 v15, 0x0

    .line 87
    if-nez v14, :cond_3

    .line 88
    .line 89
    move-object/from16 v0, p0

    .line 90
    .line 91
    move-object/from16 v1, p1

    .line 92
    .line 93
    move-wide/from16 v2, p2

    .line 94
    .line 95
    move-object/from16 v4, p4

    .line 96
    .line 97
    move/from16 v5, p5

    .line 98
    .line 99
    move v6, v15

    .line 100
    invoke-virtual/range {v0 .. v6}, Lq0/Z;->N0(Lq0/d;JLq0/r;ZZ)V

    .line 101
    .line 102
    .line 103
    goto/16 :goto_6

    .line 104
    .line 105
    :cond_3
    new-instance v10, Lq0/Y;

    .line 106
    .line 107
    const/16 v16, 0x0

    .line 108
    .line 109
    move-object v0, v10

    .line 110
    move-object/from16 v1, p0

    .line 111
    .line 112
    move-object v2, v14

    .line 113
    move-object/from16 v3, p1

    .line 114
    .line 115
    move-wide/from16 v4, p2

    .line 116
    .line 117
    move-object/from16 v6, p4

    .line 118
    .line 119
    move/from16 v7, p5

    .line 120
    .line 121
    move v8, v15

    .line 122
    move v9, v13

    .line 123
    move-object v11, v10

    .line 124
    move/from16 v10, v16

    .line 125
    .line 126
    invoke-direct/range {v0 .. v10}, Lq0/Y;-><init>(Lq0/Z;LS/p;Lq0/d;JLq0/r;ZZFI)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v12, v14, v13, v15, v11}, Lq0/r;->b(LS/p;FZLkotlin/jvm/functions/Function0;)V

    .line 130
    .line 131
    .line 132
    goto/16 :goto_6

    .line 133
    .line 134
    :cond_4
    :goto_2
    if-nez v14, :cond_5

    .line 135
    .line 136
    invoke-virtual/range {p0 .. p6}, Lq0/Z;->N0(Lq0/d;JLq0/r;ZZ)V

    .line 137
    .line 138
    .line 139
    goto/16 :goto_6

    .line 140
    .line 141
    :cond_5
    invoke-static/range {p2 .. p3}, LY/c;->d(J)F

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    invoke-static/range {p2 .. p3}, LY/c;->e(J)F

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    const/4 v2, 0x0

    .line 150
    cmpl-float v3, v0, v2

    .line 151
    .line 152
    if-ltz v3, :cond_6

    .line 153
    .line 154
    cmpl-float v2, v1, v2

    .line 155
    .line 156
    if-ltz v2, :cond_6

    .line 157
    .line 158
    invoke-virtual/range {p0 .. p0}, Lo0/M;->Z()I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    int-to-float v2, v2

    .line 163
    cmpg-float v0, v0, v2

    .line 164
    .line 165
    if-gez v0, :cond_6

    .line 166
    .line 167
    move-object/from16 v11, p0

    .line 168
    .line 169
    iget-wide v2, v11, Lo0/M;->f:J

    .line 170
    .line 171
    const-wide v6, 0xffffffffL

    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    and-long/2addr v2, v6

    .line 177
    long-to-int v0, v2

    .line 178
    int-to-float v0, v0

    .line 179
    cmpg-float v0, v1, v0

    .line 180
    .line 181
    if-gez v0, :cond_7

    .line 182
    .line 183
    move-object/from16 v0, p0

    .line 184
    .line 185
    move-object v1, v14

    .line 186
    move-object/from16 v2, p1

    .line 187
    .line 188
    move-wide/from16 v3, p2

    .line 189
    .line 190
    move-object/from16 v5, p4

    .line 191
    .line 192
    move/from16 v6, p5

    .line 193
    .line 194
    move/from16 v7, p6

    .line 195
    .line 196
    invoke-virtual/range {v0 .. v7}, Lq0/Z;->L0(LS/p;Lq0/d;JLq0/r;ZZ)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_6

    .line 200
    .line 201
    :cond_6
    move-object/from16 v11, p0

    .line 202
    .line 203
    :cond_7
    if-nez p5, :cond_8

    .line 204
    .line 205
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 206
    .line 207
    :goto_3
    move v15, v0

    .line 208
    goto :goto_4

    .line 209
    :cond_8
    invoke-virtual/range {p0 .. p0}, Lq0/Z;->H0()J

    .line 210
    .line 211
    .line 212
    move-result-wide v0

    .line 213
    invoke-virtual {v11, v4, v5, v0, v1}, Lq0/Z;->z0(JJ)F

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    goto :goto_3

    .line 218
    :goto_4
    invoke-static {v15}, Ljava/lang/Float;->isInfinite(F)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-nez v0, :cond_a

    .line 223
    .line 224
    invoke-static {v15}, Ljava/lang/Float;->isNaN(F)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-nez v0, :cond_a

    .line 229
    .line 230
    iget v0, v12, Lq0/r;->f:I

    .line 231
    .line 232
    invoke-static/range {p4 .. p4}, Ls1/m;->G(Ljava/util/List;)I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-ne v0, v1, :cond_9

    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_9
    invoke-static {v15, v13}, Lq0/f;->a(FZ)J

    .line 240
    .line 241
    .line 242
    move-result-wide v0

    .line 243
    invoke-virtual/range {p4 .. p4}, Lq0/r;->a()J

    .line 244
    .line 245
    .line 246
    move-result-wide v2

    .line 247
    invoke-static {v2, v3, v0, v1}, Lq0/f;->h(JJ)I

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    if-lez v0, :cond_a

    .line 252
    .line 253
    :goto_5
    new-instance v10, Lq0/Y;

    .line 254
    .line 255
    const/16 v16, 0x0

    .line 256
    .line 257
    move-object v0, v10

    .line 258
    move-object/from16 v1, p0

    .line 259
    .line 260
    move-object v2, v14

    .line 261
    move-object/from16 v3, p1

    .line 262
    .line 263
    move-wide/from16 v4, p2

    .line 264
    .line 265
    move-object/from16 v6, p4

    .line 266
    .line 267
    move/from16 v7, p5

    .line 268
    .line 269
    move/from16 v8, p6

    .line 270
    .line 271
    move v9, v15

    .line 272
    move-object v11, v10

    .line 273
    move/from16 v10, v16

    .line 274
    .line 275
    invoke-direct/range {v0 .. v10}, Lq0/Y;-><init>(Lq0/Z;LS/p;Lq0/d;JLq0/r;ZZFI)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v12, v14, v15, v13, v11}, Lq0/r;->b(LS/p;FZLkotlin/jvm/functions/Function0;)V

    .line 279
    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_a
    move-object/from16 v0, p0

    .line 283
    .line 284
    move-object v1, v14

    .line 285
    move-object/from16 v2, p1

    .line 286
    .line 287
    move-wide/from16 v3, p2

    .line 288
    .line 289
    move-object/from16 v5, p4

    .line 290
    .line 291
    move/from16 v6, p5

    .line 292
    .line 293
    move/from16 v7, p6

    .line 294
    .line 295
    move v8, v15

    .line 296
    invoke-virtual/range {v0 .. v8}, Lq0/Z;->Y0(LS/p;Lq0/d;JLq0/r;ZZF)V

    .line 297
    .line 298
    .line 299
    :cond_b
    :goto_6
    return-void
.end method

.method public N0(Lq0/d;JLq0/r;ZZ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lq0/Z;->p:Lq0/Z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, p2, p3, v1}, Lq0/Z;->F0(JZ)J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    move-object v1, p1

    .line 11
    move-object v4, p4

    .line 12
    move v5, p5

    .line 13
    move v6, p6

    .line 14
    invoke-virtual/range {v0 .. v6}, Lq0/Z;->M0(Lq0/d;JLq0/r;ZZ)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lq0/e0;->invalidate()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lq0/Z;->q:Lq0/Z;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Lq0/Z;->O0()V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    return-void
.end method

.method public final P0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lq0/Z;->w:F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v0, v0, v1

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    iget-object v0, p0, Lq0/Z;->q:Lq0/Z;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lq0/Z;->P0()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public final Q0(Lo0/p;J)J
    .locals 2

    .line 1
    instance-of v0, p1, Lo0/C;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lo0/C;

    .line 7
    .line 8
    iget-object v0, v0, Lo0/C;->d:Lq0/O;

    .line 9
    .line 10
    iget-object v0, v0, Lq0/O;->o:Lq0/Z;

    .line 11
    .line 12
    invoke-virtual {v0}, Lq0/Z;->R0()V

    .line 13
    .line 14
    .line 15
    const-wide v0, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    xor-long/2addr p2, v0

    .line 21
    check-cast p1, Lo0/C;

    .line 22
    .line 23
    invoke-virtual {p1, p0, p2, p3}, Lo0/C;->b(Lo0/p;J)J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    xor-long/2addr p1, v0

    .line 28
    return-wide p1

    .line 29
    :cond_0
    invoke-static {p1}, Lq0/Z;->Z0(Lo0/p;)Lq0/Z;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lq0/Z;->R0()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lq0/Z;->E0(Lq0/Z;)Lq0/Z;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :goto_0
    if-eq p1, v0, :cond_1

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-virtual {p1, p2, p3, v1}, Lq0/Z;->a1(JZ)J

    .line 44
    .line 45
    .line 46
    move-result-wide p2

    .line 47
    iget-object p1, p1, Lq0/Z;->q:Lq0/Z;

    .line 48
    .line 49
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-virtual {p0, v0, p2, p3}, Lq0/Z;->x0(Lq0/Z;J)J

    .line 54
    .line 55
    .line 56
    move-result-wide p1

    .line 57
    return-wide p1
.end method

.method public final R0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/D;->z:Lq0/K;

    .line 4
    .line 5
    iget-object v1, v0, Lq0/K;->a:Lq0/D;

    .line 6
    .line 7
    iget-object v1, v1, Lq0/D;->z:Lq0/K;

    .line 8
    .line 9
    iget v1, v1, Lq0/K;->c:I

    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    const/4 v3, 0x4

    .line 13
    const/4 v4, 0x1

    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    if-ne v1, v3, :cond_2

    .line 17
    .line 18
    :cond_0
    iget-object v2, v0, Lq0/K;->r:Lq0/J;

    .line 19
    .line 20
    iget-boolean v2, v2, Lq0/J;->y:Z

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, v4}, Lq0/K;->e(Z)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v0, v4}, Lq0/K;->d(Z)V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    if-ne v1, v3, :cond_4

    .line 32
    .line 33
    iget-object v1, v0, Lq0/K;->s:Lq0/I;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    iget-boolean v1, v1, Lq0/I;->v:Z

    .line 38
    .line 39
    if-ne v1, v4, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0, v4}, Lq0/K;->g(Z)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-virtual {v0, v4}, Lq0/K;->f(Z)V

    .line 46
    .line 47
    .line 48
    :cond_4
    :goto_1
    return-void
.end method

.method public final S0()V
    .locals 13

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    invoke-static {v0}, Lq0/a0;->h(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0, v1}, Lq0/Z;->K0(Z)LS/p;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_c

    .line 12
    .line 13
    iget-object v1, v1, LS/p;->d:LS/p;

    .line 14
    .line 15
    iget v1, v1, LS/p;->g:I

    .line 16
    .line 17
    and-int/2addr v1, v0

    .line 18
    if-eqz v1, :cond_c

    .line 19
    .line 20
    invoke-static {}, LQ/t;->c()LQ/i;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v3, v2

    .line 33
    :goto_0
    invoke-static {v1}, LQ/t;->d(LQ/i;)LQ/i;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    :try_start_0
    invoke-static {v0}, Lq0/a0;->h(I)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    goto/16 :goto_8

    .line 50
    .line 51
    :cond_1
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    iget-object v6, v6, LS/p;->h:LS/p;

    .line 56
    .line 57
    if-nez v6, :cond_2

    .line 58
    .line 59
    goto/16 :goto_7

    .line 60
    .line 61
    :cond_2
    :goto_1
    invoke-virtual {p0, v5}, Lq0/Z;->K0(Z)LS/p;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    :goto_2
    if-eqz v5, :cond_b

    .line 66
    .line 67
    iget v7, v5, LS/p;->g:I

    .line 68
    .line 69
    and-int/2addr v7, v0

    .line 70
    if-eqz v7, :cond_b

    .line 71
    .line 72
    iget v7, v5, LS/p;->f:I

    .line 73
    .line 74
    and-int/2addr v7, v0

    .line 75
    if-eqz v7, :cond_a

    .line 76
    .line 77
    move-object v8, v2

    .line 78
    move-object v7, v5

    .line 79
    :goto_3
    if-eqz v7, :cond_a

    .line 80
    .line 81
    instance-of v9, v7, Lq0/v;

    .line 82
    .line 83
    if-eqz v9, :cond_3

    .line 84
    .line 85
    check-cast v7, Lq0/v;

    .line 86
    .line 87
    iget-wide v9, p0, Lo0/M;->f:J

    .line 88
    .line 89
    invoke-interface {v7, v9, v10}, Lq0/v;->z(J)V

    .line 90
    .line 91
    .line 92
    goto :goto_6

    .line 93
    :cond_3
    iget v9, v7, LS/p;->f:I

    .line 94
    .line 95
    and-int/2addr v9, v0

    .line 96
    if-eqz v9, :cond_9

    .line 97
    .line 98
    instance-of v9, v7, Lq0/m;

    .line 99
    .line 100
    if-eqz v9, :cond_9

    .line 101
    .line 102
    move-object v9, v7

    .line 103
    check-cast v9, Lq0/m;

    .line 104
    .line 105
    iget-object v9, v9, Lq0/m;->r:LS/p;

    .line 106
    .line 107
    const/4 v10, 0x0

    .line 108
    :goto_4
    const/4 v11, 0x1

    .line 109
    if-eqz v9, :cond_8

    .line 110
    .line 111
    iget v12, v9, LS/p;->f:I

    .line 112
    .line 113
    and-int/2addr v12, v0

    .line 114
    if-eqz v12, :cond_7

    .line 115
    .line 116
    add-int/lit8 v10, v10, 0x1

    .line 117
    .line 118
    if-ne v10, v11, :cond_4

    .line 119
    .line 120
    move-object v7, v9

    .line 121
    goto :goto_5

    .line 122
    :cond_4
    if-nez v8, :cond_5

    .line 123
    .line 124
    new-instance v8, LI/d;

    .line 125
    .line 126
    const/16 v11, 0x10

    .line 127
    .line 128
    new-array v11, v11, [LS/p;

    .line 129
    .line 130
    invoke-direct {v8, v11}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    if-eqz v7, :cond_6

    .line 134
    .line 135
    invoke-virtual {v8, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    move-object v7, v2

    .line 139
    :cond_6
    invoke-virtual {v8, v9}, LI/d;->b(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_7
    :goto_5
    iget-object v9, v9, LS/p;->i:LS/p;

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_8
    if-ne v10, v11, :cond_9

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_9
    :goto_6
    invoke-static {v8}, Lq0/f;->f(LI/d;)LS/p;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    goto :goto_3

    .line 153
    :cond_a
    if-eq v5, v6, :cond_b

    .line 154
    .line 155
    iget-object v5, v5, LS/p;->i:LS/p;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_b
    :goto_7
    invoke-static {v1, v4, v3}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 159
    .line 160
    .line 161
    goto :goto_9

    .line 162
    :goto_8
    invoke-static {v1, v4, v3}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 163
    .line 164
    .line 165
    throw v0

    .line 166
    :cond_c
    :goto_9
    return-void
.end method

.method public final T0()V
    .locals 10

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    invoke-static {v0}, Lq0/a0;->h(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v2, v2, LS/p;->h:LS/p;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto/16 :goto_6

    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lq0/Z;->K0(Z)LS/p;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_1
    if-eqz v1, :cond_a

    .line 25
    .line 26
    iget v3, v1, LS/p;->g:I

    .line 27
    .line 28
    and-int/2addr v3, v0

    .line 29
    if-eqz v3, :cond_a

    .line 30
    .line 31
    iget v3, v1, LS/p;->f:I

    .line 32
    .line 33
    and-int/2addr v3, v0

    .line 34
    if-eqz v3, :cond_9

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    move-object v4, v1

    .line 38
    move-object v5, v3

    .line 39
    :goto_2
    if-eqz v4, :cond_9

    .line 40
    .line 41
    instance-of v6, v4, Lq0/v;

    .line 42
    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    check-cast v4, Lq0/v;

    .line 46
    .line 47
    invoke-interface {v4, p0}, Lq0/v;->x(Lo0/p;)V

    .line 48
    .line 49
    .line 50
    goto :goto_5

    .line 51
    :cond_2
    iget v6, v4, LS/p;->f:I

    .line 52
    .line 53
    and-int/2addr v6, v0

    .line 54
    if-eqz v6, :cond_8

    .line 55
    .line 56
    instance-of v6, v4, Lq0/m;

    .line 57
    .line 58
    if-eqz v6, :cond_8

    .line 59
    .line 60
    move-object v6, v4

    .line 61
    check-cast v6, Lq0/m;

    .line 62
    .line 63
    iget-object v6, v6, Lq0/m;->r:LS/p;

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    :goto_3
    const/4 v8, 0x1

    .line 67
    if-eqz v6, :cond_7

    .line 68
    .line 69
    iget v9, v6, LS/p;->f:I

    .line 70
    .line 71
    and-int/2addr v9, v0

    .line 72
    if-eqz v9, :cond_6

    .line 73
    .line 74
    add-int/lit8 v7, v7, 0x1

    .line 75
    .line 76
    if-ne v7, v8, :cond_3

    .line 77
    .line 78
    move-object v4, v6

    .line 79
    goto :goto_4

    .line 80
    :cond_3
    if-nez v5, :cond_4

    .line 81
    .line 82
    new-instance v5, LI/d;

    .line 83
    .line 84
    const/16 v8, 0x10

    .line 85
    .line 86
    new-array v8, v8, [LS/p;

    .line 87
    .line 88
    invoke-direct {v5, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_4
    if-eqz v4, :cond_5

    .line 92
    .line 93
    invoke-virtual {v5, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    move-object v4, v3

    .line 97
    :cond_5
    invoke-virtual {v5, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    :goto_4
    iget-object v6, v6, LS/p;->i:LS/p;

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_7
    if-ne v7, v8, :cond_8

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_8
    :goto_5
    invoke-static {v5}, Lq0/f;->f(LI/d;)LS/p;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    goto :goto_2

    .line 111
    :cond_9
    if-eq v1, v2, :cond_a

    .line 112
    .line 113
    iget-object v1, v1, LS/p;->i:LS/p;

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_a
    :goto_6
    return-void
.end method

.method public abstract U0(LZ/p;Lc0/b;)V
.end method

.method public final V0(JFLkotlin/jvm/functions/Function1;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p4, v0}, Lq0/Z;->d1(Lkotlin/jvm/functions/Function1;Z)V

    .line 3
    .line 4
    .line 5
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2}, LL0/h;->a(JJ)Z

    .line 8
    .line 9
    .line 10
    move-result p4

    .line 11
    if-nez p4, :cond_2

    .line 12
    .line 13
    iput-wide p1, p0, Lq0/Z;->z:J

    .line 14
    .line 15
    iget-object p4, p0, Lq0/Z;->o:Lq0/D;

    .line 16
    .line 17
    iget-object v0, p4, Lq0/D;->z:Lq0/K;

    .line 18
    .line 19
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 20
    .line 21
    invoke-virtual {v0}, Lq0/J;->n0()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-interface {v0, p1, p2}, Lq0/e0;->f(J)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p1, p0, Lq0/Z;->q:Lq0/Z;

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lq0/Z;->O0()V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    invoke-static {p0}, Lq0/N;->u0(Lq0/Z;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p4, Lq0/D;->l:Lr0/w;

    .line 43
    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p1, p4}, Lr0/w;->y(Lq0/D;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iput p3, p0, Lq0/Z;->A:F

    .line 50
    .line 51
    iget-boolean p1, p0, Lq0/N;->k:Z

    .line 52
    .line 53
    if-nez p1, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0}, Lq0/Z;->r0()Lo0/F;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance p2, Lq0/j0;

    .line 60
    .line 61
    invoke-direct {p2, p1, p0}, Lq0/j0;-><init>(Lo0/F;Lq0/N;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lq0/N;->l0(Lq0/j0;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    return-void
.end method

.method public final W(Lo0/p;Z)LY/e;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LS/p;->p:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_4

    .line 9
    .line 10
    invoke-interface {p1}, Lo0/p;->r()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    invoke-static {p1}, Lq0/Z;->Z0(Lo0/p;)Lq0/Z;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lq0/Z;->R0()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lq0/Z;->E0(Lq0/Z;)Lq0/Z;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iget-object v2, p0, Lq0/Z;->B:LY/b;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    new-instance v2, LY/b;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    iput v3, v2, LY/b;->a:F

    .line 38
    .line 39
    iput v3, v2, LY/b;->b:F

    .line 40
    .line 41
    iput v3, v2, LY/b;->c:F

    .line 42
    .line 43
    iput v3, v2, LY/b;->d:F

    .line 44
    .line 45
    iput-object v2, p0, Lq0/Z;->B:LY/b;

    .line 46
    .line 47
    :cond_0
    iput v3, v2, LY/b;->a:F

    .line 48
    .line 49
    iput v3, v2, LY/b;->b:F

    .line 50
    .line 51
    invoke-interface {p1}, Lo0/p;->L()J

    .line 52
    .line 53
    .line 54
    move-result-wide v3

    .line 55
    const/16 v5, 0x20

    .line 56
    .line 57
    shr-long/2addr v3, v5

    .line 58
    long-to-int v3, v3

    .line 59
    int-to-float v3, v3

    .line 60
    iput v3, v2, LY/b;->c:F

    .line 61
    .line 62
    invoke-interface {p1}, Lo0/p;->L()J

    .line 63
    .line 64
    .line 65
    move-result-wide v3

    .line 66
    const-wide v5, 0xffffffffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    and-long/2addr v3, v5

    .line 72
    long-to-int p1, v3

    .line 73
    int-to-float p1, p1

    .line 74
    iput p1, v2, LY/b;->d:F

    .line 75
    .line 76
    :goto_0
    if-eq v0, v1, :cond_2

    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    invoke-virtual {v0, v2, p2, p1}, Lq0/Z;->W0(LY/b;ZZ)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, LY/b;->b()Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_1

    .line 87
    .line 88
    sget-object p1, LY/e;->e:LY/e;

    .line 89
    .line 90
    return-object p1

    .line 91
    :cond_1
    iget-object v0, v0, Lq0/Z;->q:Lq0/Z;

    .line 92
    .line 93
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    invoke-virtual {p0, v1, v2, p2}, Lq0/Z;->w0(Lq0/Z;LY/b;Z)V

    .line 98
    .line 99
    .line 100
    new-instance p1, LY/e;

    .line 101
    .line 102
    iget p2, v2, LY/b;->a:F

    .line 103
    .line 104
    iget v0, v2, LY/b;->b:F

    .line 105
    .line 106
    iget v1, v2, LY/b;->c:F

    .line 107
    .line 108
    iget v2, v2, LY/b;->d:F

    .line 109
    .line 110
    invoke-direct {p1, p2, v0, v1, v2}, LY/e;-><init>(FFFF)V

    .line 111
    .line 112
    .line 113
    return-object p1

    .line 114
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    const-string v0, "LayoutCoordinates "

    .line 117
    .line 118
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string p1, " is not attached!"

    .line 125
    .line 126
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw v1

    .line 137
    :cond_4
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 138
    .line 139
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw v1
.end method

.method public final W0(LY/b;ZZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 2
    .line 3
    const-wide v1, 0xffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    const/16 v3, 0x20

    .line 9
    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-boolean v4, p0, Lq0/Z;->s:Z

    .line 13
    .line 14
    if-eqz v4, :cond_2

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lq0/Z;->H0()J

    .line 19
    .line 20
    .line 21
    move-result-wide p2

    .line 22
    invoke-static {p2, p3}, LY/i;->d(J)F

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    const/high16 v5, 0x40000000    # 2.0f

    .line 27
    .line 28
    div-float/2addr v4, v5

    .line 29
    invoke-static {p2, p3}, LY/i;->b(J)F

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    div-float/2addr p2, v5

    .line 34
    neg-float p3, v4

    .line 35
    neg-float v5, p2

    .line 36
    iget-wide v6, p0, Lo0/M;->f:J

    .line 37
    .line 38
    shr-long v8, v6, v3

    .line 39
    .line 40
    long-to-int v8, v8

    .line 41
    int-to-float v8, v8

    .line 42
    add-float/2addr v8, v4

    .line 43
    and-long/2addr v6, v1

    .line 44
    long-to-int v4, v6

    .line 45
    int-to-float v4, v4

    .line 46
    add-float/2addr v4, p2

    .line 47
    invoke-virtual {p1, p3, v5, v8, v4}, LY/b;->a(FFFF)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    if-eqz p2, :cond_1

    .line 52
    .line 53
    iget-wide p2, p0, Lo0/M;->f:J

    .line 54
    .line 55
    shr-long v4, p2, v3

    .line 56
    .line 57
    long-to-int v4, v4

    .line 58
    int-to-float v4, v4

    .line 59
    and-long/2addr p2, v1

    .line 60
    long-to-int p2, p2

    .line 61
    int-to-float p2, p2

    .line 62
    const/4 p3, 0x0

    .line 63
    invoke-virtual {p1, p3, p3, v4, p2}, LY/b;->a(FFFF)V

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_0
    invoke-virtual {p1}, LY/b;->b()Z

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    if-eqz p2, :cond_2

    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    const/4 p2, 0x0

    .line 74
    invoke-interface {v0, p1, p2}, Lq0/e0;->l(LY/b;Z)V

    .line 75
    .line 76
    .line 77
    :cond_3
    iget-wide p2, p0, Lq0/Z;->z:J

    .line 78
    .line 79
    shr-long v3, p2, v3

    .line 80
    .line 81
    long-to-int v0, v3

    .line 82
    iget v3, p1, LY/b;->a:F

    .line 83
    .line 84
    int-to-float v0, v0

    .line 85
    add-float/2addr v3, v0

    .line 86
    iput v3, p1, LY/b;->a:F

    .line 87
    .line 88
    iget v3, p1, LY/b;->c:F

    .line 89
    .line 90
    add-float/2addr v3, v0

    .line 91
    iput v3, p1, LY/b;->c:F

    .line 92
    .line 93
    and-long/2addr p2, v1

    .line 94
    long-to-int p2, p2

    .line 95
    iget p3, p1, LY/b;->b:F

    .line 96
    .line 97
    int-to-float p2, p2

    .line 98
    add-float/2addr p3, p2

    .line 99
    iput p3, p1, LY/b;->b:F

    .line 100
    .line 101
    iget p3, p1, LY/b;->d:F

    .line 102
    .line 103
    add-float/2addr p3, p2

    .line 104
    iput p3, p1, LY/b;->d:F

    .line 105
    .line 106
    return-void
.end method

.method public final X0(Lo0/F;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lq0/Z;->x:Lo0/F;

    .line 2
    .line 3
    if-eq p1, v0, :cond_13

    .line 4
    .line 5
    iput-object p1, p0, Lq0/Z;->x:Lo0/F;

    .line 6
    .line 7
    iget-object v1, p0, Lq0/Z;->o:Lq0/D;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Lo0/F;->f()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-interface {v0}, Lo0/F;->f()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-ne v2, v3, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Lo0/F;->h()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-interface {v0}, Lo0/F;->h()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eq v2, v0, :cond_f

    .line 30
    .line 31
    :cond_0
    invoke-interface {p1}, Lo0/F;->f()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-interface {p1}, Lo0/F;->h()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iget-object v3, p0, Lq0/Z;->G:Lq0/e0;

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-static {v0, v2}, Li0/c;->c(II)J

    .line 44
    .line 45
    .line 46
    move-result-wide v4

    .line 47
    invoke-interface {v3, v4, v5}, Lq0/e0;->h(J)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {v1}, Lq0/D;->E()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iget-object v3, p0, Lq0/Z;->q:Lq0/Z;

    .line 58
    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    invoke-virtual {v3}, Lq0/Z;->O0()V

    .line 62
    .line 63
    .line 64
    :cond_2
    :goto_0
    invoke-static {v0, v2}, Li0/c;->c(II)J

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    invoke-virtual {p0, v2, v3}, Lo0/M;->g0(J)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {p0, v2}, Lq0/Z;->e1(Z)V

    .line 77
    .line 78
    .line 79
    :cond_3
    const/4 v0, 0x4

    .line 80
    invoke-static {v0}, Lq0/a0;->h(I)Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-eqz v3, :cond_4

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    iget-object v4, v4, LS/p;->h:LS/p;

    .line 92
    .line 93
    if-nez v4, :cond_5

    .line 94
    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :cond_5
    :goto_1
    invoke-virtual {p0, v3}, Lq0/Z;->K0(Z)LS/p;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    :goto_2
    if-eqz v3, :cond_e

    .line 102
    .line 103
    iget v5, v3, LS/p;->g:I

    .line 104
    .line 105
    and-int/2addr v5, v0

    .line 106
    if-eqz v5, :cond_e

    .line 107
    .line 108
    iget v5, v3, LS/p;->f:I

    .line 109
    .line 110
    and-int/2addr v5, v0

    .line 111
    if-eqz v5, :cond_d

    .line 112
    .line 113
    const/4 v5, 0x0

    .line 114
    move-object v6, v3

    .line 115
    move-object v7, v5

    .line 116
    :goto_3
    if-eqz v6, :cond_d

    .line 117
    .line 118
    instance-of v8, v6, Lq0/o;

    .line 119
    .line 120
    if-eqz v8, :cond_6

    .line 121
    .line 122
    check-cast v6, Lq0/o;

    .line 123
    .line 124
    invoke-interface {v6}, Lq0/o;->a0()V

    .line 125
    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_6
    iget v8, v6, LS/p;->f:I

    .line 129
    .line 130
    and-int/2addr v8, v0

    .line 131
    if-eqz v8, :cond_c

    .line 132
    .line 133
    instance-of v8, v6, Lq0/m;

    .line 134
    .line 135
    if-eqz v8, :cond_c

    .line 136
    .line 137
    move-object v8, v6

    .line 138
    check-cast v8, Lq0/m;

    .line 139
    .line 140
    iget-object v8, v8, Lq0/m;->r:LS/p;

    .line 141
    .line 142
    move v9, v2

    .line 143
    :goto_4
    const/4 v10, 0x1

    .line 144
    if-eqz v8, :cond_b

    .line 145
    .line 146
    iget v11, v8, LS/p;->f:I

    .line 147
    .line 148
    and-int/2addr v11, v0

    .line 149
    if-eqz v11, :cond_a

    .line 150
    .line 151
    add-int/lit8 v9, v9, 0x1

    .line 152
    .line 153
    if-ne v9, v10, :cond_7

    .line 154
    .line 155
    move-object v6, v8

    .line 156
    goto :goto_5

    .line 157
    :cond_7
    if-nez v7, :cond_8

    .line 158
    .line 159
    new-instance v7, LI/d;

    .line 160
    .line 161
    const/16 v10, 0x10

    .line 162
    .line 163
    new-array v10, v10, [LS/p;

    .line 164
    .line 165
    invoke-direct {v7, v10}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_8
    if-eqz v6, :cond_9

    .line 169
    .line 170
    invoke-virtual {v7, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    move-object v6, v5

    .line 174
    :cond_9
    invoke-virtual {v7, v8}, LI/d;->b(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_a
    :goto_5
    iget-object v8, v8, LS/p;->i:LS/p;

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_b
    if-ne v9, v10, :cond_c

    .line 181
    .line 182
    goto :goto_3

    .line 183
    :cond_c
    :goto_6
    invoke-static {v7}, Lq0/f;->f(LI/d;)LS/p;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    goto :goto_3

    .line 188
    :cond_d
    if-eq v3, v4, :cond_e

    .line 189
    .line 190
    iget-object v3, v3, LS/p;->i:LS/p;

    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_e
    :goto_7
    iget-object v0, v1, Lq0/D;->l:Lr0/w;

    .line 194
    .line 195
    if-eqz v0, :cond_f

    .line 196
    .line 197
    invoke-virtual {v0, v1}, Lr0/w;->y(Lq0/D;)V

    .line 198
    .line 199
    .line 200
    :cond_f
    iget-object v0, p0, Lq0/Z;->y:Ljava/util/LinkedHashMap;

    .line 201
    .line 202
    if-eqz v0, :cond_10

    .line 203
    .line 204
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_11

    .line 209
    .line 210
    :cond_10
    invoke-interface {p1}, Lo0/F;->i()Ljava/util/Map;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-nez v0, :cond_13

    .line 219
    .line 220
    :cond_11
    invoke-interface {p1}, Lo0/F;->i()Ljava/util/Map;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    iget-object v2, p0, Lq0/Z;->y:Ljava/util/LinkedHashMap;

    .line 225
    .line 226
    invoke-static {v0, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    if-nez v0, :cond_13

    .line 231
    .line 232
    iget-object v0, v1, Lq0/D;->z:Lq0/K;

    .line 233
    .line 234
    iget-object v0, v0, Lq0/K;->r:Lq0/J;

    .line 235
    .line 236
    iget-object v0, v0, Lq0/J;->v:Lq0/E;

    .line 237
    .line 238
    invoke-virtual {v0}, Lq0/E;->f()V

    .line 239
    .line 240
    .line 241
    iget-object v0, p0, Lq0/Z;->y:Ljava/util/LinkedHashMap;

    .line 242
    .line 243
    if-nez v0, :cond_12

    .line 244
    .line 245
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 246
    .line 247
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 248
    .line 249
    .line 250
    iput-object v0, p0, Lq0/Z;->y:Ljava/util/LinkedHashMap;

    .line 251
    .line 252
    :cond_12
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 253
    .line 254
    .line 255
    invoke-interface {p1}, Lo0/F;->i()Ljava/util/Map;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 260
    .line 261
    .line 262
    :cond_13
    return-void
.end method

.method public final Y0(LS/p;Lq0/d;JLq0/r;ZZF)V
    .locals 16

    .line 1
    move-object/from16 v11, p1

    .line 2
    .line 3
    move-object/from16 v12, p5

    .line 4
    .line 5
    move/from16 v13, p7

    .line 6
    .line 7
    move/from16 v14, p8

    .line 8
    .line 9
    if-nez v11, :cond_0

    .line 10
    .line 11
    move-object/from16 v0, p0

    .line 12
    .line 13
    move-object/from16 v1, p2

    .line 14
    .line 15
    move-wide/from16 v2, p3

    .line 16
    .line 17
    move-object/from16 v4, p5

    .line 18
    .line 19
    move/from16 v5, p6

    .line 20
    .line 21
    move/from16 v6, p7

    .line 22
    .line 23
    invoke-virtual/range {v0 .. v6}, Lq0/Z;->N0(Lq0/d;JLq0/r;ZZ)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_4

    .line 27
    .line 28
    :cond_0
    move-object/from16 v3, p2

    .line 29
    .line 30
    iget v0, v3, Lq0/d;->d:I

    .line 31
    .line 32
    packed-switch v0, :pswitch_data_0

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    goto :goto_3

    .line 37
    :pswitch_0
    const/4 v0, 0x0

    .line 38
    move-object v2, v0

    .line 39
    move-object v1, v11

    .line 40
    :goto_0
    const/4 v4, 0x0

    .line 41
    if-eqz v1, :cond_8

    .line 42
    .line 43
    instance-of v5, v1, Lq0/k0;

    .line 44
    .line 45
    const/4 v6, 0x1

    .line 46
    if-eqz v5, :cond_1

    .line 47
    .line 48
    check-cast v1, Lq0/k0;

    .line 49
    .line 50
    invoke-interface {v1}, Lq0/k0;->c0()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_7

    .line 55
    .line 56
    move v0, v6

    .line 57
    goto :goto_3

    .line 58
    :cond_1
    iget v5, v1, LS/p;->f:I

    .line 59
    .line 60
    const/16 v7, 0x10

    .line 61
    .line 62
    and-int/2addr v5, v7

    .line 63
    if-eqz v5, :cond_7

    .line 64
    .line 65
    instance-of v5, v1, Lq0/m;

    .line 66
    .line 67
    if-eqz v5, :cond_7

    .line 68
    .line 69
    move-object v5, v1

    .line 70
    check-cast v5, Lq0/m;

    .line 71
    .line 72
    iget-object v5, v5, Lq0/m;->r:LS/p;

    .line 73
    .line 74
    :goto_1
    if-eqz v5, :cond_6

    .line 75
    .line 76
    iget v8, v5, LS/p;->f:I

    .line 77
    .line 78
    and-int/2addr v8, v7

    .line 79
    if-eqz v8, :cond_5

    .line 80
    .line 81
    add-int/lit8 v4, v4, 0x1

    .line 82
    .line 83
    if-ne v4, v6, :cond_2

    .line 84
    .line 85
    move-object v1, v5

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    if-nez v2, :cond_3

    .line 88
    .line 89
    new-instance v2, LI/d;

    .line 90
    .line 91
    new-array v8, v7, [LS/p;

    .line 92
    .line 93
    invoke-direct {v2, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    if-eqz v1, :cond_4

    .line 97
    .line 98
    invoke-virtual {v2, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    move-object v1, v0

    .line 102
    :cond_4
    invoke-virtual {v2, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    :goto_2
    iget-object v5, v5, LS/p;->i:LS/p;

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    if-ne v4, v6, :cond_7

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_7
    invoke-static {v2}, Lq0/f;->f(LI/d;)LS/p;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    goto :goto_0

    .line 116
    :cond_8
    move v0, v4

    .line 117
    :goto_3
    if-eqz v0, :cond_b

    .line 118
    .line 119
    new-instance v15, Lq0/Y;

    .line 120
    .line 121
    const/4 v10, 0x1

    .line 122
    move-object v0, v15

    .line 123
    move-object/from16 v1, p0

    .line 124
    .line 125
    move-object/from16 v2, p1

    .line 126
    .line 127
    move-object/from16 v3, p2

    .line 128
    .line 129
    move-wide/from16 v4, p3

    .line 130
    .line 131
    move-object/from16 v6, p5

    .line 132
    .line 133
    move/from16 v7, p6

    .line 134
    .line 135
    move/from16 v8, p7

    .line 136
    .line 137
    move/from16 v9, p8

    .line 138
    .line 139
    invoke-direct/range {v0 .. v10}, Lq0/Y;-><init>(Lq0/Z;LS/p;Lq0/d;JLq0/r;ZZFI)V

    .line 140
    .line 141
    .line 142
    iget v0, v12, Lq0/r;->f:I

    .line 143
    .line 144
    invoke-static/range {p5 .. p5}, Ls1/m;->G(Ljava/util/List;)I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-ne v0, v1, :cond_9

    .line 149
    .line 150
    invoke-virtual {v12, v11, v14, v13, v15}, Lq0/r;->b(LS/p;FZLkotlin/jvm/functions/Function0;)V

    .line 151
    .line 152
    .line 153
    iget v0, v12, Lq0/r;->f:I

    .line 154
    .line 155
    add-int/lit8 v0, v0, 0x1

    .line 156
    .line 157
    invoke-static/range {p5 .. p5}, Ls1/m;->G(Ljava/util/List;)I

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-ne v0, v1, :cond_c

    .line 162
    .line 163
    invoke-virtual/range {p5 .. p5}, Lq0/r;->c()V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_9
    invoke-virtual/range {p5 .. p5}, Lq0/r;->a()J

    .line 168
    .line 169
    .line 170
    move-result-wide v0

    .line 171
    iget v2, v12, Lq0/r;->f:I

    .line 172
    .line 173
    invoke-static/range {p5 .. p5}, Ls1/m;->G(Ljava/util/List;)I

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    iput v3, v12, Lq0/r;->f:I

    .line 178
    .line 179
    invoke-virtual {v12, v11, v14, v13, v15}, Lq0/r;->b(LS/p;FZLkotlin/jvm/functions/Function0;)V

    .line 180
    .line 181
    .line 182
    iget v3, v12, Lq0/r;->f:I

    .line 183
    .line 184
    add-int/lit8 v3, v3, 0x1

    .line 185
    .line 186
    invoke-static/range {p5 .. p5}, Ls1/m;->G(Ljava/util/List;)I

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-ge v3, v4, :cond_a

    .line 191
    .line 192
    invoke-virtual/range {p5 .. p5}, Lq0/r;->a()J

    .line 193
    .line 194
    .line 195
    move-result-wide v3

    .line 196
    invoke-static {v0, v1, v3, v4}, Lq0/f;->h(JJ)I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    if-lez v0, :cond_a

    .line 201
    .line 202
    iget v0, v12, Lq0/r;->f:I

    .line 203
    .line 204
    add-int/lit8 v0, v0, 0x1

    .line 205
    .line 206
    add-int/lit8 v1, v2, 0x1

    .line 207
    .line 208
    iget-object v3, v12, Lq0/r;->d:[Ljava/lang/Object;

    .line 209
    .line 210
    iget v4, v12, Lq0/r;->g:I

    .line 211
    .line 212
    invoke-static {v3, v3, v1, v0, v4}, Ls1/k;->t0([Ljava/lang/Object;[Ljava/lang/Object;III)V

    .line 213
    .line 214
    .line 215
    iget-object v3, v12, Lq0/r;->e:[J

    .line 216
    .line 217
    iget v4, v12, Lq0/r;->g:I

    .line 218
    .line 219
    sub-int/2addr v4, v0

    .line 220
    invoke-static {v3, v0, v3, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 221
    .line 222
    .line 223
    iget v0, v12, Lq0/r;->g:I

    .line 224
    .line 225
    add-int/2addr v0, v2

    .line 226
    iget v1, v12, Lq0/r;->f:I

    .line 227
    .line 228
    sub-int/2addr v0, v1

    .line 229
    add-int/lit8 v0, v0, -0x1

    .line 230
    .line 231
    iput v0, v12, Lq0/r;->f:I

    .line 232
    .line 233
    :cond_a
    invoke-virtual/range {p5 .. p5}, Lq0/r;->c()V

    .line 234
    .line 235
    .line 236
    iput v2, v12, Lq0/r;->f:I

    .line 237
    .line 238
    goto :goto_4

    .line 239
    :cond_b
    invoke-virtual/range {p2 .. p2}, Lq0/d;->a()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    invoke-static {v11, v0}, Lq0/f;->e(Lq0/l;I)LS/p;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    move-object/from16 v0, p0

    .line 248
    .line 249
    move-object/from16 v2, p2

    .line 250
    .line 251
    move-wide/from16 v3, p3

    .line 252
    .line 253
    move-object/from16 v5, p5

    .line 254
    .line 255
    move/from16 v6, p6

    .line 256
    .line 257
    move/from16 v7, p7

    .line 258
    .line 259
    move/from16 v8, p8

    .line 260
    .line 261
    invoke-virtual/range {v0 .. v8}, Lq0/Z;->Y0(LS/p;Lq0/d;JLq0/r;ZZF)V

    .line 262
    .line 263
    .line 264
    :cond_c
    :goto_4
    return-void

    .line 265
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public final a1(JZ)J
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, p1, p2, v1}, Lq0/e0;->e(JZ)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    :cond_0
    if-nez p3, :cond_1

    .line 11
    .line 12
    iget-boolean p3, p0, Lq0/N;->i:Z

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 18
    .line 19
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    const/16 v2, 0x20

    .line 24
    .line 25
    shr-long v2, v0, v2

    .line 26
    .line 27
    long-to-int v2, v2

    .line 28
    int-to-float v2, v2

    .line 29
    add-float/2addr p3, v2

    .line 30
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const-wide v2, 0xffffffffL

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    and-long/2addr v0, v2

    .line 40
    long-to-int p2, v0

    .line 41
    int-to-float p2, p2

    .line 42
    add-float/2addr p1, p2

    .line 43
    invoke-static {p3, p1}, LY/d;->z(FF)J

    .line 44
    .line 45
    .line 46
    move-result-wide p1

    .line 47
    :goto_0
    return-wide p1
.end method

.method public final b()F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/D;->t:LL0/b;

    .line 4
    .line 5
    invoke-interface {v0}, LL0/b;->b()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final b1(Lq0/Z;[F)V
    .locals 5

    .line 1
    invoke-static {p1, p0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lq0/Z;->q:Lq0/Z;

    .line 8
    .line 9
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lq0/Z;->b1(Lq0/Z;[F)V

    .line 13
    .line 14
    .line 15
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 16
    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    invoke-static {v0, v1, v2, v3}, LL0/h;->a(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    sget-object p1, Lq0/Z;->J:[F

    .line 26
    .line 27
    invoke-static {p1}, LZ/D;->d([F)V

    .line 28
    .line 29
    .line 30
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 31
    .line 32
    const/16 v2, 0x20

    .line 33
    .line 34
    shr-long v2, v0, v2

    .line 35
    .line 36
    long-to-int v2, v2

    .line 37
    int-to-float v2, v2

    .line 38
    neg-float v2, v2

    .line 39
    const-wide v3, 0xffffffffL

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    and-long/2addr v0, v3

    .line 45
    long-to-int v0, v0

    .line 46
    int-to-float v0, v0

    .line 47
    neg-float v0, v0

    .line 48
    invoke-static {p1, v2, v0}, LZ/D;->i([FFF)V

    .line 49
    .line 50
    .line 51
    invoke-static {p2, p1}, LZ/D;->g([F[F)V

    .line 52
    .line 53
    .line 54
    :cond_0
    iget-object p1, p0, Lq0/Z;->G:Lq0/e0;

    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    invoke-interface {p1, p2}, Lq0/e0;->c([F)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public final c1(Lq0/Z;[F)V
    .locals 7

    .line 1
    move-object v0, p0

    .line 2
    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-nez v1, :cond_2

    .line 7
    .line 8
    iget-object v1, v0, Lq0/Z;->G:Lq0/e0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v1, p2}, Lq0/e0;->i([F)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-wide v1, v0, Lq0/Z;->z:J

    .line 16
    .line 17
    const-wide/16 v3, 0x0

    .line 18
    .line 19
    invoke-static {v1, v2, v3, v4}, LL0/h;->a(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    sget-object v3, Lq0/Z;->J:[F

    .line 26
    .line 27
    invoke-static {v3}, LZ/D;->d([F)V

    .line 28
    .line 29
    .line 30
    const/16 v4, 0x20

    .line 31
    .line 32
    shr-long v4, v1, v4

    .line 33
    .line 34
    long-to-int v4, v4

    .line 35
    int-to-float v4, v4

    .line 36
    const-wide v5, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long/2addr v1, v5

    .line 42
    long-to-int v1, v1

    .line 43
    int-to-float v1, v1

    .line 44
    invoke-static {v3, v4, v1}, LZ/D;->i([FFF)V

    .line 45
    .line 46
    .line 47
    invoke-static {p2, v3}, LZ/D;->g([F[F)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v0, v0, Lq0/Z;->q:Lq0/Z;

    .line 51
    .line 52
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    return-void
.end method

.method public final d(J)J
    .locals 3

    .line 1
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LS/p;->p:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Lo0/S;->g(Lo0/p;)Lo0/p;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lq0/Z;->o:Lq0/D;

    .line 14
    .line 15
    invoke-static {v1}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lr0/w;

    .line 20
    .line 21
    invoke-virtual {v1}, Lr0/w;->C()V

    .line 22
    .line 23
    .line 24
    iget-object v1, v1, Lr0/w;->P:[F

    .line 25
    .line 26
    invoke-static {p1, p2, v1}, LZ/D;->b(J[F)J

    .line 27
    .line 28
    .line 29
    move-result-wide p1

    .line 30
    const-wide/16 v1, 0x0

    .line 31
    .line 32
    invoke-interface {v0, v1, v2}, Lo0/p;->M(J)J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    invoke-static {p1, p2, v1, v2}, LY/c;->g(JJ)J

    .line 37
    .line 38
    .line 39
    move-result-wide p1

    .line 40
    invoke-virtual {p0, v0, p1, p2}, Lq0/Z;->Q0(Lo0/p;J)J

    .line 41
    .line 42
    .line 43
    move-result-wide p1

    .line 44
    return-wide p1

    .line 45
    :cond_0
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 46
    .line 47
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    throw p1
.end method

.method public final d1(Lkotlin/jvm/functions/Function1;Z)V
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lq0/Z;->o:Lq0/D;

    .line 4
    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    iget-object p2, p0, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    if-ne p2, p1, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lq0/Z;->u:LL0/b;

    .line 12
    .line 13
    iget-object v3, v2, Lq0/D;->t:LL0/b;

    .line 14
    .line 15
    invoke-static {p2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-object p2, p0, Lq0/Z;->v:LL0/k;

    .line 22
    .line 23
    iget-object v3, v2, Lq0/D;->u:LL0/k;

    .line 24
    .line 25
    if-eq p2, v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move p2, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    move p2, v1

    .line 31
    :goto_1
    iget-object v3, v2, Lq0/D;->t:LL0/b;

    .line 32
    .line 33
    iput-object v3, p0, Lq0/Z;->u:LL0/b;

    .line 34
    .line 35
    iget-object v3, v2, Lq0/D;->u:LL0/k;

    .line 36
    .line 37
    iput-object v3, p0, Lq0/Z;->v:LL0/k;

    .line 38
    .line 39
    invoke-virtual {v2}, Lq0/D;->D()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    const/4 v4, 0x0

    .line 44
    iget-object v11, p0, Lq0/Z;->E:LA/K;

    .line 45
    .line 46
    if-eqz v3, :cond_d

    .line 47
    .line 48
    if-eqz p1, :cond_d

    .line 49
    .line 50
    iput-object p1, p0, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 51
    .line 52
    iget-object p1, p0, Lq0/Z;->G:Lq0/e0;

    .line 53
    .line 54
    if-nez p1, :cond_c

    .line 55
    .line 56
    invoke-static {v2}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    move-object v8, p1

    .line 61
    check-cast v8, Lr0/w;

    .line 62
    .line 63
    iget-object v9, p0, Lq0/Z;->D:LD/z;

    .line 64
    .line 65
    :cond_2
    iget-object p1, v8, Lr0/w;->r0:Ly/s;

    .line 66
    .line 67
    iget-object p2, p1, Ly/s;->f:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p2, Ljava/lang/ref/ReferenceQueue;

    .line 70
    .line 71
    invoke-virtual {p2}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    iget-object p1, p1, Ly/s;->e:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, LI/d;

    .line 78
    .line 79
    if-eqz p2, :cond_3

    .line 80
    .line 81
    invoke-virtual {p1, p2}, LI/d;->m(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    :cond_3
    if-nez p2, :cond_2

    .line 85
    .line 86
    :cond_4
    invoke-virtual {p1}, LI/d;->l()Z

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-eqz p2, :cond_5

    .line 91
    .line 92
    iget p2, p1, LI/d;->f:I

    .line 93
    .line 94
    add-int/lit8 p2, p2, -0x1

    .line 95
    .line 96
    invoke-virtual {p1, p2}, LI/d;->n(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    check-cast p2, Ljava/lang/ref/Reference;

    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-eqz p2, :cond_4

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_5
    const/4 p2, 0x0

    .line 110
    :goto_2
    check-cast p2, Lq0/e0;

    .line 111
    .line 112
    if-eqz p2, :cond_6

    .line 113
    .line 114
    invoke-interface {p2, v9, v11}, Lq0/e0;->k(LD/z;LA/K;)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_4

    .line 118
    .line 119
    :cond_6
    invoke-virtual {v8}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_7

    .line 124
    .line 125
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 126
    .line 127
    const/16 p2, 0x1c

    .line 128
    .line 129
    if-eq p1, p2, :cond_7

    .line 130
    .line 131
    new-instance p2, Lr0/v0;

    .line 132
    .line 133
    invoke-virtual {v8}, Lr0/w;->getGraphicsContext()LZ/A;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-interface {p1}, LZ/A;->b()Lc0/b;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    invoke-virtual {v8}, Lr0/w;->getGraphicsContext()LZ/A;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    move-object v5, p2

    .line 146
    move-object v10, v11

    .line 147
    invoke-direct/range {v5 .. v10}, Lr0/v0;-><init>(Lc0/b;LZ/A;Lr0/w;LD/z;LA/K;)V

    .line 148
    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_7
    invoke-virtual {v8}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_8

    .line 156
    .line 157
    iget-boolean p1, v8, Lr0/w;->T:Z

    .line 158
    .line 159
    if-eqz p1, :cond_8

    .line 160
    .line 161
    :try_start_0
    new-instance p2, Lr0/M0;

    .line 162
    .line 163
    invoke-direct {p2, v8, v9, v11}, Lr0/M0;-><init>(Lr0/w;LD/z;LA/K;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :catchall_0
    const/4 p1, 0x0

    .line 168
    iput-boolean p1, v8, Lr0/w;->T:Z

    .line 169
    .line 170
    :cond_8
    iget-object p1, v8, Lr0/w;->G:Lr0/s0;

    .line 171
    .line 172
    if-nez p1, :cond_b

    .line 173
    .line 174
    sget-boolean p1, Lr0/Y0;->v:Z

    .line 175
    .line 176
    if-nez p1, :cond_9

    .line 177
    .line 178
    new-instance p1, Landroid/view/View;

    .line 179
    .line 180
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    invoke-direct {p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 185
    .line 186
    .line 187
    invoke-static {p1}, Lr0/Q;->r(Landroid/view/View;)V

    .line 188
    .line 189
    .line 190
    :cond_9
    sget-boolean p1, Lr0/Y0;->w:Z

    .line 191
    .line 192
    if-eqz p1, :cond_a

    .line 193
    .line 194
    new-instance p1, Lr0/s0;

    .line 195
    .line 196
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-direct {p1, p2}, Lr0/s0;-><init>(Landroid/content/Context;)V

    .line 201
    .line 202
    .line 203
    goto :goto_3

    .line 204
    :cond_a
    new-instance p1, Lr0/Z0;

    .line 205
    .line 206
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-direct {p1, p2}, Lr0/s0;-><init>(Landroid/content/Context;)V

    .line 211
    .line 212
    .line 213
    :goto_3
    iput-object p1, v8, Lr0/w;->G:Lr0/s0;

    .line 214
    .line 215
    const/4 p2, -0x1

    .line 216
    invoke-virtual {v8, p1, p2}, Lr0/w;->addView(Landroid/view/View;I)V

    .line 217
    .line 218
    .line 219
    :cond_b
    new-instance p2, Lr0/Y0;

    .line 220
    .line 221
    iget-object p1, v8, Lr0/w;->G:Lr0/s0;

    .line 222
    .line 223
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-direct {p2, v8, p1, v9, v11}, Lr0/Y0;-><init>(Lr0/w;Lr0/s0;LD/z;LA/K;)V

    .line 227
    .line 228
    .line 229
    :goto_4
    iget-wide v3, p0, Lo0/M;->f:J

    .line 230
    .line 231
    invoke-interface {p2, v3, v4}, Lq0/e0;->h(J)V

    .line 232
    .line 233
    .line 234
    iget-wide v3, p0, Lq0/Z;->z:J

    .line 235
    .line 236
    invoke-interface {p2, v3, v4}, Lq0/e0;->f(J)V

    .line 237
    .line 238
    .line 239
    iput-object p2, p0, Lq0/Z;->G:Lq0/e0;

    .line 240
    .line 241
    invoke-virtual {p0, v1}, Lq0/Z;->e1(Z)V

    .line 242
    .line 243
    .line 244
    iput-boolean v1, v2, Lq0/D;->C:Z

    .line 245
    .line 246
    invoke-virtual {v11}, LA/K;->invoke()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    goto :goto_5

    .line 250
    :cond_c
    if-eqz p2, :cond_f

    .line 251
    .line 252
    invoke-virtual {p0, v1}, Lq0/Z;->e1(Z)V

    .line 253
    .line 254
    .line 255
    goto :goto_5

    .line 256
    :cond_d
    iput-object v4, p0, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 257
    .line 258
    iget-object p1, p0, Lq0/Z;->G:Lq0/e0;

    .line 259
    .line 260
    if-eqz p1, :cond_e

    .line 261
    .line 262
    invoke-interface {p1}, Lq0/e0;->d()V

    .line 263
    .line 264
    .line 265
    iput-boolean v1, v2, Lq0/D;->C:Z

    .line 266
    .line 267
    invoke-virtual {v11}, LA/K;->invoke()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    iget-boolean p1, p1, LS/p;->p:Z

    .line 275
    .line 276
    if-eqz p1, :cond_e

    .line 277
    .line 278
    iget-object p1, v2, Lq0/D;->l:Lr0/w;

    .line 279
    .line 280
    if-eqz p1, :cond_e

    .line 281
    .line 282
    invoke-virtual {p1, v2}, Lr0/w;->y(Lq0/D;)V

    .line 283
    .line 284
    .line 285
    :cond_e
    iput-object v4, p0, Lq0/Z;->G:Lq0/e0;

    .line 286
    .line 287
    iput-boolean v0, p0, Lq0/Z;->F:Z

    .line 288
    .line 289
    :cond_f
    :goto_5
    return-void
.end method

.method public final e(Lo0/p;[F)V
    .locals 1

    .line 1
    invoke-static {p1}, Lq0/Z;->Z0(Lo0/p;)Lq0/Z;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lq0/Z;->R0()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lq0/Z;->E0(Lq0/Z;)Lq0/Z;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p2}, LZ/D;->d([F)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0, p2}, Lq0/Z;->c1(Lq0/Z;[F)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0, p2}, Lq0/Z;->b1(Lq0/Z;[F)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final e1(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_a

    .line 5
    .line 6
    iget-object v2, p0, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    if-eqz v2, :cond_9

    .line 9
    .line 10
    sget-object v3, Lq0/Z;->H:LZ/L;

    .line 11
    .line 12
    const/high16 v4, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-virtual {v3, v4}, LZ/L;->e(F)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v3, v4}, LZ/L;->f(F)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3, v4}, LZ/L;->a(F)V

    .line 21
    .line 22
    .line 23
    iget v4, v3, LZ/L;->h:F

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    cmpg-float v4, v4, v5

    .line 27
    .line 28
    if-nez v4, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget v4, v3, LZ/L;->d:I

    .line 32
    .line 33
    or-int/lit8 v4, v4, 0x8

    .line 34
    .line 35
    iput v4, v3, LZ/L;->d:I

    .line 36
    .line 37
    iput v5, v3, LZ/L;->h:F

    .line 38
    .line 39
    :goto_0
    iget v4, v3, LZ/L;->i:F

    .line 40
    .line 41
    cmpg-float v4, v4, v5

    .line 42
    .line 43
    if-nez v4, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget v4, v3, LZ/L;->d:I

    .line 47
    .line 48
    or-int/lit8 v4, v4, 0x10

    .line 49
    .line 50
    iput v4, v3, LZ/L;->d:I

    .line 51
    .line 52
    iput v5, v3, LZ/L;->i:F

    .line 53
    .line 54
    :goto_1
    invoke-virtual {v3, v5}, LZ/L;->h(F)V

    .line 55
    .line 56
    .line 57
    sget-wide v6, LZ/B;->a:J

    .line 58
    .line 59
    invoke-virtual {v3, v6, v7}, LZ/L;->c(J)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v6, v7}, LZ/L;->l(J)V

    .line 63
    .line 64
    .line 65
    iget v4, v3, LZ/L;->m:F

    .line 66
    .line 67
    cmpg-float v4, v4, v5

    .line 68
    .line 69
    if-nez v4, :cond_2

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    iget v4, v3, LZ/L;->d:I

    .line 73
    .line 74
    or-int/lit16 v4, v4, 0x100

    .line 75
    .line 76
    iput v4, v3, LZ/L;->d:I

    .line 77
    .line 78
    iput v5, v3, LZ/L;->m:F

    .line 79
    .line 80
    :goto_2
    iget v4, v3, LZ/L;->n:F

    .line 81
    .line 82
    cmpg-float v4, v4, v5

    .line 83
    .line 84
    if-nez v4, :cond_3

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_3
    iget v4, v3, LZ/L;->d:I

    .line 88
    .line 89
    or-int/lit16 v4, v4, 0x200

    .line 90
    .line 91
    iput v4, v3, LZ/L;->d:I

    .line 92
    .line 93
    iput v5, v3, LZ/L;->n:F

    .line 94
    .line 95
    :goto_3
    iget v4, v3, LZ/L;->o:F

    .line 96
    .line 97
    cmpg-float v4, v4, v5

    .line 98
    .line 99
    if-nez v4, :cond_4

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_4
    iget v4, v3, LZ/L;->d:I

    .line 103
    .line 104
    or-int/lit16 v4, v4, 0x400

    .line 105
    .line 106
    iput v4, v3, LZ/L;->d:I

    .line 107
    .line 108
    iput v5, v3, LZ/L;->o:F

    .line 109
    .line 110
    :goto_4
    iget v4, v3, LZ/L;->p:F

    .line 111
    .line 112
    const/high16 v5, 0x41000000    # 8.0f

    .line 113
    .line 114
    cmpg-float v4, v4, v5

    .line 115
    .line 116
    if-nez v4, :cond_5

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_5
    iget v4, v3, LZ/L;->d:I

    .line 120
    .line 121
    or-int/lit16 v4, v4, 0x800

    .line 122
    .line 123
    iput v4, v3, LZ/L;->d:I

    .line 124
    .line 125
    iput v5, v3, LZ/L;->p:F

    .line 126
    .line 127
    :goto_5
    sget-wide v4, LZ/T;->b:J

    .line 128
    .line 129
    invoke-virtual {v3, v4, v5}, LZ/L;->m(J)V

    .line 130
    .line 131
    .line 132
    sget-object v4, LZ/J;->a:LE0/a;

    .line 133
    .line 134
    invoke-virtual {v3, v4}, LZ/L;->i(LZ/O;)V

    .line 135
    .line 136
    .line 137
    const/4 v4, 0x0

    .line 138
    invoke-virtual {v3, v4}, LZ/L;->d(Z)V

    .line 139
    .line 140
    .line 141
    invoke-static {v1, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    if-nez v5, :cond_6

    .line 146
    .line 147
    iget v5, v3, LZ/L;->d:I

    .line 148
    .line 149
    const/high16 v6, 0x20000

    .line 150
    .line 151
    or-int/2addr v5, v6

    .line 152
    iput v5, v3, LZ/L;->d:I

    .line 153
    .line 154
    :cond_6
    iget v5, v3, LZ/L;->t:I

    .line 155
    .line 156
    invoke-static {v5, v4}, LZ/J;->n(II)Z

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    if-nez v5, :cond_7

    .line 161
    .line 162
    iget v5, v3, LZ/L;->d:I

    .line 163
    .line 164
    const v6, 0x8000

    .line 165
    .line 166
    .line 167
    or-int/2addr v5, v6

    .line 168
    iput v5, v3, LZ/L;->d:I

    .line 169
    .line 170
    iput v4, v3, LZ/L;->t:I

    .line 171
    .line 172
    :cond_7
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    iput-wide v5, v3, LZ/L;->u:J

    .line 178
    .line 179
    iput-object v1, v3, LZ/L;->x:LZ/H;

    .line 180
    .line 181
    iput v4, v3, LZ/L;->d:I

    .line 182
    .line 183
    iget-object v1, p0, Lq0/Z;->o:Lq0/D;

    .line 184
    .line 185
    iget-object v4, v1, Lq0/D;->t:LL0/b;

    .line 186
    .line 187
    iput-object v4, v3, LZ/L;->v:LL0/b;

    .line 188
    .line 189
    iget-object v4, v1, Lq0/D;->u:LL0/k;

    .line 190
    .line 191
    iput-object v4, v3, LZ/L;->w:LL0/k;

    .line 192
    .line 193
    iget-wide v4, p0, Lo0/M;->f:J

    .line 194
    .line 195
    invoke-static {v4, v5}, Li0/c;->I(J)J

    .line 196
    .line 197
    .line 198
    move-result-wide v4

    .line 199
    iput-wide v4, v3, LZ/L;->u:J

    .line 200
    .line 201
    invoke-static {v1}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    check-cast v4, Lr0/w;

    .line 206
    .line 207
    invoke-virtual {v4}, Lr0/w;->getSnapshotObserver()Lq0/h0;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    sget-object v5, Lq0/e;->i:Lq0/e;

    .line 212
    .line 213
    new-instance v6, LA/K;

    .line 214
    .line 215
    const/16 v7, 0x1a

    .line 216
    .line 217
    invoke-direct {v6, v7, v2}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4, p0, v5, v6}, Lq0/h0;->a(Lq0/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 221
    .line 222
    .line 223
    iget-object v2, p0, Lq0/Z;->C:Lq0/u;

    .line 224
    .line 225
    if-nez v2, :cond_8

    .line 226
    .line 227
    new-instance v2, Lq0/u;

    .line 228
    .line 229
    invoke-direct {v2}, Lq0/u;-><init>()V

    .line 230
    .line 231
    .line 232
    iput-object v2, p0, Lq0/Z;->C:Lq0/u;

    .line 233
    .line 234
    :cond_8
    iget v4, v3, LZ/L;->e:F

    .line 235
    .line 236
    iput v4, v2, Lq0/u;->a:F

    .line 237
    .line 238
    iget v4, v3, LZ/L;->f:F

    .line 239
    .line 240
    iput v4, v2, Lq0/u;->b:F

    .line 241
    .line 242
    iget v4, v3, LZ/L;->h:F

    .line 243
    .line 244
    iput v4, v2, Lq0/u;->c:F

    .line 245
    .line 246
    iget v4, v3, LZ/L;->i:F

    .line 247
    .line 248
    iput v4, v2, Lq0/u;->d:F

    .line 249
    .line 250
    iget v4, v3, LZ/L;->m:F

    .line 251
    .line 252
    iput v4, v2, Lq0/u;->e:F

    .line 253
    .line 254
    iget v4, v3, LZ/L;->n:F

    .line 255
    .line 256
    iput v4, v2, Lq0/u;->f:F

    .line 257
    .line 258
    iget v4, v3, LZ/L;->o:F

    .line 259
    .line 260
    iput v4, v2, Lq0/u;->g:F

    .line 261
    .line 262
    iget v4, v3, LZ/L;->p:F

    .line 263
    .line 264
    iput v4, v2, Lq0/u;->h:F

    .line 265
    .line 266
    iget-wide v4, v3, LZ/L;->q:J

    .line 267
    .line 268
    iput-wide v4, v2, Lq0/u;->i:J

    .line 269
    .line 270
    invoke-interface {v0, v3}, Lq0/e0;->b(LZ/L;)V

    .line 271
    .line 272
    .line 273
    iget-boolean v0, v3, LZ/L;->s:Z

    .line 274
    .line 275
    iput-boolean v0, p0, Lq0/Z;->s:Z

    .line 276
    .line 277
    iget v0, v3, LZ/L;->g:F

    .line 278
    .line 279
    iput v0, p0, Lq0/Z;->w:F

    .line 280
    .line 281
    if-eqz p1, :cond_b

    .line 282
    .line 283
    iget-object p1, v1, Lq0/D;->l:Lr0/w;

    .line 284
    .line 285
    if-eqz p1, :cond_b

    .line 286
    .line 287
    invoke-virtual {p1, v1}, Lr0/w;->y(Lq0/D;)V

    .line 288
    .line 289
    .line 290
    goto :goto_6

    .line 291
    :cond_9
    const-string p1, "updateLayerParameters requires a non-null layerBlock"

    .line 292
    .line 293
    invoke-static {p1}, LY/h;->J(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw v1

    .line 297
    :cond_a
    iget-object p1, p0, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 298
    .line 299
    if-nez p1, :cond_c

    .line 300
    .line 301
    :cond_b
    :goto_6
    return-void

    .line 302
    :cond_c
    const-string p1, "null layer with a non-null layerBlock"

    .line 303
    .line 304
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    throw v1
.end method

.method public final getLayoutDirection()LL0/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/D;->u:LL0/k;

    .line 4
    .line 5
    return-object v0
.end method

.method public final m(J)J
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Lq0/Z;->M(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 6
    .line 7
    invoke-static {v0}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lr0/w;

    .line 12
    .line 13
    invoke-virtual {v0}, Lr0/w;->C()V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lr0/w;->O:[F

    .line 17
    .line 18
    invoke-static {p1, p2, v0}, LZ/D;->b(J[F)J

    .line 19
    .line 20
    .line 21
    move-result-wide p1

    .line 22
    return-wide p1
.end method

.method public final n(J)J
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LS/p;->p:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 10
    .line 11
    invoke-static {v0}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lr0/w;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lr0/w;->F(J)J

    .line 18
    .line 19
    .line 20
    move-result-wide p1

    .line 21
    invoke-static {p0}, Lo0/S;->g(Lo0/p;)Lo0/p;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0, p1, p2}, Lq0/Z;->Q0(Lo0/p;J)J

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    return-wide p1

    .line 30
    :cond_0
    const-string p1, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 31
    .line 32
    invoke-static {p1}, LY/h;->I(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    throw p1
.end method

.method public final n0()Lq0/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->p:Lq0/Z;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0()Lo0/p;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final p0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->x:Lo0/F;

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

.method public final q()F
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    iget-object v0, v0, Lq0/D;->t:LL0/b;

    .line 4
    .line 5
    invoke-interface {v0}, LL0/b;->q()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final q0()Lq0/D;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LS/p;->p:Z

    .line 6
    .line 7
    return v0
.end method

.method public final r0()Lo0/F;
    .locals 2

    .line 1
    iget-object v0, p0, Lq0/Z;->x:Lo0/F;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "Asking for measurement result of unmeasured layout modifier"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final s0()Lq0/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lq0/Z;->q:Lq0/Z;

    .line 2
    .line 3
    return-object v0
.end method

.method public final t()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    iget-object v1, v0, Lq0/D;->y:LG/t;

    .line 4
    .line 5
    const/16 v2, 0x40

    .line 6
    .line 7
    invoke-virtual {v1, v2}, LG/t;->f(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v1, :cond_9

    .line 13
    .line 14
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 15
    .line 16
    .line 17
    iget-object v0, v0, Lq0/D;->y:LG/t;

    .line 18
    .line 19
    iget-object v0, v0, LG/t;->e:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lq0/n0;

    .line 22
    .line 23
    move-object v1, v3

    .line 24
    :goto_0
    if-eqz v0, :cond_8

    .line 25
    .line 26
    iget v4, v0, LS/p;->f:I

    .line 27
    .line 28
    and-int/2addr v4, v2

    .line 29
    if-eqz v4, :cond_7

    .line 30
    .line 31
    move-object v4, v0

    .line 32
    move-object v5, v3

    .line 33
    :goto_1
    if-eqz v4, :cond_7

    .line 34
    .line 35
    instance-of v6, v4, Lq0/i0;

    .line 36
    .line 37
    if-eqz v6, :cond_0

    .line 38
    .line 39
    check-cast v4, Lq0/i0;

    .line 40
    .line 41
    invoke-interface {v4, v1}, Lq0/i0;->Z(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_4

    .line 46
    :cond_0
    iget v6, v4, LS/p;->f:I

    .line 47
    .line 48
    and-int/2addr v6, v2

    .line 49
    if-eqz v6, :cond_6

    .line 50
    .line 51
    instance-of v6, v4, Lq0/m;

    .line 52
    .line 53
    if-eqz v6, :cond_6

    .line 54
    .line 55
    move-object v6, v4

    .line 56
    check-cast v6, Lq0/m;

    .line 57
    .line 58
    iget-object v6, v6, Lq0/m;->r:LS/p;

    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    :goto_2
    const/4 v8, 0x1

    .line 62
    if-eqz v6, :cond_5

    .line 63
    .line 64
    iget v9, v6, LS/p;->f:I

    .line 65
    .line 66
    and-int/2addr v9, v2

    .line 67
    if-eqz v9, :cond_4

    .line 68
    .line 69
    add-int/lit8 v7, v7, 0x1

    .line 70
    .line 71
    if-ne v7, v8, :cond_1

    .line 72
    .line 73
    move-object v4, v6

    .line 74
    goto :goto_3

    .line 75
    :cond_1
    if-nez v5, :cond_2

    .line 76
    .line 77
    new-instance v5, LI/d;

    .line 78
    .line 79
    const/16 v8, 0x10

    .line 80
    .line 81
    new-array v8, v8, [LS/p;

    .line 82
    .line 83
    invoke-direct {v5, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    if-eqz v4, :cond_3

    .line 87
    .line 88
    invoke-virtual {v5, v4}, LI/d;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    move-object v4, v3

    .line 92
    :cond_3
    invoke-virtual {v5, v6}, LI/d;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    :goto_3
    iget-object v6, v6, LS/p;->i:LS/p;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_5
    if-ne v7, v8, :cond_6

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_6
    :goto_4
    invoke-static {v5}, Lq0/f;->f(LI/d;)LS/p;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    goto :goto_1

    .line 106
    :cond_7
    iget-object v0, v0, LS/p;->h:LS/p;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_8
    return-object v1

    .line 110
    :cond_9
    return-object v3
.end method

.method public final t0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final v0()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 2
    .line 3
    iget v2, p0, Lq0/Z;->A:F

    .line 4
    .line 5
    iget-object v3, p0, Lq0/Z;->t:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1, v2, v3}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final w([F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 2
    .line 3
    invoke-static {v0}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0}, Lo0/S;->g(Lo0/p;)Lo0/p;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lq0/Z;->Z0(Lo0/p;)Lq0/Z;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0, v1, p1}, Lq0/Z;->c1(Lq0/Z;[F)V

    .line 16
    .line 17
    .line 18
    check-cast v0, Lr0/w;

    .line 19
    .line 20
    invoke-virtual {v0}, Lr0/w;->C()V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lr0/w;->O:[F

    .line 24
    .line 25
    invoke-static {p1, v1}, LZ/D;->g([F[F)V

    .line 26
    .line 27
    .line 28
    iget-wide v1, v0, Lr0/w;->S:J

    .line 29
    .line 30
    invoke-static {v1, v2}, LY/c;->d(J)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    iget-wide v2, v0, Lr0/w;->S:J

    .line 35
    .line 36
    invoke-static {v2, v3}, LY/c;->e(J)F

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    iget-object v0, v0, Lr0/w;->N:[F

    .line 41
    .line 42
    invoke-static {v0}, LZ/D;->d([F)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0, v1, v2}, LZ/D;->i([FFF)V

    .line 46
    .line 47
    .line 48
    invoke-static {p1, v0}, Lr0/Q;->n([F[F)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final w0(Lq0/Z;LY/b;Z)V
    .locals 6

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lq0/Z;->q:Lq0/Z;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lq0/Z;->w0(Lq0/Z;LY/b;Z)V

    .line 9
    .line 10
    .line 11
    :cond_1
    iget-wide v0, p0, Lq0/Z;->z:J

    .line 12
    .line 13
    const/16 p1, 0x20

    .line 14
    .line 15
    shr-long v2, v0, p1

    .line 16
    .line 17
    long-to-int v2, v2

    .line 18
    iget v3, p2, LY/b;->a:F

    .line 19
    .line 20
    int-to-float v2, v2

    .line 21
    sub-float/2addr v3, v2

    .line 22
    iput v3, p2, LY/b;->a:F

    .line 23
    .line 24
    iget v3, p2, LY/b;->c:F

    .line 25
    .line 26
    sub-float/2addr v3, v2

    .line 27
    iput v3, p2, LY/b;->c:F

    .line 28
    .line 29
    const-wide v2, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long/2addr v0, v2

    .line 35
    long-to-int v0, v0

    .line 36
    iget v1, p2, LY/b;->b:F

    .line 37
    .line 38
    int-to-float v0, v0

    .line 39
    sub-float/2addr v1, v0

    .line 40
    iput v1, p2, LY/b;->b:F

    .line 41
    .line 42
    iget v1, p2, LY/b;->d:F

    .line 43
    .line 44
    sub-float/2addr v1, v0

    .line 45
    iput v1, p2, LY/b;->d:F

    .line 46
    .line 47
    iget-object v0, p0, Lq0/Z;->G:Lq0/e0;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    invoke-interface {v0, p2, v1}, Lq0/e0;->l(LY/b;Z)V

    .line 53
    .line 54
    .line 55
    iget-boolean v0, p0, Lq0/Z;->s:Z

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    if-eqz p3, :cond_2

    .line 60
    .line 61
    iget-wide v0, p0, Lo0/M;->f:J

    .line 62
    .line 63
    shr-long v4, v0, p1

    .line 64
    .line 65
    long-to-int p1, v4

    .line 66
    int-to-float p1, p1

    .line 67
    and-long/2addr v0, v2

    .line 68
    long-to-int p3, v0

    .line 69
    int-to-float p3, p3

    .line 70
    const/4 v0, 0x0

    .line 71
    invoke-virtual {p2, v0, v0, p1, p3}, LY/b;->a(FFFF)V

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public final x()Lo0/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lq0/Z;->I0()LS/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LS/p;->p:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lq0/Z;->R0()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq0/Z;->o:Lq0/D;

    .line 13
    .line 14
    iget-object v0, v0, Lq0/D;->y:LG/t;

    .line 15
    .line 16
    iget-object v0, v0, LG/t;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lq0/Z;

    .line 19
    .line 20
    iget-object v0, v0, Lq0/Z;->q:Lq0/Z;

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 24
    .line 25
    invoke-static {v0}, LY/h;->I(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    throw v0
.end method

.method public final x0(Lq0/Z;J)J
    .locals 3

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    return-wide p2

    .line 4
    :cond_0
    iget-object v0, p0, Lq0/Z;->q:Lq0/Z;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-static {p1, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-virtual {v0, p1, p2, p3}, Lq0/Z;->x0(Lq0/Z;J)J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    invoke-virtual {p0, p1, p2, v1}, Lq0/Z;->F0(JZ)J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    return-wide p1

    .line 25
    :cond_2
    :goto_0
    invoke-virtual {p0, p2, p3, v1}, Lq0/Z;->F0(JZ)J

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    return-wide p1
.end method

.method public final y0(J)J
    .locals 5

    .line 1
    invoke-static {p1, p2}, LY/i;->d(J)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo0/M;->Z()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    int-to-float v1, v1

    .line 10
    sub-float/2addr v0, v1

    .line 11
    invoke-static {p1, p2}, LY/i;->b(J)F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget-wide v1, p0, Lo0/M;->f:J

    .line 16
    .line 17
    const-wide v3, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v1, v3

    .line 23
    long-to-int p2, v1

    .line 24
    int-to-float p2, p2

    .line 25
    sub-float/2addr p1, p2

    .line 26
    const/high16 p2, 0x40000000    # 2.0f

    .line 27
    .line 28
    div-float/2addr v0, p2

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    div-float/2addr p1, p2

    .line 35
    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-static {v0, p1}, LY/d;->E(FF)J

    .line 40
    .line 41
    .line 42
    move-result-wide p1

    .line 43
    return-wide p1
.end method

.method public final z(Lo0/p;J)J
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lq0/Z;->Q0(Lo0/p;J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

.method public final z0(JJ)F
    .locals 7

    .line 1
    invoke-virtual {p0}, Lo0/M;->Z()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-static {p3, p4}, LY/i;->d(J)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    cmpl-float v0, v0, v1

    .line 11
    .line 12
    const-wide v1, 0xffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    const/high16 v3, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 18
    .line 19
    if-ltz v0, :cond_0

    .line 20
    .line 21
    iget-wide v4, p0, Lo0/M;->f:J

    .line 22
    .line 23
    and-long/2addr v4, v1

    .line 24
    long-to-int v0, v4

    .line 25
    int-to-float v0, v0

    .line 26
    invoke-static {p3, p4}, LY/i;->b(J)F

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    cmpl-float v0, v0, v4

    .line 31
    .line 32
    if-ltz v0, :cond_0

    .line 33
    .line 34
    return v3

    .line 35
    :cond_0
    invoke-virtual {p0, p3, p4}, Lq0/Z;->y0(J)J

    .line 36
    .line 37
    .line 38
    move-result-wide p3

    .line 39
    invoke-static {p3, p4}, LY/i;->d(J)F

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-static {p3, p4}, LY/i;->b(J)F

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 48
    .line 49
    .line 50
    move-result p4

    .line 51
    const/4 v4, 0x0

    .line 52
    cmpg-float v5, p4, v4

    .line 53
    .line 54
    if-gez v5, :cond_1

    .line 55
    .line 56
    neg-float p4, p4

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {p0}, Lo0/M;->Z()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    int-to-float v5, v5

    .line 63
    sub-float/2addr p4, v5

    .line 64
    :goto_0
    invoke-static {v4, p4}, Ljava/lang/Math;->max(FF)F

    .line 65
    .line 66
    .line 67
    move-result p4

    .line 68
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    cmpg-float p2, p1, v4

    .line 73
    .line 74
    if-gez p2, :cond_2

    .line 75
    .line 76
    neg-float p1, p1

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    iget-wide v5, p0, Lo0/M;->f:J

    .line 79
    .line 80
    and-long/2addr v5, v1

    .line 81
    long-to-int p2, v5

    .line 82
    int-to-float p2, p2

    .line 83
    sub-float/2addr p1, p2

    .line 84
    :goto_1
    invoke-static {v4, p1}, Ljava/lang/Math;->max(FF)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-static {p4, p1}, LY/d;->z(FF)J

    .line 89
    .line 90
    .line 91
    move-result-wide p1

    .line 92
    cmpl-float p4, v0, v4

    .line 93
    .line 94
    if-gtz p4, :cond_3

    .line 95
    .line 96
    cmpl-float p4, p3, v4

    .line 97
    .line 98
    if-lez p4, :cond_4

    .line 99
    .line 100
    :cond_3
    invoke-static {p1, p2}, LY/c;->d(J)F

    .line 101
    .line 102
    .line 103
    move-result p4

    .line 104
    cmpg-float p4, p4, v0

    .line 105
    .line 106
    if-gtz p4, :cond_4

    .line 107
    .line 108
    invoke-static {p1, p2}, LY/c;->e(J)F

    .line 109
    .line 110
    .line 111
    move-result p4

    .line 112
    cmpg-float p3, p4, p3

    .line 113
    .line 114
    if-gtz p3, :cond_4

    .line 115
    .line 116
    const/16 p3, 0x20

    .line 117
    .line 118
    shr-long p3, p1, p3

    .line 119
    .line 120
    long-to-int p3, p3

    .line 121
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 122
    .line 123
    .line 124
    move-result p3

    .line 125
    and-long/2addr p1, v1

    .line 126
    long-to-int p1, p1

    .line 127
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    mul-float/2addr p3, p3

    .line 132
    mul-float/2addr p1, p1

    .line 133
    add-float v3, p1, p3

    .line 134
    .line 135
    :cond_4
    return v3
.end method
