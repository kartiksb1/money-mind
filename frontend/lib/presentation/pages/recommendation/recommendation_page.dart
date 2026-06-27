import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:go_router/go_router.dart';
import '../../../core/theme/app_theme.dart';

/// Recommendation screen showing ranked payment apps
class RecommendationPage extends ConsumerWidget {
  const RecommendationPage({super.key});

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    // Demo recommendations (would come from API in production)
    final recommendations = [
      _AppRec(
        rank: 1,
        name: 'super.money',
        score: 94,
        cashback: 25.0,
        confidence: 91,
        reasons: ['First Payment Bonus', 'Merchant Cashback', 'Best Historical Performance'],
        isRecommended: true,
      ),
      _AppRec(
        rank: 2,
        name: 'Google Pay',
        score: 72,
        cashback: 10.0,
        confidence: 85,
        reasons: ['High Success Rate', 'Category Match'],
        isRecommended: false,
      ),
      _AppRec(
        rank: 3,
        name: 'Paytm',
        score: 65,
        cashback: 8.0,
        confidence: 80,
        reasons: ['Category Bonus'],
        isRecommended: false,
      ),
      _AppRec(
        rank: 4,
        name: 'BHIM',
        score: 48,
        cashback: 5.0,
        confidence: 70,
        reasons: ['Reliable'],
        isRecommended: false,
      ),
      _AppRec(
        rank: 5,
        name: 'Slice',
        score: 42,
        cashback: 2.0,
        confidence: 65,
        reasons: ['Low Amount Bonus'],
        isRecommended: false,
      ),
    ];

    return Scaffold(
      appBar: AppBar(
        title: const Text('Recommendations', style: TextStyle(color: Colors.white)),
        leading: IconButton(
          icon: const Icon(Icons.arrow_back, color: Colors.white),
          onPressed: () => context.pop(),
        ),
      ),
      body: ListView.builder(
        padding: const EdgeInsets.all(20),
        itemCount: recommendations.length + 1,
        itemBuilder: (context, index) {
          if (index == 0) {
            return Padding(
              padding: const EdgeInsets.only(bottom: 20),
              child: Text(
                'Best payment app for this transaction:',
                style: TextStyle(color: Colors.grey[400], fontSize: 14),
              ),
            );
          }

          final rec = recommendations[index - 1];
          return _RecommendationCard(rec: rec);
        },
      ),
    );
  }
}

class _RecommendationCard extends StatelessWidget {
  final _AppRec rec;

  const _RecommendationCard({required this.rec});

  String get _rankEmoji {
    switch (rec.rank) {
      case 1: return '🥇';
      case 2: return '🥈';
      case 3: return '🥉';
      default: return '#${rec.rank}';
    }
  }

