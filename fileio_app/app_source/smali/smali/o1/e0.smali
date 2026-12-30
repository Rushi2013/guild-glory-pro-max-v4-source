.class public final synthetic Lo1/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lo1/e0;->d:F

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v13, p1

    .line 2
    .line 3
    check-cast v13, Lb0/d;

    .line 4
    .line 5
    const-string v0, "$this$Canvas"

    .line 6
    .line 7
    invoke-static {v13, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0xa

    .line 11
    .line 12
    int-to-float v0, v0

    .line 13
    invoke-interface {v13, v0}, LL0/b;->H(F)F

    .line 14
    .line 15
    .line 16
    move-result v14

    .line 17
    const/high16 v0, 0x40000000    # 2.0f

    .line 18
    .line 19
    div-float v15, v14, v0

    .line 20
    .line 21
    invoke-interface {v13}, Lb0/d;->g()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    invoke-static {v0, v1}, LY/i;->d(J)F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sub-float/2addr v0, v14

    .line 30
    invoke-interface {v13}, Lb0/d;->g()J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    invoke-static {v1, v2}, LY/i;->b(J)F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    sub-float/2addr v1, v14

    .line 39
    invoke-static {v0, v1}, LY/d;->E(FF)J

    .line 40
    .line 41
    .line 42
    move-result-wide v16

    .line 43
    sget-wide v7, Lq1/h;->l:J

    .line 44
    .line 45
    invoke-static {v15, v15}, LY/d;->z(FF)J

    .line 46
    .line 47
    .line 48
    move-result-wide v9

    .line 49
    new-instance v11, Lb0/g;

    .line 50
    .line 51
    const/4 v4, 0x1

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/16 v6, 0x1a

    .line 55
    .line 56
    move-object v1, v11

    .line 57
    move v2, v14

    .line 58
    invoke-direct/range {v1 .. v6}, Lb0/g;-><init>(FFIII)V

    .line 59
    .line 60
    .line 61
    const/high16 v12, 0x3f800000    # 1.0f

    .line 62
    .line 63
    const/16 v18, 0x0

    .line 64
    .line 65
    const/high16 v3, -0x3d4c0000    # -90.0f

    .line 66
    .line 67
    const/high16 v4, 0x43b40000    # 360.0f

    .line 68
    .line 69
    const/16 v19, 0x3

    .line 70
    .line 71
    move-object v0, v13

    .line 72
    move-wide v1, v7

    .line 73
    move-wide v5, v9

    .line 74
    move-wide/from16 v7, v16

    .line 75
    .line 76
    move v9, v12

    .line 77
    move-object v10, v11

    .line 78
    move-object/from16 v11, v18

    .line 79
    .line 80
    move/from16 v12, v19

    .line 81
    .line 82
    invoke-interface/range {v0 .. v12}, Lb0/d;->T(JFFJJFLb0/c;LZ/l;I)V

    .line 83
    .line 84
    .line 85
    move-object/from16 v12, p0

    .line 86
    .line 87
    iget v0, v12, Lo1/e0;->d:F

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    cmpl-float v1, v0, v1

    .line 91
    .line 92
    if-lez v1, :cond_0

    .line 93
    .line 94
    sget-wide v7, Lq1/h;->j:J

    .line 95
    .line 96
    const/high16 v1, 0x43b40000    # 360.0f

    .line 97
    .line 98
    mul-float v9, v0, v1

    .line 99
    .line 100
    invoke-static {v15, v15}, LY/d;->z(FF)J

    .line 101
    .line 102
    .line 103
    move-result-wide v10

    .line 104
    new-instance v15, Lb0/g;

    .line 105
    .line 106
    const/4 v4, 0x1

    .line 107
    const/4 v5, 0x0

    .line 108
    const/4 v3, 0x0

    .line 109
    const/16 v6, 0x1a

    .line 110
    .line 111
    move-object v1, v15

    .line 112
    move v2, v14

    .line 113
    invoke-direct/range {v1 .. v6}, Lb0/g;-><init>(FFIII)V

    .line 114
    .line 115
    .line 116
    const/high16 v14, 0x3f800000    # 1.0f

    .line 117
    .line 118
    const/16 v18, 0x0

    .line 119
    .line 120
    const/high16 v3, -0x3d4c0000    # -90.0f

    .line 121
    .line 122
    const/16 v19, 0x3

    .line 123
    .line 124
    move-object v0, v13

    .line 125
    move-wide v1, v7

    .line 126
    move v4, v9

    .line 127
    move-wide v5, v10

    .line 128
    move-wide/from16 v7, v16

    .line 129
    .line 130
    move v9, v14

    .line 131
    move-object v10, v15

    .line 132
    move-object/from16 v11, v18

    .line 133
    .line 134
    move/from16 v12, v19

    .line 135
    .line 136
    invoke-interface/range {v0 .. v12}, Lb0/d;->T(JFFJJFLb0/c;LZ/l;I)V

    .line 137
    .line 138
    .line 139
    :cond_0
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 140
    .line 141
    return-object v0
.end method
