import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../../../core/theme/app_theme.dart';

class SettingsPage extends ConsumerWidget {
  const SettingsPage({super.key});

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    return SafeArea(
      child: SingleChildScrollView(
        padding: const EdgeInsets.all(20),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(
              'Settings',
              style: Theme.of(context).textTheme.headlineSmall?.copyWith(
                    fontWeight: FontWeight.bold,
                    color: Colors.white,
                  ),
            ),
            const SizedBox(height: 24),

            // Profile Section
            _SettingsSection(
              title: 'Profile',
              children: [
                _SettingsTile(
                  icon: Icons.person_outline,
                  title: 'Account',
                  subtitle: 'Manage your account',
                  onTap: () {},
                ),
                _SettingsTile(
                  icon: Icons.account_balance_wallet_outlined,
                  title: 'Monthly Budget',
                  subtitle: '₹30,000',
                  onTap: () {},
                ),
              ],
            ),

            const SizedBox(height: 20),

            // Payment Apps
            _SettingsSection(
              title: 'Payment Apps',
              children: [
                _SettingsTile(
                  icon: Icons.apps,
                  title: 'Manage Apps',
                  subtitle: '5 apps configured',
                  onTap: () {},
                ),
                _SettingsTile(
                  icon: Icons.sync,
                  title: 'Sync Installed Apps',
                  subtitle: 'Detect installed payment apps',
                  onTap: () {},
                ),
              ],
            ),

            const SizedBox(height: 20),

            // Intelligence
            _SettingsSection(
              title: 'Intelligence',
              children: [
                _SettingsTile(
                  icon: Icons.rule,
                  title: 'Rules Engine',
                  subtitle: '6 active rules',
                  onTap: () {},
                ),
                _SettingsTile(
                  icon: Icons.local_offer_outlined,
                  title: 'Offers Database',
                  subtitle: 'Manage offers',
                  onTap: () {},
                ),
                _SettingsTile(
                  icon: Icons.category_outlined,
                  title: 'Payment Strategies',
                  subtitle: 'Configure strategies',
                  onTap: () {},
                ),
              ],
            ),

            const SizedBox(height: 20),

            // Data & Reports
            _SettingsSection(
              title: 'Data & Reports',
              children: [
                _SettingsTile(
                  icon: Icons.download,
                  title: 'Export Data',
                  subtitle: 'CSV, Excel, PDF',
                  onTap: () {},
                ),
                _SettingsTile(
                  icon: Icons.backup_outlined,
                  title: 'Backup',
                  subtitle: 'Cloud sync',
                  onTap: () {},
                ),
              ],
            ),

            const SizedBox(height: 20),

            // Appearance
            _SettingsSection(
              title: 'Appearance',
              children: [
                _SettingsTile(
                  icon: Icons.dark_mode_outlined,
                  title: 'Theme',
                  subtitle: 'Dark',
                  onTap: () {},
                ),
                _SettingsTile(
                  icon: Icons.notifications_outlined,
                  title: 'Notifications',
                  subtitle: 'Pending reasons reminder',
                  onTap: () {},
                ),
              ],
            ),

            const SizedBox(height: 20),

            // About
            _SettingsSection(
              title: 'About',
              children: [
                _SettingsTile(
                  icon: Icons.info_outline,
                  title: 'Version',
                  subtitle: '1.0.0',
                  onTap: () {},
                ),
              ],
            ),

            const SizedBox(height: 80),
          ],
        ),
      ),
    );
  }
}

class _SettingsSection extends StatelessWidget {
  final String title;
  final List<Widget> children;

  const _SettingsSection({required this.title, required this.children});

  @override
  Widget build(BuildContext context) {
    return Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        Text(
          title,
          style: TextStyle(
            color: Colors.grey[500],
            fontSize: 13,
            fontWeight: FontWeight.w600,
            letterSpacing: 0.5,
          ),
        ),
        const SizedBox(height: 8),
        Container(
          decoration: BoxDecoration(
            color: AppTheme.darkCard,
            borderRadius: BorderRadius.circular(12),
            border: Border.all(color: AppTheme.darkBorder, width: 0.5),
          ),
          child: Column(children: children),
        ),
      ],
    );
  }
}

class _SettingsTile extends StatelessWidget {
  final IconData icon;
  final String title;
  final String subtitle;
  final VoidCallback onTap;

  const _SettingsTile({
    required this.icon,
    required this.title,
    required this.subtitle,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return ListTile(
      leading: Icon(icon, color: Colors.grey[400], size: 22),
      title: Text(title, style: const TextStyle(color: Colors.white, fontSize: 14)),
      subtitle: Text(subtitle, style: TextStyle(color: Colors.grey[600], fontSize: 12)),
      trailing: Icon(Icons.chevron_right, color: Colors.grey[700], size: 20),
      onTap: onTap,
    );
  }
}
