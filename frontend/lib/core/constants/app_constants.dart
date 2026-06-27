class AppConstants {
  static const String appName = 'MoneyMind';
  static const String appVersion = '1.0.0';

  // Payment App Package Names
  static const Map<String, String> paymentApps = {
    'super.money': 'com.super.money',
    'Slice': 'com.slice',
    'Google Pay': 'com.google.android.apps.nbu.paisa.user',
    'Paytm': 'net.one97.paytm',
    'BHIM': 'in.org.npci.upiapp',
  };

  // Payment Categories
  static const List<String> categories = [
    'Food',
    'Shopping',
    'Recharge',
    'Electricity',
    'Movie Tickets',
    'Flights',
    'Fuel',
    'Hospital',
    'Subscriptions',
    'Grocery',
    'Transport',
    'Education',
    'Entertainment',
    'Transfer',
    'Other',
  ];

  // Reward Types
  static const List<String> rewardTypes = [
    'CASHBACK',
    'COUPON',
    'SCRATCH_CARD',
    'COINS',
  ];
}
