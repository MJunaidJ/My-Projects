import express from 'express';
import { connectToDatabase } from '../connection.js';

const router = express.Router();

router.get('/gallery', async (req, res) => {
    try {
        const db = await connectToDatabase();
        const collection = db.collection('gallery');

        const galleryItems = await collection.find().toArray();
        res.json(galleryItems); // Send data to the frontend
    } catch (error) {
        console.error("Error fetching gallery items:", error);
        res.status(500).json({ error: "Internal Server Error" });
    }
});

export default router;