  @override
  Widget build(BuildContext context) {
    return Container(
      margin: const EdgeInsets.only(bottom: 12),
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: AppTheme.darkCard,
        borderRadius: BorderRadius.circular(16),
        border: Border.all(
          color: rec.isRecommended
              ? AppTheme.primaryColor.withOpacity(0.5)
              : AppTheme.darkBorder,
          width: rec.isRecommended ? 1.5 : 0.5,
        ),
        boxShadow: rec.isRecommended
            ? [
                BoxShadow(
                  color: AppTheme.primaryColor.withOpacity(0.1),
                  blurRadius: 12,
                  offset: const Offset(0, 4),
                ),
              ]
            : null,
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          // Header
          Row(
            children: [
              Text(_rankEmoji, style: const TextStyle(fontSize: 20)),
              const SizedBox(width: 12),
              if (rec.isRecommended)
                Container(
                  padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 4),
                  decoration: BoxDecoration(
                    color: AppTheme.primaryColor.withOpacity(0.2),
                    borderRadius: BorderRadius.circular(6),
                  ),
                  child: const Text(
                    'Recommended',
                    style: TextStyle(
                      color: AppTheme.primaryColor,
                      fontSize: 11,
                      fontWeight: FontWeight.w600,
                    ),
                  ),
                ),
              const Spacer(),
              // Score
              Container(
                padding: const EdgeInsets.symmetric(horizontal: 10, vertical: 4),
                decoration: BoxDecoration(
                  color: _getScoreColor(rec.score).withOpacity(0.15),
                  borderRadius: BorderRadius.circular(8),
                ),
                child: Text(
                  '${rec.score}',
                  style: TextStyle(
                    color: _getScoreColor(rec.score),
                    fontWeight: FontWeight.bold,
                    fontSize: 16,
                  ),
                ),
              ),
            ],
          ),
          const SizedBox(height: 12),

          // App Name
          Text(
            rec.name,
            style: const TextStyle(
              color: Colors.white,
              fontSize: 18,
              fontWeight: FontWeight.w600,
            ),
          ),
          const SizedBox(height: 12),

          // Stats Row
          Row(
            children: [
              _StatChip(
                icon: Icons.money,
                label: 'Cashback',
                value: '₹${rec.cashback.toStringAsFixed(0)}',
              ),
              const SizedBox(width: 16),
              _StatChip(
                icon: Icons.speed,
                label: 'Confidence',
                value: '${rec.confidence}%',
              ),
            ],
          ),
          const SizedBox(height: 12),

          // Reasons
          Wrap(
            spacing: 6,
            runSpacing: 6,
            children: rec.reasons.map((reason) {
              return Container(
                padding: const EdgeInsets.symmetric(horizontal: 8, vertical: 4),
                decoration: BoxDecoration(
                  color: AppTheme.darkSurface,
                  borderRadius: BorderRadius.circular(6),
                  border: Border.all(color: AppTheme.darkBorder),
                ),
                child: Text(
                  reason,
                  style: TextStyle(color: Colors.grey[400], fontSize: 11),
                ),
              );
            }).toList(),
          ),
          const SizedBox(height: 16),

          // Launch Button
          SizedBox(
            width: double.infinity,
            child: ElevatedButton(
              onPressed: () {
                // Launch payment app
                ScaffoldMessenger.of(context).showSnackBar(
                  SnackBar(content: Text('Launching ${rec.name}...')),
                );
              },
              style: ElevatedButton.styleFrom(
                backgroundColor: rec.isRecommended
                    ? AppTheme.primaryColor
                    : AppTheme.darkSurface,
                foregroundColor: Colors.white,
                shape: RoundedRectangleBorder(
                  borderRadius: BorderRadius.circular(12),
                ),
              ),
              child: Text('Pay with ${rec.name}'),
            ),
          ),
        ],
      ),
    );
  }

  Color _getScoreColor(int score) {
    if (score >= 80) return AppTheme.successColor;
    if (score >= 60) return AppTheme.primaryColor;
    if (score >= 40) return AppTheme.warningColor;
    return AppTheme.accentColor;
  }
}

class _StatChip extends StatelessWidget {
  final IconData icon;
  final String label;
  final String value;

  const _StatChip({
    required this.icon,
    required this.label,
    required this.value,
  });

  @override
  Widget build(BuildContext context) {
    return Row(
      mainAxisSize: MainAxisSize.min,
      children: [
        Icon(icon, size: 14, color: Colors.grey[500]),
        const SizedBox(width: 4),
        Text(label, style: TextStyle(color: Colors.grey[500], fontSize: 12)),
        const SizedBox(width: 4),
        Text(value, style: const TextStyle(color: Colors.white, fontSize: 12, fontWeight: FontWeight.w600)),
      ],
    );
  }
}

class _AppRec {
  final int rank;
  final String name;
  final int score;
  final double cashback;
  final int confidence;
  final List<String> reasons;
  final bool isRecommended;

  _AppRec({
    required this.rank,
    required this.name,
    required this.score,
    required this.cashback,
    required this.confidence,
    required this.reasons,
    required this.isRecommended,
  });
}
