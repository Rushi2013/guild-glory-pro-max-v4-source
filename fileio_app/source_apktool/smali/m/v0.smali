.class public abstract Lm/v0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    sget-object v0, Lm/n0;->b:Ly/s;

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lr1/g;

    .line 10
    .line 11
    invoke-direct {v2, v0, v1}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lm/n0;->h:Ly/s;

    .line 15
    .line 16
    new-instance v3, Lr1/g;

    .line 17
    .line 18
    invoke-direct {v3, v0, v1}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lm/n0;->g:Ly/s;

    .line 22
    .line 23
    new-instance v4, Lr1/g;

    .line 24
    .line 25
    invoke-direct {v4, v0, v1}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Lm/n0;->a:Ly/s;

    .line 29
    .line 30
    const v1, 0x3c23d70a    # 0.01f

    .line 31
    .line 32
    .line 33
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v5, Lr1/g;

    .line 38
    .line 39
    invoke-direct {v5, v0, v1}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    sget-object v0, Lm/n0;->i:Ly/s;

    .line 43
    .line 44
    const/high16 v1, 0x3f000000    # 0.5f

    .line 45
    .line 46
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    new-instance v7, Lr1/g;

    .line 51
    .line 52
    invoke-direct {v7, v0, v6}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object v0, Lm/n0;->e:Ly/s;

    .line 56
    .line 57
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    new-instance v8, Lr1/g;

    .line 62
    .line 63
    invoke-direct {v8, v0, v6}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lm/n0;->f:Ly/s;

    .line 67
    .line 68
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    new-instance v9, Lr1/g;

    .line 73
    .line 74
    invoke-direct {v9, v0, v1}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    sget-object v0, Lm/n0;->c:Ly/s;

    .line 78
    .line 79
    const v1, 0x3dcccccd    # 0.1f

    .line 80
    .line 81
    .line 82
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    new-instance v10, Lr1/g;

    .line 87
    .line 88
    invoke-direct {v10, v0, v6}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    sget-object v0, Lm/n0;->d:Ly/s;

    .line 92
    .line 93
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    new-instance v11, Lr1/g;

    .line 98
    .line 99
    invoke-direct {v11, v0, v1}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    move-object v6, v7

    .line 103
    move-object v7, v8

    .line 104
    move-object v8, v9

    .line 105
    move-object v9, v10

    .line 106
    move-object v10, v11

    .line 107
    filled-new-array/range {v2 .. v10}, [Lr1/g;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 112
    .line 113
    const/16 v2, 0x9

    .line 114
    .line 115
    invoke-static {v2}, Ls1/w;->L(I)I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    invoke-direct {v1, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 120
    .line 121
    .line 122
    invoke-static {v1, v0}, Ls1/w;->M(Ljava/util/HashMap;[Lr1/g;)V

    .line 123
    .line 124
    .line 125
    sput-object v1, Lm/v0;->a:Ljava/lang/Object;

    .line 126
    .line 127
    return-void
.end method
