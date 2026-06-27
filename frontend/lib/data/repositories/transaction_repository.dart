import 'package:dio/dio.dart';
import '../../core/constants/api_constants.dart';
import '../../core/network/api_client.dart';
import '../../domain/models/transaction.dart';

class TransactionRepository {
  final ApiClient _apiClient;

  TransactionRepository(this._apiClient);

  Future<List<Transaction>> getTransactions({
    int page = 0,
    int size = 20,
    String? category,
  }) async {
    final queryParams = <String, dynamic>{
      'page': page,
      'size': size,
    };
    if (category != null) queryParams['category'] = category;

    final response = await _apiClient.dio.get(
      ApiConstants.transactions,
      queryParameters: queryParams,
    );

    final content = response.data['content'] as List;
    return content.map((e) => Transaction.fromJson(e)).toList();
  }

  Future<Transaction> createTransaction(Transaction transaction) async {
    final response = await _apiClient.dio.post(
      ApiConstants.transactions,
      data: transaction.toJson(),
    );
    return Transaction.fromJson(response.data);
  }

  Future<Transaction> updateTransaction(int id, Map<String, dynamic> updates) async {
    final response = await _apiClient.dio.put(
      '${ApiConstants.transactions}/$id',
      data: updates,
    );
    return Transaction.fromJson(response.data);
  }

  Future<void> deleteTransaction(int id) async {
    await _apiClient.dio.delete('${ApiConstants.transactions}/$id');
  }

  Future<List<Transaction>> getPendingReasons() async {
    final response = await _apiClient.dio.get(ApiConstants.pendingReasons);
    final list = response.data as List;
    return list.map((e) => Transaction.fromJson(e)).toList();
  }

  Future<Transaction> updateReason(int id, String reason) async {
    final response = await _apiClient.dio.patch(
      '${ApiConstants.transactions}/$id/reason',
      data: {'reason': reason},
    );
    return Transaction.fromJson(response.data);
  }

  Future<List<Transaction>> search(String query, {int page = 0}) async {
    final response = await _apiClient.dio.get(
      '${ApiConstants.transactions}/search',
      queryParameters: {'q': query, 'page': page},
    );
    final content = response.data['content'] as List;
    return content.map((e) => Transaction.fromJson(e)).toList();
  }
}
