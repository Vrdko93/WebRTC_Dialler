let stompClient = null;

function connectWebSocket(callId) {

    const socket = new SockJS("/ws");
    stompClient = Stomp.over(socket);

    stompClient.connect({}, function () {

        console.log("WebSocket connected");

		// Call status updates
        stompClient.subscribe(
            "/topic/calls/" + callId,
            function (message) {

                const event = JSON.parse(message.body);

                console.log("WS Event:", event);

                $("#callStatus").text(event.status);
            }
        );
		
		// Transcript updates
		stompClient.subscribe(
		    "/topic/transcripts/" + callId,
		    function (message) {

		        const transcript =
		            JSON.parse(message.body);

		        $("#transcriptBox").append(
		            "<div><b>" +
		            transcript.speaker +
		            ":</b> " +
		            transcript.text +
		            "</div>");
		    }
		);
    });
}