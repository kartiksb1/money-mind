import 'package:url_launcher/url_launcher.dart';
import '../constants/app_constants.dart';

/// Service to launch UPI payment apps with prefilled details.
/// 
/// Constructs a UPI intent URL and launches the selected app.
/// Supports all configured payment apps.
class PaymentLauncher {
  /// Launch a payment app with UPI details prefilled
  /// 
  /// [appName] - Name of the payment app (must be in AppConstants.paymentApps)
  /// [upiId] - Merchant's UPI ID (pa parameter)
  /// [amount] - Payment amount
  /// [merchantName] - Display name for merchant (pn parameter)
  /// [transactionNote] - Optional note for the transaction
  static Future<bool> launch({
    required String appName,
    required String upiId,
    required double amount,
    String? merchantName,
    String? transactionNote,
  }) async {
    final packageName = AppConstants.paymentApps[appName];
    if (packageName == null) {
      throw Exception('Unknown payment app: $appName');
    }

    // Build UPI URL
    final params = <String, String>{
      'pa': upiId,
      'am': amount.toStringAsFixed(2),
      'cu': 'INR',
    };
    if (merchantName != null) params['pn'] = merchantName;
    if (transactionNote != null) params['tn'] = transactionNote;

    final upiUrl = Uri(
      scheme: 'upi',
      host: 'pay',
      queryParameters: params,
    );

    // Try to launch with the specific package
    try {
      final launched = await launchUrl(
        upiUrl,
        mode: LaunchMode.externalApplication,
      );
      return launched;
    } catch (e) {
      // Fallback: try generic UPI intent
      return await launchUrl(upiUrl);
    }
  }

  /// Check if a payment app is installed
  static Future<bool> isAppInstalled(String appName) async {
    final packageName = AppConstants.paymentApps[appName];
    if (packageName == null) return false;

    try {
      final uri = Uri.parse('package:$packageName');
      return await canLaunchUrl(uri);
    } catch (_) {
      return false;
    }
  }

  /// Get list of installed payment apps
  static Future<List<String>> getInstalledApps() async {
    final installed = <String>[];
    for (final appName in AppConstants.paymentApps.keys) {
      if (await isAppInstalled(appName)) {
        installed.add(appName);
      }
    }
    return installed;
  }
}
