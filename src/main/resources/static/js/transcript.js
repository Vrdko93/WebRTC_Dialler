$(document).ready(async function () {

	function formatDate(dateString) {

	    if (!dateString) {
	        return "";
	    }

	    const date = new Date(dateString);

	    return date.toLocaleString();
	}
	
	const params = new URLSearchParams(window.location.search);
	
	const id = params.get("id");
	
	const response =
	    await fetch(
	        "http://localhost:8080/api/calls/" + id + "/calldetails",
	        {
	            headers: authHeaders()
	        });
	
	const call = await response.json();
	
	const formattedTranscript = call.transcript
	    .split("\n")
	    .map(line => {

	        if (line.startsWith("Customer:")) {

	            return `<div class="customer">${line.replace(
	                "Customer:",
	                "<strong>Customer:</strong>"
	            )}</div>`;
	        }

	        if (line.startsWith("Agent:")) {

	            return `<div class="agent">${line.replace(
	                "Agent:",
	                "<strong>Agent:</strong>"
	            )}</div>`;
	        }

	        return line;

	    })
	    .join("");
	
	$("#callId").text(call.id);
	
	$("#status").text(call.status);
	
	$("#started").text(formatDate(call.startedAt));
	
	$("#ended").text(formatDate(call.endedAt));
		
	$("#duration").text(call.durationSeconds + " seconds");
	
	$("#transcriptBox2").html(formattedTranscript);
	
	$("#greeting").text(call.greetingDetected ? "✅ Yes" : "❌ No");
			
	$("#intent").text(call.intent);
	
	$("#confidence").text(Math.round(call.confidence * 100) + "%");
	
	$("#summary").text(call.summary);
	
	$("#nbaText").text(call.nextBestAction);
	
	$("#exportPdfBtn").click(async function () {

	    try {
	        const response = await fetch(
	            `http://localhost:8080/api/calls/${id}/pdf`,
	            {
	                method: "GET",
	                headers: authHeaders()
	            }
	        );

	        if (!response.ok) {
	            throw new Error("Failed to download PDF");
	        }

	        const blob = await response.blob();

	        const url = window.URL.createObjectURL(blob);

	        const a = document.createElement("a");
	        a.href = url;
	        a.download = "call-report.pdf";

	        document.body.appendChild(a);
	        a.click();

	        a.remove();
	        window.URL.revokeObjectURL(url);

	    } catch (err) {
	        console.error("PDF download error:", err);
	    }
	});
});