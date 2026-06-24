$(document).ready(function () {

	let currentCallId = null;
	let recorder = null;
	
	// Upload to Spring Boot
	async function uploadAudioChunk(blob) {

	    const formData =
	        new FormData();

	    formData.append(
	        "audio",
	        blob,
	        "chunk.webm");

	    await fetch(
	        "/api/calls/" + currentCallId + "/transcribe",
	        {
	            method: "POST",
	            headers: {
	                "Authorization":
	                    "Bearer " +
	                    localStorage.getItem("token")
	            },
	            body: formData
	        });
	}
	
	$("#dialBtn").click(async () => {
		
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });
	
	    const call = await response.json();
	
	    currentCallId = call.id;
	
	    $("#callStatus").text(call.status);
		
		connectWebSocket(currentCallId);
		
		console.log("Call created, waiting for answer...");
	});
	
	$("#answerBtn").click(async () => {
	
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls/" +
	            currentCallId +
	            "/answer",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });
	
	    const call = await response.json();
	
	    $("#callStatus").text(call.status);
		
		// Capture Audio
		 const stream = await navigator.mediaDevices.getUserMedia({
		     audio: true
		 });

		 // Store it in stream
		 window.callStream = stream;

		 // Record Audio Chunks
		 recorder = new MediaRecorder(stream, {
		     mimeType: "audio/webm"
		 });

		 recorder.ondataavailable = async function (event) {
		     await uploadAudioChunk(event.data);
		 };

		 recorder.start(10000);

		 console.log("Mic ON, recording started");
	});
	
	$("#hangupBtn").click(async () => {
	
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls/" +
	            currentCallId +
	            "/hangup",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });
	
	    const call = await response.json();
	
	    $("#callStatus").text(call.status);
		
		// Stop recorder
		if (recorder) {
		    recorder.stop();
		}

		// Stop mic
		if (window.callStream) {
		    window.callStream.getTracks()
		        .forEach(t => t.stop());
		}

		console.log("Call ended, mic off");
	});
});