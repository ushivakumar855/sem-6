const canvas = document.getElementById("board");
const ctx = canvas.getContext("2d");
const socket = io("http://localhost:5000");

canvas.width = 800;
canvas.height = 500;

let drawing = false;
let prevX = 0;
let prevY = 0;

canvas.addEventListener("mousedown", (e) => {
    drawing = true;
    prevX = e.offsetX;
    prevY = e.offsetY;
});

canvas.addEventListener("mouseup", () => {
    drawing = false;
});

canvas.addEventListener("mousemove", draw);

function draw(e){

    if(!drawing) return;

    const x = e.offsetX;
    const y = e.offsetY;

    drawLine(prevX, prevY, x, y);

    socket.emit("draw", {
        prevX: prevX,
        prevY: prevY,
        x: x,
        y: y
    });

    prevX = x;
    prevY = y;
}

function drawLine(x1,y1,x2,y2){

    ctx.beginPath();
    ctx.moveTo(x1,y1);
    ctx.lineTo(x2,y2);
    ctx.stroke();
}

socket.on("draw",(data)=>{
    drawLine(data.prevX,data.prevY,data.x,data.y);
});