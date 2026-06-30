$(document).ready(function () {

	let currentCallId = null;
	let recognizer = null;
	let fullTranscript = "";
	let currentSpeaker = "Customer";
	
	let timerInterval = null;
	let elapsedSeconds = 0;
	
	const callRingingSound = new Audio("../sounds/call_ringing_sound.wav");
	callRingingSound.loop = true;
	
	const hangupSound = new Audio("../sounds/hangup_sound.wav");
	
	function updateTimer() {

	    const minutes =
	        Math.floor(elapsedSeconds / 60);

	    const seconds =
	        elapsedSeconds % 60;

	    $("#callTimer").text(
	        String(minutes).padStart(2, "0") +
	        ":" +
	        String(seconds).padStart(2, "0")
	    );
	}
	
	function startTimer() {

	    if (timerInterval) {
	        return;
	    }

	    timerInterval = setInterval(() => {

	        elapsedSeconds++;

	        updateTimer();

	    }, 1000);
	}
	
	function stopTimer() {

	    clearInterval(timerInterval);

	    timerInterval = null;
	}
	
	function resetTimer() {

	    stopTimer();

	    elapsedSeconds = 0;

	    updateTimer();
	}
	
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
	
	$("#speakerToggleBtn").click(function () {

	    if (currentSpeaker === "Customer") {

	        currentSpeaker = "Agent";

	        $(this)
	            .text("👨‍💼 Agent")
	            .removeClass("customer-speaker")
	            .addClass("agent-speaker");

	    } else {

	        currentSpeaker = "Customer";

	        $(this)
	            .text("👤 Customer")
	            .removeClass("agent-speaker")
	            .addClass("customer-speaker");
	    }
	});
	
	$("#dialBtn").click(async () => {
		
		hangupSound.play();
		callRingingSound.currentTime = 0;
		callRingingSound.play();
		
		currentSpeaker = "Customer";
		$("#speakerToggleBtn")
		    .addClass("customer-speaker")
		    .text("👤 Customer");
		$("#transcriptBox").text("");
		fullTranscript = "";
		$("#greetingBadge").text("");

		$("#intentBadge").text("");
			
		$("#confidenceBadge").text("");
		
		$("#summaryText").text("");
		
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });
	
	    const call = await response.json();
	
	    currentCallId = call.id;
	
	    $("#callStatus").text(call.status + " ☎️").addClass("ringing");
		
		connectWebSocket(currentCallId);
		
		console.log("Call created, waiting for answer...");
		resetTimer();
	});
	
	$("#answerBtn").click(async () => {
	
		callRingingSound.pause();
		callRingingSound.currentTime = 0;
		hangupSound.play();
		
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
	
	    $("#callStatus").text(call.status + " ☎️").removeClass("ringing").addClass("answerCall");
		//$("#callStatus").addClass("answerCall");
		$("#wave").removeClass("hidden");
		
		// Capture Audio
		 //const stream = await navigator.mediaDevices.getUserMedia({
		   //  audio: true
		 //});

		 // Store it in stream
		 //window.callStream = stream;

		 const SpeechRecognition =
		     window.SpeechRecognition ||
		     window.webkitSpeechRecognition;

		 if (!SpeechRecognition) {
		     alert("Speech Recognition not supported");
		     return;
		 }

		 recognizer = new SpeechRecognition();

		 recognizer.continuous = true;
		 recognizer.interimResults = true;
		 recognizer.lang = "en-US";

		 recognizer.onresult = function(event) {

		     let interimTranscript = "";

		     for (
		         let i = event.resultIndex;
		         i < event.results.length;
		         i++
		     ) {

		         const transcript =
		             event.results[i][0]
		                 .transcript
		                 .trim();

				const speaker = currentSpeaker;

		         if (event.results[i].isFinal) {

					//fullTranscript +=
					if (speaker === "Agent")
						fullTranscript +=
					    `<b>${speaker}:</b> <span style=color:red;>${transcript}</span><br><br>`;
					else 
						fullTranscript += `<b>${speaker}:</b> ${transcript}<br><br>`;
		         } 
				 else {

					if (speaker === "Agent")
						interimTranscript =
					    `<b>${speaker}:</b> <span style=color:red;>${transcript}</span><br><br>`;
					else 
						interimTranscript += `<b>${speaker}:</b> ${transcript}<br><br>`;
						
		         }
		     }

			 $("#transcriptBox").html(
			     fullTranscript + interimTranscript
			 );
			 
			 const transcriptBox =
			     $("#transcriptBox");

			 transcriptBox.scrollTop(
			     transcriptBox[0].scrollHeight
			 );
		 };

		 recognizer.start();		

		 console.log("Mic ON, recording started");
		 startTimer();
		  
	});
	
	$("#hangupBtn").click(async () => {

		// 4. Update status
		$("#callStatus").text("HANGUP" + " ☎️").removeClass("ringing").removeClass("answerCall");
	    //$("#transcriptBox").text("");
		callRingingSound.pause();
		callRingingSound.currentTime = 0;
		hangupSound.play();
		
		$("#wave").addClass("hidden");
		
		const plainTranscript =
		    fullTranscript
		        .replace(/<br><br>/g, "\n")
		        .replace(/<[^>]*>/g, "");

	    // 1. Save transcript + get AI analysis
	    const response =
	        await fetch(
	            "http://localhost:8080/api/calls/" +
	            currentCallId +
	            "/transcript",
	            {
	                method: "POST",
	                headers: {
	                    "Content-Type": "application/json",
	                    ...authHeaders()
	                },
	                body: JSON.stringify({
	                    transcript: plainTranscript.trim()
	                })
	            });

	    const result = await response.json();

		// 2. Update AI results
		$("#greetingBadge").html(
		    `<b>Greeting:</b> ${result.greetingDetected ? "Yes" : "No"}`
		);

		$("#intentBadge").html(
		    `<b>Intent:</b> ${result.intent}`
		);

		$("#confidenceBadge").html(
		    `<b>AI Confidence:</b> ${Math.round(result.confidence * 100)}%`
		);

		$("#summaryText").html(
		    `<b>Summary:</b> ${result.summary}`
		);

	    // 3. Actually end the call
	    const hangupResponse =
	        await fetch(
	            "http://localhost:8080/api/calls/" +
	            currentCallId +
	            "/hangup",
	            {
	                method: "POST",
	                headers: authHeaders()
	            });

	    const call = await hangupResponse.json();



	    // 5. Stop speech recognition
	    if (recognizer) {
	        recognizer.stop();
	    }

	    console.log("Call ended, mic off");
		stopTimer();
	});
	updateTimer();
});