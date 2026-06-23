let stompClient = null;

function connectWebSocket(callId) {

    const socket = new SockJS("/ws");
    stompClient = Stomp.over(socket);

    stompClient.connect({}, function () {

        console.log("WebSocket connected");

        stompClient.subscribe(
            "/topic/calls/" + callId,
            function (message) {

                const event = JSON.parse(message.body);

                console.log("WS Event:", event);

                $("#callStatus").text(event.status);
            }
        );
    });
}