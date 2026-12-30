.class public final Ll/g;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:[Lo0/M;

.field public final synthetic f:Ll/h;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public constructor <init>([Lo0/M;Ll/h;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll/g;->e:[Lo0/M;

    .line 2
    .line 3
    iput-object p2, p0, Ll/g;->f:Ll/h;

    .line 4
    .line 5
    iput p3, p0, Ll/g;->g:I

    .line 6
    .line 7
    iput p4, p0, Ll/g;->h:I

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lo0/L;

    .line 2
    .line 3
    iget-object v0, p0, Ll/g;->e:[Lo0/M;

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    iget-object v4, p0, Ll/g;->f:Ll/h;

    .line 14
    .line 15
    iget-object v4, v4, Ll/h;->a:Ll/m;

    .line 16
    .line 17
    iget-object v5, v4, Ll/m;->b:LS/d;

    .line 18
    .line 19
    iget v4, v3, Lo0/M;->d:I

    .line 20
    .line 21
    iget v6, v3, Lo0/M;->e:I

    .line 22
    .line 23
    invoke-static {v4, v6}, Li0/c;->c(II)J

    .line 24
    .line 25
    .line 26
    move-result-wide v6

    .line 27
    iget v4, p0, Ll/g;->g:I

    .line 28
    .line 29
    iget v8, p0, Ll/g;->h:I

    .line 30
    .line 31
    invoke-static {v4, v8}, Li0/c;->c(II)J

    .line 32
    .line 33
    .line 34
    move-result-wide v8

    .line 35
    sget-object v10, LL0/k;->d:LL0/k;

    .line 36
    .line 37
    invoke-interface/range {v5 .. v10}, LS/d;->a(JJLL0/k;)J

    .line 38
    .line 39
    .line 40
    move-result-wide v4

    .line 41
    const/16 v6, 0x20

    .line 42
    .line 43
    shr-long v6, v4, v6

    .line 44
    .line 45
    long-to-int v6, v6

    .line 46
    const-wide v7, 0xffffffffL

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    and-long/2addr v4, v7

    .line 52
    long-to-int v4, v4

    .line 53
    invoke-static {p1, v3, v6, v4}, Lo0/L;->d(Lo0/L;Lo0/M;II)V

    .line 54
    .line 55
    .line 56
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 60
    .line 61
    return-object p1
.end method
