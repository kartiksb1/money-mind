# MoneyMind - User Manual

## Getting Started

### First Launch
1. Open MoneyMind on your Android device
2. Register with your email and password
3. The app will auto-detect installed payment apps
4. You're ready to scan your first QR code!

---

## Making a Payment

### Step 1: Scan QR Code
- Tap the **Scan** button (center of bottom bar)
- Point your camera at any UPI QR code
- The app automatically decodes:
  - Merchant Name
  - UPI ID
  - Merchant Category

### Step 2: Enter Amount
- Type the payment amount
- Optionally select a category (Food, Shopping, Recharge, etc.)

### Step 3: Get Recommendations
- Tap **Get Recommendations**
- MoneyMind ranks all your payment apps by expected benefit
- Each app shows:
  - 🏆 Recommendation Score
  - 💰 Expected Cashback
  - 📊 Confidence Level
  - 📝 Reasons for recommendation

### Step 4: Choose & Pay
- Tap any app to launch it
- The app opens with payment details pre-filled
- Complete your payment in the selected app

### Step 5: Record Payment
- When you return, MoneyMind records the transaction
- Add a reason/category later if you skip it

---

## Dashboard

The home screen shows:
- **Monthly Spending** - Total spent this month
- **Today's Spending** - Spent today
- **Cashback Earned** - Total cashback this month
- **Money Saved** - Savings from recommendations
- **Pending Reasons** - Transactions without reasons
- **Top App** - Best performing payment app
- **AI Insights** - Intelligent suggestions

---

## Managing Offers

### Add an Offer
1. Go to **Offers** (from Home quick actions)
2. Tap **+ Add Offer**
3. Fill in:
   - Offer name
   - Payment app
   - Merchant (optional)
   - Category
   - Min/Max amount
   - Cashback amount or percentage
   - Reward type
   - Expiry date
   - Conditions
4. Save

### Offer Types
- **Cashback** - Direct money back
- **Coupon** - Discount coupon
- **Scratch Card** - Gamified reward
- **Coins** - In-app currency

---

## Rules Engine

### Viewing Rules
Go to **Rules** to see all configured recommendation rules.

### Understanding Rules
Each rule has:
- **Condition** - When should this rule apply (e.g., Amount < ₹100)
- **Action** - What to do (e.g., Boost Slice by +20)
- **Active/Inactive** toggle

### Default Rules
- Small payments (< ₹100) → Prefer Slice
- Large payments (> ₹5000) → Prefer Google Pay
- Recharge → Prefer Paytm
- Movie Tickets → Prefer Paytm
- Flights → Prefer Paytm
- Food → Prefer super.money

### Custom Rules
Create rules for your specific patterns without any code!

---

## Transaction History

### Viewing History
- Access from the bottom navigation **History** tab
- Search by merchant, category, amount, or date
- Filter by category or payment app

### Pending Reasons
- Transactions without reasons show a "Pending" badge
- Evening reminders help you categorize them
- Tap to add a reason with one click

### Editing Transactions
- Tap any transaction to edit
- Update actual cashback when received
- Add notes, tags, or reasons

---

## Analytics

### Spending Analysis
- View spending by week, month, or year
- Category distribution pie chart
- Merchant spending breakdown

### Cashback Tracking
- Per-app cashback earned
- Expected vs actual cashback
- Missed cashback opportunities

### App Performance
- Which app gives the most cashback
- Success rates per app
- Historical trends

---

## Reports

### Generate Reports
- Go to Settings → Export Data
- Choose period (daily, weekly, monthly, yearly)
- Export as CSV, Excel, or PDF

---

## Tips for Better Recommendations

1. **Always use MoneyMind before paying** - More data = better recommendations
2. **Add active offers** - The engine uses offers for scoring
3. **Update actual cashback** - Helps improve confidence scores
4. **Add reasons** - Helps category-based rules work better
5. **Keep rules updated** - Add new rules when you discover patterns
6. **Check AI Insights** - They often reveal missed opportunities

---

## Troubleshooting

### Payment app won't launch
- Ensure the app is installed
- Go to Settings → Manage Apps → Sync Installed Apps

### Wrong recommendations
- Check if offers are up to date
- Verify rules are active and correct
- Add more transaction history for better learning

### Data not syncing
- Check internet connection
- Verify backend URL in settings
- Try manual sync from Settings
