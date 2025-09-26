const express = require("express");
const fs = require("fs");
const path = require("path");

const app = express();
const PORT = 3000;
const storageDir = path.join(__dirname, "data");

// Middleware to parse JSON
app.use(express.json());

// Ensure the storage directory exists
if (!fs.existsSync(storageDir)) {
    fs.mkdirSync(storageDir, { recursive: true });
}

// Upload a file
app.post("/upload", (req, res) => {
    const { fileName, content } = req.body;
    if (!fileName || !content) {
        return res.status(400).send("File name and content are required.");
    }
    const filePath = path.join(storageDir, fileName);
    fs.writeFileSync(filePath, content);
    res.send("File uploaded successfully.");
});

// Download a file
app.get("/download/:fileName", (req, res) => {
    const fileName = req.params.fileName;
    const filePath = path.join(storageDir, fileName);
    if (!fs.existsSync(filePath)) {
        return res.status(404).send("File not found.");
    }
    res.sendFile(filePath);
});

// Delete a file
app.delete("/delete/:fileName", (req, res) => {
    const fileName = req.params.fileName;
    const filePath = path.join(storageDir, fileName);
    if (!fs.existsSync(filePath)) {
        return res.status(404).send("File not found.");
    }
    fs.unlinkSync(filePath);
    res.send("File deleted successfully.");
});

// Start the server
app.listen(PORT, () => {
    console.log(`File server running at http://localhost:${PORT}`);
});
