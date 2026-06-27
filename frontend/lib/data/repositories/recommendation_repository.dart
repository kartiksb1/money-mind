import '../../core/constants/api_constants.dart';
import '../../core/network/api_client.dart';
import '../../domain/models/recommendation.dart';

class RecommendationRepository {
  final ApiClient _apiClient;

  RecommendationRepository(this._apiClient);

  Future<RecommendationResponse> getRecommendations({
    required double amount,
    String? merchantName,
    String? merchantUpiId,
    String? category,
  }) async {
    final response = await _apiClient.dio.post(
      ApiConstants.recommend,
      data: {
        'amount': amount,
        if (merchantName != null) 'merchantName': merchantName,
        if (merchantUpiId != null) 'merchantUpiId': merchantUpiId,
        if (category != null) 'category': category,
      },
    );

    return RecommendationResponse.fromJson(response.data);
  }
}
