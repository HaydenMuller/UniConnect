/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/ClientSide/javascript.js to edit this template
 */

let socket = new WebSocket("ws://localhost:8080/UniConnect/chat");

socket.onmessage = function(event) {
    let chatWindow = document.getElementById("chatWindow");
    let message = document.createElement("div");
    
    message.textContent = event.data;
    chatWindow.appendChild(message);
    
    chatWindow.scrollTop = chatWindow.scrollHeight;
};

function sendMessage() {
    let messageInput = document.getElementById("messageIn");
    let username = document.getElementById("username");
    let message = messageInput.value;
    
    if (message.trim() !== "") {
        socket.send(username.value + message);
    }
    messageInput.value = "";
}