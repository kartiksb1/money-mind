import '../../core/constants/api_constants.dart';
import '../../core/network/api_client.dart';
import '../../domain/models/dashboard.dart';

class DashboardRepository {
  final ApiClient _apiClient;

  DashboardRepository(this._apiClient);

  Future<Dashboard> getDashboard() async {
    final response = await _apiClient.dio.get(ApiConstants.dashboard);
    return Dashboard.fromJson(response.data);
  }

  Future<List<Map<String, dynamic>>> getCategoryDistribution({
    String period = 'monthly',
  }) async {
    final response = await _apiClient.dio.get(
      ApiConstants.categories,
      queryParameters: {'period': period},
    );
    return List<Map<String, dynamic>>.from(response.data);
  }
}
