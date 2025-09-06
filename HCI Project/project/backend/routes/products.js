import express from 'express';
import { connectToDatabase } from '../connection.js';

const router = express.Router();

router.get('/products', async (req, res) => {
    try {
        const db = await connectToDatabase();
        const collection = db.collection('products');

        const products = await collection.find().toArray();
        res.json(products); // Send data to the frontend
    } catch (error) {
        console.error("Error fetching products items:", error);
        res.status(500).json({ error: "Internal Server Error" });
    }
});

export default router;