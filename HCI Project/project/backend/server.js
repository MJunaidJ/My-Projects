// server.js
import express from 'express';
import galleryRoutes from './routes/gallery.js';
import productsRoutes from './routes/products.js';
import cros from 'cors';


const app = express();
const PORT = process.env.PORT || 5000;

app.use(cros());
app.use(express.json());




// Use the gallery route
app.use('/api', galleryRoutes);

// Use the gallery route
app.use('/api', productsRoutes);

app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
});
