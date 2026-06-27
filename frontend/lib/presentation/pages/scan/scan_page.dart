import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';
import '../../../core/theme/app_theme.dart';

/// QR Code scanning page
/// Scans UPI QR codes, decodes merchant info, and proceeds to amount entry
class ScanPage extends ConsumerStatefulWidget {
  const ScanPage({super.key});

  @override
  ConsumerState<ScanPage> createState() => _ScanPageState();
}

class _ScanPageState extends ConsumerState<ScanPage> {
  bool _isScanning = true;
  String? _merchantName;
  String? _upiId;
  String? _merchantAddress;
  final TextEditingController _amountController = TextEditingController();
  String? _selectedCategory;

  @override
  void dispose() {
    _amountController.dispose();
    super.dispose();
  }

  void _onQRDetected(String rawValue) {
    // Parse UPI QR string: upi://pay?pa=merchant@upi&pn=MerchantName&am=100&cu=INR
    final uri = Uri.tryParse(rawValue);
    if (uri != null && uri.scheme == 'upi') {
      setState(() {
        _isScanning = false;
        _upiId = uri.queryParameters['pa'] ?? '';
        _merchantName = uri.queryParameters['pn'] ?? 'Unknown Merchant';
        _merchantAddress = uri.queryParameters['mc'] ?? '';
        final amount = uri.queryParameters['am'];
        if (amount != null && amount.isNotEmpty) {
          _amountController.text = amount;
        }
      });
    }
  }

  void _proceedToRecommendation() {
    if (_amountController.text.isEmpty) {
      ScaffoldMessenger.of(context).showSnackBar(
        const SnackBar(content: Text('Please enter an amount')),
      );
      return;
    }

    context.push('/recommendation', extra: {
      'merchantName': _merchantName,
      'upiId': _upiId,
      'amount': double.tryParse(_amountController.text) ?? 0,
      'category': _selectedCategory,
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Scan & Pay', style: TextStyle(color: Colors.white)),
        leading: IconButton(
          icon: const Icon(Icons.arrow_back, color: Colors.white),
          onPressed: () => context.pop(),
        ),
      ),
      body: _isScanning ? _buildScannerView() : _buildPaymentForm(),
    );
  }

  Widget _buildScannerView() {
    return Stack(
      children: [
        // Camera preview placeholder (mobile_scanner would go here)
        Container(
          color: Colors.black,
          child: Center(
            child: Column(
              mainAxisAlignment: MainAxisAlignment.center,
              children: [
                Container(
                  width: 250,
                  height: 250,
                  decoration: BoxDecoration(
                    border: Border.all(color: AppTheme.primaryColor, width: 2),
                    borderRadius: BorderRadius.circular(20),
                  ),
                  child: const Center(
                    child: Icon(
                      Icons.qr_code_scanner,
                      size: 80,
                      color: AppTheme.primaryColor,
                    ),
                  ),
                ),
                const SizedBox(height: 24),
                const Text(
                  'Point camera at a UPI QR code',
                  style: TextStyle(color: Colors.white70, fontSize: 16),
                ),
                const SizedBox(height: 32),
                // Demo button to simulate QR scan
                ElevatedButton.icon(
                  onPressed: () {
                    _onQRDetected(
                      'upi://pay?pa=merchant@upi&pn=Demo+Merchant&mc=5411&cu=INR',
                    );
                  },
                  icon: const Icon(Icons.qr_code),
                  label: const Text('Simulate QR Scan'),
                ),
              ],
            ),
          ),
        ),
      ],
    );
  }

  Widget _buildPaymentForm() {
    return SingleChildScrollView(
      padding: const EdgeInsets.all(20),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          // Merchant Info Card
          Container(
            width: double.infinity,
            padding: const EdgeInsets.all(20),
            decoration: BoxDecoration(
              color: AppTheme.darkCard,
              borderRadius: BorderRadius.circular(16),
              border: Border.all(color: AppTheme.darkBorder),
            ),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Row(
                  children: [
                    Container(
                      padding: const EdgeInsets.all(12),
                      decoration: BoxDecoration(
                        color: AppTheme.primaryColor.withOpacity(0.15),
                        borderRadius: BorderRadius.circular(12),
                      ),
                      child: const Icon(Icons.store, color: AppTheme.primaryColor),
                    ),
                    const SizedBox(width: 16),
                    Expanded(
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text(
                            _merchantName ?? 'Unknown',
                            style: const TextStyle(
                              color: Colors.white,
                              fontSize: 18,
                              fontWeight: FontWeight.w600,
                            ),
                          ),
                          const SizedBox(height: 4),
                          Text(
                            _upiId ?? '',
                            style: TextStyle(color: Colors.grey[400], fontSize: 13),
                          ),
                        ],
                      ),
                    ),
                    const Icon(Icons.verified, color: AppTheme.successColor, size: 20),
                  ],
                ),
              ],
            ),
          ),

          const SizedBox(height: 24),

          // Amount Input
          const Text(
            'Enter Amount',
            style: TextStyle(color: Colors.white, fontSize: 16, fontWeight: FontWeight.w500),
          ),
          const SizedBox(height: 12),
          TextField(
            controller: _amountController,
            keyboardType: TextInputType.number,
            style: const TextStyle(color: Colors.white, fontSize: 32, fontWeight: FontWeight.bold),
            decoration: InputDecoration(
              prefixText: '₹ ',
              prefixStyle: const TextStyle(color: Colors.white, fontSize: 32, fontWeight: FontWeight.bold),
              hintText: '0',
              hintStyle: TextStyle(color: Colors.grey[600], fontSize: 32),
              filled: true,
              fillColor: AppTheme.darkCard,
              border: OutlineInputBorder(
                borderRadius: BorderRadius.circular(16),
                borderSide: const BorderSide(color: AppTheme.darkBorder),
              ),
            ),
          ),

          const SizedBox(height: 24),

          // Category Selection
          const Text(
            'Category (Optional)',
            style: TextStyle(color: Colors.white, fontSize: 16, fontWeight: FontWeight.w500),
          ),
          const SizedBox(height: 12),
          Wrap(
            spacing: 8,
            runSpacing: 8,
            children: [
              'Food', 'Shopping', 'Recharge', 'Bills', 'Transport', 'Other'
            ].map((cat) {
              final isSelected = _selectedCategory == cat;
              return ChoiceChip(
                label: Text(cat),
                selected: isSelected,
                selectedColor: AppTheme.primaryColor,
                backgroundColor: AppTheme.darkCard,
                labelStyle: TextStyle(
                  color: isSelected ? Colors.white : Colors.grey[400],
                ),
                onSelected: (selected) {
                  setState(() => _selectedCategory = selected ? cat : null);
                },
              );
            }).toList(),
          ),

          const SizedBox(height: 40),

          // Continue Button
          SizedBox(
            width: double.infinity,
            height: 56,
            child: ElevatedButton(
              onPressed: _proceedToRecommendation,
              style: ElevatedButton.styleFrom(
                backgroundColor: AppTheme.primaryColor,
                shape: RoundedRectangleBorder(
                  borderRadius: BorderRadius.circular(16),
                ),
              ),
              child: const Text(
                'Get Recommendations',
                style: TextStyle(fontSize: 16, fontWeight: FontWeight.w600),
              ),
            ),
          ),
        ],
      ),
    );
  }
}
