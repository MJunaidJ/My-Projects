import { MongoClient } from 'mongodb';

const uri = 'mongodb://localhost:27017'; // Update to your MongoDB URI
const dbName = 'database';

let db;

// Function to connect to MongoDB
export const connectToDatabase = async () => {
    if (db) return db; // Return existing connection if available
    try {
        const client = new MongoClient(uri);
        await client.connect();
        console.log('Connected to MongoDB');
        
        db = client.db(dbName); // Assign the database instance
        return db;
    } catch (error) {
        console.error('Error connecting to MongoDB:', error);
        throw error;
    }
};
