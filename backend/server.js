// Node.js + Express backend implementation for Razorpay Standard Checkout
// Install: npm install express razorpay dotenv cors

const express = require('express');
const Razorpay = require('razorpay');
const crypto = require('crypto');
const cors = require('cors');
require('dotenv').config();

const app = express();
app.use(express.json());
app.use(cors());

const razorpay = new Razorpay({
  key_id: process.env.RAZORPAY_KEY_ID || 'rzp_test_TTzpm6WBqTC7Iv',
  key_secret: process.env.RAZORPAY_KEY_SECRET || 'kgzosuYE01laV726KNlzQJO3',
});

// Step 1: Create Order Endpoint
app.post('/api/create-order', async (req, res) => {
  try {
    const { amount, currency = 'INR', receipt } = req.body;

    if (!amount || amount < 100) {
      return res.status(400).json({ error: 'Minimum amount must be at least 100 paise (1 INR)' });
    }

    const options = {
      amount: parseInt(amount, 10), // in paise
      currency,
      receipt: receipt || `rcpt_${Date.now()}`,
    };

    const order = await razorpay.orders.create(options);
    return res.status(200).json({
      order_id: order.id,
      amount: order.amount,
      currency: order.currency,
    });
  } catch (error) {
    console.error('Error creating Razorpay order:', error);
    return res.status(500).json({ error: 'Failed to create Razorpay order', details: error.message });
  }
});

// Step 2 & 3: Verify Payment Signature Endpoint
app.post('/api/verify-payment', (req, res) => {
  try {
    const { razorpay_order_id, razorpay_payment_id, razorpay_signature } = req.body;

    if (!razorpay_order_id || !razorpay_payment_id || !razorpay_signature) {
      return res.status(400).json({
        success: false,
        message: 'Missing required parameters (order_id, payment_id, or signature).',
      });
    }

    const keySecret = process.env.RAZORPAY_KEY_SECRET || 'kgzosuYE01laV726KNlzQJO3';

    // HMAC SHA256 Signature generation: HMAC-SHA256(order_id + "|" + payment_id, KEY_SECRET)
    const expectedSignature = crypto
      .createHmac('sha256', keySecret)
      .update(`${razorpay_order_id}|${razorpay_payment_id}`)
      .digest('hex');

    if (expectedSignature === razorpay_signature) {
      // Payment is authentic & verified! Mark transaction as paid in your database.
      return res.status(200).json({
        success: true,
        message: 'Payment verified successfully with Razorpay!',
      });
    } else {
      return res.status(400).json({
        success: false,
        message: 'Invalid signature. Payment verification failed.',
      });
    }
  } catch (error) {
    console.error('Error verifying payment:', error);
    return res.status(500).json({ success: false, message: 'Server error during verification.' });
  }
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
  console.log(`Razorpay payment backend server running on http://localhost:${PORT}`);
});
