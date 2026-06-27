import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';
import '../../../core/theme/app_theme.dart';

class RulesPage extends ConsumerWidget {
  const RulesPage({super.key});

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    // Demo rules
    final rules = [
      _RuleItem(name: 'Small Payments Prefer Slice', condition: 'Amount < ₹100', action: 'Slice +20', isActive: true),
      _RuleItem(name: 'Large Payments Prefer GPay', condition: 'Amount > ₹5000', action: 'Google Pay +15', isActive: true),
      _RuleItem(name: 'Recharge Prefer Paytm', condition: 'Category = Recharge', action: 'Paytm +15', isActive: true),
      _RuleItem(name: 'Movie Tickets', condition: 'Category = Movies', action: 'Paytm +20', isActive: true),
      _RuleItem(name: 'Flights Prefer Paytm', condition: 'Category = Flights', action: 'Paytm +15', isActive: false),
      _RuleItem(name: 'Food - super.money', condition: 'Category = Food', action: 'super.money +12', isActive: true),
    ];

    return Scaffold(
      appBar: AppBar(
        title: const Text('Rules Engine', style: TextStyle(color: Colors.white)),
        leading: IconButton(
          icon: const Icon(Icons.arrow_back, color: Colors.white),
          onPressed: () => context.pop(),
        ),
        actions: [
          IconButton(
            onPressed: () {},
            icon: const Icon(Icons.add, color: Colors.white),
          ),
        ],
      ),
      body: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Padding(
            padding: const EdgeInsets.all(20),
            child: Text(
              'Configure recommendation rules without code.\nRules are evaluated for every payment.',
              style: TextStyle(color: Colors.grey[400], fontSize: 13),
            ),
          ),
          Expanded(
            child: ListView.builder(
              padding: const EdgeInsets.symmetric(horizontal: 20),
              itemCount: rules.length,
              itemBuilder: (context, index) {
                final rule = rules[index];
                return Container(
                  margin: const EdgeInsets.only(bottom: 12),
                  padding: const EdgeInsets.all(16),
                  decoration: BoxDecoration(
                    color: AppTheme.darkCard,
                    borderRadius: BorderRadius.circular(12),
                    border: Border.all(color: AppTheme.darkBorder),
                  ),
                  child: Row(
                    children: [
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(
                              rule.name,
                              style: const TextStyle(
                                color: Colors.white,
                                fontWeight: FontWeight.w500,
                              ),
                            ),
                            const SizedBox(height: 6),
                            Row(
                              children: [
                                Container(
                                  padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 2),
                                  decoration: BoxDecoration(
                                    color: AppTheme.secondaryColor.withOpacity(0.1),
                                    borderRadius: BorderRadius.circular(4),
                                  ),
                                  child: Text(
                                    'IF ${rule.condition}',
                                    style: const TextStyle(
                                      color: AppTheme.secondaryColor,
                                      fontSize: 11,
                                    ),
                                  ),
                                ),
                                const SizedBox(width: 8),
                                Container(
                                  padding: const EdgeInsets.symmetric(horizontal: 6, vertical: 2),
                                  decoration: BoxDecoration(
                                    color: AppTheme.successColor.withOpacity(0.1),
                                    borderRadius: BorderRadius.circular(4),
                                  ),
                                  child: Text(
                                    '→ ${rule.action}',
                                    style: const TextStyle(
                                      color: AppTheme.successColor,
                                      fontSize: 11,
                                    ),
                                  ),
                                ),
                              ],
                            ),
                          ],
                        ),
                      ),
                      Switch(
                        value: rule.isActive,
                        onChanged: (value) {},
                        activeColor: AppTheme.primaryColor,
                      ),
                    ],
                  ),
                );
              },
            ),
          ),
        ],
      ),
    );
  }
}

class _RuleItem {
  final String name;
  final String condition;
  final String action;
  final bool isActive;

  _RuleItem({
    required this.name,
    required this.condition,
    required this.action,
    required this.isActive,
  });
}
