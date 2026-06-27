class ApiConstants {
  // For Android Emulator (localhost maps to 10.0.2.2)
  static const String baseUrl = 'http://10.0.2.2:8080/api/v1';

  // For Physical Device - replace with your PC's local IP
  // static const String baseUrl = 'http://192.168.1.X:8080/api/v1';

  // Auth
  static const String login = '/auth/login';
  static const String register = '/auth/register';
  static const String refresh = '/auth/refresh';

  // Transactions
  static const String transactions = '/transactions';
  static const String pendingReasons = '/transactions/pending-reasons';

  // Recommendations
  static const String recommend = '/recommendations/calculate';

  // Payment Apps
  static const String paymentApps = '/payment-apps';

  // Offers
  static const String offers = '/offers';
  static const String activeOffers = '/offers/active';

  // Rules
  static const String rules = '/rules';

  // Analytics
  static const String dashboard = '/analytics/dashboard';
  static const String categories = '/analytics/categories';

  // Search
  static const String search = '/search';
}
