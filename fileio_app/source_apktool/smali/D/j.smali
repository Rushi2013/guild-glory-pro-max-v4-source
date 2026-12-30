.class public final LD/j;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:LZ/O;

.field public final synthetic i:J

.field public final synthetic j:F

.field public final synthetic k:J

.field public final synthetic l:J

.field public final synthetic m:J

.field public final synthetic n:Lkotlin/jvm/functions/Function2;

.field public final synthetic o:LO/o;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JFJJJLkotlin/jvm/functions/Function2;LO/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD/j;->e:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    iput-object p2, p0, LD/j;->f:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    iput-object p3, p0, LD/j;->g:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iput-object p4, p0, LD/j;->h:LZ/O;

    .line 8
    .line 9
    iput-wide p5, p0, LD/j;->i:J

    .line 10
    .line 11
    iput p7, p0, LD/j;->j:F

    .line 12
    .line 13
    iput-wide p8, p0, LD/j;->k:J

    .line 14
    .line 15
    iput-wide p10, p0, LD/j;->l:J

    .line 16
    .line 17
    iput-wide p12, p0, LD/j;->m:J

    .line 18
    .line 19
    iput-object p14, p0, LD/j;->n:Lkotlin/jvm/functions/Function2;

    .line 20
    .line 21
    iput-object p15, p0, LD/j;->o:LO/o;

    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    check-cast v12, LG/p;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v12}, LG/p;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v12}, LG/p;->P()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    new-instance v1, LD/i;

    .line 32
    .line 33
    iget-object v2, v0, LD/j;->o:LO/o;

    .line 34
    .line 35
    iget-object v3, v0, LD/j;->n:Lkotlin/jvm/functions/Function2;

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    invoke-direct {v1, v3, v2, v4}, LD/i;-><init>(Lkotlin/jvm/functions/Function2;LO/o;I)V

    .line 39
    .line 40
    .line 41
    const v2, 0x455a457c

    .line 42
    .line 43
    .line 44
    invoke-static {v2, v1, v12}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget v2, LF/b;->a:I

    .line 49
    .line 50
    const/16 v2, 0x1a

    .line 51
    .line 52
    invoke-static {v2, v12}, LD/E;->c(ILG/p;)J

    .line 53
    .line 54
    .line 55
    move-result-wide v10

    .line 56
    iget-wide v14, v0, LD/j;->l:J

    .line 57
    .line 58
    const/16 v20, 0x0

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    iget-object v3, v0, LD/j;->e:Lkotlin/jvm/functions/Function2;

    .line 62
    .line 63
    iget-object v4, v0, LD/j;->f:Lkotlin/jvm/functions/Function2;

    .line 64
    .line 65
    iget-object v5, v0, LD/j;->g:Lkotlin/jvm/functions/Function2;

    .line 66
    .line 67
    iget-object v6, v0, LD/j;->h:LZ/O;

    .line 68
    .line 69
    iget-wide v7, v0, LD/j;->i:J

    .line 70
    .line 71
    iget v9, v0, LD/j;->j:F

    .line 72
    .line 73
    move-object/from16 p2, v3

    .line 74
    .line 75
    iget-wide v2, v0, LD/j;->k:J

    .line 76
    .line 77
    move-object/from16 v18, v12

    .line 78
    .line 79
    move-wide v12, v2

    .line 80
    iget-wide v2, v0, LD/j;->m:J

    .line 81
    .line 82
    move-wide/from16 v16, v2

    .line 83
    .line 84
    const/16 v19, 0x6

    .line 85
    .line 86
    move-object/from16 v3, p2

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    invoke-static/range {v1 .. v20}, LD/n;->a(LO/o;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JFJJJJLG/p;II)V

    .line 90
    .line 91
    .line 92
    :goto_1
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 93
    .line 94
    return-object v1
.end method
