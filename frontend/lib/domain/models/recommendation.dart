class RecommendationResponse {
  final List<AppRecommendation> recommendations;
  final RecommendationContext context;

  RecommendationResponse({
    required this.recommendations,
    required this.context,
  });

  factory RecommendationResponse.fromJson(Map<String, dynamic> json) {
    return RecommendationResponse(
      recommendations: (json['recommendations'] as List)
          .map((e) => AppRecommendation.fromJson(e))
          .toList(),
      context: RecommendationContext.fromJson(json['context']),
    );
  }
}

class AppRecommendation {
  final int rank;
  final int appId;
  final String appName;
  final String packageName;
  final int score;
  final double expectedCashback;
  final int confidence;
  final List<String> reasons;
  final bool isRecommended;

  AppRecommendation({
    required this.rank,
    required this.appId,
    required this.appName,
    required this.packageName,
    required this.score,
    required this.expectedCashback,
    required this.confidence,
    required this.reasons,
    required this.isRecommended,
  });

  factory AppRecommendation.fromJson(Map<String, dynamic> json) {
    return AppRecommendation(
      rank: json['rank'] ?? 0,
      appId: json['appId'] ?? 0,
      appName: json['appName'] ?? '',
      packageName: json['packageName'] ?? '',
      score: json['score'] ?? 0,
      expectedCashback: (json['expectedCashback'] ?? 0).toDouble(),
      confidence: json['confidence'] ?? 0,
      reasons: List<String>.from(json['reasons'] ?? []),
      isRecommended: json['isRecommended'] ?? false,
    );
  }
}

class RecommendationContext {
  final String? merchant;
  final double amount;
  final String? category;
  final int rulesApplied;
  final int offersFound;

  RecommendationContext({
    this.merchant,
    required this.amount,
    this.category,
    required this.rulesApplied,
    required this.offersFound,
  });

  factory RecommendationContext.fromJson(Map<String, dynamic> json) {
    return RecommendationContext(
      merchant: json['merchant'],
      amount: (json['amount'] ?? 0).toDouble(),
      category: json['category'],
      rulesApplied: json['rulesApplied'] ?? 0,
      offersFound: json['offersFound'] ?? 0,
    );
  }
}
