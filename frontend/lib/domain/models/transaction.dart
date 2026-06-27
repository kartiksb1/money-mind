class Transaction {
  final int? id;
  final int? merchantId;
  final String? merchantName;
  final int? paymentAppId;
  final String? paymentAppName;
  final double amount;
  final String status;
  final double expectedCashback;
  final double actualCashback;
  final String? category;
  final String reason;
  final String? notes;
  final String? tags;
  final String? location;
  final String? screenshotUrl;
  final String? paymentReference;
  final String? upiId;
  final DateTime? createdAt;
  final DateTime? updatedAt;

  Transaction({
    this.id,
    this.merchantId,
    this.merchantName,
    this.paymentAppId,
    this.paymentAppName,
    required this.amount,
    this.status = 'COMPLETED',
    this.expectedCashback = 0,
    this.actualCashback = 0,
    this.category,
    this.reason = 'Pending',
    this.notes,
    this.tags,
    this.location,
    this.screenshotUrl,
    this.paymentReference,
    this.upiId,
    this.createdAt,
    this.updatedAt,
  });

  factory Transaction.fromJson(Map<String, dynamic> json) {
    return Transaction(
      id: json['id'],
      merchantId: json['merchantId'],
      merchantName: json['merchantName'],
      paymentAppId: json['paymentAppId'],
      paymentAppName: json['paymentAppName'],
      amount: (json['amount'] ?? 0).toDouble(),
      status: json['status'] ?? 'COMPLETED',
      expectedCashback: (json['expectedCashback'] ?? 0).toDouble(),
      actualCashback: (json['actualCashback'] ?? 0).toDouble(),
      category: json['category'],
      reason: json['reason'] ?? 'Pending',
      notes: json['notes'],
      tags: json['tags'],
      location: json['location'],
      screenshotUrl: json['screenshotUrl'],
      paymentReference: json['paymentReference'],
      upiId: json['upiId'],
      createdAt: json['createdAt'] != null ? DateTime.parse(json['createdAt']) : null,
      updatedAt: json['updatedAt'] != null ? DateTime.parse(json['updatedAt']) : null,
    );
  }

  Map<String, dynamic> toJson() {
    return {
      if (id != null) 'id': id,
      if (merchantId != null) 'merchantId': merchantId,
      if (paymentAppId != null) 'paymentAppId': paymentAppId,
      'amount': amount,
      'status': status,
      'expectedCashback': expectedCashback,
      'actualCashback': actualCashback,
      if (category != null) 'category': category,
      'reason': reason,
      if (notes != null) 'notes': notes,
      if (tags != null) 'tags': tags,
      if (location != null) 'location': location,
      if (upiId != null) 'upiId': upiId,
      if (paymentReference != null) 'paymentReference': paymentReference,
    };
  }
}
