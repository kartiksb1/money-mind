import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../core/network/api_client.dart';
import '../data/repositories/transaction_repository.dart';
import '../data/repositories/recommendation_repository.dart';
import '../data/repositories/dashboard_repository.dart';

// Core
final apiClientProvider = Provider<ApiClient>((ref) => ApiClient());

// Repositories
final transactionRepositoryProvider = Provider<TransactionRepository>((ref) {
  return TransactionRepository(ref.read(apiClientProvider));
});

final recommendationRepositoryProvider = Provider<RecommendationRepository>((ref) {
  return RecommendationRepository(ref.read(apiClientProvider));
});

final dashboardRepositoryProvider = Provider<DashboardRepository>((ref) {
  return DashboardRepository(ref.read(apiClientProvider));
});
