import 'package:flutter/material.dart';
import '../../../core/theme/app_theme.dart';

class InsightCard extends StatelessWidget {
  final String icon;
  final String message;
  final String type;

  const InsightCard({
    super.key,
    required this.icon,
    required this.message,
    required this.type,
  });

  Color get _bgColor {
    switch (type) {
      case 'WARNING':
        return AppTheme.warningColor.withOpacity(0.1);
      case 'ACHIEVEMENT':
        return AppTheme.successColor.withOpacity(0.1);
      case 'SUGGESTION':
        return AppTheme.secondaryColor.withOpacity(0.1);
      default:
        return AppTheme.primaryColor.withOpacity(0.1);
    }
  }

  Color get _borderColor {
    switch (type) {
      case 'WARNING':
        return AppTheme.warningColor.withOpacity(0.3);
      case 'ACHIEVEMENT':
        return AppTheme.successColor.withOpacity(0.3);
      case 'SUGGESTION':
        return AppTheme.secondaryColor.withOpacity(0.3);
      default:
        return AppTheme.primaryColor.withOpacity(0.3);
    }
  }

  @override
  Widget build(BuildContext context) {
    return Container(
      width: double.infinity,
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: _bgColor,
        borderRadius: BorderRadius.circular(12),
        border: Border.all(color: _borderColor),
      ),
      child: Row(
        children: [
          Text(icon, style: const TextStyle(fontSize: 24)),
          const SizedBox(width: 12),
          Expanded(
            child: Text(
              message,
              style: const TextStyle(color: Colors.white, fontSize: 13),
            ),
          ),
        ],
      ),
    );
  }
}
