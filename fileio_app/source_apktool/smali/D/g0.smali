.class public final LD/g0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# static fields
.field public static final e:LD/g0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LD/g0;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, LD1/j;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LD/g0;->e:LD/g0;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lo0/G;

    .line 2
    .line 3
    check-cast p2, Lo0/D;

    .line 4
    .line 5
    check-cast p3, LL0/a;

    .line 6
    .line 7
    iget-wide v0, p3, LL0/a;->a:J

    .line 8
    .line 9
    sget p3, LD/i0;->a:F

    .line 10
    .line 11
    invoke-interface {p1, p3}, LL0/b;->k(F)I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    mul-int/lit8 v2, p3, 0x2

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-static {v3, v2, v0, v1}, LF1/a;->U(IIJ)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-interface {p2, v0, v1}, Lo0/D;->a(J)Lo0/M;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iget v0, p2, Lo0/M;->e:I

    .line 27
    .line 28
    sub-int/2addr v0, v2

    .line 29
    iget v1, p2, Lo0/M;->d:I

    .line 30
    .line 31
    new-instance v2, LD/f0;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    invoke-direct {v2, p3, v3, p2}, LD/f0;-><init>(IILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    sget-object p2, Ls1/u;->d:Ls1/u;

    .line 38
    .line 39
    invoke-interface {p1, v1, v0, p2, v2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method
