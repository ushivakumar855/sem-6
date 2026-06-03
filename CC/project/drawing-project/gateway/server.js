const express = require("express");
const http = require("http");
const { Server } = require("socket.io");

const app = express();
const server = http.createServer(app);
const io = new Server(server);

const PORT = 5000;

io.on("connection", (socket) => {

    console.log("User connected");

    socket.on("draw", (data) => {

        socket.broadcast.emit("draw", data);

    });

    socket.on("disconnect", () => {

        console.log("User disconnected");

    });

});

server.listen(PORT, () => {

    console.log("Server running on port 5000");

});