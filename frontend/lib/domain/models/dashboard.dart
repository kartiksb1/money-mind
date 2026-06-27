import 'transaction.dart';

class Dashboard {
  final double currentMonthSpending;
  final double todaySpending;
  final double cashbackEarned;
  final double moneySaved;
  final int pendingReasons;
  final int totalTransactions;
  final String topRecommendedApp;
  final double monthlyBudget;
  final double budgetUtilization;
  final List<Transaction> recentTransactions;
  final List<AiInsight> aiInsights;

  Dashboard({
    required this.currentMonthSpending,
    required this.todaySpending,
    required this.cashbackEarned,
    required this.moneySaved,
    required this.pendingReasons,
    required this.totalTransactions,
    required this.topRecommendedApp,
    required this.monthlyBudget,
    required this.budgetUtilization,
    required this.recentTransactions,
    required this.aiInsights,
  });

  factory Dashboard.fromJson(Map<String, dynamic> json) {
    return Dashboard(
      currentMonthSpending: (json['currentMonthSpending'] ?? 0).toDouble(),
      todaySpending: (json['todaySpending'] ?? 0).toDouble(),
      cashbackEarned: (json['cashbackEarned'] ?? 0).toDouble(),
      moneySaved: (json['moneySaved'] ?? 0).toDouble(),
      pendingReasons: json['pendingReasons'] ?? 0,
      totalTransactions: json['totalTransactions'] ?? 0,
      topRecommendedApp: json['topRecommendedApp'] ?? 'None',
      monthlyBudget: (json['monthlyBudget'] ?? 0).toDouble(),
      budgetUtilization: (json['budgetUtilization'] ?? 0).toDouble(),
      recentTransactions: (json['recentTransactions'] as List?)
              ?.map((e) => Transaction.fromJson(e))
              .toList() ??
          [],
      aiInsights: (json['aiInsights'] as List?)
              ?.map((e) => AiInsight.fromJson(e))
              .toList() ??
          [],
    );
  }
}

class AiInsight {
  final String message;
  final String type;
  final String icon;

  AiInsight({
    required this.message,
    required this.type,
    required this.icon,
  });

  factory AiInsight.fromJson(Map<String, dynamic> json) {
    return AiInsight(
      message: json['message'] ?? '',
      type: json['type'] ?? 'TIP',
      icon: json['icon'] ?? '💡',
    );
  }
}
